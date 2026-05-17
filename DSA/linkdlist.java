class LL{
    Node head;
    class Node{
        String data;
        Node next;
        Node(String d){
            data=d;
            next=null;
        }
    }
    public void addFirst(String data){

        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return; 
        }
        newNode.next=head;
        head=newNode;
            
    
    }
    public void addLast(String data){
        Node newNode=new Node(data); 
        if(head==null){
             head=newNode;
            return; 
        }
        Node currNode=head;
        while(currNode.next!=null){
            currNode=currNode.next;

        }
        currNode.next=newNode;
        


    }
    public void display(){
        if(head==null){
            return;
        }
        Node currNode=head;
        while(currNode.next!=null){
            System.out.println(currNode.data+"--->");
            currNode=currNode.next;
        }
        System.out.print(currNode.data+"--->Null");
    }
    public void deletefirst(){
        
        if(head==null){
            return;
        }

        head=head.next;
        

    }
    public void deleteLast(){
        
        if(head==null){
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        Node currNode=head;
        while(currNode.next.next!=null&&currNode.next!=null){
            currNode=currNode.next;
        }
        currNode.next=null;

    }
    public void reverse(){
        if(head==null||head.next==null){
            return;
        }   
         Node prevNode=head;
         Node currNode=head.next;
         while(currNode!=null){
            Node nextNode=currNode.next;
            currNode.next=prevNode;
            prevNode=currNode;
            currNode=nextNode;
         }
         head.next=null;
         head=prevNode;

     }
    

    public static void main(String args[]){
        LL list=new LL();
            list.addFirst("yash");
            list.addLast("sai");
            list.addLast("bellam");
            
             list.addLast("bellamkonda");
             list.addLast("yash");
            list.addLast("sai");
            list.addLast("bellam");
            list.reverse();

              list.display();
    }   
    

}