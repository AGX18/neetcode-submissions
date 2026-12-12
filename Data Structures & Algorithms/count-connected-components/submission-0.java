class Solution {
    public int countComponents(int n, int[][] edges) {
        QuickFindDS qf = new QuickFindDS(n);
        for(int[] edge : edges) {
            qf.connect(edge[0], edge[1]);
        }

        return qf.noOfConnectedComponents();

    }
}

public class QuickFindDS {

    private int[] id;

    /* Θ(N) */
    public QuickFindDS(int N){
        id = new int[N];
        for (int i = 0; i < N; i++){
            id[i] = i;
        }
    }

    /* need to iterate through the array => Θ(N) */
    public void connect(int p, int q){
        int pid = id[p];
        int qid = id[q];
        for (int i = 0; i < id.length; i++){
            if (id[i] == pid){
                id[i] = qid;
            }
        }
    }

    public int noOfConnectedComponents() {
        Set<Integer> set = new HashSet<>();
 
        for(int i : id) {
            set.add(i);
        }

        return set.size();
    }

    /* Θ(1) */
    public boolean isConnected(int p, int q){
        return (id[p] == id[q]);
    }
}
