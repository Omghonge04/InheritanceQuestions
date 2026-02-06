package com.inheritancequestions;

public class MainUniversity {
  public static void main(String[] args) {
	Student s1 = new Student();
	Proferssor p = new Proferssor();
    Staff st = new Staff();
    
    s1.show();
    s1.studentInfo();
    System.err.println("----------------");

    p.show();
    p.professorInfo();
    System.err.println("----------------");


    st.show();
    st.staffInfo();
    System.err.println("----------------");

}
}
