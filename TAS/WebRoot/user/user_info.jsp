<%@page pageEncoding="UTF-8" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>个人信息</title>
<link href="../css/oper_area.css" rel="stylesheet" type="text/css">
<link href="../css/jcDate.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="../js/common.js"></script>
<script type="text/javascript">
	
	function UpladFile(){
		var fileObj = document.getElementById("pic").files[0];
		var url = "uploadFile.do";
		var form = new FormData();
		form.append("myfile",fileObj);
		
		createHttpRequest();
		xmlHttp.onreadystatechange = processor;
		
		xmlHttp.open("post", url, true);
		xmlHttp.send(form);		
	}
	
	//处理状态改变的函数
	function processor(){
		var responText;
		//alert(xmlHttp.readyState);
		if(xmlHttp.readyState == 4){
			//alert(xmlHttp.status);
			if(xmlHttp.status == 200){
				responText = xmlHttp.responseText;
				document.getElementById("userImg").src = responText;
				document.getElementById("userPic").value = responText;	
					
			}	
		}
	}
	</script>
<script type="text/javascript">
	//数据维护界面中，通过标题栏控制内容区显示与隐藏
	function titleBarShowOrHide(objID){
		displayOrHide(objID);
		
		var showOrHideObj = document.getElementById(objID);
		var obj = document.getElementById(objID + "_btn");
		
		if(obj){
			if(showOrHideObj.style.display==""){
				obj.className = "title-bar2-btn-col";
			}else{
				obj.className = "title-bar2-btn-exp";
			}
		}
	}

	function displayOrHide(obj){
		if(obj != ""){
			var displayObj = document.getElementById(obj);
			if(displayObj){
				
				if(displayObj.style.display==""){
					displayObj.style.display = "none";
				}else{
					displayObj.style.display = "";
				}
			}
			
		}
	}
</script>
</head>
<body>

	<form:form action="dealUserInfo.do" method="post" modelAttribute="detailUser">
		<table style="width:99%;text-align:center; " class="title-bar2">
			<tr>
				<td><table style="width:98%;text-align:center; ">
						<tr style="cursor:pointer" onClick="titleBarShowOrHide('p1')">
							<td style="width: 26;" class="title-bar2-btn-col" id="p1_btn">&nbsp;</td>
							<td style="width: 745;" class="title-bar2-text">用户登录信息</td>
						</tr>
					</table></td>
			</tr>
		</table>
		<table style="width:99%;text-align:center; " class="table-frame" id="p1">
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">用户名：</td>
				<td style="height: 22" colspan="3" class="table-cell-input">
				<b>
					${detailUser.username}
					<form:hidden path="id"/>
					
				</b>
				</td>
			</tr>
			<tr>
				<td style="height: 22;text-align: right;" class="table-frame-input-title">密码：</td>
				<td style="width:35%;height: 22;" class="table-cell-input">
					<input type="password" name="userpwd" class="form-input">
					<span class="mark">如果不修改密码请勿填写</span></td>
				<td style="width:13%;  height: 22;text-align: right;" class="table-frame-input-title">确认密码：</td>
				<td style="width:35%" class="table-cell-input">
					<input type="password" name="userpwdag" class="form-input">
				</td>
			</tr>
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">用户类型：</td>
				<td style="height: 22" colspan="3" class="table-cell-input">
					
    				<form:radiobutton path="usertype" value="admin" cssClass="form-input" disabled="true"/>管理员
    				<form:radiobutton path="usertype" value="teacher" cssClass="form-input" disabled="true"/>教师
    				<form:radiobutton path="usertype" value="student" cssClass="form-input" disabled="true"/>学生 
				</td>
			</tr>
		</table>
		<table style="width:99%;text-align:center; " class="title-bar2">
			<tr>
				<td>
					<table style="width:98%;text-align:center; ">
						<tr style="cursor:pointer" onClick="titleBarShowOrHide('p3')">
							<td style="width: 26;" class="title-bar2-btn-col" id="p3_btn">&nbsp;</td>
							<td style="width: 745;" class="title-bar2-text">用户详细资料</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<table style="width:99%;text-align:center; " class="table-frame" id="p3">
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">学号：</td>
				<td style="width: 83%;height: 22;" class="table-cell-input">				
					<form:input path="userinfo.numCode" cssClass="form-input"/>
					<form:hidden path="userinfo.userId"/>				
				</td>
			</tr>
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">姓名：</td>
				<td style="width: 83%;height: 22;" class="table-cell-input"> 
					<form:input path="userinfo.cnName" cssClass="form-input"/> 
				</td>
			</tr>
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">性别：</td>
				<td style="width: 83%;height: 22;" class="table-cell-input">
					<form:radiobutton path="userinfo.sex" value="M" cssClass="form-input"/>男
					<form:radiobutton path="userinfo.sex" value="F" cssClass="form-input"/>女
				</td>
			</tr>
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">出生时间：</td>
				<td style="width: 83%;height: 22;" class="table-cell-input">
					<form:input path="userinfo.birth"  cssClass="jcDate"/>
					<script type="text/javascript" src="../js/jQuery.min.js" ></script>
					<script type="text/javascript" src="../js/jQuery-jcDate.js" ></script>
					<script type="text/javascript">
						$(function () {
							$("input.jcDate").jcDate({
								IcoClass:"jcDateIco",
								Event:"click",
								Speed:100,
								Left:0,
								Top:28,
								format:"-",
								Timeout:100
							});
							
						});
					</script>	
				</td>
			</tr>
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">专业：</td>
				<td style="width: 83%;height: 22;" class="table-cell-input">
					<form:input path="userinfo.major" cssClass="form-input"/> 
				</td>
			</tr>
			
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">电话：</td>
				<td style="width: 83%;height: 22;" class="table-cell-input">
					<form:input path="userinfo.phone" cssClass="form-input"/> 
				</td>
			</tr>
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">地址：</td>
				<td style="width: 83%;height: 22;" class="table-cell-input">
					<form:input path="userinfo.address" cssClass="form-input" style="width: 80%;"/> 
				</td>
			</tr>
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">备注：</td>
				<td style="width: 83%;height: 22;" class="table-cell-input">
					<form:textarea style="width: 80%;" rows="4" path="userinfo.remark" cssClass="form-input"></form:textarea>
				</td>
			</tr>
			<tr>
				<td style="width: 17%;height: 22;text-align: right;" class="table-frame-input-title">照片：</td>
				<td style="width: 83%;height: 22;" class="table-cell-input">
					<img alt="个人照片" src="${detailUser.userinfo.pic }" width="80" height="100" name="userImg" id="userImg"><br>
					<form:hidden path="userinfo.pic" id="userPic" />
					<input type="file" name="pic" id="pic" class="form-input" multiple="multiple" accept="image/gif,image/jpeg,image/jpg,image/png,image/svg">
					<input type="button" class="form-button" value="上传" onclick="UpladFile()">
				</td>
			</tr>
		</table>
		<table style="width:99%;text-align:center; " class="buttun-bar">
			<tr>
				<td><input type="submit" class="form-button" value="保 存" /> 
				
			</td>
			</tr>
		</table>
	</form:form>
</body>
</html>
