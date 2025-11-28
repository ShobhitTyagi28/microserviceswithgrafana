package com.EmployeeManagement.Utils;

import lombok.Data;

@Data
public class ReactiveResponse {
	
	private Object data;
	private boolean error =false;
	private String successmsg = null;
	private String errorDetail = null;

	
	public ReactiveResponse(Object data, String successmsg) {
		this.data = data;
		this.successmsg = successmsg;
	}

	public ReactiveResponse() {
		
	}

	public ReactiveResponse(Object data) {
		this.data = data;
	}

	public String getErrorDetail() {
		return errorDetail;
	}

	public void setErrorDetail(String errorDetail) {
		setError(true);
		this.errorDetail = errorDetail;
	}
	public ReactiveResponse(String errorDetail) {
		this.errorDetail = errorDetail;
	}

	public Object getData() {
		return data;
	}

	public void setData(Object data) {
		this.data = data;
	}

	public String getSuccessmsg() {
		return successmsg;
	}

	public void setSuccessmsg(String successmsg) {
		this.successmsg = successmsg;
	}

	public boolean isError() {
		return error;
	}

	public void setError(boolean error) {
		this.error = error;
	}
	
	
}
