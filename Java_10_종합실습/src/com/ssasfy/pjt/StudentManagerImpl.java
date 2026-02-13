package com.ssasfy.pjt;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

//싱글턴패턴으로 설계
public class StudentManagerImpl implements StudentManager {

	// .학생들의 목록을 관리를 하자!
	// 1. 배열(고정된 길이)
	// 2. 리스트(동적 길이)
	// 2-1. ArrayList :특징
	// 2-2. LinkedList :특징
	private List<Student> studentList = new ArrayList<>();

	// 나라도 가지고 있자 -> 미리 메모리에 올려!
	private static StudentManager manager;

	private File file = new File("data/student.txt");
	private static final String DELIM = "\t";
	
	
	// 기본 생성자를 private으로 해서 외부에서 접근 및 생성하지 못하게 막음
	private StudentManagerImpl() {
		loadData();
	}

	// 가져다쓰자 -> 미리 메모리에 올려
	public static StudentManager getManager() {
		if (manager == null) {
			manager = new StudentManagerImpl();
		}
		return manager;
	}

	////////////////////////////////////////////////////////
	@Override
	public boolean add(Student student) {
		// 다양한 생각을 해보자
		// 우리가 100명까지만 관리를 하겠다.
		if (studentList.size() >= 100) {
			System.out.println("더이상 학생을 받을 순 없어");
			return false;
		}
		// 유효성 검사! -> 현재 넘어온 데이터가 진짜로 괜찮은가? 올바른가?
		// age는 보통 양수 int형처리 -> 음수가 넘어 올수도?
		// 비밀번호, 비밀번호 확인 -> 두개가 일치하는지...
		// 모든 필드가 이상 없이 잘 작성이 되어있는가...
		if (student == null)
			return false;

		// 우리는 지금 완벽한 데이터가 넘어왔다!
		studentList.add(student);
		return true;
	}

	@Override
	public List<Student> getAll() {
		// 배열로 했다면 실제 있는 크기만큼의 임시배열을 생성해서...
		// 얕은 복사를 한뒤 -> 반환
		return studentList;
	}

	@Override
	public Student getStudent(int studentId) {
//		for(int i = 0; i<studentList.size(); i++) {
//			Student tmp = studentList.get(i);
//			if(tmp.getStudentId() == studentId) {
//				return tmp;
//			}
//		}

		// 아래가 조금 더 심플하기는 하다더라
		for (Student st : studentList) {
			if (st.getStudentId() == studentId)
				return st;
		}
		return null;
	}

	// 조금 더 업그레이드 -> 일치 검색(정확하게 일치해야만 반환)
	// 보통 검색이라 함은 일부만 작성이 되어있어도 검색이 되기도 한다.
	// 양 (양띵균, 양명균, 띵균양, 명균양, 양예서, ....) ->디벨롭도 해보자
	// 양석두, 양석대, 양석쇠, 양석돌, 양석션
	@Override
	public Student[] searchName(String name) {
		// 배열 반환 name 중복된 이름이 있을 수있다.
		// 몇명인지 일단 반복문을 돌려서 쳌
		// 다시 반복문을 돌리면서 실제로 넣기
		List<Student> tmp = new ArrayList<>();
		for (Student st : studentList) {
			if (st.getName().equals(name)) {
				tmp.add(st);
			}
		}
		// 해당 코드까지 왔다면 -> tmp 이름이 같은 인원들이 있다.
		if (tmp.size() == 0)
			return null; // 없어!
//		return (Student[]) tmp.toArray(); //실행도 한번 해보면서 가능한지 쳌

		Student[] sArr = new Student[tmp.size()];
		for (int i = 0; i < tmp.size(); i++) {
			sArr[i] = tmp.get(i);
		}

		return sArr;
	}

	@Override
	public void update(Student student) throws StudentNotFoundException {
		// 아래의 코드는 왜인지 될거같은데 안된다. 인덱스와 학번은 다른거야!
//		studentList.set(student.getStudentId(), student);

		for (int i = 0; i < studentList.size(); i++) {
			if (studentList.get(i).getStudentId() == student.getStudentId()) {
				studentList.set(i, student);
				return;
			}
		}
		throw new StudentNotFoundException(student.getStudentId());
	}

	@Override
	public boolean delete(int studentId) {
		// 앞에서부터 탐색
		// 뒤에서부터 탐색
		// 1개만 지울거면 상관없어 -> 여러개 지울거면 뒤에서부터 하는게 좋아
		for (int i = studentList.size() - 1; i >= 0; i--) {
			if (studentList.get(i).getStudentId() == studentId) {
				studentList.remove(i);
				return true;
			}
		}

		return false;
	}

	@Override
	public void saveData() {
		//저장을 한다 -> 프로그램에서 파일로 내보내는 것! Output
		try(BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));){
			for(Student st: studentList) {
				bw.write(st.getStudentId()+DELIM+st.getName()+DELIM+st.getTrack()+DELIM+st.getMajor());
				bw.newLine();
			}
			
			System.out.println("저장완료");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void loadData() {
		//불러오기를 한다 -> 파일에서 프로그램으로 가져오는 것
		if(file.exists()) {
			try(BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file)));){
				String line;
				
				while((line=br.readLine()) != null) {
					String[] tmp =line.split(DELIM);
					//[0] 학번, [1] 이름, [2] 트랙, [3] 전공
					int studentId = Integer.parseInt(tmp[0]);
					String name = tmp[1];
					String track = tmp[2];
					String major = tmp[3];
					studentList.add(new Student(studentId, name, major, track));
				}
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
			
			
			
			
			
			
			
			
			
			
			
			
			
		}
	}

}
