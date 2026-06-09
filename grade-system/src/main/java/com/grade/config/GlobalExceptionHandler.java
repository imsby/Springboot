package com.grade.config;

import com.grade.util.R;
import org.mybatis.spring.MyBatisSystemException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public R<Void> handleException(Exception e) {
        e.printStackTrace();
        return R.fail(resolveMessage(e));
    }

    private String resolveMessage(Throwable e) {
        Throwable root = getRootCause(e);

        if (root instanceof SQLException sqlEx) {
            String msg = sqlEx.getMessage();
            if (msg != null && msg.contains("Access denied")) {
                return "数据库连接被拒绝，请检查：① 腾讯云数据库白名单是否已添加本机公网 IP；② application.yml 中的用户名和密码是否正确";
            }
            if (msg != null && msg.contains("Communications link failure")) {
                return "无法连接数据库服务器，请检查网络或腾讯云数据库是否已开启";
            }
            if (msg != null && msg.contains("Unknown database")) {
                return "数据库不存在，请确认 student_db 已在腾讯云创建";
            }
            return "数据库错误：" + msg;
        }

        if (e instanceof CannotGetJdbcConnectionException || e instanceof MyBatisSystemException) {
            String rootMsg = root.getMessage();
            if (rootMsg != null && !rootMsg.isBlank()) {
                return resolveMessage(root);
            }
            return "数据库连接失败，请检查 application.yml 配置及腾讯云白名单";
        }

        String message = e.getMessage();
        if (message != null && !message.isBlank()) {
            return "系统异常：" + message;
        }
        return "系统异常：" + e.getClass().getSimpleName();
    }

    private Throwable getRootCause(Throwable e) {
        Throwable cause = e;
        while (cause.getCause() != null && cause.getCause() != cause) {
            cause = cause.getCause();
        }
        return cause;
    }
}
