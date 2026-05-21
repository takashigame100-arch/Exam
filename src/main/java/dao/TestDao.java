package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Student;
import bean.Test;

//テストテーブルのDAO
public class TestDao extends Dao {
	
	// 学生番号・科目・学校・回数で1件取得
	public Test get(String studentNo, String subjectCd, String schoolCd, int no) throws Exception {

		Test test = null;
		Connection connection = getConnection();
		PreparedStatement statement = null;

		try {
			statement = connection.prepareStatement(
				"select * from test where student_no=? and subject_cd=? and school_cd=? and no=?"
			);

			statement.setString(1, studentNo);
			statement.setString(2, subjectCd);
			statement.setString(3, schoolCd);
			statement.setInt(4, no);

			ResultSet resultSet = statement.executeQuery();

			if (resultSet.next()) {
				test = new Test();
				test.setStudentNo(resultSet.getString("student_no"));
				test.setSubjectCd(resultSet.getString("subject_cd"));
				test.setSchoolCd(resultSet.getString("school_cd"));
				test.setNo(resultSet.getInt("no"));
				test.setPoint(resultSet.getInt("point"));
				test.setClassNum(resultSet.getString("class_num"));
			}

		} finally {
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}

		return test;
	}
	
		// 成績登録画面用に学生一覧と得点を取得する
		// 得点がない学生もLEFT JOINで含める
	public List<Test> getRegistList(School school, String subjectCd,
			String classNum, int entYear, int no) throws Exception {

		List<Test> list = new ArrayList<>();
		Connection connection = getConnection();
		PreparedStatement statement = null;

		try {
			String sql = "select s.no as student_no, s.name as student_name, "
					+ "s.ent_year, s.class_num, t.point, t.no as test_no "
					+ "from student s "
					+ "left join test t on s.no = t.student_no "
					+ "and t.subject_cd = ? and t.school_cd = ? and t.no = ? "
					+ "where s.school_cd = ? and s.is_attend = true";
			
			// クラスと入学年度は選択された場合のみ条件に追加
			if (classNum != null && !classNum.equals("0") && !classNum.isEmpty()) {
				sql += " and s.class_num = ?";
			}
			if (entYear != 0) {
				sql += " and s.ent_year = ?";
			}
			sql += " order by s.no asc";

			statement = connection.prepareStatement(sql);

			int idx = 1;
			statement.setString(idx++, subjectCd);
			statement.setString(idx++, school.getCd());
			statement.setInt(idx++, no);
			statement.setString(idx++, school.getCd());

			if (classNum != null && !classNum.equals("0") && !classNum.isEmpty()) {
				statement.setString(idx++, classNum);
			}
			if (entYear != 0) {
				statement.setInt(idx++, entYear);
			}

			ResultSet resultSet = statement.executeQuery();

			while (resultSet.next()) {
				Test test = new Test();
				test.setStudentNo(resultSet.getString("student_no"));
				test.setSubjectCd(subjectCd);
				test.setSchoolCd(school.getCd());
				test.setNo(no);
				test.setClassNum(resultSet.getString("class_num"));

				// 得点がない場合は-1をセット
				Object pointObj = resultSet.getObject("point");
				if (pointObj != null) {
					test.setPoint(resultSet.getInt("point"));
				} else {
					test.setPoint(-1);
				}
				
				// 学生情報をセット
				Student student = new Student();
				student.setNo(resultSet.getString("student_no"));
				student.setName(resultSet.getString("student_name"));
				student.setEntYear(resultSet.getInt("ent_year"));
				student.setClassNum(resultSet.getString("class_num"));
				student.setSchool(school);
				test.setStudent(student);

				list.add(test);
			}

		} finally {
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}

		return list;
	}
	
	// 得点を保存する　既存データがあれば更新、なければ新規登録
	public boolean save(Test test) throws Exception {

		Connection connection = getConnection();
		PreparedStatement statement = null;
		int count = 0;

		try {
			// 既存データを確認
			Test existing = get(test.getStudentNo(), test.getSubjectCd(),
					test.getSchoolCd(), test.getNo());

			if (existing == null) {
				// 新規登録
				statement = connection.prepareStatement(
					"insert into test (student_no, subject_cd, school_cd, no, point, class_num) "
					+ "values (?,?,?,?,?,?)"
				);
				statement.setString(1, test.getStudentNo());
				statement.setString(2, test.getSubjectCd());
				statement.setString(3, test.getSchoolCd());
				statement.setInt(4, test.getNo());
				statement.setInt(5, test.getPoint());
				statement.setString(6, test.getClassNum());
			} else {
				// 更新
				statement = connection.prepareStatement(
					"update test set point=? where student_no=? and subject_cd=? and school_cd=? and no=?"
				);
				statement.setInt(1, test.getPoint());
				statement.setString(2, test.getStudentNo());
				statement.setString(3, test.getSubjectCd());
				statement.setString(4, test.getSchoolCd());
				statement.setInt(5, test.getNo());
			}

			count = statement.executeUpdate();

		} finally {
			if (statement != null) statement.close();
			if (connection != null) connection.close();
		}

		return count > 0;
	}
}
