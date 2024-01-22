package com.eighttree.bklogs.kingbase.service.impl;

import com.eighttree.bklogs.kingbase.dao.TableTestOneDao;
import com.eighttree.bklogs.kingbase.entity.TableTestOne;
import com.eighttree.bklogs.kingbase.service.TableTestOneService;
import com.eighttree.bklogs.redis.service.RedisService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * TableTestOneServiceImpl
 *
 * @author zhangzihang
 * @since 2024-01-02 09:45
 */
@Service
public class TableTestOneServiceImpl implements TableTestOneService {
    @Resource
    TableTestOneDao tableTestOneDao;
    @Resource
    RedisService<String> redisService;

    @Override
    public void createOne(TableTestOne tableTestOne) {
        tableTestOneDao.createOne(tableTestOne);
    }

    @Override
    public List<TableTestOne> selectList(TableTestOne tableTestOne) {
        return this.tableTestOneDao.selectList(tableTestOne);
    }

    @Override
    public void update(TableTestOne tableTestOne) {
        this.tableTestOneDao.updateById(tableTestOne);
    }
}
