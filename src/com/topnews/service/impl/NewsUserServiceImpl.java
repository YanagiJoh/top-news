package com.topnews.service.impl;

import com.topnews.dao.NewsUserDao;
import com.topnews.dao.impl.NewsUserDaoImpl;
import com.topnews.pojo.NewsUser;
import com.topnews.service.NewsUserService;
import com.topnews.util.MD5Util;

public class NewsUserServiceImpl implements NewsUserService {

    private NewsUserDao userDao = new NewsUserDaoImpl();
    @Override
    public NewsUser findByUserName(String username) {
        return userDao.findByUserName(username);
    }

    @Override
    public NewsUser findByUid(Integer userId) {
        return userDao.findByUid(userId);
    }

    @Override
    public Integer registUser(NewsUser registUser) {

        registUser.setUserPwd(MD5Util.encrypt(registUser.getUserPwd()));

        return userDao.insertUser(registUser);
    }
}
