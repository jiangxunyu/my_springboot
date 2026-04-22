package com.jxy.my_springboot_project.service.impl;

import cn.hutool.json.JSONObject;
import com.jxy.my_springboot_project.Bean.Log;
import com.jxy.my_springboot_project.annotion.SysLog;
import com.jxy.my_springboot_project.model.dao.LogDao;
import com.jxy.my_springboot_project.service.LogService;
import com.jxy.my_springboot_project.utils.StringUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Method;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author jxy
 * @date 2021/8/30
 * @Description
 */
@Service
@Transactional(propagation = Propagation.SUPPORTS,readOnly = true,rollbackFor = Exception.class)
public class LogServiceImpl implements LogService {

    private static final Logger LOGGER = LoggerFactory.getLogger(LogServiceImpl.class);

    @Autowired
    private LogDao logDao;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(String username, String browser, String ip, ProceedingJoinPoint joinPoint, Log log){
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        Method method = methodSignature.getMethod();
        SysLog annotation = method.getAnnotation(SysLog.class);

        //方法路径
        String methodName = joinPoint.getTarget().getClass().getName()+"."+methodSignature.getName()+"()";
        StringBuilder params = new StringBuilder("{");
        //参数值
        Object[] argValues = joinPoint.getArgs();
        //参数名称
        String[] argNames = ((MethodSignature)joinPoint.getSignature()).getParameterNames();
        if(argValues != null){
            for (int i = 0; i < argValues.length; i++) {
                params.append(" ").append(argNames[i]).append(": ").append(argValues[i]);
            }
        }
        // 描述
        if (log != null) {
            log.setDescription(annotation.value());
        }
        //断言：正确就执行下面代码，不正确就抛异常，默认没有开启断言功能，好像要配置什么参数，生产环境不建议使用断言
        assert log != null;
        log.setRequestIp(ip);

        String loginPath = "login";
        if(loginPath.equals(methodSignature.getName())){
            try {
                assert argValues != null;
                username = new JSONObject(argValues[0]).get("username").toString();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        log.setAddress(StringUtils.getCityInfo(log.getRequestIp()));
        log.setMethod(methodName);
        log.setUsername(username);
        log.setParams(params.toString() + " }");
        log.setBrowser(browser);
        log.setCreateTime(new Timestamp(new Date().getTime()));
        logDao.insert(log);

        LOGGER.debug("method : {}, params : {}", methodName, params.toString());
    }
}
