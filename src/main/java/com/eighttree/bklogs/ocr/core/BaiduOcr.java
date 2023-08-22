package com.eighttree.bklogs.ocr.core;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.eighttree.bklogs.common.exception.CustomException;
import lombok.extern.slf4j.Slf4j;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * BaiduOcr
 *
 * @author zhangzihang
 * @since 2023-07-14 13:46
 */
@Slf4j
public class BaiduOcr {
    private String accessToken;

    private static final String AK = "vrNq4kRKpGuwIy74rzkYn7lC";
    private static final String SK = "ArQdpuYGrKxcniKG3ehOFM33RLQGOVfa";

    public void getAccessToken() {
        String accessTokenUrl = "https://aip.baidubce.com/oauth/2.0/token?grant_type=client_credentials&client_id=%s&client_secret=%s";
        String requestUrl = String.format(accessTokenUrl, AK, SK);
        HttpRequest request = HttpUtil.createGet(requestUrl);

        try (HttpResponse response = request.execute()) {
            if (response.getStatus() == 200) {
                JSONObject jsonObject = JSONObject.parseObject(response.body());
                this.accessToken = (String) jsonObject.get("access_token");
            } else {
                throw new CustomException("请求失败：" + response.body(), true);
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }

    public List<String> getWords(byte[] imgData) {
        log.info("进行图片文字识别");
        CustomException.throwBy(ObjectUtil.isEmpty(imgData), "图片资源不能为空");

        String getWordsUrl = "https://aip.baidubce.com/rest/2.0/ocr/v1/general_basic?access_token=%s";
        String imgStr = Base64.encode(imgData);

        String imgParam = URLEncoder.encode(imgStr, StandardCharsets.UTF_8);

        if (this.accessToken == null) {
            this.getAccessToken();
        }

        String requestUrl = String.format(getWordsUrl, accessToken);
        HttpRequest request = HttpUtil.createPost(requestUrl);
        request.header("Content-Type", "application/x-www-form-urlencoded");
        request.body("image=" + imgParam);

        try (HttpResponse response = request.execute()) {
            if (response.getStatus() != 200) {
                this.accessToken = null;
                return new ArrayList<>();
            }
            JSONObject jsonObject = JSONObject.parseObject(response.body());
            if (!jsonObject.containsKey("words_result")) {
                throw new CustomException("图片识别结果返回值错误", true);
            }
            JSONArray wordsResult = (JSONArray) jsonObject.get("words_result");
            List<String> result = new ArrayList<>();
            if (wordsResult != null && !wordsResult.isEmpty()) {
                for (int i = 0; i < wordsResult.size(); i++) {
                    JSONObject o = wordsResult.getJSONObject(i);
                    result.add(o.get("words").toString());
                }
            } else {
                log.warn("图片识别的文字为空！");
            }
            log.info("图片文字识别结束：{}", result);
            return result;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new CustomException(e.getMessage(), true);
        }
    }
}
