<%-- クラス情報変更JSP --%>

<%-- JSP基本設定（UTF-8文字コード） --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
	
<%-- JSTL(coreタグ)利用設定 --%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<%-- 共通レイアウト(base.jsp)読込 --%>
<c:import url="/common/base.jsp" >

	<%-- ページタイトル設定 --%>
	<c:param name="title">
		得点管理システム
	</c:param>

	<%-- JavaScript用領域（今回は未使用） --%>
	<c:param name="scripts"></c:param>

	<%-- メインコンテンツ開始 --%>
	<c:param name="content">

		<section>

			<%-- 画面タイトル --%>
			<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">
				クラス情報変更
			</h2>

			<%-- クラス情報変更フォーム --%>
			<form action="ClassUpdateExecute.action" method="get">
			<input type="hidden" name="cd" value="${classnum}" />

				<%-- クラス入力欄 --%>
				<div class="mx-auto py-2">

					<label for="classnum">
						クラス番号
					</label><br>

					<input class="form-control"type="text"id="classnum"name="classnum"value="${classnum }"required
						   maxlength="30" />

				</div>



				<%-- 変更ボタン --%>
				<div class="mx-auto py-2">

					<input class="btn btn-primary"type="submit" name="login"
						   value="変更"/>

				</div>

			</form>

			<%-- クラス一覧へ戻るリンク --%>
			<a href="ClassList.action">
				戻る
			</a>

		</section>

	</c:param>

</c:import>