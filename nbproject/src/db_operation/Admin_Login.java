/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db_operation;


import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author 91797
 */
public class Admin_Login 
{
    public boolean isLogin(Statement st,String username,String password)
    {
        boolean flag=false;
        try
        {
          //  Class.forName("com.mysql.jdbc.Driver").newInstance();
        //Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/itr_b_quep_gen","root","root");
       // Statement st=con.createStatement();
        
        String query="select * from registration_info where username='"+username+"' and password='"+password+"'";
        ResultSet rs=st.executeQuery(query);
        if(rs.next())
            flag=true;
        else
            flag=false;
        
        }
        catch(Exception ex)
        {
            System.out.println("exception is:"+ex);
        }
        return flag;
    }
}
