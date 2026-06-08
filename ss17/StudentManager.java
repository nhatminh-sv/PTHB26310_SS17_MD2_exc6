package ss17;

import java.sql.*;

public class StudentManager {

    private final String URL =
            "jdbc:mysql://localhost:3306/school_db";

    private final String USER = "root";

    private final String PASSWORD = "123456";

    public Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }

    // THEM SINH VIEN

    public void addStudent(Student student) {

        String check =
                "SELECT * FROM Student WHERE email=?";

        String sql =
                "INSERT INTO Student(name,email) VALUES(?,?)";

        try (
                Connection conn =
                        getConnection();

                PreparedStatement psCheck =
                        conn.prepareStatement(check);

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            psCheck.setString(
                    1,
                    student.getEmail()
            );

            ResultSet rs =
                    psCheck.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "Email da ton tai"
                );

                return;
            }

            ps.setString(
                    1,
                    student.getName()
            );

            ps.setString(
                    2,
                    student.getEmail()
            );

            ps.executeUpdate();

            System.out.println(
                    "Them sinh vien thanh cong"
            );

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    // THEM KHOA HOC

    public void addCourse(Course course) {

        String sql =
                "INSERT INTO Course(title,credits) VALUES(?,?)";

        try (
                Connection conn =
                        getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setString(
                    1,
                    course.getTitle()
            );

            ps.setInt(
                    2,
                    course.getCredits()
            );

            ps.executeUpdate();

            System.out.println(
                    "Them khoa hoc thanh cong"
            );

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    // GHI DANH

    public void enrollStudent(
            int studentId,
            int courseId
    ) {

        String sql =
                "INSERT INTO Enrollment(student_id,course_id) VALUES(?,?)";

        try (
                Connection conn =
                        getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    studentId
            );

            ps.setInt(
                    2,
                    courseId
            );

            ps.executeUpdate();

            System.out.println(
                    "Ghi danh thanh cong"
            );

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    // CAP NHAT DIEM

    public void updateStudentGrade(
            int studentId,
            int courseId,
            double grade
    ) {

        String sql =
                "UPDATE Enrollment SET grade=? WHERE student_id=? AND course_id=?";

        try (
                Connection conn =
                        getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setDouble(1, grade);
            ps.setInt(2, studentId);
            ps.setInt(3, courseId);

            ps.executeUpdate();

            System.out.println(
                    "Cap nhat diem thanh cong"
            );

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    // HIEN THI

    public void listStudentsAndGrades() {

        String sql =
                """
                SELECT s.id,
                       s.name,
                       c.title,
                       e.grade
                FROM Enrollment e
                JOIN Student s
                ON e.student_id=s.id
                JOIN Course c
                ON e.course_id=c.id
                """;

        try (
                Connection conn =
                        getConnection();

                Statement st =
                        conn.createStatement();

                ResultSet rs =
                        st.executeQuery(sql)
        ) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id")
                                + " | "
                                + rs.getString("name")
                                + " | "
                                + rs.getString("title")
                                + " | "
                                + rs.getDouble("grade")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}