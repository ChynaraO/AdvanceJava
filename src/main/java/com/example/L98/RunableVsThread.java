package com.example.L98;
//class A implements Runnable{
//    public void run(){
//        for(int i = 1; i<=5; i++){
//            System.out.println("Hi");
//            try{
//                Thread.sleep(10);
//            } catch (InterruptedException e){
//                e.printStackTrace();
//            }
//        }
//    }
//} use anonymous class

//class B implements Runnable{
//    public void run(){
//        for(int i = 1; i<=5; i++){
//            System.out.println("Hello");
//            try{
//                Thread.sleep(10);
//            } catch (InterruptedException e){
//                e.printStackTrace();
//            }
//        }
//    }
//}
public class RunableVsThread {
    public static void main(String[] args) {
        //using lambda expression
        Runnable obj1 = () ->{
            for(int i = 1; i<=5; i++){
                System.out.println("Hi");
                 try{
                    Thread.sleep(10);
                 } catch (InterruptedException e){
                     e.printStackTrace();
                 }
            }
        };
        Runnable obj2 = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Hello");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);
        t1.start();
        t2.start();
        }
}
