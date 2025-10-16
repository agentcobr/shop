package com.example.shop;
import java.io.Serializable;


public class Shop implements Serializable {
    private String thing;
    private String madein;
    private float priceThing;
    private int quantity;

    public Shop() {}

    public Shop(String thing, String madein, float priceThing, int quantity) {
        this.thing = thing;
        this.madein = madein;
        this.priceThing = priceThing;
        this.quantity = quantity;
    }

    public String getThing() { return thing; }
    public void setThing(String thing) { this.thing = thing; }

    public String getMadein() { return madein; }
    public void setMadein(String madein) { this.madein = madein; }

    public float getPriceThing() { return priceThing; }
    public void setPriceThing(float priceThing) { this.priceThing = priceThing; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

}
