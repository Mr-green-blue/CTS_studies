package DesignPatterns.FactoryMethodPatternExample;

class WordDocument implements Document{
    
    @Override
    public void open(){
        System.out.println("The  Word Document was opened");
    }
     @Override
    public void close(){
        System.out.println("The Word Document was closed");
    }
     @Override
    public void save(){
        System.out.println("The  Word Document is saved");
    }

}