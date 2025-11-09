/**
 * 
 */
 //隐藏所有的菜单
function hideAllSubMenu()   
{    
	hideSubMenu('menu_news');    
}

//上层主菜单显示
function hideSubMenu(menuName)   
{    
	document.getElementById(menuName).style.display='none';   
}

function showSubMenu(menuName)   
{    
	hideAllSubMenu();
  	document.getElementById(menuName).style.display=''   
}  

//处理主菜单的退出
function MainMenuOut(e) 
{
	if (!e) var e = window.event;
	var tg = (window.event) ? e.srcElement : e.target;
   	if (tg.nodeName != 'DIV') return;
   
   	hideAllSubMenu();
}