import numpy as np
from datetime import datetime

import numpy as np
import pandas as pd

import os
import sys

current_dir = os.getcwd()  # obtain work dir
sys.path.append(current_dir)  # add work dir to sys path

from utils.data import _generate_data, _read_csv
from training.rbm import RBM
from constant import like_list


def _character(expect_gifts: list, r: RBM):
    """刻画人物形象"""
    user = np.array([expect_gifts])
    return list(r.run_visible(user)[0])


def _read_model(model_path: str):
    """读取模型"""
    model = np.loadtxt(open(model_path, "rb"), delimiter=",", skiprows=0)
    return model


def _imagine_characters(model_path: str, num_v: int, num_h: int):
    """刻画人物形象"""
    r = RBM(num_visible=num_v, num_hidden=num_h)
    r.weights = _read_model(model_path)
    training_data = _generate_data(_read_csv("samples\\青年组礼物喜好度调查.csv", "您希望收到的礼物（多选）"))
    temp = []
    for item in training_data:
        temp.append(_character(item, r))
    now = datetime.now().strftime("%Y%m%d%H%M%S")
    np.savetxt(
        "characters/imagine/" + now + "-imagine.csv", np.array(temp), delimiter=","
    )
    print("Done!")


# _characters("D:\py\OpenGift\models\csv\\20210209201106.csv", 16, 13)


def _real_characters(filepath: str):
    """真实人物形象"""
    csv_data = pd.read_csv(filepath, encoding="GB18030")  # 读取训练数据
    characters = []
    # 生成初始数据
    for i in range(len(csv_data)):
        characters.append([0] * 13)
    for j in range(len(csv_data["您的性别"])):
        if csv_data["您的性别"][j] == "男":
            characters[j][0] = 1
        else:
            characters[j][1] = 1
    for k in range(len(csv_data["您的爱好（多选）"])):
        temp = csv_data["您的爱好（多选）"][k].split("┋")
        for item in temp:
            characters[k][like_list[item]] = 1
    now = datetime.now().strftime("%Y%m%d%H%M%S")
    np.savetxt(
        "characters/real/" + now + "-real.csv", np.array(characters), delimiter=","
    )
    print("Done!")


_real_characters("D:\py\OpenGift\samples\青年组礼物喜好度调查.csv")
_imagine_characters("D:\py\OpenGift\models\csv\\20210209201106.csv", 16, 13)