/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nguyễn Khoa Nguyên
 */
public class tblHomestaysDto {

    private String homeID;
    private String description;
    private int price;
    private String address;
    private tblUsersDto userID;

    public tblHomestaysDto() {
    }

    public tblHomestaysDto(String homeID, String description, int price, String address, tblUsersDto userID) {
        this.homeID = homeID;
        this.description = description;
        this.price = price;
        this.address = address;
        this.userID = userID;
    }

    public String getHomeID() {
        return homeID;
    }

    public void setHomeID(String homeID) {
        this.homeID = homeID;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public tblUsersDto getUserID() {
        return userID;
    }

    public void setUserID(tblUsersDto userID) {
        this.userID = userID;
    }

    @Override
    public String toString() {
        return "tblHomestaysDto{" + "homeID=" + homeID + ", description=" + description + ", price=" + price + ", address=" + address + ", userID=" + userID + '}';
    }

}
