/**
 * Тооллого (StockCount)
 * Нярав тодорхой нэг барааг тоолж бодит тоо ширхэгийг бүртгэнэ.
 * Системийн үлдэгдэлтэй харьцуулж илүүдэл/дутагдлыг тооцоолно.
 */
public class StockCount {
    private Product product;        // Тоолсон бараа
    private String date;            // Тооллого хийсэн огноо
    private int actualQuantity;     // Бодит тоо хэмжээ
    private int expectedQuantity;   // Байвал зохих үлдэгдэл
    private int difference;         // Илүүдэл (+) эсвэл дутагдал (-)

    public StockCount(Product product, String date, int actualQuantity) {
        System.out.println("StockCount constructor called");
    }

    public Product getProduct()         { System.out.println("getProduct"); return product; }
    public String getDate()             { System.out.println("getDate"); return date; }
    public int getActualQuantity()      { System.out.println("getActualQuantity"); return actualQuantity; }
    public int getExpectedQuantity()    { System.out.println("getExpectedQuantity"); return expectedQuantity; }
    public int getDifference()          { System.out.println("getDifference"); return difference; }

    // Тооллогыг боловсруулж барааны үлдэгдлийг шинэчлэх
    public void process()               { System.out.println("StockCount.process"); }

    @Override
    public String toString() {
        System.out.println("StockCount.toString");
        return null;
    }
}
