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

    /**
     * JWT 签名密钥，只从运行环境读取，仓库内不保存任何默认值。
     * 取值顺序：JVM 参数 -Ditxinfei.jwt.app-secret → 环境变量 ITXINFEI_JWT_APP_SECRET。
     * 两者都没有时直接失败，不静默降级（否则多实例各生成各的密钥，互相不认 token）。
     */
    public static final String APP_SECRET = resolveAppSecret();

    private static String resolveAppSecret() {
        String v = System.getProperty("itxinfei.jwt.app-secret");
        if (!StringUtils.hasLength(v)) {
            v = System.getenv("ITXINFEI_JWT_APP_SECRET");
        }
        if (!StringUtils.hasLength(v)) {
            throw new IllegalStateException(
                    "缺少 JWT 签名密钥：请设置环境变量 ITXINFEI_JWT_APP_SECRET，"
                            + "或 JVM 参数 -Ditxinfei.jwt.app-secret");
        }
        return v;
    }

    /**
     * 原始密钥按 SHA-256 派生，HS256 只要 >= 32 字节即可，派生后长度与口令无关。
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
