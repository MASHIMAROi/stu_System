package com.tas.model.vo;

import java.sql.Date;

public class UserVO {
	public int id;
	public String username;
	public String userpwd;
	public String usertype;
	public String addUser;
	public Date addDate;
	public boolean isEnable;
	private UserInfoVO userinfo = new UserInfoVO();
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsernaem(String username) {
		this.username = username;
	}
	public String getUserpwd() {
		return userpwd;
	}
	public void setUserpwd(String userpwd) {
		this.userpwd = userpwd;
	}
	public String getUsertype() {
		return usertype;
	}
	public void setUsertype(String usertype) {
		this.usertype = usertype;
	}
	public String getAddUser() {
		return addUser;
	}
	public void setAddUser(String addUser) {
		this.addUser = addUser;
	}
	public Date getAddDate() {
		return addDate;
	}
	public void setAddDate(Date addDate) {
		this.addDate = addDate;
	}
	public boolean isEnable() {
		return isEnable;
	}
	public void setEnable(boolean isEnable) {
		this.isEnable = isEnable;
	}
	
	public String getUserCNType() {
		if(this.usertype.equalsIgnoreCase("admin")) {
			return "管理员";
		}
		if(this.usertype.equalsIgnoreCase("teacher")) {
			return "老师员";
		}
		if(this.usertype.equalsIgnoreCase("student")) {
			return "学生";
		}
		return "";
	}
	public UserInfoVO getUserinfo() {
		return userinfo;
	}
	public void setUserinfo(UserInfoVO userinfo) {
		this.userinfo = userinfo;
	}
	
	
}
