<%-- クラス変更JSP --%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>

<%-- JSTL coreタグ使用 --%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<%-- 共通レイアウトbase.jsp読み込み --%>
<c:import url="/common/base.jsp" >

	<%-- タイトル設定 --%>
	<c:param name="title">
		得点管理システム
	</c:param>

	<%-- JavaScript設定用（今回は空） --%>
	<c:param name="scripts"></c:param>

	<%-- メインコンテンツ開始 --%>
	<c:param name="content">

		<%-- 画面全体セクション --%>
		<section>

			<%-- 見出し --%>
			<h2 class="h3 mb-3 fw-normal bg-secondary bg-opacity-10 py-2 px-4">
				クラス情報変更
			</h2>

			<%-- クラス変更フォーム --%>
			<form action="ClassUpdateExecute.action" method="get">
			
			<input type="hidden" name="oldCd" value="${classnum}">

				<%-- エラーメッセージ表示 --%>

				<c:if test="${lengthError != null}">

					<div class="text-warning">

						${lengthError}

					</div>

				</c:if>

				<c:if test="${duplicateError != null}">

					<div class="text-warning">

						${duplicateError}

					</div>

				</c:if>

				<%-- クラス番号入力欄 --%>
				<div>

					<%-- ラベル --%>
					<label for="cd">クラス番号</label><br>

					<%-- クラス番号入力 --%>
					<input
						class="form-control"
						type="text"
						id="cd"
						name="cd"
						value="${cd != null ? cd : classnum}"
						required
						maxlength="3"
						placeholder="クラス番号を入力してください" />

				</div>

				<%-- ボタンエリア --%>
				<div class="mx-auto py-2">

					<%-- 変更ボタン --%>
					<button
						class="btn btn-primary"
						id="update-button"
						name="end">

						変更

					</button>

				</div>

			</form>

			<%-- 戻るリンク --%>
			<a href="ClassList.action">戻る</a>

		</section>

	</c:param>

</c:import>