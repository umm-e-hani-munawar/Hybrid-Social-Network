package exam;

import java.util.Scanner;

/* -------------------------------------------------------
 *  Hybrid Social Network 
 * ------------------------------------------------------- */
class User {
    int id;
    int[] friends = new int[10];
    int friendCount = 0;

    User(int id) { this.id = id; }

    void addFriend(int fid) {
        if (!isFriend(fid) && friendCount < friends.length)
            friends[friendCount++] = fid;
    }

    boolean isFriend(int fid) {
        for (int i = 0; i < friendCount; i++)
            if (friends[i] == fid) return true;
        return false;
    }
}

/* ----------------------- Friend request ----------------------- */
class FriendRequest {
    int from, to;
    FriendRequest(int f, int t) { from = f; to = t; }
}

/* ---------------------- Array-based queue ---------------------- */
class RequestQueue {
    FriendRequest[] q = new FriendRequest[1000];
    int front = 0, rear = 0;

    void enqueue(int from, int to) {
        q[rear++] = new FriendRequest(from, to);
        System.out.println("Request from " + from + " to " + to + " sent.");
    }

    /* Return earliest req destined for user or null */
    FriendRequest dequeueForUser(int user) {
        for (int i = front; i < rear; i++)
            if (q[i] != null && q[i].to == user) {
                FriendRequest r = q[i];
                q[i] = null;
                return r;
            }
        return null;
    }

    /* List all sender IDs with pending requests to user */
    String listSendersForUser(int user) {
        StringBuilder sb = new StringBuilder();
        for (int i = front; i < rear; i++)
            if (q[i] != null && q[i].to == user) {
                if (sb.length() > 0) sb.append(", ");
                sb.append(q[i].from);
            }
        return sb.toString();
    }
}

/* ---------------------- Suggestion BST ------------------------ */
class SuggestionTree {
    class Node { int id; Node left,right; Node(int id){this.id=id;} }
    Node root;

    void insert(int id){ root = insertRec(root,id); }
    private Node insertRec(Node n,int id){
        if(n==null) return new Node(id);
        if(id<n.id) n.left = insertRec(n.left,id);
        else if(id>n.id) n.right = insertRec(n.right,id);
        return n;
    }
    int findLCA(Node n,int a,int b){
        if(n==null) return -1;
        if(a<n.id && b<n.id) return findLCA(n.left,a,b);
        if(a>n.id && b>n.id) return findLCA(n.right,a,b);
        return n.id;
    }
    void levelOrder(){
        Node[] arr=new Node[100]; int f=0,r=0; arr[r++]=root;
        while(f<r){
            Node cur=arr[f++];
            if(cur!=null){
                System.out.print(cur.id+" ");
                if(cur.left!=null) arr[r++]=cur.left;
                if(cur.right!=null)arr[r++]=cur.right;
            }
        }
        System.out.println();
    }
}

/* ------------------------- Graph ------------------------- */
class Graph {
    int[][] m = new int[100][100];
    void addEdge(int u,int v){ m[u][v]=m[v][u]=1; }
    void removeNode(int u){ for(int i=0;i<100;i++){ m[u][i]=m[i][u]=0; } }

    int shortestPath(int s,int d){
        int[] vis=new int[100],dist=new int[100],q=new int[100];
        int f=0,r=0; q[r++]=s; vis[s]=1; dist[s]=0;
        while(f<r){
            int u=q[f++];
            for(int v=0;v<100;v++)
                if(m[u][v]==1 && vis[v]==0){
                    vis[v]=1; dist[v]=dist[u]+1; q[r++]=v;
                    if(v==d) return dist[v];
                }
        }
        return -1;
    }
}

/* =================== Main Controller =================== */
public class HybridSocialNetwork {
    User[] users = new User[100];
    RequestQueue rq = new RequestQueue();
    SuggestionTree st = new SuggestionTree();
    Graph g = new Graph();

    void addUser(int id){ users[id]=new User(id); }

    void sendRequest(int f,int t){ rq.enqueue(f,t); }

    void acceptRequest(int to){
        FriendRequest r = rq.dequeueForUser(to);
        if(r==null){ System.out.println("No pending request."); return; }
        users[r.from].addFriend(r.to);
        users[r.to].addFriend(r.from);
        st.insert(r.from); st.insert(r.to);
        g.addEdge(r.from,r.to);
        System.out.println("User "+to+" accepted friend request from "+r.from+".");
    }

    void showTree(int id){
        System.out.println("Suggestion tree built for user "+id+".");
        st.levelOrder();
    }
    void lca(int a,int b){
        System.out.println("LCA of "+a+" and "+b+" is "+st.findLCA(st.root,a,b));
    }
    void shortest(int a,int b){
        System.out.println("Shortest path from "+a+" to "+b+" is "+g.shortestPath(a,b));
    }

    /* ------------------- interactive main ------------------ */
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HybridSocialNetwork h=new HybridSocialNetwork();

        System.out.print("Enter number of users (0…99): ");
        int n=sc.nextInt();
        for(int i=0;i<n;i++) h.addUser(i);

        while(true){
            System.out.println("\n1 SEND_REQUEST   2 ACCEPT_REQUEST   3 SUGGEST_TREE");
            System.out.println("4 LCA            5 SHORTEST_PATH   0 EXIT");
            System.out.print("Select: ");
            int c=sc.nextInt();
            if(c==0) break;

            switch(c){
                case 1: // send
                    System.out.print("Sender ID: "); int f=sc.nextInt();
                    System.out.print("Receiver ID: "); int t=sc.nextInt();
                    h.sendRequest(f,t); break;

                case 2: // accept
                    System.out.print("Your user ID: "); int to=sc.nextInt();
                    String list = h.rq.listSendersForUser(to);
                    if(list.isEmpty()){ System.out.println("No pending friend requests."); break; }
                    System.out.println("Pending requests from: "+list);
                    System.out.print("Accept earliest request? (yes/no): ");
                    String ans=sc.next();
                    if(ans.equalsIgnoreCase("yes")) h.acceptRequest(to);
                    else System.out.println("Request not accepted.");
                    break;

                case 3:
                    System.out.print("User ID: "); int s=sc.nextInt();
                    h.showTree(s); break;

                case 4:
                    System.out.print("First ID: "); int a=sc.nextInt();
                    System.out.print("Second ID: "); int b=sc.nextInt();
                    h.lca(a,b); break;

                case 5:
                    System.out.print("Start ID: "); 
                    int u=sc.nextInt();
                    System.out.print("End ID: "); 
                    int v=sc.nextInt();
                    h.shortest(u,v); break;

                default:
                    System.out.println("Invalid command.");
            }
        }
        sc.close();
        System.out.println("Good-bye!");
    }
}
