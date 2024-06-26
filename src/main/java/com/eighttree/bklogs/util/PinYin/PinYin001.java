package com.eighttree.bklogs.util.PinYin;

import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinCaseType;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.HanyuPinyinVCharType;

/**
 * PinYin001
 *
 * @author zhangzihang
 * @since 2024-05-20 14:16
 */
public class PinYin001 {
    public static void main(String[] args) throws Exception {
        String text = "几点佛";
        char[] textChar = text.trim().toCharArray();
        HanyuPinyinOutputFormat hanyuPinyinOutputFormat = new HanyuPinyinOutputFormat();
        hanyuPinyinOutputFormat.setCaseType(HanyuPinyinCaseType.LOWERCASE);
        hanyuPinyinOutputFormat.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
        hanyuPinyinOutputFormat.setVCharType(HanyuPinyinVCharType.WITH_V);
        StringBuffer result = new StringBuffer();
        for (char c : textChar) {
            // 只为汉字进行拼音转换。
            if (Character.toString(c).matches("[\\u4E00-\\u9FA5]+")) {
                String[] pinyinStringArray = PinyinHelper.toHanyuPinyinStringArray(c, hanyuPinyinOutputFormat);
                String fullPinYin = pinyinStringArray[0];
                //caseType 表示将首字母大写
                fullPinYin = Character.toString(fullPinYin.charAt(0)).toUpperCase() + fullPinYin.substring(1);
                result.append(fullPinYin);
            } else {
                result.append(c);
            }
        }
        System.out.println(result);
    }
}
