package com.example.helloserver.common;

/**
 * 自定义业务异常（任务二新增）
 */
public class BusinessException extends RuntimeException {
    // 仅接收业务错误信息的构造方法
    public BusinessException(String message) {
        super(message);
    }
}