package Daointerface;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class ConnectionDAO {
    static Connection c = null;
    protected PreparedStatement ps = null;
    protected ResultSet rs = null;

    public static Connection getConnection() throws ClassNotFoundException{
        final String DB_URL = "jdbc:mysql://localhost:3306/library";
        final String DB_USERNAME = "root";
        final String DB_PASSWORD = "password";

        try{
            c = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
            System.out.println("Connected Database Successfully");
        }
        catch(SQLException e) {
            System.out.println(e);
            e.printStackTrace();
        }
        return c;
    }

    public void disconnect(){
        try{
            if(rs != null) rs.close();
            if(ps != null) ps.close();
            if(c != null) c.close();
        }
        catch(Exception e){
            //TODO
        }
    }

}
