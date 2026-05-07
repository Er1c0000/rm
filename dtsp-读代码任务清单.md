# dtsp 读代码任务清单

按优先级排列，**读完一个打一个勾**。

---

## 第一优先级：微服务迁移

- [ ] **Q1：迁移前后，代码结构发生了什么变化？**
  - 看 dt169 模块的整体包结构 vs 旧单体 dtsp 的包结构
  - 关注：包名、模块名、启动类、配置文件（Nacos）的差异

- [ ] **Q2：两套 Controller 具体怎么组织的？**
  - 找对内 CRUD 接口（如 `CarController`、`DtSchoolController`）和对外接口（如给计时平台的 `SchoolController`、`CarController`）
  - 看路由路径怎么区分的、在同一包还是分包

- [ ] **Q3：FeignClient 怎么调用的？**
  - 找 dt169 中对外暴露的 Feign 接口
  - 找调用方如何使用 `@FeignClient` 声明远程调用
  - 关注：请求路径、参数传递、熔断/降级配置（如果有）

- [ ] **Q4：对外接口和对内接口的权限差异**
  - 对比两套 Controller 的注解差异（`@PermitAll` vs 权限注解）
  - 对外接口为什么不需要登录鉴权

---

## 第二优先级：部标接口对接

- [ ] **Q5：备案和修改怎么合并成一个接口的？**
  - 找相关 Controller 中对应的接口
  - 看代码如何判断是第一次备案（生成统一编号返回）还是修改（填充统一编号）

- [ ] **Q6：数据库字段怎么修正的？**
  - 关注修改过的字段映射（name→schoolname、cerbase64→cert 等）
  - DO / VO / Mapper XML 中对应的修改

---

## 第三优先级：电子教学日志 & MQ 审核

- [ ] **Q7：电子教学日志查询接口**
  - `DtTeachRecorddtlServiceImpl` 中的列表查询、明细查询
  - 返回了哪些字段？分几个层级展示？

- [ ] **Q8：RabbitMQ 全链路**
  - 队列名是什么？（`TEACH_RECORD_QUEUE`？）
  - 消息体结构长什么样？
  - 谁生产消息（计时平台对接层）、谁消费消息（`TeachRecordValidityHandler` / `ClassRecorHandler`）

- [ ] **Q9：学时审核规则实现**
  - 人脸比对：`PlatTimeCheckPhotoRuleHandler.java`
  - 科目二区域校验：`Subject2InAreaRuleHandler.java`
  - 科目三区域校验：`Subject3InAreaRuleHandler.java`
  - 每个规则返回什么结果？规则之间是什么关系（串行/并行）？

- [ ] **Q10：审核结果通知**
  - 审核通过/不通过后怎么通知计时平台的？
  - `ClassRecorddtlNotifyService.java` / `NotifyClassRecordDtlVo.java`
