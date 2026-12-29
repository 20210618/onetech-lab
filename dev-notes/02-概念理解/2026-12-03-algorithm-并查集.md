# 并查集（Union-Find / DSU）

- 日期：2026-12-03
- 标签：算法, 数据结构, 并查集, 概念
- 关联笔记：LeetCode 1202. 交换字符串中的元素（见本文「经典题型」第 5 条）

## 一句话解释

并查集是一种**只做两件事**的森林结构：把两个元素所在的集合**合并**成一个，以及判断两个元素**是否在同一个集合里**。它用一棵树代表一个集合，树根就是这堆元素的"代表元"，查询时一路向上问"你老大是谁"，直到问到根为止。

它主动放弃了"删除""遍历集合内容""拆分"这些能力，换来近乎常数的单次操作 —— 这是典型的**用功能换性能**的取舍。

## 核心机制

### 三个基本部件

| 部件          | 作用                        | 关键点                                    |
|---------------|-----------------------------|-------------------------------------------|
| `parent[]`    | `parent[x]` 表示 x 的父节点 | 根满足 `parent[x] == x`，这是唯一终止条件 |
| `find(x)`     | 返回 x 所在树的根           | 顺带做路径压缩，把整条链拍扁              |
| `union(a, b)` | 把 a、b 两个集合并成一个    | 必须比较**两个根**，不能比较 a、b 本身    |

### 一次 union 的流程

```mermaid
flowchart TD
    A[union a, b] --> B[ra = find a]
    A --> C[rb = find b]
    B --> D{ra == rb ?}
    C --> D
    D -- 是 --> E[已在同一集合<br/>直接返回]
    D -- 否 --> F[把小树挂到大树<br/>parent rb = ra]
    F --> G[size ra += size rb<br/>count -= 1]
```

### 两个优化（必须同时用）

1. **路径压缩（Path Compression）**：`find` 途中把沿途所有节点直接挂到根上，树高塌缩。
2. **按秩 / 按大小合并（Union by Rank / by Size）**：合并时把矮树挂到高树下，避免长成链。

两者叠加后，单次操作的摊还复杂度是 \(O(\alpha(n))\)，\(\alpha\) 是反阿克曼函数 —— 在 \(n \le 10^{18}\) 内 \(\alpha \le 4\)，可以当常数看待。

| 优化组合     | 单次操作复杂度     | 说明                                           |
|--------------|--------------------|------------------------------------------------|
| 都不用       | 最坏 \(O(n)\)      | 链状退化，`union(0,1) union(0,2) ...` 直接卡死 |
| 只用路径压缩 | 摊还 \(O(\log n)\) | 实践中已经很快，但理论保证弱                   |
| 只用按秩合并 | \(O(\log n)\)      | 树高被严格限制在 \(O(\log n)\)                 |
| 两者都用     | \(O(\alpha(n))\)   | 推荐写法，几行代码的事                         |

### 复杂度小结

- 时间：\(m\) 次操作总计 \(O(m\,\alpha(n))\)，近似线性。
- 空间：\(O(n)\)，就是 `parent` 和 `size` 两个数组。

## 关键细节

### 容易写错的地方

1. **`find` 的返回值必须是根**。写成 `while (parent[x] != x) x = parent[x];` 只循环不压缩，等于白写优化。
2. **路径压缩的两种写法**
    - 递归版：`parent[x] = find(parent[x]);` —— 一行搞定，但 \(10^6\) 级别的长链可能栈溢出。
    - 迭代版（推荐）：`parent[x] = parent[parent[x]]; x = parent[x];` —— 隔代压缩，无栈风险。
3. **`union` 里比较的是根**。`if (a == b) return;` 这种写法在 `a`、`b` 不同但同属一个集合时会误合并，虽然结果常常"碰巧"没错，但会破坏 `size` 和连通分量计数。
4. **合并方向**：按大小合并时，一定要把 `size` 小的根挂到大的根上，并且**更新大根的 size**。方向反了不会导致答案错，但会退化成链。
5. **`size` 数组只在根上有意义**，非根节点的 `size` 是脏数据，不要去读。
6. **下标从 0 还是 1 开始**：Java 里通常 `n` 个元素开 `new int[n]`，如果题目是 1-based 编号，要么开 `n+1`，要么全部减一。

### 边界条件与适用范围

- **只能合并，不能删除**。需要删边时，标准套路是"离线 + 时间倒流"：把所有操作读进来，先算出最终图，再倒着加边（把"删边"变成"加边"）。参考 LC 803 打砖块。
- **不维护集合内部的具体元素**。想知道每个连通块里有哪些点，需要额外用 `Map<root, List<Integer>>` 收集一遍。
- **只能判断"是否连通"，不能直接求路径**。要路径得换 DFS/BFS。
- **连通分量个数**：`count` 初始为 `n`，每次成功 `union` 减一；或者最后数一遍有多少个 `i` 满足 `find(i) == i`。
- **元素不是 0..n-1 的整数**（比如字符串、坐标）：先用 `HashMap` 把元素映射成编号，再跑并查集。参考 LC 721 账户合并、LC 128 最长连续序列。

### 两个常见变形

