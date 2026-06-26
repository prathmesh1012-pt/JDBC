// import reqired pakeges
import java.sql.*;
public class Demo {
    public static void main(String[] args) {
        try{
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establish connection
            String url = "jdbc:mysql://localhost:3306/demojdbc";
            String username = "root";
            String pass = "";
            Connection con = DriverManager.getConnection(url, username, pass);
            // create satement 
            // Statement stm = con.createStatement();
            // String query = "INSERT INTO users  VALUES(2, 'thorat')";
            // stm.executeUpdate(query);
            // con.close();
            // System.out.print("Connection Established!");
            // Create preparedstatment
            PreparedStatement pstmt  = con.prepareStatement("INSERT INTO users  VALUES(?,?)");
            pstmt.setInt(1, 4);
            pstmt.setString(2, "pass");
            pstmt.executeUpdate();
            System.out.print("Query Executed!");
            con.close();

        }
        catch(Exception e){
            System.out.println("Connection Failed");
            e.printStackTrace();
        }
    }
}
