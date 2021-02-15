# from rbm import RBM
# import numpy as np
# import pandas as pd
# from datetime import datetime

# import os
# import sys

# current_dir = os.getcwd()  # obtain work dir
# sys.path.append(current_dir)  # add work dir to sys path

# from utils import _generate_data, _read_csv
# from constant import gift_list, boy, girl, me


# def _get_gift(index):
#     """返回礼物字串"""
#     gifts = []
#     temp_index = list(index[0])
#     for i in range(len(temp_index)):
#         if temp_index[i] == 1:
#             gifts.append(gift_list[i])
#     return gifts


# def _save_weights_xlsx(weights: np.ndarray):
#     """保存权重到xlsx表格"""
#     # 准备数据
#     data_df = pd.DataFrame((weights))  # 关键1，将ndarray格式转换为DataFrame
#     # 更改表的索引
#     data_df.index = [
#         "偏置单元",
#         "洗护",
#         "手机",
#         "美妆",
#         "男装",
#         "女装",
#         "运动",
#         "数码",
#         "母婴",
#         "电器",
#         "食品",
#         "箱包",
#         "鞋靴",
#         "饰品",
#         "车品",
#         "保健",
#         "生鲜",
#     ]
#     # 将文件写入excel表格中
#     now = datetime.now().strftime("%Y%m%d%H%M%S")
#     writer = pd.ExcelWriter("models/xlsx/" + now + ".xlsx")  # 关键2，创建名称为hhh的excel表格
#     data_df.to_excel(
#         writer, "page_1", float_format="%.5f"
#     )  # 关键3，float_format 控制精度，将data_df写到hhh表格的第一页中。若多个文件，可以在page_2中写入
#     writer.save()  # 关键4


# def _save_weights_csv(weights: np.ndarray):
#     """保存权重到csv表格"""
#     now = datetime.now().strftime("%Y%m%d%H%M%S")
#     np.savetxt("models/csv/" + now + ".csv", weights, delimiter=",")


# def _train_model(num_v, num_h):
#     r = RBM(num_visible=num_v, num_hidden=num_h)
#     training_data = np.array(
#         _generate_data(_read_csv("samples\\青年组礼物喜好度调查.csv", "您希望收到的礼物（多选）"))
#     )
#     # 基于训练数据训练模型
#     r.train(training_data, max_epochs=5000)
#     # 保存模型
#     _save_weights_xlsx(r.weights)
#     _save_weights_csv(r.weights)
#     user = np.array(girl)
#     print(type(r.weights))
#     # 根据输入的电影刻画人物偏好模型
#     user_hidden = r.run_visible(user)
#     # 根据人物偏好模型推荐电影
#     for i in range(20):
#         print(_get_gift(r.run_hidden(user_hidden)))
