package ssafit_211215;

public class Video {

	int videoNo;
	String title;
	String part;
	String url;
	int viewCount;
	
	public Video() {
		// TODO Auto-generated constructor stub
	}

	public Video(int videoNo, String title, String part, String url, int viewCount) {
		super();
		this.videoNo=videoNo;
		this.title = title;
		this.part = part;
		this.url = url;
		this.viewCount = viewCount;
	}

	public int getVideoNo() {
		return videoNo;
	}

	public void setVideoNo(int videoNo) {
		this.videoNo = videoNo;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getPart() {
		return part;
	}

	public void setPart(String part) {
		this.part = part;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public int getViewCount() {
		return viewCount;
	}

	public void setViewCount(int viewCount) {
		this.viewCount = viewCount;
	}

	@Override
	public String toString() {
		return "Video [videoNo=" + videoNo + ", title=" + title + ", part=" + part + ", url=" + url + ", viewCount="
				+ viewCount + "]";
	}
	
	
	
}

