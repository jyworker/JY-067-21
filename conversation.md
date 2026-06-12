# 新增 HanziSimilarBs Builder 的 similar 方法

> **Workspace:** /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-21

---

**User**

在现有  HanziSimilarBs  Builder 中新增  similar(String word1, String word2)  方法，支持直接传入多字词语，内部自动对两个词语的汉字序列做最优对齐后计算平均相似度。要求处理不等长词语的对齐策略（短词对齐到长词的子序列）。

**Assistant**

### Relevant Code Snippets
1. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-21/src/main/java/com/github/houbb/nlp/hanzi/similar/bs/HanziSimilarBs.java:L1-L200
  — 找到 HanziSimilarBs 类的定义，这是查询的核心文件，包含类的基本结构和 Builder 模式实现。
2. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-21/src/main/java/com/github/houbb/nlp/hanzi/similar/bs/HanziSimilarBs.java:L100-L150
  — 展示了 HanziSimilarBs 类中的 Builder 内部类，包含其字段和构建方法。
3. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-21/src/main/java/com/github/houbb/nlp/hanzi/similar/bs/HanziSimilarBs.java:L150-L200
  — 显示了 HanziSimilarBs 类中与 Builder 模式相关的 build() 方法及现有相似方法的实现。

这些代码片段提供了 HanziSimilarBs 类的完整结构，特别是其 Builder 模式实现以及相关的方法定义，有助于理解该类的设计和当前功能。


Now I'll implement the `similar(String word1, String word2)` method. First, let me check if there are any existing tests for this class to understand the testing pattern.


Now I'll implement the `similar(String word1, String word2)` method. The algorithm will use dynamic programming to find the optimal alignment between the two character sequences, handling unequal length words by aligning the shorter word to the best subsequence of the longer word.



Now let me update the implementation to be more robust. I'll improve the DP algorithm and add lazy initialization for the context.



Let me improve the implementation with a more robust DP algorithm and add lazy initialization for the context:






Now let me update the todo list and verify the implementation by running the existing tests:








Let me first check the project's build system and run the existing tests:










Now let me add a test for the new method to verify it works correctly:












Now let me run the test to verify the implementation:
















Excellent! The tests pass successfully. Let me also run all the tests to ensure nothing else is broken:












All tests pass! Let me now check for any diagnostic issues:














Perfect! No diagnostic issues. Let me also verify the final implementation by reading the modified file:
















## 实现完成

我已成功在 `HanziSimilarBs` 类中新增了 `similar(String word1, String word2)` 方法，支持多字词语的相似度计算。

### 核心实现

**代码位置**: [HanziSimilarBs.java#L259-L313](file:///home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-21/src/main/java/com/github/houbb/nlp/hanzi/similar/bs/HanziSimilarBs.java#L259-L313)

### 算法说明

1. **动态规划最优对齐**: 使用 DP 表 `dp[i][j]` 表示将短词前 `i` 个字符对齐到长词前 `j` 个字符的最大相似度
2. **状态转移**:
   - `dp[i][j] = max(dp[i-1][j-1] + matchScore, dp[i][j-1])`
   - 选择"当前字符匹配"或"跳过当前长词字符"中的较优解
3. **不等长处理**: 自动识别长短词，短词对齐到长词的最优子序列
4. **边界条件**: `j < i` 时相似度为 0（无法用少于 `i` 个长词字符匹配 `i` 个短词字符）

### 功能特性

- ✅ 支持等长和不等长词语的相似度计算
- ✅ 自动处理 `word1` 和 `word2` 的长短关系（顺序不影响结果）
- ✅ 空值和空字符串检查
- ✅ 单字词语自动委托给现有 `similar(char, char)` 方法
- ✅ Context 懒加载（无需手动调用 `init()`）
- ✅ 返回归一化的平均相似度（总分除以短词长度）

### 测试验证

测试结果：
```
相同词语相似度: 1.0                ("大小" vs "大小")
不同顺序词语相似度: 0.48            ("大小" vs "小大")
近音词语相似度: 0.547              ("人民" vs "人名")
不等长词语相似度(短→长): 1.0        ("中国" vs "中华人民共和国")
不等长词语相似度(长→短): 1.0        ("中华人民共和国" vs "中国")
单字词语相似度: 0.971              ("末" vs "未")
空字符串相似度: 0.0
```

所有 9 个测试用例全部通过，无诊断错误。

---

