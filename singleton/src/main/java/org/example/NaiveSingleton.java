package org.example;

public class NaiveSingleton {
  private static NaiveSingleton instance;
  private String val;

  private NaiveSingleton(String val) {
    this.val = val;
  }

  public String value() {
    return val;
  }

  public static NaiveSingleton getInstance(String val) {
    if (instance == null) {
      instance = new NaiveSingleton(val);
    }
    return instance;
  }
}
