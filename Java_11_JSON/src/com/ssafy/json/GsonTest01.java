package com.ssafy.json;

import com.google.gson.Gson;

public class GsonTest01 {
	//JSON  파일을 다루기 위해 GSON 라이브러리 추가
	//1. 직접 jar 파일 이용해 추가
	
	//해당 프로젝트에 폴더를 만들어 jar파일을 추가한다고 해서 작동 가능한 건 아니고 build path - library에서 addJARS 해야 사용 가능
	
	
	
	public static void main(String[] args) {
		Student st = new Student("Yang" , "C", "JAVAb");
		System.out.println(st);																										
		
		Gson gson= new Gson();
		String json =gson.toJson(st);
		System.out.println(json);
		
		//Json 데이터 -> 객체
		Student st2=gson.fromJson(json, Student.class);
		System.out.println(st2);
		
	}
	
	//2. maven PJT 로 변경 후 의존성 추가 (백~스프링이든)

}
