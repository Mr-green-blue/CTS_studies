package DataStructureAndAlgorithm.EcommerceSearch;

public class Product{
    private int productId;
    private String productName;
    private String categories;

    public Product(int productId,String productName,String categories){
        this.productId = productId;
        this.productName = productName;
        this.categories = categories;
    }

    public int getProductId(){
        return productId;
    }

    public void setProductId(int id){
        this.productId = id;
    }

     public String getProductName(){
        return productName;
    }

    public void setProductName(String id){
        this.productName = id;
    }

     public String categories(){
        return categories;
    }

    public void setCategories(String id){
        this.categories = id;
    }

    @Override
    public String toString() {
        return "Product{id=" + productId + ", name='" + productName + "', category='" + categories + "'}";
    }
}