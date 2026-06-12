public class DLLMain {
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        dll.add(10);
        dll.add(20);
        dll.addfirst(30);
        dll.addfirst(40);
        dll.display();
        System.out.println(dll.count());
        System.out.println(dll.search(30));
        dll.backward_display();
        System.out.println();
        dll.deletefirst();
        dll.display();
        System.out.println();
        dll.deletelast();
        dll.display();
    }
}
