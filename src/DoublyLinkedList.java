public class DoublyLinkedList {

    DNode head ;

    public void add(int data){
        DNode newNode = new DNode(data);

        if(head == null){
            head = newNode;
            return;
        }
        DNode temp = head;
        while (temp.next!=null){
            temp= temp.next;
        }
        temp.next = newNode;
        newNode.perv= temp;
    }

    public void addfirst(int data){
        DNode newNode = new DNode(data);
        if(head == null){
            head= newNode;
            return;
        }
        newNode.next = head;
        head.perv  = newNode;
        head= newNode;
    }

    public  void display(){
        if(head == null){
            return;
        }
        DNode temp = head;
        while (temp!=null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public  int count(){
        if (head== null){
            return 0;
        }
        int count =0;
        DNode temp = head;
        while (temp!=null){
            count++;
            temp= temp.next;
        }
        return count;
    }

    public boolean search(int data){
        if(head == null){
            return false;
        }
        DNode temp = head;
        while (temp!=null){
            if(temp.data==data){
                return true;
            }
            temp= temp.next;
        }
        return  false;
    }

    public void backward_display(){
        if(head== null){
            return;
        }
        DNode temp = head;
        while (temp.next!=null){
            temp= temp.next;
        }
        while(temp!= null){
            System.out.println(temp.data);
            temp= temp.perv;
        }
    }

    public void deletefirst(){
        if(head==null){
            return;
        }
        head = head.next;
        head.perv = null;
    }

    public void  deletelast(){
        DNode temp = head;
        while (temp.next.next!=null){
            temp= temp.next;
        }
        temp.next= null;
    }




}

