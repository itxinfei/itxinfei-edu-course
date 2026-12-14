package com.liuscoding.security.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Date;

/**
 * <p>
 * token管理（jjwt 0.12 线；0.12 已移除压缩能力，此处不再压缩）
 * </p>
 */
@Component
public class TokenManager {

    private long tokenExpiration = 24 * 60 * 60 * 1000;
    private String tokenSignKey = "123456";

    private SecretKey key() {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-512")
                    .digest(tokenSignKey.getBytes(StandardCharsets.UTF_8));
            return Keys.hmacShaKeyFor(digest);
        } catch (Exception e) {
            throw new IllegalStateException("无法派生 JWT 密钥", e);
        }
    }

    public String createToken(String username) {
        return Jwts.builder().subject(username)
                .expiration(new Date(System.currentTimeMillis() + tokenExpiration))
                .signWith(key(), Jwts.SIG.HS512).compact();
    }

    public String getUserFromToken(String token) {
        return Jwts.parser().verifyWith(key()).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }

    public void removeToken(String token) {
        //jwttoken无需删除，客户端扔掉即可。
    }

}
