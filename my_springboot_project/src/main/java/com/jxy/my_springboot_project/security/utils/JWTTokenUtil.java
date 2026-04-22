package com.jxy.my_springboot_project.security.utils;

import com.jxy.my_springboot_project.security.config.SecurityProperties;
import com.jxy.my_springboot_project.security.vo.JwtUser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.Date;
import java.util.stream.Collectors;

/**
 * JWT工具类
 * @author jxy
 * @date 2021/8/26
 * @Description
 */
@Slf4j
public class JWTTokenUtil {

    private static final String AUTHORITIES_KEY = "auth";

    private static SecurityProperties securityProperties = SpringContextHolder.getBean(SecurityProperties.class);

    /**
     * 生成Token
     *
     * @Author Sans
     * @CreateTime 2019/10/2 12:16
     * @Param selfUserEntity 用户安全实体
     * @Return Token
     */
    public static String createAccessToken(Authentication authentication) {
        String authorities = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));

        JwtUser jwtUser = (JwtUser) authentication.getPrincipal();
//        String token = Jwts.builder()
//                .setSubject(authentication.getName())
//                .claim(AUTHORITIES_KEY, authorities)
//                .signWith(SignatureAlgorithm.HS512, properties.getSecret())
//                .setExpiration(new Date(System.currentTimeMillis() + properties.getExpiration()))
//                .compact();

//         登陆成功生成JWT
        String token = Jwts.builder()
                // 放入用户名和用户ID
                .setId(jwtUser.getId()+"")
                // 主题
                .setSubject(jwtUser.getUsername())
                // 签发时间
                .setIssuedAt(new Date())
                // 签发者
                .setIssuer("jxy")
                // 自定义属性 放入用户拥有权限
                .claim(AUTHORITIES_KEY, authorities)
                // 失效时间
                .setExpiration(new Date(System.currentTimeMillis() + securityProperties.expiration))
                // 签名算法和密钥
                .signWith(SignatureAlgorithm.HS512, securityProperties.secret)
                .compact();
        return token;
    }
}
