package com.codegnan.Patters;

public class FiveStarPattern {

	public static void main(String[] args) {
		// outer for loop talks about rows means i
		for (int i = 1; i <= 5; i++) {
			// inner for loop talks about columns means j
			for (int j = 1; j <= 5; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		System.out.println("");
		
		
		// outer for loop talks about rows means i
		for (int i = 1; i <= 5; i++) {
			// inner for loop talks about columns means j
			for (int j = 1; j <= 5; j++) {
				System.out.print(i + " ");
			}
			System.out.println();
		}
		System.out.println();
		
		
		// outer for loop talks about rows means i
		for (int i = 1; i <= 5; i++) {
			// inner for loop talks about columns means j
			for (int j = 1; j <= 5; j++) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
		System.out.println();
		
		
		// outer for loop talks about rows means i
		for (int i = 1; i <= 5; i++) {
			// inner for loop talks about columns means j
			for (int j = 1; j <= 5; j++) {
				System.out.print((char)(96+j)+ " ");
			}
			System.out.println();
		}
		System.out.println();
		
		
		// outer for loop talks about rows means i
		for (int i = 1; i <= 5; i++) {
			// inner for loop talks about columns means j
			for (int j = 1; j <= 5; j++) {
				System.out.print((char)(96+i)+ " ");
			}
			System.out.println();
		}
		
		System.out.println();
		// outer for loop talks about rows means i
		for (int i = 1; i <= 5; i++) {
			// inner for loop talks about columns means j
			for (int j = 1; j <= 5; j++) {
				System.out.print((char)(102-i)+ " ");
			}
			System.out.println();
		}

	}

}
