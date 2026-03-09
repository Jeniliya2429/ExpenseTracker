package com.expensetracker.main;

import com.expensetracker.dao.ExpenseDAO;
import com.expensetracker.model.Expense;

import java.util.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseDAO dao = new ExpenseDAO();

        while(true){

            System.out.println("\n==== Expense Tracker ====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Monthly Total");
            System.out.println("5. Category Report");
            System.out.println("6. Exit");
            System.out.println("Enter choice: ");

            int choice = sc.nextInt();

            if(choice == 1){

                Expense expense = new Expense();

                System.out.print("Enter User ID: ");
                expense.setUserId(sc.nextInt());

                System.out.print("Enter Category ID: ");
                expense.setCategoryId(sc.nextInt());

                System.out.print("Enter Amount: ");
                expense.setAmount(sc.nextDouble());

                sc.nextLine();

                System.out.print("Enter Description: ");
                expense.setDescription(sc.nextLine());

                expense.setExpenseDate(new Date());

                dao.addExpense(expense);

            }

            else if(choice == 2){
                dao.viewAllExpenses();
            }

            else if(choice == 3){

                System.out.print("Enter Expense ID to delete: ");
                int id = sc.nextInt();

                dao.deleteExpense(id);
            }
            else if(choice == 4){
                dao.monthlyTotal();
            }
            else if(choice == 5){
                dao.categoryReport();
            }
            else if(choice == 6){
                System.out.println("Exiting...");
                break;
            }

        }

    }
}