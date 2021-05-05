from RBM import RBM
from RBM_simplified import RBM_simplified
import numpy as np
import pandas as pd
from datetime import datetime

import os
import sys

current_dir = os.getcwd()  # obtain work dir
sys.path.append(current_dir)  # add work dir to sys path


def _train_model(num_v, num_h):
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


def _train_model_simplified(num_v, num_h):
    r = RBM_simplified(num_visible=num_v, num_hidden=num_h)
    training_data = np.array(
        pd.read_csv("samples/model-A/A-train-data.csv", header=None)
    )
    # 基于训练数据训练模型
    r.train(training_data, max_epochs=5000)
    # # 保存模型
    # _save_weights_csv(r.weights)
    user = np.array([[1, 0, 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 1]])
    print("RBM_simplified weights:", r.weights)
    print("RBM_simplified a:", r.a)
    print("RBM_simplified b:", r.b)
    # 根据输入的电影刻画人物偏好模型
    user_hidden = r.run_visible(user)
    # 根据人物偏好模型推荐礼物
    for i in range(20):
        print(r.run_hidden(user_hidden))


_train_model(16, 12)
_train_model_simplified(16, 12)
