<%-- サイドバー：左側のナビゲーションメニュー --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<ul class="nav nav-pills flex-column mb-auto px-4">
	<%-- メニュー画面へのリンク --%>
	<li class="nav-item my-3"><a href="Menu.action">メニュー</a></li>

	<%-- 学生一覧画面へのリンク --%>
	<li class="nav-item mb-3"><a href="StudentList.action">学生管理</a></li>

	<%-- 成績管理の見出し（リンクなし） --%>
	<li class="nav-item">成績管理</li>

	<%-- 成績登録画面へのリンク --%>
	<li class="nav-item mx-3 mb-3"><a href="TestRegist.action">成績登録</a></li>

	<%-- 成績参照画面へのリンク --%>
	<li class="nav-item mx-3 mb-3"><a href="TestList.action">成績参照</a></li>

	<%-- 科目一覧画面へのリンク --%>
	<li class="nav-item mb-3"><a href="SubjectList.action">科目管理</a></li>
	
	<%-- クラス管理画面へのリンク --%>
	<li class="nav-item mb-3"><a href="ClassList.action">クラス管理</a></li>
</ul>