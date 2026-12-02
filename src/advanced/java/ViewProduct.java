
package advanced.java;
import java.sql.*;
public class ViewProduct {
    public static void main(String [] args){
        try{
            String DB_URL = "jdbc:mysql://localhost:3306/BCA";
            String user ="root";
            String password="";
            Connection con = DriverManager.getConnection(DB_URL, "root", "");
            System.out.println("Database connected...");
            Statement statement = con.createStatement();
            String sql = "SELECT * FROM PRODUCT";
            
            ResultSet rs = statement.executeQuery(sql);
            ResultSetMetaData metaData= rs.getMetaData();
            int numCol = metaData.getColumnCount();
            
            for(int i=1;i<=numCol;i++)
                System.out.println(metaData.getColumnName(i)+"\t");
            System.out.println();
            
            String id,name,price;
            while(rs.next()){
                id=rs.getString("ID");
                name=rs.getString("NAME");
                price=rs.getString("PRICE");
                System.out.println(id+"\t"+name+"\t"+price);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
