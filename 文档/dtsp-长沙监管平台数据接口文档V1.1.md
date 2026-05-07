# 监管平台数据接口文档
## 1.数据获取接口
接口地址: /api/tocc/data

HTTP方法: POST

功能说明: 根据请求参数 `dataType` 类型执行不同的数据查询操作，并返回相应的分页结果。

### 1.1请求参数
请求体使用JSON格式作为输入参数，具体字段如下：

| 字段名 | 类型 | 必填 | 描述  |
| :--- | :--- | :--- | :--- |
| dataType | String | 是 | 数据类型，支持值：<br/>school-驾培培训机构列表<br/>coach-驾培教练列表<br/>region-驾培电子围栏<br/>car-驾培车辆列表<br/>student-驾培学员列表<br/>teachImg-培训过程照片列表 |
| startTime | String | 是 | 查询开始时间<br/>yyyy-MM-dd HH:mm:ss |
| endTime | String | 是 | 查询结束时间<br/>yyy-MM-dd HH:mm:ss |
| current | Int | 是 | 当前页码：1 |
| size | Int | 是 | 每页数据条数：100 |


请求报文：

{

    <font style="color:rgb(216,57,49);">"dataType"</font>: <font style="color:rgb(36,91,219);">"school"</font>,

    <font style="color:rgb(216,57,49);">"startTime"</font>: <font style="color:rgb(36,91,219);">"2024-10-10 08:00:00"</font>,

    <font style="color:rgb(216,57,49);">"endTime"</font>: <font style="color:rgb(36,91,219);">"2024-12-24 08:00:00"</font>,

    <font style="color:rgb(216,57,49);">"current"</font>: <font style="color:rgb(46,161,33);">1</font>,

    <font style="color:rgb(216,57,49);">"size"</font>: 100

}

### 1.2返回报文
| 字段名 | | 类型 | 必填 | 描述  |
| :--- | --- | :--- | :--- | :--- |
| errorcode | | String | 是 | 000000 表示成功 |
| message | | String | 是 | 返回信息 |
| data | | Json | 是 | 查询的数据结果 |
| | total | Int | 是 | 总的记录数 |
| | size | Int | 是 | 每页记录数 |
| | current | Int | 是 | 当前页码 |
| | pages | Int | 是 | 总页数 |
| | results | Array | 否 | 数据集 |


#### 1.2.1 驾培培训机构列表
| 字段名 | 类型 | 描述  |
| :--- | :--- | :--- |
| id | String | ID |
| inscode | String | 培训机构编号 |
| province | String | 省份代码 |
| city | Int | 城市代码 |
| district | Int | 所在区/县代码 |
| schoolname | String | 机构名称 |
| shortname | String | 机构简称 |
| introduce | String | 机构介绍  |
| licnum | String | 经营许可证编号 |
| licetime | String | 经营许可日期/YYYYMMDD |
| business | String | 营业执照号 |
| creditcode | String | 统一社会信用代码 |
| address | String | 培训机构地址 |
| location | String | 经纬度 |
| postcode | String | 邮政编码 |
| legal | String | 法人代表 |
| contact | String | 联系人 |
| phone | String | 联系电话 |
| busiscope | String | 经营范围/下列编码可多选，以英文逗号分隔： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P |
| busistatus | String | 经营状态/采用1位数字码，定义如下： 1:营业 2:停业 3:整改 4:停业整顿 5:歇业 6:注销 7=停训,8=停止招生 9:其他 |
| schoollevel | | 分类等级/1:一级 2:二级 3:三级 |
| coachnumber | | 教练员总数 |
| grasupvnum | | 考核员总数 |
| safmngnum | String | 安全员总数 |
| Tracarnumd | String | 教练车总数 |
| classroom | String | 教室总面积 |
| thclassroom | String | 理论教室面积 |
| praticefield | String | 教练场总面积 |
| reputationLevel | String | 信誉等级：0:-- 1:B 2:A 3:AA 4:AAA |
| reputationStatus | String | 信誉状态：<br/>0:不变 1:上升 2:下降 |
| syncStatus | Int | 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 |
| checkStatus | int | 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核  |
| blackStatus | int | 拉黑状态：0未拉黑 1已拉黑 |
| drivecode | String | 驾校代码（公安） |
| syncTime | String | 备案时间 |
| checkTime | String | 审核时间 |


