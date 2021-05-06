import pandas as pd
import numpy as np

from .RBM import RBM
from .RBM_simplified import RBM_simplified
from utils.utils import save_model_params


def _train_RBM():
    num_v = 16
    num_h = 12
    r = RBM(num_visible=num_v, num_hidden=num_h)
    training_data = np.array(
        pd.read_csv("samples/model-A/A-train-data.csv", header=None)
    )
    # 基于训练数据训练模型
    r.train(training_data, max_epochs=5000)
    # # 保存模型
    # _save_weights_csv(r.weights)
    user = np.array([[1, 0, 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 1]])
    print("RBM weights:", r.weights)
    # 根据输入的电影刻画人物偏好模型
    user_hidden = r.run_visible(user)
    # 根据人物偏好模型推荐礼物
    for i in range(20):
        print(r.run_hidden(user_hidden))


def _train_RBM_simplified():
    num_v = 16
    num_h = 12
    r = RBM_simplified(num_visible=num_v, num_hidden=num_h)
    training_data = np.array(
        pd.read_csv("samples/model-A/A-train-data.csv", header=None)
    )
    # 基于训练数据训练模型
    r.train(training_data, max_epochs=5000)
    # 保存模型
    parameters = {"w": r.weights, "a": r.a, "b": r.b}
    # 矩阵转二维列表便于输出保存
    for item in parameters:
        parameters[item] = parameters[item].tolist()
    # 保存模型参数
    save_model_params(parameters, "models/model-A/")

    user = np.array([[1, 0, 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 1]])
    print("RBM_simplified weights:", r.weights)
    print("RBM_simplified a:", r.a)
    print("RBM_simplified b:", r.b)
    # 根据输入的电影刻画人物偏好模型
    user_hidden = r.run_visible(user)
    # 根据人物偏好模型推荐礼物
    for i in range(20):
        print(r.run_hidden(user_hidden))
    return parameters["w"], parameters["a"], parameters["b"]
