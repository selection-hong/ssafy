package com.ssasfy.pjt;

import java.io.Serializable;
import java.util.UUID;

public class Student implements Serializable, Comparable<Student> {

	/**
	 * 클래스 버전은 1이야 
	 */
	private static final long serialVersionUID = 1L;
	
	//클래스 변수!
	private static int number = 1;
	// 고유한 학번-> 객체생성시 본인이 입력하게 하면 많이 힘들어 -> 유니크하지 않을 수 있어...
	private int studentId; //DB를 배운다면 거기서는 자동으로 1씩 증가시키는...
	private String name;
	private String major;
	private String track;
	
	public Student() {
	}

	public Student(String name, String major, String track) {
		super(); //Object의 기본생성자를 호출하고 있따.
		this.studentId = number++;
		this.name = name;
		this.major = major;
		this.track = track;
	}
	
	
	public Student(int studentId, String name, String major, String track) {
		super();
//		number++; //이러면 되나? 이 또한 문제가 발생할지도?
		number = studentId+1;
//		UUID -> 벼락 3번 연속으로 맞을 확률
		this.studentId = studentId;
		this.name = name;
		this.major = major;
		this.track = track;
	}

	//설정자&접근자
	public static int getNumber() {
		return number;
	}

	public static void setNumber(int number) {
		Student.number = number;
	}

	public int getStudentId() {
		return studentId;
	}

	//위험요소
//	public void setStudentId(int studentId) {
//		this.studentId = studentId;
//	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public String getTrack() {
		return track;
	}

	public void setTrack(String track) {
		this.track = track;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", name=" + name + ", major=" + major + ", track=" + track + "]";
	}

	//안그래도 사실 학번은 이미 오름차순으로 쌓이는 중
	//해당 코드가 의미가 없을지도 몰라 -> 추후 원하는 입맛대로 커스텀
	@Override
	public int compareTo(Student o) {
		//학번 오름차순!
		//음, 0 , 양 어카누
		return this.studentId - o.studentId;
	}

}
