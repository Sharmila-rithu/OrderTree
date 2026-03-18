import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data=data;
        this.left=null; 
        this.right= null;
    }
}
class Tree{
    Node root=null;
    public Node create(int[] arr){
        root=new Node(arr[0]);
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        int i=1;
        while (i<arr.length){
            Node cur=q.poll();
            if (arr[i]!=-1){
                cur.left=new Node(arr[i]);
                q.add(cur.left);
            }
            i++;
            if (i>=arr.length) 
            	break;
            if (arr[i]!=-1){
                cur.right=new Node(arr[i]);
                q.add(cur.right);
            }
            i++;
        }
        return root;
    }
    public void LevelOrder(Node root){
        if (root==null) 
        	return;
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node cur=q.poll();
            System.out.print(cur.data+" ");
            if (cur.left != null) 
            	q.add(cur.left);
            if (cur.right != null) 
            	q.add(cur.right);
        }
    }
    public void InOrder(Node root){
        if (root==null) 
        	return;
        InOrder(root.left);
        System.out.print(root.data+" ");
        InOrder(root.right);
    }
    public void PreOrder(Node root){
        if (root==null) 
        	return;
        System.out.print(root.data+" ");
        PreOrder(root.left);
        PreOrder(root.right);
    }
    public void PostOrder(Node root){
        if (root==null) 
        	return;
        PostOrder(root.left);
        PostOrder(root.right);
        System.out.print(root.data+" ");
    }
}
public class Order{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Tree obj=new Tree();
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Node root=obj.create(arr);
        System.out.println("LevelOrder:");
        obj.LevelOrder(root);
        System.out.println("\nInOrder:");
        obj.InOrder(root);
        System.out.println("\nPreOrder:");
        obj.PreOrder(root);
        System.out.println("\nPostOrder:");
        obj.PostOrder(root);
    }
}
