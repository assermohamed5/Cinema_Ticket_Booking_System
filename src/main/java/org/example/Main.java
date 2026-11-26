package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void creatingCinema(char[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
    }

    public static void displaySeats(char[][] seats) {

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void bookSeat(char[][] seat, Scanner scanner) {

        int userRow;
        int userCol;

        System.out.println("Please Select Your Seat");
        System.out.println("Enter Your Row Number");
        userRow = scanner.nextInt();
        System.out.println("Enter Your Column Number");
        userCol = scanner.nextInt();
        int rowIndex = userRow - 1;
        int colIndex = userCol - 1;

        if (rowIndex >= seat.length || rowIndex < 0 || colIndex >= seat[rowIndex].length || colIndex < 0) {
            System.out.println("Invalid Seat");
        } else if (seat[rowIndex][colIndex] == 'X') {
            System.out.println("Seat Already Booked");
        } else {
            seat[rowIndex][colIndex] = 'X';
            System.out.println("Seat Booked Successfully!");
        }
    }

    public static void checkAvailability(char[][] seats) {
        int total = seats.length * seats[0].length;
        int availableCount  = 0;
        int bookedCount = 0;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 'O') {
                    availableCount ++;
                } else {
                    bookedCount++;
                }
            }
        }
        System.out.println("There Are " + availableCount  + " Available Seats And " + bookedCount + " Booked Seats.");

        if ((((double) bookedCount / total) * 100) > 80)
            System.out.println("The Theater Is Almost Full");
    }

    public static void cancelBooking(char[][] seat, Scanner scanner) {

        System.out.println("Please Enter The Seat Number You Want to Cancel");
        int userRow;
        int userCol;
        System.out.println("Enter Your Row Number");
        userRow = scanner.nextInt();
        System.out.println("Enter Your Column Number");
        userCol = scanner.nextInt();
        int rowIndex = userRow - 1;
        int colIndex = userCol - 1;
        if (rowIndex >= seat.length || rowIndex < 0 || colIndex >= seat[rowIndex].length || colIndex < 0) {
            System.out.println("Invalid Seat");
        } else if (seat[rowIndex][colIndex] == 'O') {
            System.out.println("Seat Already Unbooked");
        } else {
            seat[rowIndex][colIndex] = 'O';
            System.out.println("Booking Cancelled Successfully!");
        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows;
        int cols;
        while (true) {
            System.out.println("Please Enter Your Cinema Dimensions");
            System.out.print("Rows: ");
            rows = scanner.nextInt();
            System.out.print("Columns: ");
            cols = scanner.nextInt();
            if (rows > 0 && cols > 0) {
                break;
            }


            if (rows <= 0) {
                System.out.println("Invalid Number Of Rows");
            }
            if (cols <= 0) {
                System.out.println("Invalid Number Of Columns");
            }
        }
        char[][] seats = new char[rows][cols];

        int numberOfMovies;
        while (true) {
            System.out.println("How Many Movies Are Playing Tonight?");
            numberOfMovies = scanner.nextInt();
            scanner.nextLine();
            if (numberOfMovies <= 0) {
                System.out.println("Invalid Number Of Movies");
            }else{
                break;
            }

        }



        String[] movies = new String[numberOfMovies];
        for (int i = 0; i < movies.length; i++) {

            System.out.println("Enter Movie " + (i + 1) + ":");
            movies[i] = scanner.nextLine();
        }


        creatingCinema(seats);

        int choice;
        do {
            System.out.println("Please Choose One Of The Following Options Below:");
            System.out.println("=====Main Menu=====");
            System.out.println("1.Display Seats");
            System.out.println("2.Book Seat");
            System.out.println("3.Cancel Booking");
            System.out.println("4.Show all movies");
            System.out.println("5.Show Number Of Available And Booked Seats");
            System.out.println("0.Exit");

            choice = scanner.nextInt();
            switch (choice) {
                case 1 -> {
                    displaySeats(seats);
                }
                case 2 -> {
                    bookSeat(seats, scanner);
                }
                case 3 -> {
                    cancelBooking(seats, scanner);
                }
                case 4 -> {
                    System.out.println(Arrays.toString(movies));
                }
                case 5 -> {
                    checkAvailability(seats);
                }
                case 0 -> {
                    System.out.println("Goodbye Thanks For Choosing Us !");
                }
                default -> {
                    System.out.println("Wrong Input");
                }

            }
        } while (choice != 0);
    }
}