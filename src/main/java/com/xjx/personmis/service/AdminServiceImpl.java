package com.xjx.personmis.service;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import com.xjx.personmis.entity.UserEntity;
import com.xjx.personmis.repository.AdminRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService{
	@Resource
	private  AdminRepository adminRepository;
	@Override
	public String login(UserEntity userEntity, HttpSession session) {
		UserEntity user = adminRepository.login(userEntity);
		if(user != null) {
			session.setAttribute("auser", user);
			return "ok";
		}else {
			return "no";
		}
	}
}
