import java.util.ArrayList;

/**
 * Няравын тайлан (StorekeeperReport)
 * Тайлангийн хугацааны эхний үлдэгдэл, нийт орлого,
 * нийт зарлага, эцсийн үлдэгдлийг харуулна.
 */
public class StorekeeperReport {
    private Warehouse warehouse;            // Ямар агуулахын тайлан
    private String startDate;              // Эхлэх огноо
    private String endDate;               // Дуусах огноо
    private ArrayList<Product> products;  // Тайланд орсон барааны жагсаалт

    public StorekeeperReport(Warehouse warehouse, String startDate, String endDate) {
        System.out.println("StorekeeperReport constructor called");
    }

    // Бүх барааны тайлан үүсгэх
    public void generateAll()                                   { System.out.println("StorekeeperReport.generateAll"); }

    // Сонгосон барааны тайлан үүсгэх
    public void generateByProducts(ArrayList<Product> selected) { System.out.println("StorekeeperReport.generateByProducts"); }

    // Нэг барааны эхний үлдэгдэл авах
    public int getOpeningStock(Product product)                 { System.out.println("getOpeningStock"); return 0; }

    // Нэг барааны нийт орлого авах
    public int getTotalReceipt(Product product)                 { System.out.println("getTotalReceipt"); return 0; }

    // Нэг барааны нийт зарлага авах
    public int getTotalIssue(Product product)                   { System.out.println("getTotalIssue"); return 0; }

    // Нэг барааны эцсийн үлдэгдэл авах
    public int getClosingStock(Product product)                 { System.out.println("getClosingStock"); return 0; }

    public void print()                                         { System.out.println("StorekeeperReport.print"); }
}
