package com.jxy.my_springboot_project.security.config;

import com.jxy.my_springboot_project.security.security.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.core.GrantedAuthorityDefaults;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * @author jxy
 * @date 2021/8/25
 * @Description
 */
@Configuration
@EnableWebSecurity  //开启web Security
@EnableGlobalMethodSecurity(prePostEnabled = true) //开启权限注解,默认是关闭的,解锁 @PreAuthorize 和 @PostAuthorize 两个注解
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    private static SecurityProperties securityProperties;

    public SecurityConfig(SecurityProperties securityProperties){
        this.securityProperties = securityProperties;
    }

    /**
     * 自定义登录成功处理器
     */
    @Autowired
    private UserLoginSuccessHandler userLoginSuccessHandler;
    /**
     * 自定义登录失败处理器
     */
    @Autowired
    private UserLoginFailureHandler userLoginFailureHandler;
    /**
     * 自定义注销成功处理器
     */
    @Autowired
    private UserLogoutSuccessHandler userLogoutSuccessHandler;
    /**
     * 自定义暂无权限处理器
     */
    @Autowired
    private JwtAccessDeniedHandler jwtAccessDeniedHandler;
    /**
     * 自定义未登录的处理器
     */
    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    /**
     * 自定义登录逻辑验证器
     */
    @Autowired
    private UserAuthenticationProvider userAuthenticationProvider;

    @Autowired
    SelfAuthenticationDetailsSource selfAuthenticationDetailsSource;

    @Bean
    GrantedAuthorityDefaults grantedAuthorityDefaults() {
        // 去除 ROLE_ 前缀
        return new GrantedAuthorityDefaults("");
    }

    /**
     * 密码加密方式
     * @return
     */
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    /**
     * 密码授权模式用到的AuthenticationManager类
     * @return
     * @throws Exception
     */
    @Override
    @Bean
    protected AuthenticationManager authenticationManager() throws Exception {
        return super.authenticationManager();
    }

    /**
     * 配置登录验证逻辑 身份验证
     */
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        //这里可启用我们自己的登陆验证逻辑
        auth.authenticationProvider(userAuthenticationProvider);
    }

    /**
     * 站点安全配置
     * @param web
     * @throws Exception
     */
    @Override
    public void configure(WebSecurity web) throws Exception {
        web
           .ignoring()
           .antMatchers("/resources/**");
    }

    /**
     * http请求安全配置
     * @param http
     * @throws Exception
     */
    @Override
    public void configure(HttpSecurity http) throws Exception {
        //配置没有权限访问跳转自定义页面
        http.exceptionHandling().accessDeniedPage("/unauth.html");

        http.authorizeRequests()
                //配置放行的请求
                .antMatchers(securityProperties.antMatchers.split(",")).permitAll()
                .antMatchers("/auth/code").permitAll()
                .antMatchers("/oauth/**","/login/**","/logout/**","/thread/**","/publishEvent/**").permitAll()
                .antMatchers("/swagger-ui.html").permitAll()
                .antMatchers("/webjars/**").permitAll()
                .antMatchers("/swagger-resources/**").permitAll()
                .antMatchers("/v2/*").permitAll()
                .antMatchers("/book/**").permitAll()
                .antMatchers("/file/**").permitAll()
//                //静态资源等
                .antMatchers(
                        HttpMethod.GET,
                        "/*.html",
                        "/**/*.html",
                        "/**/*.css",
                        "/**/*.js",
                        "/webSocket/**"
                ).permitAll()
                //除了上面的请求地址，所有请求需认证
                .anyRequest()
                .authenticated()
                .and()
                //配置未登录自定义处理类
                .httpBasic().authenticationEntryPoint(jwtAuthenticationEntryPoint)
                //and()相当于继续配置http
                .and()
                .formLogin()
                .authenticationDetailsSource(selfAuthenticationDetailsSource)
                //登录页面路径
                .loginPage("/login")
                //自定义form表单请求路径，需要和登录页面对应的登陆接口一致
                .loginProcessingUrl("/login/userLogin")
                //登录成功处理类
                .successHandler(userLoginSuccessHandler)
                //登录失败处理类
                .failureHandler(userLoginFailureHandler)
                .and()
                .logout()
                //自定义登出地址
                .logoutUrl("/login/userLogout")
                .logoutSuccessHandler(userLogoutSuccessHandler)
                .and()
                .exceptionHandling()
                .accessDeniedHandler(jwtAccessDeniedHandler)
                //基于Token不需要session
                .and()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                //开启跨域
                .and().cors()
                .and()
                //关闭csrf  跨站请求伪造防护
                .csrf().disable();

        // 基于Token不需要session
        // http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        // 禁用缓存
        http.headers().cacheControl();
        // 添加JWT过滤器
        http.addFilter(new JWTAuthenticationTokenFilter(authenticationManager()));
    }

}
