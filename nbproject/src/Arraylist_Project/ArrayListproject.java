/*
 * To change this license header, choose License Headers in Project Properties*/
package Arraylist_Project;

import java.util.ArrayList;
import java.util.HashSet;

public class ArrayListproject {
    
    /**
     *
     * @param args
     */
    public static void main(String[] args)
    {
    ArrayList m=new ArrayList();
    m.add("INDIA");
    m.add("CHINA");
       m.add("INDIA");
       m.add("CHINA");
       m.add("INDIA");
       m.add("japan");
       m.add("INDIA");
     System.out.println("M size"+m.size());
     System.out.println("M list"+m);
     HashSet hs=new HashSet();
     hs.addAll(m);
     m.clear();
     m.addAll(hs);
      System.out.println("M size"+m.size());
     System.out.println("M list"+m);
    }
    }
       