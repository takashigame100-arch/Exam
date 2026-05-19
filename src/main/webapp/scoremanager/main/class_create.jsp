<%-- クラス登録JSP --%>

<%-- JSP設定 --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>

<%-- JSTL coreタグ使用 --%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<%-- 共通レイアウト読み込み --%>
<c:import url="/common/base.jsp" >

	<%-- ページタイトル設定 --%>
	<c:param name="title">

		得点管理システム

	</c:param>

	<%-- JavaScript設定（今回はなし） --%>
	<c:param name="scripts"></c:param>

	<%-- メインコンテンツ開始 --%>
	<c:param name="content">

		<%-- 画面セクション開始 --%>
		<section>

			<%-- 画面タイトル --%>
			<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">

				クラス情報登録

			</h2>

			<%-- クラス登録フォーム --%>
			<form action="ClassCreateExecute.action" method="get">

				<%-- クラス番号入力エリア --%>
				<div>

					<%-- クラス番号ラベル --%>
					<label for="cd">

						クラス番号

					</label><br>

					<%-- クラス番号入力欄 --%>
					<input
						class="form-control"
						type="text"
						id="cd"
						name="cd"
						value="${cd}"
						required
						maxlength="3"
						placeholder="クラス番号を入力してください" />
						
					<%-- 登録ボタンエリア --%>
					<div class="mx-auto py-2">
	
						<%-- 登録ボタン --%>
						<button
							class="btn btn-primary"
							id="create-button"
							name="end">
	
							登録
	
						</button>
	
					</div>

					<%-- 桁数エラーチェック --%>
					<c:if test="${lengthError != null }">

						<%-- 桁数エラーメッセージ表示 --%>
						<div class="text-warning">

							${lengthError}

						</div>

					</c:if>

					<%-- 重複エラーチェック --%>
					<c:if test="${duplicateError != null }">

						<%-- 重複エラーメッセージ表示 --%>
						<div class="text-warning">

							${duplicateError}

						</div>

					</c:if>

				</div>


			</form>

			<%-- 一覧画面へ戻るリンク --%>
			<a href="ClassList.action">

				戻る

			</a>

		</section>

	</c:param>

</c:import>