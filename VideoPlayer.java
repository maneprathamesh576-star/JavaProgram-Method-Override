package com.method_override_2;

public class VideoPlayer extends Player{
	private String videoName;
    private String resolution;
    
	public VideoPlayer(String playerName, int valume, String videoName, String resolution) {
		super(playerName, valume);
		this.videoName = videoName;
		this.resolution = resolution;
	}
	public VideoPlayer() {
		super();
	}
	
	public String getVideoName() {
		return videoName;
	}
	public void setVideoName(String videoName) {
		this.videoName = videoName;
	}
	public String getResolution() {
		return resolution;
	}
	public void setResolution(String resolution) {
		this.resolution = resolution;
	}
	@Override
	public void acceptData() {
		super.acceptData();
		System.out.println("Video-Player video Name -:");
		setVideoName(scanner.nextLine());
		System.out.println("video-Player resolution -:");
		setResolution(scanner.nextLine());
	}
	@Override
	public String toString() {
		return super.toString()+" VideoPlayer [videoName=" + videoName + ", resolution=" + resolution + "]";
	}
    
}
