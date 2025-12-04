package com.inventory.DAO;

import com.inventory.Database.ConnectionFactory;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DashboardDAO {
    Connection conn = null;
    Statement statement = null;
    ResultSet resultSet = null;

    public DashboardDAO() {
        try {
            conn = new ConnectionFactory().getConn();
            statement = conn.createStatement();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public int getTotalProducts() {
        int count = 0;
        try {
            String query = "SELECT COUNT(*) FROM products";
            resultSet = statement.executeQuery(query);
            if (resultSet.next()) {
                count = resultSet.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    public int getTotalCustomers() {
        int count = 0;
        try {
            String query = "SELECT COUNT(*) FROM customers";
            resultSet = statement.executeQuery(query);
            if (resultSet.next()) {
                count = resultSet.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    public int getTotalSuppliers() {
        int count = 0;
        try {
            String query = "SELECT COUNT(*) FROM suppliers";
            resultSet = statement.executeQuery(query);
            if (resultSet.next()) {
                count = resultSet.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    public double getTotalSales() {
        double total = 0;
        try {
            String query = "SELECT SUM(revenue) FROM salesinfo";
            resultSet = statement.executeQuery(query);
            if (resultSet.next()) {
                total = resultSet.getDouble(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }

    public double getTotalPurchase() {
        double total = 0;
        try {
            String query = "SELECT SUM(totalcost) FROM purchaseinfo";
            resultSet = statement.executeQuery(query);
            if (resultSet.next()) {
                total = resultSet.getDouble(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }
}
