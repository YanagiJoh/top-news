package com.topnews.controller;

import com.topnews.common.Result;
import com.topnews.common.ResultCodeEnum;
import com.topnews.pojo.NewsType;
import com.topnews.pojo.vo.HeadlineDetailVo;
import com.topnews.pojo.vo.HeadlineQueryVo;
import com.topnews.service.NewsHeadlineService;
import com.topnews.service.NewsTypeService;
import com.topnews.service.impl.NewsHeadlineServiceImpl;
import com.topnews.service.impl.NewsTypeServiceImpl;
import com.topnews.util.WebUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.lang.reflect.MalformedParameterizedTypeException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/portal/*")
public class PortalController extends BaseController {

    private NewsTypeService typeService = new NewsTypeServiceImpl();
    private NewsHeadlineService headlineService = new NewsHeadlineServiceImpl();

    protected void findHeadlineDetail(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        int hid = Integer.parseInt(req.getParameter("hid"));
        HeadlineDetailVo headlineDetailVo = headlineService.findHeadlineDetail(hid);

        Map data = new HashMap();
        data.put("headline",headlineDetailVo);
    }

    protected void findNewsPage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HeadlineQueryVo headlineQueryVo = WebUtil.readJson(req, HeadlineQueryVo.class);

        Map pageInfo = headlineService.findPage(headlineQueryVo);
        Map data = new HashMap();
        data.put("pageInfo",pageInfo);

        WebUtil.writeJson(resp, Result.ok(data));
    }

    protected void findAllTypes(HttpServletRequest req, HttpServletResponse resp) throws ServletException {

        List<NewsType> newsTypeList = typeService.findAll();

        WebUtil.writeJson(resp, Result.ok(newsTypeList));
    }
}
