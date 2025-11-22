package org.rocs.sco.grocery.checkout.data.dao.item.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemDaoImpl implements ItemDao{

    @Override
    public Item findItemById(String itemID) {
        Item item = null;

        try (Connection con = org.rocs.sco.grocery.checkout.data.connection.ConnectionHelper.getConnection()){

            PreparedStatement stmt = con.prepareStatement("SELECT * FROM Item WHERE itemID = ?");
            stmt.setString(1, itemID);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                item = new Item();
                item.setId(rs.getString("itemID"));
                item.setDescription(rs.getString("itemDescription"));
                item.setPrice(rs.getString("unitPrice"));
            }

        } catch (SQLException e) {
            System.out.println("An SQL Exception occurred." + e.getMessage());
        }

        return item;
    }
}
