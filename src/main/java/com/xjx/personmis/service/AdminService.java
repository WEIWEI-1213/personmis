package com.xjx.personmis.service;

import javax.servlet.http.HttpSession;

import com.xjx.personmis.entity.UserEntity;

public interface AdminService {
	public String login(UserEntity userEntity, HttpSession session);

}
    