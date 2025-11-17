package main.java.ParkingLot.models;

import java.util.Date;

public class Payment extends BaseModel {
    private Bill bill;
    private Date date;
    private double amount;
    private PaymentMode paymentMode;
    private PayementStatus payementStatus;
    private String refNo;

    public Bill getBill() {
        return bill;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    public PayementStatus getPayementStatus() {
        return payementStatus;
    }

    public void setPayementStatus(PayementStatus payementStatus) {
        this.payementStatus = payementStatus;
    }

    public String getRefNo() {
        return refNo;
    }

    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }
}
