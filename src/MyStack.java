public class MyStack {
    ///  BY___________ARRAY

    int arr[] = new int[5];
    int top = -1;


    public void push(int data){
        if(top==arr.length-1){
            System.out.println("stack overflow");
            return;
        }
        top++;
        arr[top] = data;
    }

    public void display(){
        for(int i=top;i>=0;i--){
            System.out.println(arr[i]);
        }
    }

    public void pop(){
        if(top==-1){
            System.out.println("stack underflow");
            return ;
        }
        top--;
    }

    public int peek(){
        if(top==-1){
            System.out.println("empty");
            return -1;
        }
        return arr[top];
    }

    public int size(){
        if(top==-1){
            return 0;
        }
        int count =0;
        while (top!=-1){
            count++;
            top--;}
        return count;
    }

    public boolean isfull(){
        return top==arr.length-1;
    }

}
