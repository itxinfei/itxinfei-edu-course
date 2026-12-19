package com.itxinfei.commonutils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import jakarta.servlet.http.HttpServletRequest;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Date;

/**
 * JWT 工具类（jjwt 0.12 线）
 */
@Slf4j
public class JwtUtils {

    //常量
    public static final long EXPIRE = 1000 * 60 * 60 * 24; //token过期时间
    public static final String APP_SECRET = "ukc8BDbRigUDaY6pZFfWus2jZWLPHO"; //秘钥

    /**
     * 原密钥 31 字节，HS256 要求 >= 32 字节，统一用 SHA-256 派生，保持配置口令不变。
     */
    private static SecretKey key() {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(APP_SECRET.getBytes(StandardCharsets.UTF_8));
            return Keys.hmacShaKeyFor(digest);
        } catch (Exception e) {
            throw new IllegalStateException("无法派生 JWT 密钥", e);
        }
    }

    //生成token字符串的方法
    public static String getJwtToken(String id, String nickname) {
        return Jwts.builder()
                .subject("itxinfei-edu-user")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRE))
                .claim("id", id)
                .claim("nickname", nickname)
                .signWith(key(), Jwts.SIG.HS256)
                .compact();
    }

    /**
     * 判断token是否存在与有效
     */
    public static boolean checkToken(String jwtToken) {
        if (!StringUtils.hasLength(jwtToken)) {
            return false;
        }
        try {
            Jwts.parser().verifyWith(key()).build().parseSignedClaims(jwtToken);
        } catch (Exception e) {
            log.error("token 校验失败", e);
            return false;
        }
        return true;
    }

    /**
     * 判断token是否存在与有效
     */
    public static boolean checkToken(HttpServletRequest request) {
        try {
            String jwtToken = request.getHeader("token");
            if (!StringUtils.hasLength(jwtToken)) {
                return false;
            }
            Jwts.parser().verifyWith(key()).build().parseSignedClaims(jwtToken);
        } catch (Exception e) {
            log.error("token 校验失败", e);
            return false;
        }
        return true;
    }

    /**
     * 根据token字符串获取会员id
     */
    public static String getMemberIdByJwtToken(HttpServletRequest request) {
        String jwtToken = request.getHeader("token");
        if (!StringUtils.hasLength(jwtToken)) {
            return "";
        }
        Claims claims = Jwts.parser().verifyWith(key()).build()
                .parseSignedClaims(jwtToken).getPayload();
        return (String) claims.get("id");
    }
}
