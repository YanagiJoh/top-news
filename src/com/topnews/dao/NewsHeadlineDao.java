package com.topnews.dao;

import com.topnews.pojo.NewsHeadline;
import com.topnews.pojo.vo.HeadlineDetailVo;
import com.topnews.pojo.vo.HeadlinePageVo;
import com.topnews.pojo.vo.HeadlineQueryVo;

import java.util.List;

public interface NewsHeadlineDao {
    List<HeadlinePageVo> findPageList(HeadlineQueryVo headlineQueryVo);

    int findPageCount(HeadlineQueryVo headlineQueryVo);

    int incrPageViews(int hid);

    HeadlineDetailVo findHeadlineDetail(int hid);

    int addNewsHeadline(NewsHeadline newsHeadline);

    NewsHeadline findByHid(Integer hid);

    int update(NewsHeadline newsheadline);

    int removeByHid(int hid);
}
