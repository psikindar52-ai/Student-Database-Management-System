 import java.sql.*;
 public class DB_connection {
 private  static Connection myconn = null ;
     public static Connection getConnection() throws ClassNotFoundException,SQLException{
         String DB= "student_databas", user="root",pass="";
         String url= "jdbc:mysql://localhost:3306/"+DB;
         Class.forName("com.mysql.cj.jdbc.Driver");
         Connection conn = DriverManager.getConnection(url,user,pass);
         return conn;
     }












 }