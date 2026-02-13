package ssafit_211215;

import java.util.ArrayList;
import java.util.List;

public class VideoManager {
	private List<Video> videoList = new ArrayList<>();

	public VideoManager() {

	}

	// 비디오 추가
	public boolean videoAdd(Video video) {

		if (videoList.size() >= 100) {
			System.out.println("영상 저장은 최대 100개까지 가능합니다.");
			return false;
		}

		if (video == null)
			return false;
		videoList.add(video);
		return true;
	}

	// 비디오 전체 조회
	public List<Video> getAll() {
		return videoList;
	}

	// 비디오 id 조회
	public Video[] searchPart(String part) {
		List<Video> tmp = new ArrayList<>();
		for (Video vd : videoList) {
			if (vd.getPart().equals(part)) {
				tmp.add(vd);
			}
		}
		if (tmp.size() == 0)
			return null;

		Video[] vArr = new Video[tmp.size()];
		for (int i = 0; i < tmp.size(); i++) {
			vArr[i] = tmp.get(i);
		}
		return vArr;

	}

	// 비디오 수정
	public void update(Video video) throws VideoNotFoundException {

		for (int i = 0; i < videoList.size(); i++) {
			if (videoList.get(i).getVideoNo() == video.getVideoNo()) {
				videoList.set(i, video);
				return;
			}
		}
		throw new VideoNotFoundException(video.getVideoNo());
	}

	// 비디오 삭제
	public boolean delete(int videoNo) {
		for (int i = videoList.size() - 1; i >= 0; i--) {
			if (videoList.get(i).getVideoNo() == videoNo) {
				videoList.remove(i);
				return true;
			}
		}
		return false;
	}

}
