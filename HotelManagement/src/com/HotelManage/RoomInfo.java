package com.HotelManage;

public class RoomInfo {
	public int delux = 10;
	int super_delux = 10;
	int double_bed = 10;
	int delux_rate = 1000;
	int super_delux_rate = 2000;
	int double_bed_rate = 2200; 
	public boolean roomAvailable() {
		if(delux+super_delux+double_bed==0) {
			return false;
		}
		return true;
	}
	public int costCalculator(int type, int duration) {
		if(type==1) {
			delux--;
			return delux_rate*duration;
		}
		else if(type==2) {
			super_delux--;
			return super_delux_rate*duration;
		}
		else {
			return double_bed_rate*duration;
		}
	}
}
