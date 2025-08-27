package com.nishadraj.vendor_demo.model;

import org.springframework.web.bind.annotation.RestController;


public class CloudVendor {

    private String vendorID;
    private String vendorName;
    private String vendorAddress;
    private String vendorPhone;

    public CloudVendor(){}
    public String getVendorID() {
        return vendorID;
    }

    public String getVendorName() {
        return vendorName;
    }

    public String getVendorAddress() {
        return vendorAddress;
    }

    public String getVendorPhone() {
        return vendorPhone;
    }

    public void setVendorID(String vendorID) {
        this.vendorID = vendorID;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public void setVendorAddress(String vendorAddress) {
        this.vendorAddress = vendorAddress;
    }

    public void setVendorPhone(String vendorPhone) {
        this.vendorPhone = vendorPhone;
    }

    public CloudVendor(String vendorID, String vendorName, String vendorAddress, String vendorPhone) {
        this.vendorID = vendorID;
        this.vendorName = vendorName;
        this.vendorAddress = vendorAddress;
        this.vendorPhone = vendorPhone;
    }
}
