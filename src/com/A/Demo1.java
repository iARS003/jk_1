package com.A;

public class Demo1 {
	public static void main(String[] args) {
		String str = "Akshay";
		String rev = "";
		for (int i=str.length()-1;i>=0;i--)
		{
			rev += str.charAt(i);
		}
		System.out.println(rev);
	}
}
