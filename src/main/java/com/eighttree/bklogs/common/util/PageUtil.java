package com.eighttree.bklogs.common.util;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;
import org.springframework.util.ObjectUtils;

/**
 * 分页构造器
 *
 * @author Eighttree
 */
@Data
public class PageUtil {
    /**
     * 当前页
     */
    private Integer pageNum;
    /**
     * 页面大小
     */
    private Integer pageSize;

    /**
     * 获取分页构造
     *
     * @return 默认页码-1 页面-10
     */
    public <T> Page<T> getPage() {
        if (ObjectUtils.isEmpty(pageNum)) {
            this.pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            this.pageSize = 5;
        }
        return new Page<>(pageNum, pageSize);
    }
}
