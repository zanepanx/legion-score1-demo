# Legion Score DEV Boost — Spring Boot Demo

一个极简的 **REST + WebSocket** Java 示例，用来展示开发能力，提升 Legion 的 Developer 分数。

## 运行
```bash
# 需要 JDK 17 + Maven
mvn spring-boot:run
```

启动后：
- REST: `GET http://localhost:8080/api/hello?name=pan`
- WebSocket: 打开 `http://localhost:8080/ws.html`，输入任意文本点击 Send，会收到 `echo: ...`

## 目录
```
legion-score-demo/
  ├─ pom.xml
  └─ src
     ├─ main
     │  ├─ java/com/example/demo
     │  │  ├─ DemoApplication.java
     │  │  ├─ api/HelloController.java
     │  │  └─ ws/{WebSocketConfig, EchoHandler}.java
     │  └─ resources/static/ws.html
     └─ test (可选)
```

## 下一步可拓展
- 新增 `POST /api/task` 保存任务到内存
- 增加简单单元测试 (`spring-boot-starter-test`)
- 写一篇中英文 README，截图运行结果
- 在推特发贴分享仓库链接，配合 Legion 刷新分数
