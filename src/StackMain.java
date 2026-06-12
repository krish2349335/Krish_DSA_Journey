public class StackMain {
    public static void main(String[] args) {
        MyStack st = new MyStack();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);
        st.push(10);
        st.display();
        System.out.println();
        st.pop();
        st.display();
        System.out.println();
        System.out.println(st.peek());
        System.out.println(st.size());
        System.out.println(st.isfull());


    }
}
