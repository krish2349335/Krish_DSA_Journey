public class QueueArray {

    int arr[] = new int[5];
    int front =-1;
    int rear = -1;


    public void Enqueue(int data){
        if(front == arr.length-1){
            System.out.println("overflow");
            return;
        }
        if(front==-1){
            front=0;
        }
        rear++;
        arr[rear] = data;
    }

    public void Dequeue(){
        if(front ==-1 || front>rear){
            System.out.println("underflow");
            return;
        }
        front++;
    }

    public void display(){
        if(front == -1){
            System.out.println("empty");
            return;
        }
        for(int i=front; i<=rear;i++){
            System.out.println(arr[i]);
        }
    }

    public int peek(){
        if(front==-1){
            return -1;
        }
        return arr[front];
    }

    public int size(){
        if(front==-1){
            return 0;
        }
        return rear-front+1;
    }




}
