package com.eighttree.bklogs.kingbase.service;

import com.eighttree.bklogs.kingbase.entity.TableTestOne;

import java.util.List;

/**
 * TableTestOneService
 *
 * @author zhangzihang
 * @since 2024-01-02 09:43
 */
public interface TableTestOneService {

    void createOne(TableTestOne tableTestOne);
    List<TableTestOne> selectList(TableTestOne tableTestOne);
    void update(TableTestOne tableTestOne);
    void deleteById(Long id);
}
