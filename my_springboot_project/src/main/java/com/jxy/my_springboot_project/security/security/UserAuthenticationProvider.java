package com.jxy.my_springboot_project.security.security;

import com.jxy.my_springboot_project.execption.BadRequestException;
import com.jxy.my_springboot_project.model.dao.ConfigMapper;
import com.jxy.my_springboot_project.model.pojo.Config;
import com.jxy.my_springboot_project.model.pojo.Role;
import com.jxy.my_springboot_project.security.service.UserDetailsServiceImpl;
import com.jxy.my_springboot_project.security.vo.JwtUser;
import com.jxy.my_springboot_project.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author jxy
 * @date 2021/8/26
 * @Description 自定义登录验证
 */
@Component
public class UserAuthenticationProvider implements AuthenticationProvider {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    @Autowired
    private SysUserService sysUserService;
    @Autowired
    private StringRedisTemplate redisTemplate;
    @Autowired
    private ConfigMapper configMapper;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        // 获取表单输入中返回的用户名
        String userName = (String) authentication.getPrincipal();
        // 获取表单中输入的密码
        String password = (String) authentication.getCredentials();
        //自定义配置的数据参数类
        SelfWebAuthenticationDetails details = (SelfWebAuthenticationDetails) authentication.getDetails();
        String username = details.getUsername();
        String passWord = details.getPassword();
        String code = details.getCode();
        // 查询用户是否存在
        JwtUser userInfo = (JwtUser) userDetailsService.loadUserByUsername(userName);
        if (userInfo == null) {
            throw new UsernameNotFoundException("用户名不存在");
        }
        // 我们还要判断密码是否正确，这里我们的密码使用BCryptPasswordEncoder进行加密的
        if (!passwordEncoder.matches(password, userInfo.getPassword())) {
            throw new BadRequestException("密码不正确");
        }
        // 还可以加一些其他信息的判断，比如用户账号已停用等判断
//        if (userInfo.getStatus().equals("PROHIBIT")){
//            throw new LockedException("该用户已被冻结");
//        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("name","codeUuid");
        List<Config> configs = configMapper.selectByMap(map);
        if (CollectionUtils.isEmpty(configs)){
            throw new BadRequestException("验证码不正确");
        }
        Config config = configs.get(0);
        String uuid = config.getValue();
        String codeStr = redisTemplate.opsForValue().get(uuid);
//        if (!code.equals(codeStr)){
//            throw new BadRequestException("验证码不正确");
//        }
        // 角色集合
        Set<GrantedAuthority> authorities = new HashSet<>();
        // 查询用户角色
        List<Role> roles = sysUserService.selectSysRoleByUserId(userInfo.getId());
        for (Role role: roles){
            /**
             * SpringSecurity框架会默认给权限加上ROLE_前缀，所以在认证的时候也要加上这个前缀，不然权限匹配不上
             * 可以在Security中配置去除前缀，楼下去除ROLE_前缀
             */
//            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRole()));
            authorities.add(new SimpleGrantedAuthority(role.getRole()));
        }
        userInfo.setAuthorities(authorities);
        // 进行登录
        return new UsernamePasswordAuthenticationToken(userInfo, password, authorities);
    }
    @Override
    public boolean supports(Class<?> authentication) {
        return true;
    }

    public static void main(String[] args) {
        String encode = new BCryptPasswordEncoder().encode("123456");
        System.out.println(encode);
    }
}

