package advanced.java;
import java.sql.*;
public class InsertProduct {
    public static void main(String [] args){
        try{
            String DB_URL = "jdbc:mysql://localhost:3306/BCA";
            String user ="root";
            String password="kDs6T$9z0g4#wa^";
            Connection con = DriverManager.getConnection(DB_URL, "root", "");
            System.out.println("Database Connected...");
            Statement statement = con.createStatement();
            String sql = "INSERT INTO PRODUCT VALUES('A196','pencil',40)";
            statement.executeUpdate(sql);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
