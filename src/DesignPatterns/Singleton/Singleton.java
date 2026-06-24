package DesignPatterns.Singleton;

public class Singleton {
    private static Singleton instance;
    public   String name ;
    public  int count;

    private Singleton(){
        System.out.println("Singleton object is created");
    }
    public static Singleton getInstance(){
        if(instance==null){
            instance = new Singleton();
        }
        return instance;
    }
    public void log(String msg){
        System.out.println("[LOG]"+msg);
    }
}
