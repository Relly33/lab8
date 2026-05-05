import java.util.ArrayList;

/**
 * Нярав (Storekeeper)
 * Агуулахыг хариуцаж барааг орлого, зарлагаар бүртгэдэг ажилтан.
 * Warehouse обьекттой бүрдмэл харьцаатай.
 *
 * Үндсэн үйлдлүүд:
 *   - receiveGoods()   : Орлого хүлээн авах
 *   - issueGoods()     : Зарлага гаргах
 *   - viewStockReport(): Нөөцийн тайлан харах
 *   - viewOwnReport()  : Өөрийн тайлан харах
 *   - doStockCount()   : Тооллого хийх
 */
public class Storekeeper {
    private String name;            // Нэр
    private Warehouse warehouse;    // Хариуцсан агуулах

    public Storekeeper(String name, Warehouse warehouse) {
        System.out.println("Storekeeper constructor called");
    }

    public String getName()             { System.out.println("getName"); return name; }
    public void setName(String name)    { System.out.println("setName"); }

    public Warehouse getWarehouse()     { System.out.println("getWarehouse"); return warehouse; }

    // Орлогын падаан үйлдэж бараа хүлээн авах
    public ReceiptDocument receiveGoods(ArrayList<DocumentLine> lines, Person sender, String date) {
        System.out.println("Storekeeper.receiveGoods");
        return null;
    }

    // Зарлагын падаан үйлдэж бараа гаргах
    public IssueDocument issueGoods(ArrayList<DocumentLine> lines, Person recipient, String date) {
        System.out.println("Storekeeper.issueGoods");
        return null;
    }

    // Нөөцийн тайлан харах (бүх бараа)
    public StockReport viewStockReport() {
        System.out.println("Storekeeper.viewStockReport");
        return null;
    }

    // Нөөцийн тайлан харах (сонгосон бараагаар)
    public StockReport viewStockReportByProducts(ArrayList<Product> products) {
        System.out.println("Storekeeper.viewStockReportByProducts");
        return null;
    }

    // Няравын тайлан харах (бүх бараа)
    public StorekeeperReport viewOwnReport(String startDate, String endDate) {
        System.out.println("Storekeeper.viewOwnReport");
        return null;
    }

    // Няравын тайлан харах (сонгосон бараагаар)
    public StorekeeperReport viewOwnReportByProducts(String startDate, String endDate, ArrayList<Product> products) {
        System.out.println("Storekeeper.viewOwnReportByProducts");
        return null;
    }

    // Тооллого хийх
    public StockCount doStockCount(Product product, int actualQuantity, String date) {
        System.out.println("Storekeeper.doStockCount");
        return null;
    }

    @Override
    public String toString() {
        System.out.println("Storekeeper.toString");
        return null;
    }
}
