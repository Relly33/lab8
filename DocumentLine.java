/**
 * Падааны мөр (DocumentLine)
 * Орлого болон зарлагын падааны нэг барааны мөр.
 * Product обьекттой бүрдмэл харьцаатай.
 */
public class DocumentLine {
    private Product product;    // Бараа
    private int quantity;       // Тоо ширхэг

    public DocumentLine(Product product, int quantity) {
        System.out.println("DocumentLine constructor called");
    }

    public Product getProduct()         { System.out.println("getProduct"); return product; }
    public void setProduct(Product p)   { System.out.println("setProduct"); }

    public int getQuantity()            { System.out.println("getQuantity"); return quantity; }
    public void setQuantity(int q)      { System.out.println("setQuantity"); }

    @Override
    public String toString() {
        System.out.println("DocumentLine.toString");
        return null;
    }
}
