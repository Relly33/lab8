import java.util.ArrayList;

/**
 * Main - Агуулахын системийн жишээ ажиллагааг харуулна.
 *
 * Функцүүдийн бие зөвхөн System.out.println агуулдаг тул
 * буцаах утга null байна. Иймд буцаасан обьектийг
 * ашиглахгүйгээр зөвхөн үйлдлийг дуудаж харуулна.
 */
public class Main {
    public static void main(String[] args) {

        // ── Агуулах болон нярав үүсгэх ─────────────────────────────
        Warehouse warehouse = new Warehouse("Төв агуулах");
        Storekeeper storekeeper = new Storekeeper("Батбаяр", warehouse);
        warehouse.setStorekeeper(storekeeper);

        // ── Бараа үүсгэх ────────────────────────────────────────────
        Product p1 = new Product("Цагаан будаа", "P001", "кг", 500);
        Product p2 = new Product("Гурил",        "P002", "кг", 300);
        Product p3 = new Product("Элсэн чихэр",  "P003", "кг", 200);

        warehouse.addProduct(p1);
        warehouse.addProduct(p2);
        warehouse.addProduct(p3);

        // ── Орлогын падаан үйлдэх ───────────────────────────────────
        Person supplier = new Person("Дорж", "Нийлүүлэгч");

        ArrayList<DocumentLine> receiptLines = new ArrayList<>();
        receiptLines.add(new DocumentLine(p1, 100));
        receiptLines.add(new DocumentLine(p2, 50));

        storekeeper.receiveGoods(receiptLines, supplier, "2025-02-12");
        warehouse.addReceipt(new ReceiptDocument("2025-02-12", supplier, storekeeper));

        // ── Зарлагын падаан үйлдэх ──────────────────────────────────
        Person recipient = new Person("Сарнай", "Хүлээн авагч");

        ArrayList<DocumentLine> issueLines = new ArrayList<>();
        issueLines.add(new DocumentLine(p1, 30));
        issueLines.add(new DocumentLine(p3, 20));

        storekeeper.issueGoods(issueLines, recipient, "2025-02-13");
        warehouse.addIssue(new IssueDocument("2025-02-13", recipient, storekeeper));

        // ── Тооллого хийх ───────────────────────────────────────────
        storekeeper.doStockCount(p2, 340, "2025-02-14");
        warehouse.addStockCount(new StockCount(p2, "2025-02-14", 340));

        // ── Нөөцийн тайлан (бүх бараа) ──────────────────────────────
        storekeeper.viewStockReport();

        // ── Нөөцийн тайлан (сонгосон бараагаар) ─────────────────────
        ArrayList<Product> selected = new ArrayList<>();
        selected.add(p1);
        selected.add(p2);
        storekeeper.viewStockReportByProducts(selected);

        // ── Няравын тайлан (бүх бараа) ──────────────────────────────
        storekeeper.viewOwnReport("2025-02-01", "2025-02-28");

        // ── Няравын тайлан (сонгосон бараагаар) ─────────────────────
        storekeeper.viewOwnReportByProducts("2025-02-01", "2025-02-28", selected);
    }
}