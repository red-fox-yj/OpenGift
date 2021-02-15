# 礼物挑选系统算法说明

## 一.概述

模型A：根据用户送礼习惯来进行礼物推荐的模型（两层神经网络“限制玻尔兹曼机”来做推荐算法）；
模型B：根据用户对礼物接受者的人物刻画来进行礼物推荐的模型（BP神经网络）。

## 二.模型介绍

### 1.模型A

![img](https://raw.githubusercontent.com/red-fox-yj/MarkDownPic/master/typora/20210215094606.png)

可见单元：礼物类别表。

隐藏单元：只关心个数。

模型算法解析：[链接](https://github.com/red-fox-yj/RBM-for-movie-recommendation/blob/master/docs/%E5%8F%97%E9%99%90%E7%8E%BB%E5%B0%94%E5%85%B9%E6%9B%BC%E6%9C%BA%E8%AF%A6%E8%A7%A3%EF%BC%88RBM%EF%BC%89%E8%AF%A6%E8%A7%A3.md)

### 2.模型B

![img](https://raw.githubusercontent.com/red-fox-yj/MarkDownPic/master/typora/20210215094331.png)

输入层神经元：若干影响礼物喜好的因素；

隐藏层神经元：只关心个数。

输出层神经元：礼物类别表。



**注：图片来自于CSDN，侵删。**
