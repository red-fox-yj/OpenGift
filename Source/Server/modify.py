import os
"""
Descripttion: 用户名密码修改消息的处理
version:
Author: red-fox-yj
Date: 2021-05-03 10:29:42
LastEditTime: 2021-05-11 14:07:22
filename: modify.py
"""
import redis
import pymysql
from utils import decrypt_string


def _modify(response):
    """用户名密码修改"""
    result = "用户名密码修改成功"
    r = redis.Redis(
        host="localhost", port=6379, decode_responses=True
    )  # host是redis主机，需要redis服务端和客户端都启动 redis默认端口是6379
    if r.get(response["email"]) is None:
        result = "邮箱验证超时"
    elif r.get(response["email"]) == decrypt_string(response["verification"]):
        result = _modify_db(response)
        if result == 1:
            result = "用户名密码修改成功"
        else:
            result = "数据库修改失败"
    elif r.get(response["email"]) != decrypt_string(response["verification"]):
        result = "验证码错误"
    return result


def _modify_db(response):
    """修改数据库里面的用户名密码"""
    param = {
        "host": os.environ.get("DB_HOST", "localhost"),
        "port": int(os.environ.get("DB_PORT", "3306")),
        "db": os.environ.get("DB_NAME", "opengift"),
        "user": os.environ["DB_USER"],
        "password": os.environ["DB_PASSWORD"],
        "charset": "utf8",
    }
    conn = pymysql.connect(**param)  # 连接对象
    cur = conn.cursor()  # 游标对象，采用默认的数据格式
    # SQL 修改语句
    sql = "update USER set password=%s,id=%s where email=%s"
    params = (
        decrypt_string(response["password"]),
        decrypt_string(response["id"]),
        response["email"],
    )
    # sql语句参数化，防止攻击！
    result = cur.execute(sql, params)
    # pymysql连接数据库默认开启事物，提交之前的操作，使生效！
    conn.commit()
    # 要及时关闭连接！
    cur.close()  # 关闭游标
    conn.close()  # 关闭连接
    return result
