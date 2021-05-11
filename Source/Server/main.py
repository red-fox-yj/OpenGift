"""
Descripttion: API接口
version: 
Author: red-fox-yj
Date: 2021-04-08 09:33:46
LastEditTime: 2021-05-11 14:05:44
filename: main.py
"""
from fastapi import FastAPI, WebSocket
from fastapi.responses import HTMLResponse
import uvicorn
from distribution import _distribute
from starlette.responses import FileResponse

app = FastAPI()


@app.get("/")
async def get():
    return HTMLResponse("welcome")


@app.websocket("/wss")
async def websocket_endpoint(websocket: WebSocket):
    await websocket.accept()
    while True:
        data = await websocket.receive()
        print(data)
        await websocket.send_json(_distribute(data["text"]))


@app.get("/model_params")
def file():
    return FileResponse("./params.json", filename="params.json")


# 程序入口
uvicorn.run(app, host="0.0.0.0", port=8001)
