import java.util.ArrayList;

/**
 * Орлогын падаан (ReceiptDocument)
 * Агуулахад бараа хүлээн авах үед үйлдэгдэх баримт бичиг.
 *
 * Бүрдмэл харьцаа:
 *   - ArrayList<DocumentLine> : хүлээн авсан барааны мөрүүд
 *   - Person                  : хүлээлгэн өгсөн хүн
 *   - Storekeeper             : хүлээн авсан нярав
 */
public class ReceiptDocument {
    private String date;                        // Хүлээн авсан огноо
    private Person sender;                      // Хүлээлгэн өгсөн хүн
    private Storekeeper receiver;               // Хүлээн авсан нярав
    private ArrayList<DocumentLine> lines;      // Барааны мөрүүд

    public ReceiptDocument(String date, Person sender, Storekeeper receiver) {
        System.out.println("ReceiptDocument constructor called");
    }

    public void addLine(DocumentLine line)          { System.out.println("addLine"); }
    public void removeLine(DocumentLine line)        { System.out.println("removeLine"); }

    public String getDate()                         { System.out.println("getDate"); return date; }
    public void setDate(String date)                { System.out.println("setDate"); }

    public Person getSender()                       { System.out.println("getSender"); return sender; }
    public Storekeeper getReceiver()                { System.out.println("getReceiver"); return receiver; }

    public ArrayList<DocumentLine> getLines()       { System.out.println("getLines"); return lines; }

    // Падааныг хэвлэх
    public void print()                             { System.out.println("ReceiptDocument.print"); }

    @Override
    public String toString() {
        System.out.println("ReceiptDocument.toString");
        return null;
    }
}
