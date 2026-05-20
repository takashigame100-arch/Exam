package scoremanager.main;

import bean.ClassNum;
import bean.Teacher;
import dao.ClassNumDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class ClassUpdateExecuteAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

		// セッション取得
		HttpSession session = req.getSession();

		// ログインユーザー取得
		Teacher teacher = (Teacher) session.getAttribute("user");

		// ログインチェック
		if (teacher == null) {
			req.getRequestDispatcher("login.jsp").forward(req, res);
			return;
		}

		// DAO作成
		ClassNumDao dao = new ClassNumDao();

		// フォーム入力取得
		String cd = req.getParameter("cd");

		// 元のクラス番号取得
		String oldCd = req.getParameter("oldCd");

		// 入力値保持
		req.setAttribute("cd", cd);
		req.setAttribute("classnum", oldCd);

		// 桁数チェック
		if (cd == null || cd.length() != 3) {

			req.setAttribute("lengthError", "クラス番号は3文字で入力してください。");

			req.getRequestDispatcher("class_update.jsp").forward(req, res);

			return;
		}

		// 重複チェック
		if (!cd.equals(oldCd)) {

			ClassNum duplicate = dao.get(cd, teacher.getSchool());

			if (duplicate != null) {

				req.setAttribute("duplicateError", "クラス番号が重複しています");

				req.getRequestDispatcher("class_update.jsp").forward(req, res);

				return;
			}
		}

		// 元データ取得
		ClassNum classnum = dao.get(oldCd, teacher.getSchool());

		// 更新処理
		dao.save(classnum, cd);

		// 完了画面へ遷移
		req.getRequestDispatcher("class_update_done.jsp").forward(req, res);
	}
}