#### 1.2.2驾培教练列表
| 字段名 | 类型 | 描述  |
| :--- | :--- | :--- |
| id | String | ID |
| inscode | String | 培训机构编号 |
| coachnum | String | 教练员编号 |
| schoolname | String | 机构名称 |
| insideMark | String | 内部唯一标识  |
| coachName | String | 姓名 |
| sex | int | 性别 1:男性;2:女性 |
| idcard | String | 身份证号 |
| mobile | String | 手机号码 |
| address | String | 联系地址 |
| photo | String | 教练员头像文件ID |
| photo1 | String | 转入转出证明文件id |
| photo2 | String | 驾驶证照片文件id |
| photo3 | String | 成功上传的留底备案图片文件ID |
| photo4 | String | 执教证证图片文件id |
| drilicenseprint | String | 行驶证文件照片文件ID |
| fingerprint | String | 指纹图片ID |
| drilicence | String | 驾驶证号 |
| fstdrilicdate | | 驾驶证初领日期 YYYYMMDD |
| occupationno | | 职业资格证号 |
| occupationlevel | | 职业资格等级 1:一级 2:二级 3:三级 4:四级 |
| teachingsubjects | String | 准教科目 |
| dripermitted | String | 准教车型 下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P |
| employstatus | String | 供职状态 0:在职 1:离职 |
| hiredate | String | 入职日期 YYYYMMDD  |
| leavedate | String | 离职日期 YYYYMMDD |
| reputationLevel | String | 信誉等级：0:-- 1:B 2:A 3:AA 4:AAA |
| reputationStatus | String | 信誉状态：<br/>0:不变 1:上升 2:下降 |
| syncStatus | Int | 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 |
| checkStatus | int | 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核  |
| blackStatus | int | 拉黑状态：0未拉黑 1已拉黑 |
| syncTime | String | 备案时间 |
| checkTime | String | 审核时间 |


#### 1.2.3驾培电子围栏列表
| 字段名 | 类型 | 描述  |
| :--- | :--- | :--- |
| id | String | ID |
| inscode | String | 培训机构编号 |
| schoolname | String | 机构名称 |
| seq | String | 教学区域编号<br/>计时平台顺序编号 |
| regionsName | String | 教学区域名称 |
| address | int | 教学区域地址 |
| area | String | 教学区域面积 单位:m2 |
| type | Int |  教学区域类型 1：第二部分； 2：第三部分 |
| vehicletype | String | 培训车型 下列编码可多选，以英文逗号分隔 A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P |
| polygon | String | 多边形坐标序列 经度1，纬度1；经度2，纬度2；经度3，纬度3； …… |
| totalvehnum | String | 可容纳车辆数 |
| curvehnum | String | 已投放车辆数 |
| siteType | int | 类型：1主训练场 2分训场 |
| sourceType | String | 信息来源 1:驾校,2:计时首次提交,3:计时 |
| commentScore | String | 综合评分 |
| syncStatus | Int | 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 |
| checkStatus | int | 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核  |
| syncTime | String | 备案时间 |
| checkTime | String | 审核时间 |


#### 1.2.4驾培车辆列表
| 字段名 | 类型 | 描述  |
| :--- | :--- | :--- |
| id | String | ID |
| inscode | String | 培训机构编号 |
| schoolname | String | 机构名称 |
| franum | String | 车架号 |
| engnum | String | 发动机号 |
| licnum | String | 车辆牌号 |
| platecolor | String | 车牌颜色 1:蓝色 2:黄色 3:黑色 4:白色 5:绿色 9:其他 |
| photo | Int | 教练车照片文件ID |
| photo1 | String | 转入转出证明照片文件ID |
| photo2 | String | 转入转出证明照片文件ID |
| drilicenseprint | String | 行驶证文件照片文件ID |
| manufacture | String | 生产厂家 |
| brand | String | 车辆品牌 |
| model | String | 车辆型号 |
| perdritype | String | 培训车型 下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P |
| buydate | String | 购买日期 YYYYMMDD |
| regionIds | String | 车辆所属场地id |
| syncStatus | String | 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案  |
| checkStatus | String | 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核 |
| sourceType | String | 信息来源 1:驾校,2:计时首次提交,3:计时 |
| isOut | int | 车辆进出场地状态 0：未知 1：在围栏内 2：在围栏外 |
| location | String | 车辆位置信息；经纬度 |
| isBehind | int | 车辆留守状态 0:已使用 1:留守中 |
| carStatus | int | 车辆状态：1-正常，0-报废 |
| syncTime | String | 备案时间 |
| checkTime | String | 审核时间 |


