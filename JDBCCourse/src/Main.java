import java.sql.*;

public class Main {
    public static void main(String[] args) throws Exception {

        int sid = 6;
        String sname = "Roohi";
        int marks = 44;

        String url = "jdbc:postgresql://localhost:5432/postgres";
        String uname = "postgres";
        String pswd = "root1234";
        String insertQuery = "insert into student values(?,?,?)";

        Connection conn = DriverManager.getConnection(url, uname, pswd);
        PreparedStatement ps = conn.prepareStatement(insertQuery);
        ps.setInt(1,sid);
        ps.setString(2, sname);
        ps.setInt(3,marks);
        ps.execute();
        conn.close();
        System.out.println("Connection closed");
    }
}