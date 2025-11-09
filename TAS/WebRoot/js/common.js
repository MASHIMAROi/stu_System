	var xmlHttp;
	//创建XMLHttpRequest对象
	function createHttpRequest(){
		if(window.XMLHttpRequest){
			xmlHttp = new XMLHttpRequest();
		}else if(window.ActiveXObject){
			xmlHttp = new ActiveXObject("Microsoft.XMLHTTP");
		}
	}
	
	function loadArticleClass(){
		alert("hi");
		createHttpRequest();
		xmlHttp.onreadystatechange = handleACStateChange;
		xmlHttp.open("post", "../loadArticleClassList.do", true);
		xmlHttp.send(null);
	}
	
	function handleACStateChange() {
		if (xmlHttp.readyState == 4) {
			
			if (xmlHttp.status == 200 || xmlHttp.status == 0) {
				alert("hello");
				//var result = xmlHttp.responseText;
				//var json = eval("(" + result + ")");
				//alert(result);
				//document.getElementById("userImg").src= result;
				//document.getElementById("userPic").value=result;
			}
		}
	}
	
	function isBlankById(objId,title){
		var objEle = document.getElementById(objId);
		var value = objEle.value;
		if(value==""){
			alert(title + "不能为空，请输入" + title);
			objEle.focus();
			return true;
		}
		
		return false;
	}
	
	function confirmAction(formObject,msg,action){
		if(!window.confirm(msg)){
			return;
		}	
		formObject.action = action;		
		formObject.submit();
		
	}
	
	function dataFilter(search_param_name){
		var e = event.srcElement;
		var tmp = removeSearch("URL",search_param_name);	
		var search = addSearch(tmp,search_param_name,e.value);
		//alert(search);
		this.location.search= search;
		//manageUrlLoad(search);
	}
	
	function manageUrlLoad(search){
		var str = this.location.href;
		//var start = str.lastIndexOf(".jsp");
		alert("url:"+str);
		if(str.lastIndexOf(".jsp")>-1){
			var i = str.lastIndexOf("/");
			str = str.substr(0,i+1);
			alert(str +"articleList.do?"+search);
			this.location.href = str +"articleList.do?"+search;
			
		}else{
			this.location.search= search;
		}
	}
		
	function removeSearch(searchStr,name){
		if (searchStr == "URL"){
			return searchManage(this.location.search.substr(1),"remove",name,"");	
		}
		return searchManage(searchStr,"remove",name,"");	
	}
	
	function searchManage(searchStr,operType,name,value){
		//alert(searchStr+":"+operType+":"+name+":"+value);
		var searchArray = new Array();
		var returnStr = "";		
		if (searchStr != ""){
			searchArray = searchStr.split("&");	
		
			for(var i = 0 ; i < searchArray.length ; i ++){
				if (searchArray[i] != ""){
					var paramArray = new Array();
					paramArray = searchArray[i].split("=");		
					if (paramArray[0] == name){
						searchArray.splice(i,1);
						i--;
					}
				}
			}
		}
	
		if (operType == "add"){
			returnStr = name +  "=" + value;
		}
		
		if (operType == "remove"){
		}
	
	
		for(var j = 0; j < searchArray.length; j++){
			if (searchArray[j] != ""){
				returnStr += "&" + searchArray[j];
			}
		}

		return returnStr;	
	}
	
	function addSearch(searchStr,name,value){
		if (searchStr == "URL"){
			return searchManage(this.location.search.substr(1),"add",name,value);
		}
		return searchManage(searchStr,"add",name,value);	
	}
	
	
	function pageJump(objId){
		var e = document.getElementById(objId);
		goPage(e.value);
	}
	
	function goPage(pageNum){
		this.location.search = addSearch("URL","pn",pageNum);
	}
	
   function checkAll(form){
  	  var eSource = window.event.srcElement;
  	  for (var i=0;i<form.elements.length;i++){
  	    var e = form.elements[i];
  	    if (e.Name != eSource.name && e.disabled == false)
  	       e.checked = eSource.checked;
  	    }
  	}

	function unselectall(checkBoxID){
		var selectAllObj = document.getElementById(checkBoxID);
	    if(selectAllObj.checked){
	 		selectAllObj.checked = selectAllObj.checked&0;
	    }
	}
	