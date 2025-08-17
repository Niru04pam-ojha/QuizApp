package com.Nirupam.model;

import java.io.Serializable;

public class AuthenticationResponse implements Serializable {

	private  String jwt;

	public String getJwt() {
		return jwt;
	}

	public void setJwt(String jwt) {
		this.jwt = jwt;
	}

	public AuthenticationResponse(String jwt) {
		super();
		this.jwt = jwt;
	}

	public AuthenticationResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
