package com.method_override_2;

public class AudioPlayer extends Player{
	private String songName;
	private String artist;
	
	public AudioPlayer(String playerName, int valume, String songName, String artist) {
		super(playerName, valume);
		this.songName = songName;
		this.artist = artist;
	}
	public AudioPlayer() {
		super();
	}
	
	public String getSongName() {
		return songName;
	}
	public void setSongName(String songName) {
		this.songName = songName;
	}
	public String getArtist() {
		return artist;
	}
	public void setArtist(String artist) {
		this.artist = artist;
	}
	@Override
	public void acceptData() {
		super.acceptData();
		System.out.println("Audio-Player Song Name -:");
		setSongName(scanner.nextLine());
		System.out.println("Audio-Player artist -: ");
		setArtist(scanner.nextLine());
	}
	@Override
	public String toString() {
		return super.toString()+" AudioPlayer [songName=" + songName + ", artist=" + artist + "]";
	}
	
}
