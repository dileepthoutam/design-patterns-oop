package org.example;

public class Main {
  public static void main(String[] args) throws InterruptedException {
    Thread a = new Thread(new ThreadA());
    Thread b = new Thread(new ThreadB());

    b.start();
    a.start();
  }

  public static String add(int a, String b, char c) {
    return a + b + c;
  }

  static class ThreadA implements Runnable {
    @Override
    public void run() {
      var s1 = DclSingleton.getInstance("dileep");
      System.out.println(s1.value());
    }
  }

  static class ThreadB implements Runnable {
    @Override
    public void run() {
      var s1 = DclSingleton.getInstance("thoutam");
      System.out.println(s1.value());
    }
  }

}