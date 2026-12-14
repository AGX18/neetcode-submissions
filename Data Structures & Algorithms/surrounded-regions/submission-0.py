class Solution:
    def solve(self, board: List[List[str]]) -> None:
        # surrounded regions can be found only away from the border
        # so if any of it reach the border it's not surrounded
        if not board:
            return
        cols = len(board[0])
        rows = len(board)
        def dfs(r, c):
            if board[r][c] == "X" or board[r][c] == "S":
                return
            board[r][c] = "S" # safe -> should not be changed

            if r > 0 and board[r - 1][c] == "O":
                dfs(r - 1, c)
            
            if c > 0 and board[r][c - 1] == "O":
                dfs(r, c - 1)
            
            if c + 1 < cols and board[r][c + 1] == "O":
                dfs(r, c + 1)
            
            if r + 1 < rows and board[r + 1][c] == "O":
                dfs(r + 1, c)
        
        # first and last row
        for r in [0, rows - 1]:
            for c in range(cols):
                if board[r][c] == "O":
                    dfs(r, c)

        # first and last col
        for c in [0, cols - 1]:
            for r in range(rows):
                if board[r][c] == "O":
                    dfs(r, c)
        
        for r in range(rows):
            for c in range(cols):
                if board[r][c] == "O":
                    board[r][c] = "X"
                elif board[r][c] == "S":
                    board[r][c] = "O"
      