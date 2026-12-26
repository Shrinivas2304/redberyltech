package com.redbery;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		ArrayList <Integer> daysLate = new ArrayList(10);
		daysLate.add(0);
		daysLate.add(2);
		daysLate.add(3);
		daysLate.add(7);
		daysLate.add(9);
		
		int result = LateFee.totalFineCost(daysLate);
		System.out.println(result);
	}

}
