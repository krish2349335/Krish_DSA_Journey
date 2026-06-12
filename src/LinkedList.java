import javax.annotation.processing.SupportedSourceVersion;
import java.net.spi.InetAddressResolver;

public class LinkedList {

    Node head;

/// ADD AT END
    public void  add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }
    public int sum() {
        if (head == null) {
            return 0;
        }
        Node temp = head;
        int sum =0;
        while (temp!=null) {
            sum = sum + temp.data;
            temp= temp.next;
        }

        return sum;


    }

    public  void inserAtBeginning(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head  = newNode;
    }

    public void insertAtIndex(int data, int index){
        Node newNode = new Node(data);
        if(index ==0){
            newNode.next=head;
            head= newNode;
            return;
        }
        Node temp = head;
        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }
        newNode.next=temp.next;
        temp.next= newNode;

    }

    public boolean search (int key){
        Node temp = head;
        while (temp!=null){
            if(temp.data==key){
                return  true;
            }
            temp=temp.next;
        }
        return false;
    }

    public  int countNodes(){
        int count =0;
        Node temp = head;
        while (temp!=null){
            count++;
            temp = temp.next;
        }
        return  count;
    }

    public  void findMiddle(){
        Node slow = head;
        Node fast = head;

        while (fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println("Middle elemnet is" + slow.data);
    }

    public void reverse(){
        Node current = head;
        Node next;
        Node prev = null;

        while (current!=null){
            next = current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        head=prev;
    }

    public void deletefirst(){
        if(head==null){
            return;
        }
        head = head.next;
    }

    public void deleteLast(){
        if(head == null){
            return;
        }
        Node temp = head;
        while (temp.next.next!=null){
            temp=temp.next;
        }
        temp.next= null;
    }

    public void deleteAtindex(int index){
        if(head == null){
            return;
        }
        if(index==0){
            head=head.next;
            return;
        }
        Node temp = head;
        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }
        temp.next = temp.next.next;

    }

    public void display() {
        Node temp = head;
        while (temp!=null){
            System.out.println(temp.data + " ");
            temp=temp.next;
        }


    /// REVISION

//    public void add(int data) {
//        Node newNode = new Node(data);
//        if (head == null) {
//            head = newNode;
//            return;
//        }
//        Node temp = head;
//        while (temp.next != null) {
//            temp = temp.next;
//        }
//        temp.next= newNode;
//    }
//    public void addfirst(int data) {
//        Node newNode = new Node(data);
//        newNode.next = head;
//        head = newNode;
//    }
//
//    public void addAtindex(int index, int data) {
//        Node newNode = new Node(data);
//        if (head == null) {
//            return;
//        }
//        if (index == 0) {
//            newNode.next = head;
//            head = newNode;
//        }
//        Node temp = head;
//        for (int i = 0; i < index - 1; i++) {
//            temp = temp.next;
//        }
//        newNode.next = temp.next;
//        temp.next = newNode;
//    }
//
//    public void deletefirst() {
//        if (head == null) {
//            return;
//        }
//        head = head.next;
//    }
//
//    public void deletelast() {
//        Node temp = head;
//        while (temp.next.next != null) {
//            temp = temp.next;
//        }
//        temp.next = null;
//    }
//
//    public void deleteatindex(int index) {
//        if (head == null) {
//            return;
//        }
//        if (index == 0) {
//            head = head.next;
//            return;
//        }
//        Node temp = head;
//        for (int i = 0; i < index - 1; i++) {
//            temp = temp.next;
//        }
//        temp.next = temp.next.next;
//    }
//
//    public void display() {
//        if (head == null) {
//            return;
//        }
//        Node temp = head;
//        while (temp != null) {
//            System.out.print(temp.data + " ");
//        }
//        System.out.println();
//    }
//
//    public boolean search(int data) {
//        if (head == null) {
//            return false;
//        }
//
//        Node temp = head;
//        while (temp != null) {
//            if (temp.data == data) {
//                return true;
//            }
//            temp = temp.next;
//
//        }
//        return false;
//    }




    }

}
