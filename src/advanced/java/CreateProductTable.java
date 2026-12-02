package advanced.java;
import java.sql.*;
public class CreateProductTable {
    public static void main(String [] args){
        try{
            //Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            String DB_URL = "jdbc:mysql://localhost:3306/BCA";
            String user ="root";
            String password="";
            Connection con = DriverManager.getConnection(DB_URL, "root", "");            
            System.out.println("Database connected...");
            Statement statement = con.createStatement();
            String sql = "CREATE TABLE PRODUCT (ID VARCHAR(10),NAME VARCHAR(30),PRICE FLOAT, PRIMARY KEY (ID))";
            statement.executeUpdate(sql);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

