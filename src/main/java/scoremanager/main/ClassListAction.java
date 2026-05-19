package scoremanager.main;

import java.util.List;

import bean.School;
import bean.Teacher;
import dao.ClassNumDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class ClassListAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

		HttpSession session = req.getSession();
		Teacher teacher = (Teacher)session.getAttribute("user");
		
        // ログインチェック
        if (teacher == null) {
            req.getRequestDispatcher("login.jsp").forward(req, res);
            return;
        }
		
		ClassNumDao dao = new ClassNumDao();
		
		School school = teacher.getSchool();
		
		List<String> classnum = dao.filter(school);
		
		req.setAttribute("classnum", classnum);

		// JSPへフォワード 
		req.getRequestDispatcher("class_list.jsp").forward(req, res);
	}
}