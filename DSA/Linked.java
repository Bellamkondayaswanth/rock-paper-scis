class Node{
    int data;
    Node next;
    Node(int d){
        data=d;
    }
}
public class Linked{
    private static  Node conarr(int arr[]) {
        Node head=new Node(arr[0]);
        Node curr=head;
        int i=1;
        while(i<arr.length){
            Node temp=new Node(arr[i]);
            curr.next=temp;
            curr=temp;
            i++;
        }
        return head;
    }
    private static int length(Node head){
        Node temp=head;
        int count=1;
        while(temp.next!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }
     private static Node oddneven(Node head){
        Node even=head.next;
        Node odd=head;
        Node x=even;
        while(odd.next!=null&&even.next!=null){
            odd.next=odd.next.next;
            even.next=even.next.next;
            odd=odd.next;
            even=even.next;
        }
        odd.next=x;
        return head;

     }
    private static boolean Prese(Node head,int val){
        Node temp=head;
        
        while(temp.next!=null){
            if(temp.data==val){
                return true;
            }
            temp=temp.next;
        }
        if(temp.data==val){
             return true;
        }
        return false;
       
    }
    private static void traverse(Node head){
        Node temp=head;
        
        while(temp.next!=null){
            System.out.print(temp.data+"-->");
            temp=temp.next;
        }
        System.out.println(temp.data);
       
    }
    private static Node insert(int val,Node head){
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=new Node(val);
        return head;

    }
     private static Node insertbval(int ele,int val,Node head){
        Node temp=head;
        if(val==head.data){
            Node np=new Node(ele);
            np.next=head;
            head=np;
            return head;
        }
        while(temp.next.data!=val){
            temp=temp.next;
        }
      Node np=new Node(ele);
      np.next=temp.next;
        temp.next=np;
        
        return head;

    }
    private static Node delval(int val,Node head){
        Node temp=head;
        if(head.data==val){
            Node x=head;
            head=head.next;
            x.next=null;
            return head;
        }
        while(temp.next.data!=val){
            temp=temp.next; 
        }
        Node c=temp.next;
        temp.next=temp.next.next;
        c.next=null;
        return head;
    }
    private static Node delete(Node head,int k){
        if(head==null||k==1){
            return null;
        }
        int c=1;
        Node temp=head;
        while(c<k-1){
            temp=temp.next;
            c++;
        }
        Node cu=temp.next;
        temp.next=temp.next.next;
        cu.next=null;
        return head;
    }
    private static Node zeores(Node head){
        Node dummy0=new Node(-1);
        Node curr0=dummy0;
        Node dummy1=new Node(-2);
        Node curr1=dummy1;
        Node dummy2=new Node(-3);
        Node curr2=dummy2;
        Node temp=head;
        while(temp!=null){
            if(temp.data==0){
                Node x=new Node(0);
                curr0.next=x;
                curr0=curr0.next;
            }
             if(temp.data==1){
                Node y=new Node(1);
                curr1.next=y;
                curr1=curr1.next;
            }
             if(temp.data==2){
                Node z=new Node(2);
                curr2.next=z;
                curr2=curr2.next;
            }
            temp=temp.next;
        }
        dummy0=dummy0.next;
        dummy1=dummy1.next;
        dummy2=dummy2.next;
        curr0.next=dummy1;
        curr1.next=dummy2;
        head=dummy0;
        return head;

    }
    private static Node removenth(Node head,int k){
         Node fast=head;
         Node slow=head;
         
         int n=1;
         while(n<=k){
            fast=fast.next;
            n++;
         }
         if(fast==null){
            head=head.next;
            return head;
         }
         while(fast.next!=null){
            fast=fast.next;
            slow=slow.next;
         }
         
         slow.next=slow.next.next;
         return head;

    }
    private static boolean palindrome(Node head){
        boolean pal=true;
        Node slow=head;
        Node fast=head;
        Node fr=head;
        while(fast.next!=null&&fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node rev;
        if(fast.next!=null){
             rev=fast.next;
        }
        else{
            rev=fast;
        }
        Node rev1=rev;
        Node temp=slow.next.next;
        Node pr=slow.next;
        Node h=pr;
        while(temp!=null){
            Node nx=temp.next;
            temp.next=pr;
            pr=temp;
            temp=nx;
        }
        h.next=null;
        while(rev!=null){
           if(rev.data!=fr.data){
            
            pal= false;
           }
           rev=rev.next;
           fr=fr.next;
        }
            Node temp1=rev1.next;
            Node pr1=rev1;
            Node h1=pr1;
           while(temp1!=null){
            Node nx=temp1.next;
            temp1.next=pr1;
            pr1=temp1;
            temp1=nx;
           }
           h1.next=null;
           return pal;


       
        
    }



    public static void main(String args[]){
       int arr[]={1,2,3,3,3,2,1};
        Node head=conarr(arr);
        System.out.println(palindrome(head));
        traverse(head);
    }
} 
