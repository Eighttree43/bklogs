package com.eighttree.bklogs.dome;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;

/**
 * Dome001
 *
 * @author zhangzihang
 * @since 2023-08-30 17:06
 */
public class Dome001 {

    public static void main(String[] args) {
        String auth = "[{\"type\":\"input\",\"typeName\":\"单行输入\",\"icon\":\"icon_single-line_outlined\",\"id\":\"fed9c8d4-48c6-4678-893f-833811bc3134\",\"settings\":{\"name\":\"单行输入1\",\"placeholder\":\"\",\"required\":false,\"unique\":false,\"inputType\":\"text\",\"mapping\":{\"columnName\":\"char1\",\"type\":\"nvarchar\",\"typeOptions\":[{\"value\":\"nvarchar\",\"label\":\"字符串\"}]}}},{\"type\":\"input\",\"typeName\":\"单行输入\",\"icon\":\"icon_single-line_outlined\",\"id\":\"5d22712b-c117-4cb9-81a4-2d5df3111798\",\"settings\":{\"name\":\"单行输入2\",\"placeholder\":\"\",\"required\":false,\"unique\":false,\"inputType\":\"text\",\"mapping\":{\"columnName\":\"char2\",\"type\":\"nvarchar\",\"typeOptions\":[{\"value\":\"nvarchar\",\"label\":\"字符串\"}]}}}]";
        System.out.println(auth);
    }

    public static String generateJwt() {
        Instant nbf = Instant.now();
        Instant exp = Instant.now().plus(5, ChronoUnit.MINUTES);
        Algorithm algorithm = Algorithm.HMAC256("nz4e3wlt2tk6ivx3am2oz66ah25scww5");

        return JWT.create()
                .withIssuer("zrkhlfan72qzn7se")
                .withNotBefore(Date.from(nbf))
                .withExpiresAt(Date.from(exp))
                .withJWTId(UUID.randomUUID().toString())
                .sign(algorithm);
    }

}
