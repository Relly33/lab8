import java.util.ArrayList;

/**
 * Зарлагын падаан (IssueDocument)
 * Агуулахаас бараа гаргах үед үйлдэгдэх баримт бичиг.
 * ReceiptDocument-тэй эсрэг үйлдэлтэй.
 *
 * Бүрдмэл харьцаа:
 *   - ArrayList<DocumentLine> : зарлагадсан барааны мөрүүд
 *   - Person                  : хүлээн авсан хүн
 *   - Storekeeper             : зарлага гаргасан нярав
 */
public class IssueDocument {
    private String date;                        // Зарлагадсан огноо
    private Person recipient;                   // Хүлээн авсан хүн
    private Storekeeper issuer;                 // Зарлага гаргасан нярав
    private ArrayList<DocumentLine> lines;      // Барааны мөрүүд

    public IssueDocument(String date, Person recipient, Storekeeper issuer) {
        System.out.println("IssueDocument constructor called");
    }

    public void addLine(DocumentLine line)          { System.out.println("addLine"); }
    public void removeLine(DocumentLine line)        { System.out.println("removeLine"); }

    public String getDate()                         { System.out.println("getDate"); return date; }
    public void setDate(String date)                { System.out.println("setDate"); }

    public Person getRecipient()                    { System.out.println("getRecipient"); return recipient; }
    public Storekeeper getIssuer()                  { System.out.println("getIssuer"); return issuer; }

    public ArrayList<DocumentLine> getLines()       { System.out.println("getLines"); return lines; }

    // Падааныг хэвлэх
    public void print()                             { System.out.println("IssueDocument.print"); }

    @Override
    public String toString() {
        System.out.println("IssueDocument.toString");
        return null;
    }
}
