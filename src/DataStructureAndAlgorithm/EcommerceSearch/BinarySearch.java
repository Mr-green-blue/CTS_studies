package DataStructureAndAlgorithm.EcommerceSearch;

public class BinarySearch{
    public Product BinarySearch(Product[] products,int searchId){
        int left = 0;
        int right = products.length-1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(products[mid].getProductId() == searchId){
                return products[mid];
            }
            else if(products[mid].getProductId()>searchId){
                right = mid -1;
            }
            else{
                left = mid +1;
            }
        }
        return null;
    }
}