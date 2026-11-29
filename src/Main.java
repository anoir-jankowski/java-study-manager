import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println("======Study Task Manager======");
        System.out.println();
        System.out.println("1. Add course");
        System.out.println("2. Add Task");
        System.out.println("3. Show task");
        System.out.println("0. Exit");
        System.out.println();
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();



        if(choice != 0 && choice != 1 && choice != 2 && choice != 3 ){
            System.out.println("Please enter a number between 0 and 3");
        }

        switch (choice) {
            case 1:
                System.out.println("Add course selected.");
                break;

            case 2:
                System.out.println("Add task selected.");
                break;

            case 3:
                System.out.println("Show task selected.");
                break;

            case 0:
                System.out.println("Goodbye!");
                break;

            default:
                System.out.println("Invalid option.");
        }










    }

}
