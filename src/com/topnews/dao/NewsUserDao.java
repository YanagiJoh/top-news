package com.topnews.dao;

import com.topnews.pojo.NewsUser;

public interface NewsUserDao {
    NewsUser findByUserName(String username);

    NewsUser findByUid(Integer userId);

    Integer insertUser(NewsUser registUser);
}
