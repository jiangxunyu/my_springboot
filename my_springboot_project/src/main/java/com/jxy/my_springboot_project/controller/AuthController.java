package com.jxy.my_springboot_project.controller;

import cn.hutool.core.util.IdUtil;
import com.jxy.my_springboot_project.model.dao.ConfigMapper;
import com.jxy.my_springboot_project.model.pojo.Config;
import com.jxy.my_springboot_project.model.pojo.SysUser;
import com.jxy.my_springboot_project.security.config.SecurityProperties;
import com.jxy.my_springboot_project.security.utils.ResultUtil;
import com.jxy.my_springboot_project.security.utils.SecurityUtil;
import com.jxy.my_springboot_project.security.vo.JwtUser;
import com.jxy.my_springboot_project.service.RoleService;
import com.jxy.my_springboot_project.service.SysUserService;
import com.wf.captcha.ArithmeticCaptcha;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @author jxy
 * @date 2021/8/26
 * @Description 管理端，接口权限不同方式
 */
@Api("权限控制测试接口")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Value("${loginCode.expiration}")
    private Long expiration;
    @Autowired
    private SysUserService sysUserService;
    @Autowired
    private RoleService roleService;
    @Autowired
    private SecurityProperties securityProperties;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @Autowired
    private ConfigMapper configMapper;

    @PreAuthorize("hasRole('admin')")
    @RequestMapping(value = "/info", method = RequestMethod.GET)
    public Map<String, Object> userLogin() {
        Map<String, Object> result = new HashMap<>();
        JwtUser userDetails = SecurityUtil.getUserDetails();
        result.put("title", "管理端信息");
        result.put("data", userDetails);
        return ResultUtil.resultSuccess(result);
    }

    /**
     * 拥有ADMIN或者USER角色可以访问
     *
     * @Author jxy
     * @CreateTime 2021/08/26 16:22
     * @Return Map<String, Object> 返回数据MAP
     */
    @PreAuthorize("hasAnyRole('admin','user')")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        List<SysUser> sysUsers = sysUserService.list();
        result.put("title", "拥有用户或者管理员角色都可以查看");
        result.put("data", sysUsers);
        return ResultUtil.resultSuccess(result);
    }

    /**
     * 拥有ADMIN和USER角色可以访问
     *
     * @Return Map<String, Object> 返回数据MAP
     */
    @PreAuthorize("hasRole('admin') and hasRole('user')")
    @RequestMapping(value = "/menuList", method = RequestMethod.GET)
    public Map<String, Object> menuList() {
        Map<String, Object> result = new HashMap<>();
        List<SysUser> sysUsers = sysUserService.list();
        result.put("title", "拥有用户或者管理员角色都可以查看");
        result.put("data", sysUsers);
        return ResultUtil.resultSuccess(result);
    }

    /**
     * 拥有admin权限可以访问
     * hasPermission 第一个参数是请求路径 第二个参数是权限表达式
     *
     * @Return Map<String, Object> 返回数据MAP
     */
    @PreAuthorize("hasPermission('/admin/userList','admin')")
    @RequestMapping(value = "/userList", method = RequestMethod.GET)
    public Map<String, Object> userList() {
        Map<String, Object> result = new HashMap<>();
        List<SysUser> sysUsers = sysUserService.list();
        result.put("title", "拥有sys:user:info权限都可以查看");
        result.put("data", sysUsers);
        return ResultUtil.resultSuccess(result);
    }

    /**
     * 拥有ADMIN角色和sys:role:info权限可以访问
     *
     * @Return Map<String, Object> 返回数据MAP
     */
    @PreAuthorize("hasRole('ADMIN') and hasPermission('/admin/adminRoleList','sys:role:info')")
    @RequestMapping(value = "/adminRoleList", method = RequestMethod.GET)
    public Map<String, Object> adminRoleList() {
        Map<String, Object> result = new HashMap<>();
        List<SysUser> sysUsers = sysUserService.list();
        result.put("title", "拥有ADMIN角色和sys:role:info权限可以访问");
        result.put("data", sysUsers);
        return ResultUtil.resultSuccess(result);
    }

    @PreAuthorize("@my.check('admin')")
    @RequestMapping(value = "/info1", method = RequestMethod.GET)
    public Map<String, Object> userLogin1() {
        Map<String, Object> result = new HashMap<>();
        JwtUser userDetails = SecurityUtil.getUserDetails();
        result.put("title", "管理端信息");
        result.put("data", userDetails);
        return ResultUtil.resultSuccess(result);
    }

    @ApiOperation("获取验证码")
    @GetMapping(value = "/code")
    public ResponseEntity<Object> getCode() {
        // 算术类型 https://gitee.com/whvse/EasyCaptcha
        ArithmeticCaptcha captcha = new ArithmeticCaptcha(111, 36);
        // 几位数运算，默认是两位
        captcha.setLen(2);
        // 获取运算的结果
        String result = captcha.text();
        String uuid = securityProperties.getCodeKey() + IdUtil.simpleUUID();
        //log.debug("uuid:{}, code:{}", uuid, result);
        // 保存
        stringRedisTemplate.opsForValue().set(uuid, result, expiration, TimeUnit.MINUTES);

        Config config = new Config();
        config.setName("codeUuid");
        config.setValue(uuid);
        config.setRemark(result);
        config.setCreateTime(new Date());
        config.setUpdateTime(new Date());
        config.setUpdateTime(new Date());
        configMapper.updateByName(config);
        // 验证码信息
        @SuppressWarnings("serial")
        Map<String, Object> imgResult = new HashMap<String, Object>(2) {{
            put("img", captcha.toBase64());
            put("uuid", uuid);
        }};
        return ResponseEntity.ok(imgResult);
    }

}
