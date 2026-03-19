package org.apache.maven.archetypes;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Date;

public class JwTest {

    @Test
    public void testGen(){
        Map<String, Object> claims = new HashMap<>();
        claims.put("id",1);
        claims.put("username", "张三");
        //
       String token = JWT.create()
                .withClaim("user", claims) //添加载荷
                .withExpiresAt(new Date(System.currentTimeMillis()+1000*60*60*12*12 ))     //添加过期时间
                .sign(Algorithm.HMAC256("itheima")); //指定算法，配置密钥

        System.out.println(token);
    }

    @Test
    public void testParse(){
        //定义字符串，模拟用户传递过来的token
        String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9." +
                "eyJ1c2VyIjp7ImlkIjoxLCJ1c2VybmFtZSI6IuW8oOS4iSJ9LCJleHAiOjE3NzM5MTEzODV9." +
                "kF_-duqT8g54_h4W8y_yTQOUOk1sHI5R1zo1W-GjvUw";

        //用算法加上密钥来反推，把值传到jwtVerifier
        JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256("itheima")).build();

        //
        DecodedJWT decodedJWT = jwtVerifier.verify(token); //验证token,生成一个解析后的JWT对象
        Map<String, Claim> claims = decodedJWT.getClaims(); //拿到 payload中所有字段,返回一个Map<String, Claim>
        System.out.println(claims.get("user"));

        //三种验证失败的情况
        //如果篡改了头部和载荷部分数据，那么验证失败
        //密钥改了，验证失败
        //token过期，验证失败

    }
}
