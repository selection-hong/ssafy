package com.ssasfy.pjt;

public class StudentNotFoundException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int studentId;

	public int getStudentId() {
		return studentId;
	}

	public StudentNotFoundException(int studentId) {
		super(studentId + "라는 학번을 가진 사람은 없어요!");
		this.studentId = studentId;
	}
}
