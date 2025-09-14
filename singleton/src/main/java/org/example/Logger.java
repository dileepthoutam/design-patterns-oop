package org.example;

public class Logger {
  private static Logger instance;
  private String className;

  private Logger(String className) {
  }

  public void info(String msg) {

  }

  public void warn(String msg) {

  }

  public void error(String msg) {

  }

  public static Logger get(Class<?> clazz) {
    if (instance == null) {
      instance = new Logger(clazz.getName());
    }
    return instance;
  }
}
