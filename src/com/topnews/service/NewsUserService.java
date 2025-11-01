package com.topnews.service;

import com.topnews.pojo.NewsUser;

public interface NewsUserService {
    NewsUser findByUserName(String username);

    NewsUser findByUid(Integer userId);

    Integer registUser(NewsUser registUser);
}
