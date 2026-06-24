package DesignPatterns.FactoryMethodPatternExample;

class ExcelDocument implements Document{
    
     @Override
    public void open(){
        System.out.println("The Excel Document was opened");
    }
     @Override
    public void close(){
        System.out.println("The Excel Document was closed");
    }
     @Override
    public void save(){
        System.out.println("The Excel Document is saved");
    }
}