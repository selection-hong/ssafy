package com.ssasfy.pjt;

public class StudentTest {
	public static void main(String[] args) {
		StudentManager mgr = StudentManagerImpl.getManager();
		
		mgr.add(new Student("Yang", "컴퓨터정보통신공학", "JavaB"));
		mgr.add(new Student("Lee", "영어영문과", "JavaB"));
		mgr.add(new Student("U", "화학", "JavaB"));
		mgr.add(new Student("Kim", "클래식작곡과", "JavaB"));
		
		
		for(Student st : mgr.getAll()) {
			System.out.println(st);
		}
		
		System.out.println(mgr.getStudent(1));
		
		mgr.saveData();
	}
}
