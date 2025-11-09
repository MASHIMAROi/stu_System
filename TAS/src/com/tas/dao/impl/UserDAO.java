package com.tas.dao.impl;

import java.util.ArrayList;

import org.apache.ibatis.session.SqlSession;

import com.tas.dao.BaseDAO;
import com.tas.dao.IUserDAO;
import com.tas.model.vo.UserInfoVO;
import com.tas.model.vo.UserVO;

public class UserDAO extends BaseDAO implements IUserDAO {
	
	@Override
	public ArrayList<UserVO> jugExistByName(String usernaem){
		IUserDAO mapper = getSession().getMapper(IUserDAO.class);
		return mapper.jugExistByName(usernaem);
	}

	@Override
	public int addUser(UserVO user) {
		SqlSession session = getSession();
		IUserDAO mapper = session.getMapper(IUserDAO.class);
		int num = mapper.addUser(user);
		session.commit();
		session.close();
		return num;
	}

	@Override
	public UserVO validateUser(UserVO user) {
		IUserDAO mapper = getSession().getMapper(IUserDAO.class);
		return mapper.validateUser(user);
	}

	@Override
	public UserVO getFullUser(UserVO user) {
		SqlSession session = getSession();
		IUserDAO mapper = session.getMapper(IUserDAO.class);
		user = mapper.getFullUser(user);
		session.close();
		
		return user;
	}

	@Override
	public int modifyPwd(UserVO user) {
		SqlSession session = getSession();
		IUserDAO mapper = session.getMapper(IUserDAO.class);
		int num = mapper.modifyPwd(user);
		session.commit();
		session.close();
		return num;
	}

	@Override
	public int addUserInfo(UserInfoVO userinfo) {
		SqlSession session = getSession();
		IUserDAO mapper = session.getMapper(IUserDAO.class);
		int num = mapper.addUserInfo(userinfo);
		session.commit();
		session.close();
		return num;
	}

	@Override
	public int modifyUserInfo(UserInfoVO userinfo) {
		SqlSession session = getSession();
		IUserDAO mapper = session.getMapper(IUserDAO.class);
		int num = mapper.modifyUserInfo(userinfo);
		session.commit();
		session.close();
		return num;
	}
	
}
