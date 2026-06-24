import DataStructureAndAlgorithm.FinancialForecasting.predictAmount;
import DataStructureAndAlgorithm.EcommerceSearch.*;
import DesignPatterns.FactoryMethodPatternExample.*;
import DesignPatterns.Singleton.*;

public class Main {
    public static void main(String[] args) {
        double cur = 3000;
        double ins = 0.8;
        int year =5;

        predictAmount p1 = new predictAmount();
        System.out.println(p1.predict(cur,ins,year));

    }
}
//Ecommmerce search
//  Product[] products = {
//            new Product(101, "Laptop" , "Electronics"),
//             new Product(102, "Mobile", "Electronics"),
//             new Product(103, "Shoes", "Fashion"),
//             new Product(104, "Watch", "Accessories"),
//             new Product(105, "Keyboard", "Electronics")
//             };
//     int searchId = 104;

//     System.out.println("LinearSearch");
//     LinearSearch l1 = new LinearSearch();
//     System.out.println(l1.Linear(products,searchId));
    
//     System.out.println("Binary Search");
//     BinarySearch b1 = new BinarySearch();
//     System.out.println(b1.BinarySearch(products,searchId));

 // Factory pattern 

//  DocumentFactory f1 = new PdfFactory();
//         DocumentFactory f2 = new WordFactory();
//         DocumentFactory f3 = new ExcelFactory();

//         Document doc1 = f1.createDocument();
//         Document doc2 = f2.createDocument();
//         Document doc3 = f3.createDocument();

//         doc1.open();
//         doc2.close();
//         doc3.save();

    // these are singleton code
    // Singleton s1 = Singleton.getInstance();
    // Singleton s2 = Singleton.getInstance();

    // s1.log("Applicartion was started");
    // s2.log("lets check log");

    // System.out.println("Hashcode of s1:"+s1.hashCode());
    // System.out.println("Hashcode of s2:"+s2.hashCode());

    // if(s1.hashCode()==s2.hashCode()){
    // System.out.println("Thes two instances was created with same object");
    // }
    // else
    // System.out.println("Thes two instances was not created with same object");