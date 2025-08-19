package com.eighttree.bklogs.dome;

import cn.hutool.core.io.FileUtil;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/**
 * Dome001
 *
 * @author zhangzihang
 * @since 2023-08-30 17:06
 */
public class Dome001 {

    public static void main(String[] args) {
        String path = "C:\\AAA\\work\\project\\project\\zhejin\\yangpu\\yangpu_multi_cell_merge_v2\\backend\\src\\main\\resources\\sql\\init_pg.sql";
        String s = FileUtil.readString(path, StandardCharsets.UTF_8);
        FileUtil.writeString(s.toLowerCase(Locale.ROOT), path, StandardCharsets.UTF_8);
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
