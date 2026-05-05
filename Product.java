/**
 * Бараа (Product)
 * Агуулахад хадгалагдах барааны мэдээлэл.
 */
public class Product {
    private String name;        // Нэр
    private String code;        // Барааны код
    private String unit;        // Хэмжих нэгж (ширхэг, кг, литр...)
    private int currentStock;   // Одоогийн үлдэгдэл

    public Product(String name, String code, String unit, int currentStock) {
        System.out.println("Product constructor called");
    }

    public String getName()         { System.out.println("getName"); return name; }
    public String getCode()         { System.out.println("getCode"); return code; }
    public String getUnit()         { System.out.println("getUnit"); return unit; }
    public int getCurrentStock()    { System.out.println("getCurrentStock"); return currentStock; }

    public void setName(String name)            { System.out.println("setName"); }
    public void setCode(String code)            { System.out.println("setCode"); }
    public void setUnit(String unit)            { System.out.println("setUnit"); }
    public void setCurrentStock(int stock)      { System.out.println("setCurrentStock"); }

    @Override
    public String toString() {
        System.out.println("Product.toString");
        return null;
    }
}
