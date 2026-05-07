package com.dtsp.monitor.server.web.common.exception;


import com.dtsp.monitor.server.web.common.enums.ResponseCode;

/**
 * 业务exception
 */
public class BusinessException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private String code;

	public BusinessException(String message) {
		super(message);
	}

	public BusinessException(String code, String message) {
		super(message);
		this.code = code;
	}

	public BusinessException(ResponseCode responseCode) {
		this(responseCode.getCode(), responseCode.getMsg());
	}

	public BusinessException(Throwable cause) {
		super(cause);
	}

	public BusinessException(String message, Throwable cause) {
		super(message, cause);
	}

	public BusinessException(String message, Throwable cause, String code) {
		super(message, cause);
		this.code = code;
	}

	public BusinessException code(String code) {
		this.code = code;
		return this;
	}

	public String getCode() {
		return code;
	}

}
