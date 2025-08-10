class Node
{
    int data;
    Node next;
    public Node(int data)
    {
        this.data=data;
        this.next=null;
    }
}
 
class Stack
{
    private Node top;
    public Stack()
    {
        top=null;
    }
    public void push(int value)
    {
        Node newnode=new Node(value);
        newnode.next=top;
        top=newnode;
        System.out.println(value+"push value in the stack");
    }
    public boolean isempty()
    {
        return top==null;
    }
    public void pop()
    {
        if(isempty())
        {
            System.out.println("stack is empty");
        }
        else
        {
             System.out.println(top.data+"popped value");
             top=top.next;    
        }
    }
    public int peek()
    {
        if(isempty())
        {
            System.out.println("stackn is empty");
        
        }
        else
        {
            Node temp=top;
            while(temp.next!=null){
                System.out.println(temp.data);
                temp=temp.next;
            }
        }
    }
}
 
 
 
 
public class linkedlist {
    public static void main(String[] args) {
        Stack stack=new Stack();
        stack.push(20);
        stack.push(20);
        stack.push(40);
        stack.push(50);
        stack.pop();

    }
    
}
