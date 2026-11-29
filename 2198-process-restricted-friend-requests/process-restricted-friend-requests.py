class Solution(object):
    def friendRequests(self, n, restrictions, requests):
        """
        :type n: int
        :type restrictions: List[List[int]]
        :type requests: List[List[int]]
        :rtype: List[bool]
        """
        # define the restrictions mapping u: {u1, ..., un}
        restrict = {u: set() for u in range(n)}
        for u, v in restrictions:
            restrict[u].add(v)
            restrict[v].add(u)
        # UF list and methods
        parents = list(range(n))
        ranks = [0] * n
        def find(idx):
            if parents[idx] != idx:
                parents[idx] = find(parents[idx])
            return parents[idx]
        def union(i1, i2):
            root1 = find(i1)
            root2 = find(i2)
            if ranks[root1] < ranks[root2]:
                parents[root1] = root2
                uni_restriction(root1, root2)
            elif ranks[root2] < ranks[root1]:
                parents[root2] = root1
                uni_restriction(root2, root1)
            else:
                parents[root2] = root1
                uni_restriction(root2, root1)
                ranks[root1] += 1
        def uni_restriction(r1, r2):
            # assume combine r1 into r2
            for r in restrict[r1]:
                restrict[r].remove(r1)
                restrict[r].add(r2)
                restrict[r2].add(r)

        # for each friend request, reject if existing roots point to each other
        # accept otherwise and merge two friend groups with their restrictions
        res = [True] * len(requests)
        for i, [u, v] in enumerate(requests):
            rootu = find(u)
            rootv = find(v)
            if rootv in restrict[rootu]:
                res[i] = False
                continue
            union(rootu, rootv)
        return res