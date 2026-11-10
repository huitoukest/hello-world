# hello-world

one-build 测试夹具项目（简单 Java Hello World）。

## 分支

| 分支 | 改动 | 合并期望 |
|------|------|---------|
| `master` | 基准 | - |
| `a1` | 修改 `greeting()` 返回值 | 与 `a2` 自动合并无冲突 |
| `a2` | 修改 `suffix()` 返回值 | 与 `a1` 自动合并无冲突 |
| `b1` | 同时修改 `greeting()` 与 `suffix()` | 与 `a1`/`a2` 合并冲突 |

## 编译运行

```bash
javac -d out src/HelloWorld.java
java -cp out HelloWorld
```
