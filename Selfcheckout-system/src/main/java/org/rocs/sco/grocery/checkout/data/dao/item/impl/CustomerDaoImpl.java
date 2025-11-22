package org.rocs.sco.grocery.checkout.data.dao.item.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerDaoImpl implements CustomerDao{

    @Override
    public Item findItemById(String customerID) {
        Customer customer = null;

        try (Connection con = org.rocs.sco.grocery.checkout.data.connection.ConnectionHelper.getConnection()){

            PreparedStatement stmt = con.prepareStatement("SELECT * FROM CustomerInfo WHERE customerID = ?");
            stmt.setString(1, customerID);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                customer = new Customer();
                customer.setCustomerId(rs.getString("customerID"));
                customer.setCustomerName(rs.getString("customerName"));
                customer.setAddress(rs.getString("address"));
                customer.setContact(rs.getString("contactNumber"));
            }

        } catch (SQLException e) {
            System.out.println("An SQL Exception occurred." + e.getMessage());
        }

        return customer;
    }
}
