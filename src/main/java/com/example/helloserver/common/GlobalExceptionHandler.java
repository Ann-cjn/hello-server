package com.example.helloserver.common;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器（任务二核心）
 * 作用：捕获所有Controller层异常，返回统一Result格式
 */
@RestControllerAdvice // 全局生效 + 返回JSON格式
public class GlobalExceptionHandler {

    // 1. 捕获运行时异常（如空指针、数组越界等系统异常）
    @ExceptionHandler(RuntimeException.class)
    public Result<Void> handleRuntimeException(RuntimeException e) {
        // 复用你原有ERROR状态码
        return Result.error(ResultCode.ERROR);
    }

    // 2. 捕获自定义业务异常（如用户ID不存在、参数错误等）
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e) {
        // 使用新增的BUSINESS_ERROR状态码，替换为具体业务错误信息
        Result<Void> result = Result.error(ResultCode.BUSINESS_ERROR);
        result.setMsg(e.getMessage()); // 覆盖默认msg为自定义信息
        return result;
    }

    // 3. 兜底捕获所有异常（防止漏捕）
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        return Result.error(ResultCode.ERROR);
    }
}