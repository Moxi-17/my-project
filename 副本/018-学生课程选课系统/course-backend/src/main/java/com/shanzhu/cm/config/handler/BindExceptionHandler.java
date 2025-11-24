package com.shanzhu.cm.config.handler;

import com.shanzhu.cm.model.constant.HttpStatusCode;
import com.shanzhu.cm.model.vo.response.ParameterErrorVO;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestControllerAdvice
public class BindExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public ResultVO handleBindException(MethodArgumentNotValidException ex, HttpServletResponse response) {
        List<ParameterErrorVO> errorVOList = new ArrayList<>();

        List<ObjectError> errorList = ex.getBindingResult().getAllErrors();
        for (ObjectError error : errorList) {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errorVOList.add(new ParameterErrorVO(fieldName, message));
        }

        errorVOList.sort(Comparator.comparing(ParameterErrorVO::getFieldName));
        String message = "请求参数无效";
        if (errorVOList.size() > 0) {
            ParameterErrorVO firstError = errorVOList.get(0);
            message += ": " + firstError.getFieldName() + "-" + firstError.getMessage();
        }

        response.setStatus(HttpStatusCode.BAD_REQUEST);
        return new ResultVO(ResultVO.INVALID_PARAMETER, message, errorVOList);
    }

    @ExceptionHandler(Exception.class)
    @ResponseBody
    public ResultVO handleException(Exception ex, HttpServletResponse response) {
        ex.printStackTrace();
        response.setStatus(HttpStatusCode.INTERNAL_SERVER_ERROR);
        String message = "服务器内部错误";
        // 开发环境可以返回详细错误信息，生产环境应该隐藏
        if (ex.getMessage() != null && !ex.getMessage().isEmpty()) {
            message += ": " + ex.getMessage();
        }
        return new ResultVO(ResultVO.SERVER_ERROR, message, null);
    }
}
