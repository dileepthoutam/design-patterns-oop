package org.example;

public class EagerSingleton {
  private static final EagerSingleton instance = new EagerSingleton();
  private String val = "eager";

  private EagerSingleton() {}

  public String getVal() {
    return val;
  }

  public static EagerSingleton getInstance() {
    return instance;
  }
}
