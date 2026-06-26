// import package
import java.sql.*;
import java.util.*;
public class InterstedStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // load driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // make connection
            String url ="jdbc:mysql://localhost:3306/demojdbc" ;
            String username = "root";
            String pass = "";
            Connection con = DriverManager.getConnection(url, username, pass);
            PreparedStatement pstmt = con.prepareStatement("INSERT INTO student_details(name, branch) VALUES(?, ?)");
            for(int i = 0; i<5; i++){
                System.out.print("Enter student name :");
                pstmt.setString(1, sc.nextLine());
                System.out.print("Enter student  :");
                pstmt.executeUpdate();
            }
            con.close();
        } catch (Exception e) {
            // TODO: handle exception
            System.out.print(e);
        }
    }
}
