package com.eighttree.bklogs.util.baidu;

import cn.hutool.crypto.digest.MD5;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.eighttree.bklogs.common.constant.CommonConst;

/**
 * BaiduFanYiUtil
 *
 * @author zhangzihang
 * @since 2024-03-19 14:24
 */
public class BaiduFanYiUtil {
    private static final String BASE_URL = "https://fanyi-api.baidu.com/api/trans/vip/translate";

    public static void main(String[] args) {
        System.out.println(toFanYi("hello world"));
    }

    public static String toFanYi(String q) {
        final String appid = CommonConst.BAIDU_FANYI_APPID;
        final String securityKey = CommonConst.BAIDU_FANYI_SECRETKEY;
        String salt = String.valueOf(System.currentTimeMillis());
        String sign = MD5.create().digestHex(appid + q + salt + securityKey);


        String url = String.format("%s?q=%s&from=en&to=zh&appid=%s&salt=%s&sign=%s", BASE_URL, q, appid, salt, sign);
        JSON json = JSONUtil.parse(HttpUtil.get(url));

        return json.getByPath("trans_result", JSON.class).getByPath("dst", String.class)
                .replaceAll("\\[", "")
                .replaceAll("]", "");
    }
}
