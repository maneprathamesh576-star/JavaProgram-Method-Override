package com.method_override_2;

public class PlayerMain {
	public static void main(String[] args) {
		AudioPlayer player=new AudioPlayer();
		System.out.println("Audio-Player Details -: ");
		player.acceptData();
		System.out.println(player);
		
		VideoPlayer player2=new VideoPlayer();
		System.out.println("Video-Player Details -: ");
		player2.acceptData();
		System.out.println(player2);
	}

}
