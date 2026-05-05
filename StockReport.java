import java.util.ArrayList;

/**
 * Нөөцийн тайлан (StockReport)
 * Агуулах дахь бүх буюу сонгосон барааны одоогийн үлдэгдлийг харуулна.
 */
public class StockReport {
    private Warehouse warehouse;            // Ямар агуулахын тайлан
    private ArrayList<Product> products;    // Тайланд орсон барааны жагсаалт

    public StockReport(Warehouse warehouse) {
        System.out.println("StockReport constructor called");
    }

    // Бүх барааны нөөцийн тайлан харах
    public void generateAll()                           { System.out.println("StockReport.generateAll"); }

    // Сонгосон барааны нөөцийн тайлан харах
    public void generateByProducts(ArrayList<Product> selected) { System.out.println("StockReport.generateByProducts"); }

    public void print()                                 { System.out.println("StockReport.print"); }
}
