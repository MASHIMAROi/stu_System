package com.tas.dao;

import java.util.ArrayList;

import com.tas.model.vo.UserInfoVO;
import com.tas.model.vo.UserVO;

public interface IUserDAO {
	
	public int addUserInfo(UserInfoVO userinfo);
	
	public int modifyUserInfo(UserInfoVO userinfo);
	
	public int modifyPwd(UserVO user);
	
	public UserVO validateUser(UserVO user);
	
	public int addUser(UserVO user);

	/**
	 * @param usernaem
	 * @return
	 */
	public UserVO getFullUser(UserVO user);
	public ArrayList<UserVO> jugExistByName(String usernaem);
	
	
}
