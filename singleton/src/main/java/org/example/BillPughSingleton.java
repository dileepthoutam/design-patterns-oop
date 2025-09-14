package org.example;

public class BillPughSingleton {
  private String val = "Bill Pugh";

  private BillPughSingleton() {
  }

  public String value() {
    return val;
  }

  private static class BillPughSingletonHelper {
    private static final BillPughSingleton instance = new BillPughSingleton();
  }

  public static BillPughSingleton getInstance() {
    return BillPughSingletonHelper.instance;
  }

}
