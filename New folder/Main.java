 class Node{
    Node pre;
    int data;
    Node next;
     Node(int d){
        data=d;
        pre=null;
        next=null;
    }
    Node(int da,Node p){
        data=da;
        pre=p;
        next=null;
    }
}
class Main{
    private static Node con2arr(int arr[]){
        Node head=new Node(arr[0]);
        Node temp=head;
        int i=1;
        while(i<arr.length){
            Node x=new Node(arr[i],temp);
            temp.next=x;
            temp=x;
            i++;
        } 
        return head;
    }
    
    private static Node deleteh(Node head){
        if(head==null||head.next==null){
            return null;
        }
        Node temp=head;
        head=head.next;
        temp.next=null;
        head.pre=null;
        return head;
    }
    private static Node deletetail(Node head){
        if(head==null||head.next==null){
            return null;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        Node t2=temp.next;
        temp.next=null;
        t2.pre=null;
        return head;
    }
    private static Node deletek(Node head,int k){
        Node temp=head;
        if(k==1){
           head= deleteh(head);
            return head;
        }
        int count=1;
        while(temp.next!=null){
            if(k==count+1){
                break;
            }
            count++;
            temp=temp.next;

        }
        if(temp.next.next==null){
           head=deletetail(head);
            return head;
        }
        Node prev=temp;
        Node curr=temp.next;
        Node forw=temp.next.next;
        prev.next=forw;
        forw.pre=prev;
        curr.next=null;
        curr.pre=null;
        return head;
    }
    private static void traverse(Node head){
        if(head==null){
            System.out.println("null");
        }
        Node temp=head.next;
        System.out.println(head.data+" "+head.next.data);
        while(temp.next!=null){
            System.out.println(temp.pre.data+" "+temp.data+" "+temp.next.data);
            temp=temp.next;
        }
        System.out.println(temp.pre.data+" "+temp.data);
    }
    private static void deleteNod(Node temp){
        Node prev=temp.pre;
        Node forw=temp.next;
        if(forw==null){
            prev.next=null;
            temp.pre=null;
            return;
        }
       prev.next=forw;
       forw.pre=prev;
       temp.next=null;
       temp.pre=null;
    }
    private static Node inserth(int k,Node head){
        Node temp=new Node(k);
        temp.next=head;
        head.pre=temp;
        head=temp;
        return head;

    }
     private static Node insertbeft(int k,Node head){
        Node x=new Node(k);
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        Node y=temp.next;
        x.next=y;
        temp.next=x;
        x.pre=temp;
        y.pre=x;
        return head;

    }
     
     private static Node insertkp(int k,int ele,Node head){
        Node temp=head;
        Node x=new Node(ele);
        if(k==1){
            return inserth(ele,head);
        }
        int count=1;
        while(temp.next!=null){
            if((count+1)==k){
                break;
            }
            count++;
            temp=temp.next;
        }
        
        Node y=temp.next;
        x.next=y;
        x.pre=temp;
        temp.next=x;
        y.pre=x;

        return head;

    }
    private static void insertbefNo(Node node,int val,Node head){
        Node temp=head;
        while(temp.next!=node){
            temp=temp.next;
            
        }
        Node x=new Node(val);
        Node y=temp.next;
        x.next=y;
        x.pre=temp;
        temp.next=x;
        y.pre=x;
        return;
    }
    private static Node reverse(Node head){
        if(head==null){
            return null;
        }
        Node temp=head.next;
        Node back=head;
        head.pre=temp;
        
        while(temp!=null){
            Node front=temp.next;
            temp.next=back;
            temp.pre=front;
            back=temp;
            temp=front;
            
        }
        head.next=null;
        head=back;
        return head;
        
    }
    
    public static void Main(String args[]){
        int arr[]={1,2,3,4,5,6};
        Node head=con2arr(arr);
        head=reverse(head);
        traverse(head);
        
    }
}
