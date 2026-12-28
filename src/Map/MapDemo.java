import java.util.*;

public class MapDemo {
    public static void main(String[] args) {

       
        HashMap<Integer, String> employees = new HashMap<>();
        employees.put(101, "Arun");
        employees.put(102, "Priya");
        employees.put(103, "Kumar");
        employees.put(104, "Divya");
        employees.put(105, "Ravi");
        employees.put(102, "Meena");   
        System.out.println("Employees: " + employees);

      
        LinkedHashMap<Integer, String> orders = new LinkedHashMap<>();
        orders.put(5003, "Laptop");
        orders.put(5001, "Mobile");
        orders.put(5005, "Shoes");
        orders.put(5002, "Watch");
        orders.put(5004, "Book");
        orders.put(5001, "Tablet");  
        System.out.println("Orders: " + orders);

      
        TreeMap<Integer, String> students = new TreeMap<>();
        students.put(25, "Sara");
        students.put(11, "Vijay");
        students.put(32, "Anu");
        students.put(7, "Gopi");
        students.put(19, "Latha");
        System.out.println("Students: " + students);
    }
}