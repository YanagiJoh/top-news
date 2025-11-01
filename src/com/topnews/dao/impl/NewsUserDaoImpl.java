package com.topnews.dao.impl;

import com.topnews.dao.NewsUserDao;
import com.topnews.dao.BaseDao;
import com.topnews.pojo.NewsUser;

import java.util.List;

public class NewsUserDaoImpl extends BaseDao implements NewsUserDao {

    @Override
    public NewsUser findByUserName(String username) {
        String sql = """
                select
                    uid,
                    username,
                    user_pwd userPwd,
                    nick_name nickName
                from
                    new_user
                where
                    username = ?
                """;

        List<NewsUser> newsUserList = baseQuery(NewsUser.class,sql,username);
        return newsUserList != null && newsUserList.size() > 0 ? newsUserList.get(0):null;
    }

    @Override
    public NewsUser findByUid(Integer userId) {
        String sql = """
                select
                    uid,
                    username,
                    user_pwd userPwd,
                    nick_name nickName
                from
                    new_user
                where
                    uid = ?
                """;

        List<NewsUser> newsUserList = baseQuery(NewsUser.class,sql,userId);
        return newsUserList != null && newsUserList.size() > 0 ? newsUserList.get(0):null;
    }

    @Override
    public Integer insertUser(NewsUser registUser) {
        String sql = """
                insert into news_user values (DEFAULT,?,?,?)
                """;
        return baseUpdate(sql,registUser.getUsername(),registUser.getUserPwd(),registUser.getNickName());
    }
}
