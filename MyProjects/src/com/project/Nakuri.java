package com.project;

import java.util.Scanner;

public class Nakuri {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.println("HR: Welcome! Please tell me your name.");
        String name = sc.nextLine();

        System.out.println("HR: What is your qualification?");
        String qualification = sc.nextLine();

        System.out.println("HR: Do you have any career gap? (yes/no)");
        String gap = sc.nextLine();

        System.out.println("HR: Do you have any backlogs? (yes/no)");
        String backlog = sc.nextLine();

        System.out.println("HR: Which programming language are you perfect in?");
        String language = sc.nextLine();

        System.out.println("\n----- Interview Result -----");

        if (qualification.equalsIgnoreCase("BTech")
                && gap.equalsIgnoreCase("no")
                && backlog.equalsIgnoreCase("no")) {

            if (language.equalsIgnoreCase("Java")) {
                System.out.println("HR: Excellent, " + name + "! You are shortlisted for the Java Developer role.");
            } 
            else if (language.equalsIgnoreCase("Python")) {
                System.out.println("HR: Great, " + name + "! You are shortlisted for the Python Developer role.");
            } 
            else if (language.equalsIgnoreCase("C")) {
                System.out.println("HR: Good! Your profile will be considered for the Software Engineer role.");
            } 
            else {
                System.out.println("HR: Your profile is under review.");
            }

        } 
        else if (backlog.equalsIgnoreCase("yes")) {
            System.out.println("HR: Please clear your backlogs and apply again.");
        } 
        else if (gap.equalsIgnoreCase("yes")) {
            System.out.println("HR: Please explain your career gap in the next round.");
        } 
        else {
            System.out.println("HR: Currently you are not eligible for this position.");
        }
	}

}
