import java.util.Scanner;
public class dsa{
    public static void main(String args[]){
        node h=null;
        h=listCreate(h);
        display(h);
        for(int j=1;j<=3;j++){
            h=insert(h,j);
            display(h);
        }
        // h=insert(h,2);
        //  display(h);
        //  h=insert(h,3);
        //  display(h);
    }


    static node listCreate(node h){
        int n=10;
        node t=null,newNode;
        for(int i=1;i<=n;i++){
          newNode = new node(i*10,null);   
            if(h==null){
                h=newNode;
                t=newNode;
            }
            else{
                t.next=newNode;
                t=newNode;
            }
        }
        return h;
    }


    static void display(node h){
        for (node t=h;t!=null;t=t.next){
            System.out.print(t.data+"--->");
        }
    }


    static node insert(node h,int choice){
          node t,newNode;
          Scanner sc=new Scanner(System.in);
          newNode=new node(sc.nextInt(),null);
          switch(choice){
           
            case 1 :
                newNode.next=h;
                h=newNode;
                break;
            case 2 :
                for (t=h;t.next!=null;t=t.next)
                    ;
                     t.next=newNode;
                
                break;
                case 3 :
                    System.out.print("enter the location");
                    int loc=sc.nextInt();
                    int i=0;
                    for (t=h;++i<loc;t=t.next)
                        ;
                         newNode.next=t.next;
                    t.next=newNode;
                    
                    break;
        }
        return h;
    }
    }

        // return null;
    class node{
        int data;
        node next;
        public node(int data,node next){
            this.data=data;
            this.next=next;
        }
    }
    