/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db_operation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

/**
 *
 * @author 91797
 */
public class Admin_Edit_Profile 
{
    public boolean isUpdated(Statement st,String name,String mobile, String email, String register_as,String username,String password)
    {
        boolean flag=false;
        try {
//            Class.forName("com.mysql.jdbc.Driver").newInstance();
//        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/itr_b_quep_gen","root","root");
//        Statement st=con.createStatement();
        
        String query="update registration_info set name='"+name+"',mobile='"+mobile+"', email='"+email+"',register_as='"+register_as+"',password='"+password+"'where username='"+username+"'";
        int x=st.executeUpdate(query);
        if(x>0)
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

    public boolean isUpdated(String name, String mobile, String email, String register_as, String username, String password) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
            } 
