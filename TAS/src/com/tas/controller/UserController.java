package com.tas.controller;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.tas.model.vo.UserVO;
import com.tas.service.UserService;
import com.tas.util.MD5;

@Controller
public class UserController {
		
		@Autowired
		private UserService userService;
	
		@RequestMapping("/checkUser.do")
		public void checkUser(HttpServletRequest request,HttpServletResponse response) throws IOException {
			String username = request.getParameter("username");
			
			boolean isExist = userService.jugExistByName(username);
			
			PrintWriter out = response.getWriter();
			
			if(isExist) {
				out.println("true");
			}else {
				out.println("false");
			}
			out.flush();
			out.close();
		}
		
		
		@RequestMapping("/regUser.do")
		public String userReg(HttpServletRequest request,Model model) {
			String username = request.getParameter("username");
			String userpwd = request.getParameter("userpwd");
			String usertype = request.getParameter("usertype");
			
			UserVO user = new UserVO();
			user.setUsernaem(username);
			user.setUserpwd(MD5.MD5Encode(userpwd));
			user.setUsertype(usertype);
			
			user.setAddUser(username);
			user.setAddDate(new java.sql.Date(System.currentTimeMillis()));
			user.setEnable(true);
			
			int num = userService.addUser(user);
			
			model.addAttribute("action", "注册");
			if(num>0) {
				model.addAttribute("action_info", "成功");
				model.addAttribute("next_info", "登录页进行登录");
				model.addAttribute("next_url", "top.location.href='login.html'");

			}else {
				model.addAttribute("action_info", "失败");
				model.addAttribute("next_info", "注册页重新登录");
				model.addAttribute("next_url", "top.location.href='reg.html'");

			}
			return "include/oper_info.jsp";
			
		}
		
		@RequestMapping("/loginUser.do")
		public String validateUser(HttpServletRequest request,Model model) {
			
			String username = request.getParameter("username");
			String userpwd = request.getParameter("userpwd");
			String usertype = request.getParameter("usertype");
			
			
			UserVO user = new UserVO();
			user.setUsernaem(username);
			user.setUserpwd(MD5.MD5Encode(userpwd));
			user.setUsertype(usertype);
			
			
			user = userService.validateUser(user);
			
			if(user!=null) {
				user.setUserpwd(userpwd);
				request.getSession().setAttribute("user", user);
				return "redirect:frmWeb/frmMain.html";
			}else {
				model.addAttribute("action", "登录");
				model.addAttribute("action_info", "失败");
				model.addAttribute("next_info", "登录页进行登录");
				model.addAttribute("next_url", "top.location.href='login.html'");

				return "include/oper_info.jsp";

			}
			
			
		}
		
		@RequestMapping("/userLogout.do")
		public String userLogout(HttpServletRequest request,Model model) {
			HttpSession session = request.getSession();
			session.removeAttribute("user");
			
			model.addAttribute("action", "注销");
			model.addAttribute("action_info", "成功");
			model.addAttribute("next_info", "登录页进行登录");
			model.addAttribute("next_url", "top.location.href='login.html'");

			return "include/oper_info.jsp";
			
		}
		
		@RequestMapping("/user/jugLogin.do")
		public String jugLogin() {
			return "redirect:frmWeb/frmMain.html";
		}
		
		@RequestMapping("/user/userinfoInput.do")
		public String dealUserInfo(HttpSession session,Model model) {
			UserVO user = (UserVO)session.getAttribute("user");
			
			user = userService.getFullUser(user);
			
			model.addAttribute("detailUser",user);
			
			return "user_info.jsp";
		}
		
		@RequestMapping("/user/uploadFile.do")
		public void uploadFile(@RequestParam("myfile")MultipartFile file,HttpServletRequest request,HttpServletResponse response) throws IllegalStateException, IOException{
			String OriginalFilename = file.getOriginalFilename();
			String absPath = request.getServletContext().getRealPath("");
			String uploadDir = "uploads/userPic/";
			String newFileName = ((UserVO)request.getSession().getAttribute("user")).getUsername();
			
			if(file!=null && OriginalFilename!= null && OriginalFilename.length()>0) {
				newFileName += OriginalFilename.substring(OriginalFilename.indexOf("."));
				File newFile = new File(absPath+uploadDir+newFileName);
				if(!newFile.getParentFile().exists()) {
					System.out.println("目标文件所在目录不存在，准备创建！");
					if(!newFile.getParentFile().mkdirs()) {
						System.out.println("创建目录失败");
						return;
					};
				}
				
				file.transferTo(newFile);
				
				PrintWriter out = response.getWriter();
				out.println("../"+uploadDir+newFileName);
				
				out.flush();
				out.close();
			}
			
		}
		
		@RequestMapping("/user/dealUserInfo.do")
		public String dealUserInfo(@ModelAttribute UserVO user,HttpServletRequest request,Model model) {
			String pwd = request.getParameter("userpwd");
			String pwdag = request.getParameter("userpwdag");
			String pwdInof = "";
			boolean pwdFlag = false;
			if(!"".equals(pwd)&& !"".equals(pwdag)&& pwd.equals(pwdag)) {
				user.setUserpwd(MD5.MD5Encode(pwd));
				int num = userService.modifyPwd(user);
				if (num>0) {
					pwdInof = "更改密码成功,";
					pwdFlag = true;
				}else {
					pwdInof = "更改密码失败,";
					
				}
			}
			
			int num = userService.dealUserInfo(user);
			String oper = "";
			oper = user.getUserinfo().getUserId()>0?"更新":"添加";
			
			model.addAttribute("action", oper+"个人信息");
			
			if(num>0) {
				model.addAttribute("action_info", pwdInof+oper+"个人信息成功");
			}else {
				model.addAttribute("action_info", pwdInof+oper+"个人信息失败");
			}
			
			if(pwdFlag) {
				HttpSession session = request.getSession();
				session.removeAttribute("user");
				model.addAttribute("next_info", pwdInof+"系统跳转到【登录页】重新进行登录");
				model.addAttribute("next_url", "top.location.href='../login.html'");
			}else {
				model.addAttribute("next_info",null);
				model.addAttribute("next_url", null);
			}
			
			

			return "../include/oper_info.jsp";
		}
		
	}
