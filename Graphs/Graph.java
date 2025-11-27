import java.util.*;

public class Graph {
    public void addEdge1(int u, int v, int[][] adjMatrix){
        adjMatrix[u][v]=1;
        adjMatrix[v][u]=1;
    }

    public void addEdge(int u, int v, List<List<Integer>> adjList){
        adjList.get(u).add(v);
        adjList.get(v).add(u);
    }


    public void printGraph(List<List<Integer>> adjList){
        for (List<Integer> adj : adjList){
            for (Integer a: adj){
                System.out.print(a+" ");
            }
            System.out.println();
        }
    }

    public void printGraph1(int[][] adjMatrix){
        for (int i=0; i< 5; i++){
            for(int j=0; j<5; j++){
                if(adjMatrix[i][j]==1)System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    public void bfsGraph(List<List<Integer>> adjList, boolean[] visited, int start){
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        visited[start]=true;

        while (!queue.isEmpty()){
            int ele = queue.remove();
            System.out.print(ele+" ");
            for(int i=0; i<adjList.get(ele).size(); i++){
                if(!visited[adjList.get(ele).get(i)]){
                    queue.add(adjList.get(ele).get(i));
                    visited[adjList.get(ele).get(i)]=true;
                }
            }
        }
    }

    public void dfsSearch(List<List<Integer>> adjList, boolean[] visited, int start){
        System.out.print(start+" ");
        visited[start]=true;
        for (int i=0; i<adjList.get(start).size(); i++){
            if(!visited[adjList.get(start).get(i)]){
                dfsSearch(adjList, visited, adjList.get(start).get(i));
            }
        }
        return;
    }


    public static void main(String[] args) {
        List<List<Integer>> adjList = new ArrayList<>();
        int [][] adjMatrix = new int [5][5];
        Graph graph = new Graph();
        //Adding edges to graph by matrix
        graph.addEdge1(0,1, adjMatrix);
        graph.addEdge1(1,2, adjMatrix);
        graph.addEdge1(1,3, adjMatrix);
        graph.addEdge1(2,4, adjMatrix);

        System.out.println("Printing graph (adjacency matrix)");
        graph.printGraph1(adjMatrix);

        //Adding edge to graph by adjacency List
        for (int i = 0; i < 5; i++) {
            adjList.add(new ArrayList<>());
        }
        graph.addEdge(0,1,adjList);
        graph.addEdge(1,2,adjList);
        graph.addEdge(1,3, adjList);
        graph.addEdge(2,4,adjList);

        System.out.println("printing graph (adjacency list)");
        graph.printGraph(adjList);

        boolean[] visited = new boolean[adjList.size()+1];
        System.out.println("BFS");
        graph.bfsGraph(adjList, visited, 0);

        //For disconnected graph
//        for (int i=0; i<adjList.size(); i++){
//            graph.bfsGraph(adjList, visited, i);
//        }

        System.out.println();
        boolean[] visited1 = new boolean[adjList.size()+1];
        System.out.println("DFS");
        graph.dfsSearch(adjList, visited1, 0);

        //For unconnected graph
//        for (int i=0; i<adjList.size(); i++){
//            graph.dfsGraph(adjList, visited, i);
//        }

    }
}
