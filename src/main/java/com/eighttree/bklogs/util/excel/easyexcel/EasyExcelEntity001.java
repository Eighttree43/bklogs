package com.eighttree.bklogs.util.excel.easyexcel;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * ModelExcelVO
 *
 * @author zhangzihang
 * @since 2024-08-14 16:58
 */
@Data
public class EasyExcelEntity001 {
    //属性或事件的字段
    @ExcelProperty(value = "位号中文名")
    private String name;
    @ExcelProperty(value = "位号英文名")
    private String englishName;
    @ExcelProperty(value = "数据类型")
    private String dataType;
    @ExcelProperty(value = "读写标识")
    private String readingAndWriting;
    @ExcelProperty(value = "精度")
    private String accuracy;
    @ExcelProperty(value = "单位")
    private String unit;
    @ExcelProperty(value = "基础值")
    private String basicValue;
    @ExcelProperty(value = "比例系数")
    private String proportionalCoefficient;
    @ExcelProperty(value = "描述")
    private String describe;
    @ExcelProperty(value = "属性或事件")
    private String type;
    @ExcelProperty(value = "类型")
    private String label;

    //模型的字段
    @ExcelProperty(value = "模型名称")
    private String modelName;
    @ExcelProperty(value = "版块名称")
    private String plateName;
    @ExcelProperty(value = "模型类型")
    private String modelType;
}
