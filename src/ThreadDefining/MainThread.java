package ThreadDefining;

public class MainThread
{
    public static void main(String[] args)
    {
        ChildThread ch = new ChildThread();
        ch.start();
        for(int i=0; i<10; i++)
        {
            System.out.println("Child Thread");
        }
    }
}
