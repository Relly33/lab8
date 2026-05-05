import java.util.ArrayList;

/**
 * Агуулах (Warehouse)
 * Байгууллагын нэг агуулах. Нярав агуулахыг хариуцна.
 *
 * Бүрдмэл харьцаа:
 *   - Storekeeper              : агуулахыг хариуцсан нярав
 *   - ArrayList<Product>       : агуулах дахь бараанууд
 *   - ArrayList<ReceiptDocument>: орлогын падааны түүх
 *   - ArrayList<IssueDocument> : зарлагын падааны түүх
 *   - ArrayList<StockCount>    : тооллогын түүх
 */
public class Warehouse {
    private String name;                            // Агуулахын нэр
    private Storekeeper storekeeper;                // Хариуцсан нярав
    private ArrayList<Product> products;            // Бараанууд
    private ArrayList<ReceiptDocument> receipts;    // Орлогын падаанууд
    private ArrayList<IssueDocument> issues;        // Зарлагын падаанууд
    private ArrayList<StockCount> stockCounts;      // Тооллогууд

    public Warehouse(String name) {
        System.out.println("Warehouse constructor called");
    }

    public String getName()                             { System.out.println("getName"); return name; }
    public void setName(String name)                    { System.out.println("setName"); }

    public Storekeeper getStorekeeper()                 { System.out.println("getStorekeeper"); return storekeeper; }
    public void setStorekeeper(Storekeeper s)           { System.out.println("setStorekeeper"); }

    public ArrayList<Product> getProducts()             { System.out.println("getProducts"); return products; }
    public void addProduct(Product p)                   { System.out.println("addProduct"); }
    public void removeProduct(Product p)                { System.out.println("removeProduct"); }

    public ArrayList<ReceiptDocument> getReceipts()     { System.out.println("getReceipts"); return receipts; }
    public void addReceipt(ReceiptDocument r)           { System.out.println("addReceipt"); }

    public ArrayList<IssueDocument> getIssues()         { System.out.println("getIssues"); return issues; }
    public void addIssue(IssueDocument i)               { System.out.println("addIssue"); }

    public ArrayList<StockCount> getStockCounts()       { System.out.println("getStockCounts"); return stockCounts; }
    public void addStockCount(StockCount sc)            { System.out.println("addStockCount"); }

    @Override
    public String toString() {
        System.out.println("Warehouse.toString");
        return null;
    }
}
