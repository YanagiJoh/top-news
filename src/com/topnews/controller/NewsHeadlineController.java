package com.topnews.controller;

import com.topnews.common.Result;
import com.topnews.pojo.NewsHeadline;
import com.topnews.service.NewsHeadlineService;
import com.topnews.service.impl.NewsHeadlineServiceImpl;
import com.topnews.util.JwtHelper;
import com.topnews.util.WebUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/headline/*")
public class NewsHeadlineController extends BaseController{

    private NewsHeadlineService headlineService = new NewsHeadlineServiceImpl();

    protected void removeByHid(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int hid = Integer.parseInt(req.getParameter("hid"));

        headlineService.removeByHid(hid);

        WebUtil.writeJson(resp,Result.ok(null));
    }

    protected void update(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        NewsHeadline newsheadline = WebUtil.readJson(req,NewsHeadline.class);
        headlineService.update(newsheadline);
    }

    protected void findHeadlineByHid(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Integer hid = Integer.parseInt(req.getParameter("hid"));
        NewsHeadline headline = headlineService.findByHid(hid);

        Map data = new HashMap();
        data.put("headline",headline);
        WebUtil.writeJson(resp,Result.ok(data));

    }

    protected void publish(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String token = req.getHeader("token");
        Long userId = JwtHelper.getUserId(token);

        NewsHeadline newsHeadline = WebUtil.readJson(req,NewsHeadline.class);
        newsHeadline.setPublisher(userId.intValue());

        headlineService.addNewsHeadline(newsHeadline);

        WebUtil.writeJson(resp, Result.ok(null));
    }
}
