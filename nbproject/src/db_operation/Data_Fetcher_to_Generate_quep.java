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
public class Data_Fetcher_to_Generate_quep 
{
    public String getTeachername(Statement st, String uname)
    {
        String teacher_name="";
        try
        {
          String query="select * from registration_info where username='"+uname+"'";
          ResultSet rs=st.executeQuery(query);
          if(rs.next())
          {
              teacher_name=rs.getString(1);
          }
            System.out.println("Teacher name:"+teacher_name);
        }
        catch(Exception ex)
        {
            System.out.println("Exception is:"+ex);  
        }
         return teacher_name;
    }
    
    public ArrayList getDepartment(Statement st, String Teachername)
    {
        ArrayList department=new ArrayList();
        try
        {
          String query="select * from question_set where teacher_name='"+Teachername+"'";
          ResultSet rs=st.executeQuery(query);
          if(rs.next())
          {
              department.add(rs.getString(2));
          }
          System.out.println("Department:"+department);
      }
      catch(Exception ex)
      {
          System.out.println("Exception is:"+ex);
      }
      return department;
    }
    
    public ArrayList getSemester(Statement st, String Teachername)   
  {
      ArrayList semester=new ArrayList();
      
      try
      {
          String query="select * from question_set where teacher_name='"+Teachername+"'";
          ResultSet rs=st.executeQuery(query);
          
          while(rs.next())
          {
              semester.add(rs.getString(3));
          }
          System.out.println("Semester:"+semester);
      }
      catch(Exception ex)
      {
          System.out.println("Exception is:"+ex);
      }
      return semester;
  }
    
     public ArrayList getSubject(Statement st, String Teachername)   
  {
      ArrayList subject=new ArrayList();
      
      try
      {
          String query="select * from question_set  where teacher_name='"+Teachername+"' ";
          ResultSet rs=st.executeQuery(query);
          
          while(rs.next())
          {
              subject.add(rs.getString(4));
          }
          System.out.println("Subject:"+subject);
      }
      catch(Exception ex)
      {
          System.out.println("Exception is:"+ex);
      }
      return subject;
  }
    
}
