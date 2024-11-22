package com.eighttree.bklogs.dome;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.extra.mail.Mail;
import cn.hutool.extra.mail.MailAccount;
import cn.hutool.extra.mail.MailUtil;

/**
 * Dome003
 *
 * @author zhangzihang
 * @since 2024-11-18 17:56
 */
public class Dome003 {
    public static void main(String[] args) {
        setMess();
    }
    public static void setMess() {
        MailAccount account = new MailAccount();
        account.setHost("smtp.163.com");
        account.setPort(25);
        account.setUser("lixinzhanh@163.com");
        account.setPass("XASzsNUJAJdD7jQx");
        account.setFrom("欣展<lixinzhanh@163.com>");
        account.setAuth(true);

        Mail mail = new Mail(account);
        mail.setTitle("测试邮件");
        mail.setContent("测试邮件内容");
        mail.setTos("431267212@qq.com");
        mail.send();
    }
}
