class Solution:
    def validTree(self, n: int, edges: List[List[int]]) -> bool:
        if n == 0:
            return True
        
        # A valid tree with n nodes must have exactly n - 1 edges.
        # Fewer edges means it is disconnected; more edges means a cycle exists.
        if len(edges) != n - 1:
            return False

        adj_list = {x: [] for x in range(n)}
        for u, v in edges:
            adj_list[u].append(v)
            adj_list[v].append(u)

        visited = set()

        def dfs(node: int) -> None:
            visited.add(node)
            for neighbor in adj_list[node]:
                if neighbor not in visited:
                    dfs(neighbor)

        dfs(0)
        
        # If there are n - 1 edges and all n nodes are reachable from node 0,
        # the graph is guaranteed to be connected and acyclic.
        return len(visited) == n