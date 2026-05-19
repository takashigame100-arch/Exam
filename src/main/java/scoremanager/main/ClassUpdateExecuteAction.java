package scoremanager.main;

import bean.ClassNum;
import bean.Teacher;
import dao.ClassNumDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class ClassUpdateExecuteAction extends Action{

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		// フォーム入力取得
		String cd = req.getParameter("cd");
		String classnumStr = req.getParameter("classnum"); // 変数名の重複を避けるため classnumStr に変更
		
		// セッション取得
		HttpSession httpSession = req.getSession();
		
		// ログインユーザー取得
		Teacher teacher = (Teacher) httpSession.getAttribute("user");
		
		// ログインチェック
		if (teacher == null) {
			req.getRequestDispatcher("login.jsp").forward(req, res);
			return;
		}
		
		// DAO作成
		ClassNumDao dao = new ClassNumDao();
		
		// クラス存在チェック
		ClassNum classnum = dao.get(cd, teacher.getSchool());
		
		if (classnum == null) {
			
			// エラー用データ作成
			ClassNum inputCulassNum = new ClassNum();
			// 元のコードの不整合を修正し、取得した cd をセット
			inputCulassNum.setClassNum(cd); 
			
			// 画面へ返す
			// JSPの value="${classnum}" に合わせてオブジェクトではなく文字列をセットするように修正
			req.setAttribute("classnum", cd);
			req.setAttribute("error", "クラスが存在していません");
			
			req.getRequestDispatcher("class_update.jsp").forward(req, res);
			return;
		}
		
		// 更新処理
		// ClassNumDao の save(ClassNum, String) メソッドを正しく呼び出す
		dao.save(classnum, classnumStr);
		
		// 完了画面へ遷移
		req.getRequestDispatcher("class_update_done.jsp").forward(req, res);
	}
}