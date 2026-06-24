package DataStructureAndAlgorithm.EcommerceSearch;

public class LinearSearch {
    public Product Linear(Product[] products,int searchId){
        for(int i=0;i<products.length;i++){
            if(products[i].getProductId()==searchId){
                return products[i];
            }
        }
        return null;
    }
}