**带权并查集（Weighted DSU）**：除了 `parent`，再维护 `weight[x]` 表示"x 相对父节点的倍率/偏移"。合并时用 `a / b = v` 这类关系推出两个根之间的关系。适用于"已知若干比值/差值，问某两个量之间的关系"（LC 399 除法求值）。

**种类并查集（扩展域）**：把每个点拆成 k 个"身份"，用 `x`、`x+n`、`x+2n` 分别表示"x 属于 A/B/C 类"。适用于"敌人/朋友""食物链"这类只有相对关系、没有绝对归属的问题（LC 990 等式方程的可满足性、POJ 1182 食物链）。

## 代码或示例

### 基础版（Java，可直接套用）

```java
class UnionFind {
    private final int[] parent;
    private final int[] size;
    private int count;                 // 连通分量个数

    public UnionFind(int n) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        count = n;
    }

    /** 返回 x 所在集合的根，迭代版路径压缩（无栈溢出风险） */
    public int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];   // 隔代压缩
            x = parent[x];
        }
        return x;
    }

    /** 合并 a、b 所在集合；已连通返回 false */
    public boolean union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return false;
        if (size[ra] < size[rb]) {          // 小树挂大树
            int t = ra;
            ra = rb;
            rb = t;
        }
        parent[rb] = ra;
        size[ra] += size[rb];
        count--;
        return true;
    }

    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }

    public int count() {
        return count;
    }
}
```

最小可运行示例（数连通分量）：

```java
public class Main {
    public static void main(String[] args) {
        int n = 6;
        UnionFind uf = new UnionFind(n);
        uf.union(0, 1);
        uf.union(1, 2);
        uf.union(3, 4);
        System.out.println(uf.connected(0, 2)); // true
        System.out.println(uf.connected(0, 3)); // false
        System.out.println(uf.count());          // 3  -> {0,1,2} {3,4} {5}
    }
}
```

### 带权并查集（维护倍率，用于 `a / b = v`）

```java
class WeightedUF {
    private final int[] parent;
    private final double[] weight;   // weight[x] = x / parent[x]

    WeightedUF(int n) {
        parent = new int[n];
        weight = new double[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            weight[i] = 1.0;
        }
    }

    /** 返回根，同时把 weight[x] 换算成 "x / root" */
    int find(int x) {
        if (parent[x] != x) {
            int root = find(parent[x]);
            weight[x] *= weight[parent[x]];   // 先乘再改父亲，顺序不能反
            parent[x] = root;
        }
        return parent[x];
    }

    /** 建立 a / b = v */
    void union(int a, int b, double v) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return;
        parent[ra] = rb;
        weight[ra] = v * weight[b] / weight[a];
    }

    /** 查询 a / b，不连通返回 -1.0 */
    double ratio(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra != rb) return -1.0;
        return weight[a] / weight[b];
    }
}
```

### 种类并查集（扩展域，用于"同类/不同类"判定）

```java
// n 个点，每个点拆成 x 与 x+n 两个身份，表示"与 x 同类"和"与 x 不同类"
// union(a, b)        -> a、b 同类
// union(a, b + n)    -> a、b 不同类
// 判定矛盾：a 与 b 既被要求同类又被要求不同类，即 find(a) == find(b + n)
```

## 类比记忆

把并查集想成**帮派认老大**：

- 每个帮派只有一个话事人（根），其余人都通过"我认识谁"往上指。
- **查**：问"你老大是谁"，对方答"我老大是三楼的老王"，你再去问老王，直到问到一个说"我就是老大"的人为止。这一路问下来，你顺便把沿途所有人的"引荐关系"改成直接认老大 —— 这就是**路径压缩**。
- **合**：两个帮派要合并，不能把小弟互相认作老大，必须让**两个老大**坐下来谈，把其中一个老大收编到另一个手下。哪个当老大？**人少的帮派并入人多的** —— 这就是**按大小合并**。
- 合并完，帮派总数减一 —— 这就是**连通分量计数**。
- 但这套规矩有个硬限制：**只进不出**。有人退帮（删边），账就记不清了，所以得整场戏拍完再倒着放（离线 + 时间倒流）。

## 经典题型

| 题目                       | 考点                                         |
|----------------------------|----------------------------------------------|
| LC 547 省份数量            | 基础并查集，统计连通分量                     |
| LC 684 冗余连接            | 加边时发现两端已连通，这条边就是答案         |
| LC 685 冗余连接 II         | 有向图版本，需结合入度判断                   |
| LC 721 账户合并            | 字符串 → 编号，邮箱作为合并媒介              |
| LC 1202 交换字符串中的元素 | 连通块内字符可任意置换 → 组内升序重排        |
| LC 990 等式方程的可满足性  | 先合并所有 `==`，再检查所有 `!=`             |
| LC 399 除法求值            | 带权并查集，`weight` 存倍率                  |
| LC 128 最长连续序列        | 合并相邻值，用 `size` 直接取最大块           |
| LC 803 打砖块              | 离线 + 时间倒流，把删除转成添加              |
| LC 765 情侣牵手            | 并查集数连通块，答案 = 座位对数 N − 连通块数 |

## 原文对话

本文为主动整理的知识笔记，无原始对话。相关实战题目见「经典题型」中的 LC 1202。
