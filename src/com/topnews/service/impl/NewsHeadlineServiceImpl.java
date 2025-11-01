package com.topnews.service.impl;

import com.topnews.dao.NewsHeadlineDao;
import com.topnews.dao.impl.NewsHeadlineDaoImpl;
import com.topnews.pojo.NewsHeadline;
import com.topnews.pojo.vo.HeadlineDetailVo;
import com.topnews.pojo.vo.HeadlinePageVo;
import com.topnews.pojo.vo.HeadlineQueryVo;
import com.topnews.service.NewsHeadlineService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NewsHeadlineServiceImpl implements NewsHeadlineService {

    private NewsHeadlineDao headlineDao = new NewsHeadlineDaoImpl();

    @Override
    public Map findPage(HeadlineQueryVo headlineQueryVo) {

        int pageNum = headlineQueryVo.getPageNum();
        int pageSize = headlineQueryVo.getPageSize();
        List<HeadlinePageVo> pageData = headlineDao.findPageList(headlineQueryVo);
        int totalSize = headlineDao.findPageCount(headlineQueryVo);
        int totalPage = totalSize % pageSize == 0 ? totalSize/pageSize : totalSize/pageSize + 1;

        Map pageInfo = new HashMap();
        pageInfo.put("pageNum",pageNum);
        pageInfo.put("pageSize",pageSize);
        pageInfo.put("totalSize",totalSize);
        pageInfo.put("totalPage",totalPage);
        pageInfo.put("pageData",pageData);

        return pageInfo;

    }

    @Override
    public HeadlineDetailVo findHeadlineDetail(int hid) {

        headlineDao.incrPageViews(hid);
        return headlineDao.findHeadlineDetail(hid);

    }

    @Override
    public int addNewsHeadline(NewsHeadline newsHeadline) {

        return headlineDao.addNewsHeadline(newsHeadline);
    }

    @Override
    public NewsHeadline findByHid(Integer hid) {
        return headlineDao.findByHid(hid);
    }

    @Override
    public int update(NewsHeadline newsheadline) {
        return headlineDao.update(newsheadline);
    }

    @Override
    public int removeByHid(int hid) {
       return headlineDao.removeByHid(hid);
    }
}
