/*
 * ==================================================================
 * 广州银行信用卡中心
 * Copyright © All rights reserved.
 * ==================================================================
 */
package com.dtsp.monitor.server.web.common.exception;


import com.dtsp.monitor.server.web.common.enums.ResponseCode;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Exception Creator Util.
 */
public final class ExceptionCreator {

	private static final ExceptionCreator INSTANCE = new ExceptionCreator();

	private static final String UNKNOWN_ERROR = "unknown error";

	private ExceptionCreator() {
	}

	public static ExceptionCreator getInstance() {
		return INSTANCE;
	}

	public static BusinessException wrapBizException(Throwable e) {
		return new BusinessException(e);
	}

	public static BusinessException wrapBizException(String message) {
		return new BusinessException(message);
	}

	public static BusinessException wrapBizException(String code, String message) {
		return new BusinessException(code, message);
	}

	public static BusinessException wrapBizException(ResponseCode responseCode) {
		return new BusinessException(responseCode);
	}

	public static BusinessException wrapBizException(Supplier<Object> supplier) {
		Objects.requireNonNull(supplier);
		return new BusinessException(Optional.ofNullable(supplier.get()).orElse(UNKNOWN_ERROR).toString());
	}

	public static BusinessException wrapBizException(String message, Throwable cause) {

		return new BusinessException(message, cause);
	}

	public static RuntimeException wrapRuntimeException(String msg) {
		return new RuntimeException(msg);
	}

	public static RuntimeException wrapRuntimeException(Supplier<Object> supplier) {
		Objects.requireNonNull(supplier);
		return new RuntimeException(Optional.ofNullable(supplier.get()).orElse(UNKNOWN_ERROR).toString());
	}

	public static RuntimeException wrapRuntimeException(Throwable throwable) {
		return new RuntimeException(throwable);
	}

	public static RuntimeException wrapRuntimeException(String msg, Throwable throwable) {
		return new RuntimeException(msg, throwable);
	}

}
