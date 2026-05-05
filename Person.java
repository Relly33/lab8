/**
 * Хүн (Person)
 * Орлого/зарлагын падаанд тусгагддаг хүлээлгэн өгсөн буюу хүлээн авсан хүн.
 */
public class Person {
    private String name;    // Нэр
    private String role;    // Үүрэг (нийлүүлэгч, хүлээн авагч гэх мэт)

    public Person(String name, String role) {
        System.out.println("Person constructor called");
    }

    public String getName()         { System.out.println("getName"); return name; }
    public void setName(String n)   { System.out.println("setName"); }

    public String getRole()         { System.out.println("getRole"); return role; }
    public void setRole(String r)   { System.out.println("setRole"); }

    @Override
    public String toString() {
        System.out.println("Person.toString");
        return null;
    }
}
