package com.HotelManage;

import java.util.*;

public class DashBoard {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		int cost = 0;
		RoomInfo obj = new RoomInfo();
		System.out.println("Welcome to Easy Booking!! ");
		while(true) {
			System.out.println("Select the hotel: ");
			System.out.println("1 2 3 4 5");
			int hotel = input.nextInt();
			System.out.println("What would u like to do? \n 1) Book a room 2) Exit");
			int task = input.nextInt();
			if(task==2) {
				System.out.println("Thanks for using our portal!!");
				break;
			}
			else if(task!=1) {
				System.out.println("Invalid input");
				continue;
			}
			System.out.println("Select room type: 1) D "+obj.delux_rate + " 2) SD "+obj.super_delux_rate+" 3) DB "+obj.double_bed_rate);
			int room_type = input.nextInt();
			System.out.println("Check In date: ");
			int check_in = input.nextInt();
			System.out.println("Check Out date: ");
			int check_out = input.nextInt();
			if(!obj.roomAvailable()) {
				System.out.println("Sorry this hotel is currently full!");
				continue;
			}
			int duration = check_out - check_in;
			cost+=obj.costCalculator(room_type, duration);
			System.out.println("Your total cost: "+cost);
		}
		
	}

}
