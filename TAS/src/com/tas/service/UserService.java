package com.tas.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.tas.dao.impl.UserDAO;
import com.tas.model.vo.UserInfoVO;
import com.tas.model.vo.UserVO;

@Service
public class UserService {
	
	private UserDAO userDAO;
	
	public int dealUserInfo(UserVO user) {
		int num = 0;
		if(user.getUserinfo().getUserId()>0) {
			num =userDAO.modifyUserInfo(user.getUserinfo());
		}else {
			
			user.getUserinfo().setUserId(user.getId());
			num = userDAO.addUserInfo(user.getUserinfo());
		}
		
		return num;
		
	}
	
	public int modifyPwd(UserVO user) {
		return userDAO.modifyPwd(user);
	};
	
	public UserVO getFullUser(UserVO user) {
		return userDAO.getFullUser(user);
	}
	
	public UserVO validateUser(UserVO user) {
		return userDAO.validateUser(user);
	}
	
	
	public int addUser(UserVO user) {
		return userDAO.addUser(user);
	}
	
	public boolean jugExistByName(String username) {
		boolean isExist =false;
		ArrayList<UserVO> list = userDAO.jugExistByName(username);
		if(list.size()>0){
			isExist = true;
		}
		
		return isExist;
	}

	public UserDAO getUserDAO() {
		return userDAO;
	}

	public void setUserDAO(UserDAO userDAO) {
		this.userDAO = userDAO;
	}


	
	
	
	
	
}
