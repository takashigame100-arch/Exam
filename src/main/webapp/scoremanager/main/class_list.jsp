<%-- クラス管理JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="content">
        <section class="me-4">
            <h2 class="h3 mb-3 fw-normal bg-secondary bg-opacity-10 py-2 px-4">
                クラス管理
            </h2>
            
			<%--新規登録リンク --%>
			<div class="my-2 text-end px-4">
				<a href="ClassCreate.action">新規登録</a>
			</div>

			<%--クラスデータ有無の判定 --%>
			<c:choose>
			
				<%--クラスデータが1件以上ある場合 --%>
				<c:when test="${classnum.size()>0 }">
				
					<%-- クラス管理テーブル --%>
					<table class="table table-hover">
						<tr>
							<th>クラス番号</th>
							<th></th>
						</tr>
						
						<%--クラス一覧ループ --%>
						<c:forEach var="classnum" items="${classnum }">
							<tr>
								<td>${classnum }</td>
								
								<%--クラス変更画面へのリンク --%>
								<td><a href="ClassUpdate.action?cd=${classnum }">変更</a></td>
							</tr>
						</c:forEach>
					</table>
				</c:when>
				<c:otherwise>
					<div>クラスが存在しませんでした。</div>
				</c:otherwise>
			</c:choose>		

        </section>
    </c:param>
</c:import>