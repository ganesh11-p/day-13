package com.codegnan.Patters;

public class BoxStarPattern {

	public static void main(String[] args) {
		for (int i = 1; i <= 6; i++) {
			for (int j = 1; j <= 6; j++) {
				if (i == 1 || j == 1 || i == 6 || j == 6) {
					System.out.print("* ");
					// System.out.print(i + " ");
					// System.out.print(j + " ");
					// System.out.print(7-i + " ");
					// System.out.print(7-j + " ");
					// System.out.print((char)(96+i) + " ");
					// System.out.print((char)(96+j) + " ");
					// System.out.print((char)(103-i) + " ");
					// System.out.print((char)(103-j) + " ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}

	}

}
