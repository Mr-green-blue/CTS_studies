package DesignPatterns.FactoryMethodPatternExample;

class PdfDocument implements Document{
   
     @Override
    public void open(){
        System.out.println("The PDF Document was opened");
    }
     @Override
    public void close(){
        System.out.println("The PDF Document was closed");
    }
     @Override
    public void save(){
        System.out.println("The PDF Document is saved");
    }
}