package com.ssasfy.pjt;

public class StudentTest2 {
	public static void main(String[] args) {
		
		StudentManager mgr = StudentManagerImpl.getManager();
		
//		mgr.loadData();
		
		mgr.add(new Student("Yang", "철학", "자바비"));
		
		for(Student st : mgr.getAll()) {
			System.out.println(st);
		}
	}
}
