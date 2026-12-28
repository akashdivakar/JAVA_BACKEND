import java.util.*;

public class CollectionDemo {
    public static void main(String[] args) {

        // 1. ArrayList - student marks
        System.out.println("--- 1. ArrayList ---");
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(85);
        marks.add(90);
        marks.add(75);
        marks.add(90); 
        marks.add(60);
        System.out.println("All marks: " + marks);
        System.out.println("Mark at index 2: " + marks.get(2));

     
        System.out.println("\n--- 2. LinkedList ---");
        LinkedList<String> songs = new LinkedList<>();
        songs.addFirst("Song A");
        songs.addFirst("Song B");
        songs.addFirst("Song C");
        songs.addFirst("Song D");
        songs.addFirst("Song E");
        System.out.println("Playlist: " + songs);
        System.out.println("Removed from end: " + songs.removeLast());

        ListIterator<String> it = songs.listIterator();
        System.out.println("Forward:");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("Backward:");
        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }

      
        System.out.println("\n--- 3. Vector ---");
        Vector<String> students = new Vector<>();
        students.add("Arun");
        students.add("Priya");
        students.add("Kumar");
        students.add("Divya");
        students.add("Ravi");
        students.set(2, "Meena");   
        System.out.println("Students: " + students);

     
        System.out.println("\n--- 4. HashSet ---");
        HashSet<String> emails = new HashSet<>();
        emails.add("arun@gmail.com");
        emails.add("priya@gmail.com");
        emails.add("kumar@gmail.com");
        emails.add("divya@gmail.com");
        emails.add("ravi@gmail.com");
        boolean added = emails.add("arun@gmail.com");   
        System.out.println("Duplicate added? " + added);
        System.out.println("Emails: " + emails);

       
        System.out.println("\n--- 5. Stack ---");
        Stack<String> operations = new Stack<>();
        operations.push("Type");
        operations.push("Copy");
        operations.push("Paste");
        operations.push("Delete");
        operations.push("Bold");
        System.out.println("Latest operation: " + operations.peek());
        while (!operations.isEmpty()) {
            System.out.println("Retrieved: " + operations.pop());
        }
    }
}