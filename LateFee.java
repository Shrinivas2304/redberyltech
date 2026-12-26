package com.redbery;

import java.util.ArrayList;

public class LateFee {
	public static int totalFineCost(ArrayList<Integer>a) {
		
		ArrayList<Integer> result = new ArrayList<>();
		for(int i = 0;i<a.size();i++) {
			int day = a.get(i);
			int cost = 0;
			int toadd = 1;

			if(day>=0) {
				if(day>7) {
					cost = 100;
					toadd = day*cost;
					result.add(toadd);
				}else if(day>2){
					cost = 50;
					toadd = (day*cost);
					result.add(toadd);
				}else {
					cost = 0;
					toadd = day*cost;
					result.add(toadd);
				}
			}
		}
		
		int sum = 0;
		for(int i = 0;i<result.size();i++) {
			int ele = result.get(i);
			sum+=ele;
		}
		return sum;
	}
}
