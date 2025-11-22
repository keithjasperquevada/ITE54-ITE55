package org.rocs.sco.grocery.checkout.data.model.item;

public class Item {

    private String itemID;
    private String itemDescription;
    private String unitPrice;

    public Item(){
    }

    public Item(String itemID, String itemDescription, String unitPrice) {
        this.itemID = itemID;
        this.itemDescription = itemDescription;
        this.unitPrice = unitPrice;
    }

    public String getItemID() {
        return itemID;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public String getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(String unitPrice) {
        this.unitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return "Item ID:'" + itemID + '\'' +
                ", Description: '" + itemDescription + '\'' +
                ", Unit Price: '" + unitPrice;
    }

}
