package com.example.helloserver.common;

/**
 * 全局业务状态码枚举
 */
public enum ResultCode {
    // 成功状态码
    SUCCESS(200, "操作成功"),
    // 系统错误
    ERROR(500, "系统繁忙，请稍后再试"),
    // 权限失效
    UNAUTHORIZED(401, "登录凭证失效，请重新登录"),
    // 任务二新增：业务异常状态码（仅加这一行）
    BUSINESS_ERROR(400, "业务异常");

    // 状态码
    private final Integer code;
    // 提示信息
    private final String msg;

    // 构造方法
    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    // getter方法
    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}