package com.ssasfy.pjt;

import java.util.List;

//인터페이스 -> 완벽히 추상화된 설계도
public interface StudentManager {
	
	//필드를 선언하면 -> 상수 처리
	
	//메서드를 선언하면 -> 추상 메서드 
	//일부 default, static, private 메서드도 있지만..
	
	//CRUD 구현부는 ;으로 대체
	//등록
	public abstract boolean add(Student student);
	//조회(전체, 상세, 검색, ...)
	public abstract List<Student> getAll();
	public abstract Student getStudent(int studentId);
	//검색 -> 이름 검색으로 한정
	public abstract Student[] searchName(String name); 
	//수정
	public abstract void update(Student student) throws StudentNotFoundException;
	//삭제
	public abstract boolean delete(int studentId);
	//저장
	public abstract void saveData();
	//불어오기
	public abstract void loadData();
	
	
	
	
	
	
	
	
	
	
	
	
	
}
