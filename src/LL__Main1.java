public class LL__Main1 {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.add(10);
        list.add(20);
        list.add(40);
        list.add(30);
        list.insertAtIndex(50 , 1);
        list.display();
        System.out.println(list.search(30));
        System.out.println(list.countNodes());
        list.findMiddle();
        list.reverse();
        list.display();
        System.out.println();
        list.deletefirst();
        list.display();
        System.out.println();
        list.deleteLast();
        list.display();
        list.deleteAtindex(1);
        list.display();
       System.out.println( list.sum());
    }
}
