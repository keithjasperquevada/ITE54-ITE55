package org.rocs.sco.grocery.checkout.data.dao.item;

import java.util.List;

public interface ItemDao {

    Item findItemById(String itemID);
    List<Item> findAll();

}