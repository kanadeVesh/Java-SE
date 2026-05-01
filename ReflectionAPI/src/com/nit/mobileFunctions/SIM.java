package com.nit.mobileFunctions;

public interface SIM {
void recharge(double amount);
void currentBalance();
String call(long mn);
String sms(long mn,String msg);
}
