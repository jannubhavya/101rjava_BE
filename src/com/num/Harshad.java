package com.num;

public class Harshad {

		int sum=0;
			public boolean isHarshad(int num) {
				int sum=0;
				int temp=num;
				while(temp!=0) {
					int rem=num%10;
					sum=num+rem;
					temp=temp/10;
				}if(num%sum==0) {
					return true;
				}
			return false;
			}
			public static void main(String[] args) {
				Harshad h=new Harshad();
				System.out.println(h.isHarshad(11)?"Harshad": "!Harshad");
		}

	


}
