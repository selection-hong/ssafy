package ssafit_211215;

import java.io.FileReader;
import java.io.Reader;

import com.google.gson.Gson;

public class VideoTest {
	public static void main(String[] args) {
		Gson gson = new Gson();

		try (Reader reader = new FileReader("src/ssafit_211215/video.json")) {

			// 1. JSON이 배열 형태라면 Video[] 배열로 먼저 받기
			Video[] videoArray = gson.fromJson(reader, Video[].class);

			// 2. 관리자 객체 생성 후 데이터 복사
			VideoManager mgr = new VideoManager();
			for (Video v : videoArray) {
				mgr.videoAdd(v);
			}

			// 확인 출력
			System.out.println("로딩된 영상 개수: " + mgr.getAll().size());

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		//getAll -> 전체조회
		//searchPart-> 부위별 조회
		//update -> 수정
		//delete -> 해당 비디오 넘버로 한개 삭제  
 
	}
	

}
