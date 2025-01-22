package com.eighttree.bklogs.util.excel;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import java.util.*;

/**
 * Excel006
 *
 * @author zhangzihang
 * @since 2024-11-22 14:40
 */
public class Excel006 {

    private final static List<String> NAMES = Arrays.asList(
            "恰斯卡", "希诺宁", "基尼奇", "玛拉妮", "艾梅莉埃", "希格雯", "克洛琳德", "阿蕾奇诺", "千织", "闲云", "娜维娅", "芙宁娜",
            "莱欧斯利", "那维莱特", "林尼", "白术", "迪希雅", "艾尔海森", "流浪者", "纳西妲", "妮露", "赛诺", "提纳里", "夜兰", "神里绫人",
            "八重神子", "申鹤", "荒泷一斗", "珊瑚宫心海", "埃洛伊", "雷电将军", "宵宫", "神里绫华", "枫原万叶", "优菈", "胡桃", "魈", "甘雨",
            "阿贝多", "钟离", "达达利亚", "可莉", "温迪", "琴", "刻晴", "迪卢克", "莫娜", "派蒙", "七七", "欧洛伦", "卡齐娜", "赛索斯",
            "嘉明", "夏沃蕾", "夏洛蒂", "菲米尼", "琳妮特", "绮良良", "卡维", "米卡", "瑶瑶", "珐露珊", "莱依拉", "坎蒂丝", "多莉", "柯莱",
            "鹿野院平藏", "久岐忍", "云堇", "五郎", "托马", "九条裟罗", "早柚", "烟绯", "罗莎莉亚", "辛焱", "迪奥娜", "砂糖", "菲谢尔", "丽莎",
            "北斗", "雷泽", "安柏", "班尼特", "香菱", "芭芭拉", "行秋", "凝光", "诺艾尔", "凯亚", "重云", "空", "荧", "空井井"
    );

    public static void main(String[] args) {
        String s = "丽莎 502\n" +
                "菲米尼 337\n" +
                "阿贝多 304\n" +
                "迪希雅 192\n" +
                "优菈 143\n" +
                "久岐忍 139\n" +
                "菲谢尔 116\n" +
                "宵宫 93\n" +
                "申鹤 71\n" +
                "克洛琳德 71\n" +
                "那维莱特 65\n" +
                "莫娜 63\n" +
                "阿蕾奇诺 62\n" +
                "达达利亚 52\n" +
                "久岐忍 28\n" +
                "甘雨 27\n" +
                "绮良良 19";

        Map<String, Integer> map = new HashMap<>();
        for (String line : s.split("\n")) {
            String[] split = line.split(" ");
            if (map.containsKey(split[0])) {
                map.put(split[0], map.get(split[0]) + Integer.parseInt(split[1]));
            } else {
                map.put(split[0], Integer.parseInt(split[1]));
            }
        }
//        addDb(map);
        dbToYun();
    }

    private static void addDb(Map<String, Integer> map) {
        ExcelReader reader = ExcelUtil.getReader("C:\\AAA\\tttttt\\原始数据.xlsx");
        List<List<Object>> all = reader.read();
        reader.close();
        int time = all.isEmpty() ? 10 : Integer.parseInt(all.get(all.size() - 1).get(2).toString()) + 10;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (!NAMES.contains(entry.getKey())) {
                throw new RuntimeException("名字不存在::" + entry.getKey());
            }
            List<Object> one = new ArrayList<>();
            one.add(entry.getKey());
            one.add(entry.getValue());
            one.add(time);
            all.add(one);
        }
        ExcelWriter writer = ExcelUtil.getWriter("C:\\AAA\\tttttt\\原始数据.xlsx");
        writer.write(all);
        writer.close();
    }

    private static void yunToDb() {
        ExcelReader reader = ExcelUtil.getReader("C:\\AAA\\tttttt\\分析数据.xlsx");
        List<List<Object>> all = reader.read();
        List<List<Object>> dbAll = new ArrayList<>();
        List<Object> time = all.get(0);
        all.remove(0);
        for (int i = 1; i < time.size(); i++) {
            for (List<Object> one : all) {
                if (one.size() > i && one.get(i) != null) {
                    List<Object> dbOne = new ArrayList<>();
                    dbOne.add(one.get(0));
                    dbOne.add(Long.valueOf(one.get(i).toString()));
                    dbOne.add(Long.valueOf(time.get(i).toString()));
                    dbAll.add(dbOne);
                }
            }
        }
        ExcelWriter writer = ExcelUtil.getWriter("C:\\AAA\\tttttt\\原始数据.xlsx");
        writer.write(dbAll);
        writer.close();
    }

    private static void dbToYun() {
        ExcelReader reader = ExcelUtil.getReader("C:\\AAA\\tttttt\\原始数据.xlsx");
        List<List<Object>> all = reader.read();
        List<List<Object>> yunAll = new ArrayList<>();
        Map<String, List<Object>> map = new HashMap<>();

        int size = Integer.parseInt(all.get(all.size() - 1).get(2).toString()) / 10;
        List<Object> times = new ArrayList<>();
        times.add(null);
        for (int i = 1; i <= size; i++) {
            times.add(i * 10);
        }
        yunAll.add(times);

        for (List<Object> one : all) {
            String name = one.get(0).toString();
            Long num = Long.valueOf(one.get(1).toString());
            int time = Integer.parseInt(one.get(2).toString());
            if (!map.containsKey(name)) {
                Object[] o = new Object[size + 1];
                Arrays.fill(o, null);
                map.put(name, Arrays.asList(o));
                map.get(name).set(0, name);
            }
            map.get(name).set(time / 10, num);
        }
        List<List<Object>> lists = new ArrayList<>();
        for (Map.Entry<String, List<Object>> entry : map.entrySet()) {
            lists.add(entry.getValue());
        }
        lists.sort((o1, o2) -> {
            if (o1.get(size) == o2.get(size)) {
                return 0;
            } else if (o1.get(size) == null) {
                return 1;
            } else if (o2.get(size) == null) {
                return -1;
            } else {
                Long a = Long.valueOf(o1.get(size).toString());
                Long b = Long.valueOf(o2.get(size).toString());
                return b.compareTo(a);
            }
        });
        yunAll.addAll(lists);

        ExcelWriter writer = ExcelUtil.getWriter("C:\\AAA\\tttttt\\分析数据.xlsx");
        writer.write(yunAll);
        writer.close();
    }
}
