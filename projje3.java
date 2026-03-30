package com.miniprojects;
import java.util.Scanner;
public class projje3 {
	
	public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        int amount = 0;
	        int aCall = 1;
	        int halfHalf = 1;
	        int skip = 1;

	        String input;

	        // ---------- QUESTION 1 ----------
	        System.out.println("QUESTION 1: Which keyword is used to create an object?");
	        System.out.println("a. class\nb. new\nc. void\nd. public");

	        System.out.println("\nLIFELINES: [1] Audience Call (" + aCall + ") [2] 50/50 (" + halfHalf + ") [3] Skip (" + skip + ")");
	        System.out.print("Enter choice (a-d) or Lifeline (1-3): ");
	        input = sc.next().toLowerCase();

	        if (input.equals("1") || input.equals("2") || input.equals("3")) {
	            if (input.equals("1") && aCall > 0) {
	                System.out.println(">> Audience says Option 'b'!");
	                aCall = 0;
	            } else if (input.equals("2") && halfHalf > 0) {
	                System.out.println(">> 50/50: It's either 'a' or 'b'!");
	                halfHalf = 0;
	            } else if (input.equals("3") && skip > 0) {
	                System.out.println(">> Skipped!");
	                skip = 0;
	            }
	            System.out.print("Final answer: ");
	            input = sc.next().toLowerCase();
	        }

	        if (input.equals("b")) {
	            amount += 10000;
	            System.out.println("Correct! Amount: " + amount);
	        } else {
	            System.out.println("Wrong! Game Over.");
	            return;
	        }

	        // ---------- QUESTION 2 ----------
	        System.out.println("\nQUESTION 2: What is 2 + 2?");
	        System.out.println("a. 3\nb. 4\nc. 5\nd. 6");

	        System.out.print("Enter answer: ");
	        input = sc.next().toLowerCase();

	        if (input.equals("b")) {
	            amount += 10000;
	            System.out.println("Correct! Amount: " + amount);
	        } else {
	            System.out.println("Wrong! Game Over.");
	            return;
	        }

	        // ---------- QUESTION 3 ----------
	        System.out.println("\nQUESTION 3: Java is a?");
	        System.out.println("a. Language\nb. Animal\nc. Food\nd. Car");

	        input = sc.next().toLowerCase();

	        if (input.equals("a")) {
	            amount += 10000;
	            System.out.println("Correct! Amount: " + amount);
	        } else {
	            System.out.println("Wrong! Game Over.");
	            return;
	        }

	        // ---------- QUESTION 4 ----------
	        System.out.println("\nQUESTION 4: HTML stands for?");
	        System.out.println("a. Hyper Text Markup Language\nb. High Tool ML\nc. Hyperlinks Text ML\nd. None");

	        input = sc.next().toLowerCase();

	        if (input.equals("a")) {
	            amount += 10000;
	            System.out.println("Correct! Amount: " + amount);
	        } else {
	            System.out.println("Wrong! Game Over.");
	            return;
	        }

	        // ---------- QUESTION 5 ----------
	        System.out.println("\nQUESTION 5: Which is not a keyword?");
	        System.out.println("a. int\nb. float\nc. main\nd. if");

	        input = sc.next().toLowerCase();

	        if (input.equals("c")) {
	            amount += 10000;
	            System.out.println("Correct! Amount: " + amount);
	        } else {
	            System.out.println("Wrong! Game Over.");
	            return;
	        }

	        // ---------- QUESTION 6 ----------
	        System.out.println("\nQUESTION 6: 10 * 2 = ?");
	        System.out.println("a. 20\nb. 10\nc. 5\nd. 15");

	        input = sc.next().toLowerCase();

	        if (input.equals("a")) {
	            amount += 10000;
	            System.out.println("Correct! Amount: " + amount);
	        } else {
	            System.out.println("Wrong! Game Over.");
	            return;
	        }

	        // ---------- QUESTION 7 ----------
	        System.out.println("\nQUESTION 7: CSS is used for?");
	        System.out.println("a. Styling\nb. Coding\nc. Database\nd. Server");

	        input = sc.next().toLowerCase();

	        if (input.equals("a")) {
	            amount += 10000;
	            System.out.println("Correct! Amount: " + amount);
	        } else {
	            System.out.println("Wrong! Game Over.");
	            return;
	        }

	        // ---------- QUESTION 8 ----------
	        System.out.println("\nQUESTION 8: RAM is?");
	        System.out.println("a. Storage\nb. Memory\nc. CPU\nd. Disk");

	        input = sc.next().toLowerCase();

	        if (input.equals("b")) {
	            amount += 10000;
	            System.out.println("Correct! Amount: " + amount);
	        } else {
	            System.out.println("Wrong! Game Over.");
	            return;
	        }

	        // ---------- QUESTION 9 ----------
	        System.out.println("\nQUESTION 9: JVM stands for?");
	        System.out.println("a. Java Virtual Machine\nb. Java Volume Machine\nc. Joint VM\nd. None");

	        input = sc.next().toLowerCase();

	        if (input.equals("a")) {
	            amount += 10000;
	            System.out.println("Correct! Amount: " + amount);
	        } else {
	            System.out.println("Wrong! Game Over.");
	            return;
	        }

	        // ---------- QUESTION 10 ----------
	        System.out.println("\nQUESTION 10: Which is OOP concept?");
	        System.out.println("a. Loop\nb. Encapsulation\nc. Variable\nd. Operator");

	        input = sc.next().toLowerCase();

	        if (input.equals("b")) {
	            amount += 10000;
	            System.out.println("🎉 Congratulations! Final Amount: " + amount);
	        } else {
	            System.out.println("Wrong! Game Over.");
	        }

	        sc.close();
	    }
	}
