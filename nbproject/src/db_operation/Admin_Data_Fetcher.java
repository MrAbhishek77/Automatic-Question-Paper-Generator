/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db_operation;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author 91797
 */
public class Admin_Data_Fetcher {
    public ArrayList getData(Statement st,String username)
    {
        ArrayList data= new ArrayList();
        try
        {
//          Class.forName("com.mysql.jdbc.Driver").newInstance();
//        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/itr_b_quep_gen","root","root");
//        Statement st=con.createStatement();
        
        String query="select * from registration_info where username='"+username+"'";
  ResultSet rs=st.executeQuery(query);
        if(rs.next())
        {
          data.add(rs.getString(1));
          data.add(rs.getString(2));
          data.add(rs.getString(3));
          data.add(rs.getString(4));
          data.add(rs.getString(5));
          data.add(rs.getString(6));
          
        }
        System.out.println("data is:"+data);
       }
        catch(Exception ex)
        {
            System.out.println("exception in Admin data fetcher is:"+ex);
        }
        return data;
    }

    public ArrayList getData(String username) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }



    
}
