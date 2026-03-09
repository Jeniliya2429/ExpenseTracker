package com.expensetracker.dao;
import java.sql.ResultSet;
import com.expensetracker.model.Expense;
import com.expensetracker.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ExpenseDAO {
    public void categoryReport() {

        String sql = "SELECT c.category_name, SUM(e.amount) AS total " +
                "FROM expenses e JOIN categories c ON e.category_id = c.category_id " +
                "GROUP BY c.category_name";

        try {

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- Category Wise Expense Report ----");

            while(rs.next()) {

                System.out.println(
                        "Category: " + rs.getString("category_name") +
                                " | Total: " + rs.getDouble("total")
                );

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void monthlyTotal() {

        String sql = "SELECT SUM(amount) AS total FROM expenses";

        try {

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                double total = rs.getDouble("total");

                System.out.println("\nTotal Expenses: " + total);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteExpense(int expenseId) {

        String sql = "DELETE FROM expenses WHERE expense_id = ?";

        try {

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, expenseId);

            int rows = ps.executeUpdate();

            if(rows > 0){
                System.out.println("Expense deleted successfully!");
            } else {
                System.out.println("Expense not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public double getTotalExpenses() {

        String sql = "SELECT SUM(amount) AS total FROM expenses";
        double total = 0;

        try {

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }
    public void viewAllExpenses() {

        String sql = "SELECT e.expense_id, c.category_name, e.amount, e.description, e.expense_date " +
                "FROM expenses e JOIN categories c ON e.category_id = c.category_id";

        try {

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- Expense List ----");

            while(rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("expense_id") +
                                " | Category: " + rs.getString("category_name") +
                                " | Amount: " + rs.getDouble("amount") +
                                " | Desc: " + rs.getString("description") +
                                " | Date: " + rs.getDate("expense_date")
                );

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void addExpense(Expense expense) {

        String sql = "INSERT INTO expenses(user_id, category_id, amount, description, expense_date) VALUES(?,?,?,?,?)";

        try {

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, expense.getUserId());
            ps.setInt(2, expense.getCategoryId());
            ps.setDouble(3, expense.getAmount());
            ps.setString(4, expense.getDescription());
            ps.setDate(5, new java.sql.Date(expense.getExpenseDate().getTime()));

            ps.executeUpdate();

            System.out.println("Expense added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}