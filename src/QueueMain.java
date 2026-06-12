public class QueueMain {
    public static void main(String[] args) {
        QueueArray q = new QueueArray();
        q.Enqueue(10);
        q.Enqueue(20);
        q.Enqueue(30);
        q.display();
        System.out.println(q.size());
    }
}
