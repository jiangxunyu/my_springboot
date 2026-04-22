package com.jxy.my_springboot_project.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.jxy.my_springboot_project.model.dao.SysUserMapper;
import com.jxy.my_springboot_project.model.pojo.Role;
import com.jxy.my_springboot_project.model.pojo.SysUser;
import com.jxy.my_springboot_project.model.pojo.SysUserExample;
import com.jxy.my_springboot_project.service.SysUserService;
import com.jxy.my_springboot_project.service.UserService;
import com.jxy.my_springboot_project.utils.PageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;

/**
 * @author jxy
 * @date 2021/8/25
 * @Description
 */
@Service
@CacheConfig(cacheNames = {"user","u"})
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private UserService userService;

    @Override
    @Cacheable(key = "#username")
    public SysUser findByName(String username) {
        SysUserExample example = new SysUserExample();
        SysUserExample.Criteria criteria = example.createCriteria().andNameEqualTo(username);
        criteria.andNameEqualTo(username);
        List<SysUser> sysUsers = sysUserMapper.selectByExample(example);
        if (!CollectionUtils.isEmpty(sysUsers)){
            return sysUsers.get(0);
        }
        return null;
    }

    @Override
    @Cacheable(key = "#p0")  //p0表示第一个参数，第二次查询直接走缓存
    public List<Role> selectSysRoleByUserId(Long userId) {
        List<Role> roles = sysUserMapper.selectSysRoleByUserId(userId);
        return roles;
    }

    /**
     * 这里的Page、IPage是com.baomidou.mybatisplus.extension.plugins.pagination包下的
     *
     * org.springframework.data.domain包下也有一个Page类，
     * 有两个方法  page.getContent()、page.getTotalElements()
     * emmmm，看了一下，不是类，是接口，需要写个类去实现这个接口吧
     * 好像没什么用。。。。
     *
     * com.github.pagehelper包下也有个Page类
     * 有两个类似的方法  page.getResult(), page.getTotal()
     * 不要混淆
     */
    public Map<String,Object> getPage(Map<String, Object> params, Pageable pageable){
        IPage<SysUser> viewPage = new Page<>(pageable.getPageNumber(), pageable.getPageSize());
        IPage<SysUser> userPage = sysUserMapper.pageSelective(viewPage, params);

        PageHelper.startPage(pageable.getPageNumber(), pageable.getPageSize());
        com.github.pagehelper.Page<SysUser> page = sysUserMapper.findByPage(params);
        List<SysUser> result = page.getResult();
        long total1 = page.getTotal();

        List<SysUser> records = userPage.getRecords();
        long total = userPage.getTotal();
        return PageUtil.toPage(userPage);
    }
    //这里使用的是IService中的方法
//    public List<SysUser> list() {
//        /**
//         * 这里sysUserMapper.list对应的方法是IService中的方法
//         * SysUserMapper需要继承IService类，用的Mybatis-plus技术
//         * 我TM真的佩服了  https://segmentfault.com/q/1010000022858002?utm_source=tag-newest
//         */
//        SysUser sysUser = sysUserMapper.selectById(1);
//        List<Role> roles = sysUserMapper.selectSysRoleByUserId(1L);
////        List<SysUser> sysUsers = sysUserMapper.list();
//        return null;
//    }

    @Transactional
    public void register() {
        System.out.println(TransactionSynchronizationManager.getCurrentTransactionName());
        // 持久化操作 ......
        System.out.println("register 注册用户 ......");
        userService.addPoint();
    }

}
