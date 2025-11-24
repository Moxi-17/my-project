package com.shanzhu.cm.service;

import com.shanzhu.cm.manager.LoginStatusManager;
import com.shanzhu.cm.model.bo.LoginStatusBO;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;

import javax.servlet.http.HttpSession;

public class BaseService {
    @Autowired
    private HttpSession session;
    @Autowired
    private LoginStatusManager loginStatusManager;

    private LoginStatusBO getLoginStatus() {
        return loginStatusManager.getLoginStatus(session);
    }

    protected Integer getUserId() {
        LoginStatusBO loginStatus = getLoginStatus();
        if (loginStatus == null) {
            throw new RuntimeException("用户未登录或登录状态已过期");
        }
        return loginStatus.getUserId();
    }

    protected Integer getUserType() {
        LoginStatusBO loginStatus = getLoginStatus();
        if (loginStatus == null) {
            return null;
        }
        return loginStatus.getUserType();
    }

    protected ResultVO result(Object data) {
        return new ResultVO(ResultVO.SUCCESS, "success", data);
    }

    protected ResultVO result(Object data, String message) {
        return new ResultVO(ResultVO.SUCCESS, message, data);
    }

    protected ResultVO failedResult(String message) {
        return new ResultVO(ResultVO.FAIL, message, null);
    }

    protected ResultVO failedResult(String message, Object data) {
        return new ResultVO(ResultVO.FAIL, message, data);
    }
}
