package scoremanager.main;

import bean.ClassNum;
import bean.Teacher;
import dao.ClassNumDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class ClassUpdateAction extends Action{

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		// DAO作成
		ClassNumDao dao = new ClassNumDao();
		
		// リクエストパラメータ取得
		String cd = req.getParameter("cd");
		
		// セッション取得
		HttpSession session = req.getSession();
		
		// ログインユーザー取得
		Teacher teacher = (Teacher) session.getAttribute("user");
		
		// クラス情報取得
		ClassNum classnum = dao.get(cd, teacher.getSchool());
		
		// 画面表示用にセット
		req.setAttribute("classnum", classnum.getClassNum());
		
		// 更新画面へ遷移
		req.getRequestDispatcher("class_update.jsp").forward(req, res);
	}
}