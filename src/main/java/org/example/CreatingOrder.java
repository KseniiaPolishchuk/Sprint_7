package org.example;
import java.util.List;
public class CreatingOrder {
    private String firstName = "Saske";
    private String lastName = "Uzumaki";
    private String address = "Konoha, 9a";
    private int metroStation = 9;
    private String phone = "8 800 457 94 36";
    private String rentTime = "1";
    private String deliveryDate = "2025-12-08";
    private String comment = "Naruto, i'm not going back to Konoha ";
    private List<String> color;
    public CreatingOrder (List<String> color) {
        this.color = color;
    }
    public CreatingOrder () {}
    public int getMetroStation() {
        return metroStation;
    }
    public void setMetroStation(int metroStation) {
        this.metroStation = metroStation;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getRentTime() {
        return rentTime;
    }
    public void setRentTime(String rentTime) {
        this.rentTime = rentTime;
    }
    public String getDeliveryDate() {
        return deliveryDate;
    }
    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }
    public String getComment() {
        return comment;
    }
    public void setComment(String comment) {
        this.comment = comment;
    }
    public List<String> getColor() {
        return color;
    }
    public void setColor(List<String> color) {
        this.color = color;
    }
}
