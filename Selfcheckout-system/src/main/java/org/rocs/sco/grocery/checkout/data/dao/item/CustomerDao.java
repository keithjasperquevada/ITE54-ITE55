package org.rocs.sco.grocery.checkout.data.dao.item;

import java.util.List;

public interface CustomerDao {

    Item findItemById(String customerID);
    List<Customer> findAll();

}
