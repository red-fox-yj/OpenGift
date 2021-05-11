"""
Descripttion: 消息分发
version: 
Author: red-fox-yj
Date: 2021-04-08 09:33:46
LastEditTime: 2021-05-11 14:10:57
filename: distribution.py
"""
import ast
from register import _register
from modify import _modify
from forget import _forget
from validation import _send_mail, _save_redis
from starlette.responses import FileResponse


def _distribute(response: str):
    """分发消息"""
    # 去除字符串里面的换行符
    response = list(response)
    while "\n" in response:
        response.remove("\n")
    response = "".join(response)
    # 字符串转json
    response = ast.literal_eval(response)
    if response["type"] == "verification":
        # 验证邮箱
        validation, temp = _send_mail("red_fox_yj@163.com", response["email"])
        _save_redis(response["email"], validation)
        result = {"type": "verification", "response": temp}
    elif response["type"] == "register":
        # 注册账户
        result = {"type": "register", "response": _register(response)}
    elif response["type"] == "forget":
        # 忘记密码
        result = {"type": "forget", "response": _forget(response)}
    elif response["type"] == "modify":
        # 修改用户名密码
        result = {"type": "modify", "response": _modify(response)}
    elif response["type"] == "update":
        # 更新模型参数
        result = {
            "type": "update",
            "response": FileResponse("./test.py", filename="test.py"),
        }
    else:
        # 无意义
        result = {"type": "meaningless", "response": "null"}
    return result
