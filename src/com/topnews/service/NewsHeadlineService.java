package com.topnews.service;

import com.topnews.pojo.NewsHeadline;
import com.topnews.pojo.vo.HeadlineDetailVo;
import com.topnews.pojo.vo.HeadlineQueryVo;

import java.util.Map;

public interface NewsHeadlineService {
    Map findPage(HeadlineQueryVo headlineQueryVo);

    HeadlineDetailVo findHeadlineDetail(int hid);

    int addNewsHeadline(NewsHeadline newsHeadline);

    NewsHeadline findByHid(Integer hid);

    int update(NewsHeadline newsheadline);

    int removeByHid(int hid);
}
