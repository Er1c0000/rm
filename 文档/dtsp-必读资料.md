（1）参照xw“大象驾到”驾培计时平台；  
（2）参照长沙驾培监管平台；(长沙驾培监管系统的代码可以部分复用)  
（3）参照部标规范文档；



[https://rangming.feishu.cn/sync/BrAFdxBlHs4ETabACa7cSHiHnFd](https://rangming.feishu.cn/sync/BrAFdxBlHs4ETabACa7cSHiHnFd)  
xw“大象驾到”驾培5平台  
[https://jp5ops.yixc.com/#/](https://jp5ops.yixc.com/#/)

运营商账号：  
jlyys  
123456.

驾校账号  
jlydjx  
123456.



账号qkb  
密码：a123456.

xw“大象驾到”驾培3平台  
[http://zj.yixc.com/index.html](http://zj.yixc.com/index.html)  
lizy  
123456@aa

长沙驾培监管平台  
[http://118.253.151.24:5901/manager/login](http://118.253.151.24:5901/manager/login)  
admin，admin0123

旧系统长沙驾培监管平台（生产环境）  
[https://jspx.csjpzx.cn/manager/login](https://jspx.csjpzx.cn/manager/login)  
账号：admin  
密码：admin0123  
长沙驾培监管系统代码分析  
长沙驾培监管平台项目模块结构说明.xlsx  
有为视频系统  
[http://110.41.83.48:7000/#/](http://110.41.83.48:7000/#/)  
xwadmin Xwadmin123456  
系统使用手册：[https://docs.qq.com/doc/DYUVic0llUmJNQWxh](https://docs.qq.com/doc/DYUVic0llUmJNQWxh)

808端口 7007  
905端口 7006

```plain
    将视频播放页面嵌入到平台中，实现对接,通过修改车牌和通道实现播放车辆的切换
    实时视频：http://113.44.84.4:7010/player/index.html?plateNo=101900123001&channels=1,2,3
    参数含义：
    plateNo  使用终端号
    channels 通道号
    历史视频：http://113.44.84.4:7010/player/index.html?plateNo=101900463591&channels=1&btm=2022-12-27 14:00:00&etm=2022-12-27 14:10:00
    btm     表示视频起始时间
    etm     表示视频的结束时间
```

