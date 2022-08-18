package com.eighttree.bklogs.captcha.entity;

import lombok.Data;

import java.awt.image.BufferedImage;

/**
 * 验证码
 *
 * @author Eighttree
 */
@Data
public class Captcha {
    private String uuid;

    private BufferedImage image;
}
