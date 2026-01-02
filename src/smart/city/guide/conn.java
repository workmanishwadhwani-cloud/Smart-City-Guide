package smart.city.guide;

import java.sql.*;


public class conn {
    
    Connection d;
    Statement s;
    conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            d = DriverManager.getConnection("jdbc:mysql:///smartcityguide","root","manishwadhwani");
            s = d.createStatement();
        }catch(Exception e){
            e.printStackTrace();
        }
}
    
    
    
}