#### 1.2.5驾培学员列表
| 字段名 | 类型 | 描述  |
| :--- | :--- | :--- |
| id | String | ID |
| inscode | String | 培训机构编号 |
| schoolname | String | 机构名称 |
| stunum | String | 学员编号 |
| cardtype | int | 证件类型 1:身份证 2:护照 3:军官证 4:其他 |
| idcard | String | 证件号 |
| nationality | String | 国籍 |
| studentName | Int | 姓名 |
| sex | String | 性别 1:男性;2:女性  |
| phone | String | 手机号码 |
| address | String | 联系地址 |
| photo | String | 学员头像照片文件ID |
| photo1 | String | 准许文件照片文件ID |
| fingerprint | String | 指纹图片ID |
| busitype | int | 业务类型 0:初领 1:增领 9:其他 |
| drilicnum | String | 驾驶证号 |
| fstdrilicdate | String | 驾驶证初领日期 |
| perdritype | String | 原准驾车型 下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P |
| traintype | String | 培训车型 下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P |
| applydate | String | 报名时间 YYYYMMDD |
| totalStudyTime | int | 总培训学时 |
| nowStudyTime | int | 当前已完成的培训学时 |
| totalStudyKm | int | 总培训里程 |
| nowStudyKm | int | 当前已完成的培训里程 |
| type | int | 学员类型：1-首次学车学员 2-其他驾校转学学员 |
| status | int | 学员状态：1-正在学习，2-正在申请退学，3-正在申请转学中，4-已退学，5-已结业 |
| syncStatus | int | 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 |
| sourcesType | int | 学员来源：1-监管平台，2-计时平台 |
| syncTime | String | 备案时间 |


#### 1.2.6培训过程照片列表
| 字段名 | 类型 | 描述  |
| :--- | :--- | :--- |
| id | String | ID |
| subjectid | String | 阶段id |
| stunum | String | 学员编号 |
| classId | int | 课堂ID |
| inscode | String | 培训机构编号 |
| coachnum | Int | 教练员编号 |
| coachName | Int | 教练名称 |
| carnum | String | 教练车编号 |
| licnum | String | 车牌号码 |
| devnum | String | 计时终端编号 |
| platnum | String | 平台编号 |
| recnum | String | 电子教学日志编号 |
| classCode | String | 课程类型码<br/>1-实操 2-课堂教学 3-模拟器教学 4-远程教学 |
| traintype | String | 培训车型码 |
| partCode | String | 培训部分码  |
| projectCode | String | 培训项目码 |
| subjcode | String | 课程编码 |
| photo1 | String | 签到照片文件id |
| photo1Url | String | 照片URL |
| photo2 | String | 随机照片文件id |
| photo2Url | String | 照片URL |
| photo3 | String | 签退照片文件id |
| photo3Url | String | 照片URL |
| starttime | String | 培训开始时间 |
| endtime | String | 培训结束时间 |
| duration | int | 培训学时 单位：min |
| mileage | int | 培训里程 单位：km，非实操时为0 |
| avevelocity | int | 培训平均速度 单位：km/h，非实操时为0 |
| total | int | 总累计学时min |
| checkType | int | 监管审核类型 1：手动审核，2：自动审核，3：手动+自动 |
| isReport | int | 学时是否上报交管 1：是，0：否 |
| reasonid | String | 审核不合格原因 |
| reasondesc | String | 复审审核不合格原因 |


