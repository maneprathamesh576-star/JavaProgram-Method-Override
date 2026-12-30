package com.method_override_2;

import java.util.Scanner;

public class Player {
	protected static Scanner scanner=new Scanner(System.in);
	
	private String playerName;
	private int valume;
	
	public Player(String playerName, int valume) {
		super();
		this.playerName = playerName;
		this.valume = valume;
	}
	public Player() {
		super();
	}
	
	public String getPlayerName() {
		return playerName;
	}
	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}
	public int getValume() {
		return valume;
	}
	public void setValume(int valume) {
		this.valume = valume;
	}
	public void acceptData() {
		System.out.println("Enter Player Name -: ");
		setPlayerName(scanner.nextLine());
		System.out.println("Enter Valume -: ");
		setValume(scanner.nextInt());
		scanner.nextLine();
	}
	@Override
	public String toString() {
		return "Player [playerName=" + playerName + ", valume=" + valume + "]";
	}
	

}
