package com.porfitilo.app;
import java.util.ArrayList;
import java.util.Scanner;

class Portfolio {

    String name;
    String email;
    String phone;

    ArrayList<String> skills;
    ArrayList<String> achievements;

    Portfolio(String name, String email, String phone,
              ArrayList<String> skills,
              ArrayList<String> achievements) {

        this.name = name;
        this.email = email;
        this.phone = phone;
        this.skills = skills;
        this.achievements = achievements;
    }
}

public class PersonalPortfolioApp {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Portfolio> portfolios = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n==============================");
            System.out.println(" PERSONAL PORTFOLIO APP");
            System.out.println("==============================");
            System.out.println("1. Add Portfolio");
            System.out.println("2. Display All Portfolios");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addPortfolio();
                    break;

                case 2:
                    displayPortfolios();
                    break;

                case 3:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    static void addPortfolio() {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        String email;

        while (true) {

            System.out.print("Enter Email: ");
            email = sc.nextLine();

            if (validateEmail(email))
                break;

            System.out.println("Invalid Email!");
        }

        String phone;

        while (true) {

            System.out.print("Enter Phone: ");
            phone = sc.nextLine();

            if (validatePhone(phone))
                break;

            System.out.println("Phone should contain digits only.");
        }

        System.out.print("Enter Skills (comma separated): ");
        String skillInput = sc.nextLine();

        ArrayList<String> skills = parseList(skillInput);

        System.out.print("Enter Achievements (comma separated): ");
        String achievementInput = sc.nextLine();

        ArrayList<String> achievements = parseList(achievementInput);

        portfolios.add(new Portfolio(name, email, phone, skills, achievements));

        System.out.println("Portfolio Added Successfully!");
    }

    static boolean validateEmail(String email) {
        return email.contains("@");
    }

    static boolean validatePhone(String phone) {

        for (int i = 0; i < phone.length(); i++) {

            if (!Character.isDigit(phone.charAt(i)))
                return false;
        }

        return true;
    }

    static ArrayList<String> parseList(String input) {

        ArrayList<String> list = new ArrayList<>();

        String[] items = input.split(",");

        for (String item : items) {

            list.add(item.trim());
        }

        return list;
    }

    static void displayPortfolios() {

        if (portfolios.isEmpty()) {

            System.out.println("No Portfolio Records Found.");
            return;
        }

        for (int i = 0; i < portfolios.size(); i++) {

            Portfolio p = portfolios.get(i);

            System.out.println("\n==================================");
            System.out.println("Portfolio Record " + (i + 1));
            System.out.println("==================================");

            System.out.println("\nPersonal Details");
            System.out.println("------------------------");
            System.out.println("Name  : " + p.name);
            System.out.println("Email : " + p.email);
            System.out.println("Phone : " + p.phone);

            System.out.println("\nSkills");
            System.out.println("------------------------");

            for (String skill : p.skills)
                System.out.println("- " + skill);

            System.out.println("\nAchievements");
            System.out.println("------------------------");

            for (String achievement : p.achievements)
                System.out.println("- " + achievement);
        }
    }
}