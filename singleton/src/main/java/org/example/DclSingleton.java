package org.example;

public class DclSingleton {

  private String val;
  private static volatile DclSingleton instance;

  private DclSingleton(String val) {
    this.val = val;
  }

  public String value() {
    return val;
  }

  // Thread A is running, it entered this method, we're putting a lock
  // If Thread B is trying to access this method at the same time since it's locked,
  // it has wait for it to unlock
  public static synchronized DclSingleton getInstance1(String val) {
    if (instance == null) {
          instance = new DclSingleton(val);
    }
    return instance;
  }

  public static DclSingleton getInstance(String val) {
    if (instance == null) {
      // below
      // Thred A went inside, it started initializing singleton instance,
      synchronized (DclSingleton.class) {
        if (instance == null) {
          instance = new DclSingleton(val);
        }
      }
    }
    return instance;
  }
}
