package ssafit_211215;

public class VideoNotFoundException extends Exception{

	public int videoNo;

	public int getvideoNo() {
		return videoNo;
	}

	public VideoNotFoundException(int videoNo) {
		super(videoNo + "해당 영상이 없습니다");
		this.videoNo = videoNo;
	}

}
