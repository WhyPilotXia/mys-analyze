# 完整复刻插件新登录链路: 建码 -> 扫码确认 -> exchange 换 cookie_token/ltoken
import asyncio
import hashlib
import json
import secrets
import string
import time

import httpx
import qrcode

URL_CREATE = "https://passport-api.mihoyo.com/account/ma-cn-passport/app/createQRLogin"
URL_QUERY = "https://passport-api.mihoyo.com/account/ma-cn-passport/app/queryQRLoginStatus"
URL_EXCHANGE = "https://passport-api.mihoyo.com/account/ma-cn-session/app/exchange"
SALT_PROD = "JwYDpKvLj6MrMqqYU6jTKF17KNO2PXoS"
APP_HEADERS = {
    "User-Agent": "HYPContainer/1.3.3.182",
    "x-rpc-app_id": "ddxf5dufpuyo",
    "x-rpc-client_type": "3",
    "x-rpc-device_id": "a1b2c3d4e5f60718",
    "Content-Type": "application/json",
}


def rand(n, alpha=string.ascii_letters + string.digits):
    return "".join(secrets.choice(alpha) for _ in range(n))


def ds(body="", q=""):
    t = str(int(time.time()))
    r = rand(6, string.ascii_lowercase + string.digits)
    h = hashlib.md5(f"salt={SALT_PROD}&t={t}&r={r}&b={body}&q={q}".encode()).hexdigest()
    return f"{t},{r},{h}"


def exchange_headers(body):
    return {
        "User-Agent": "Hyperion/550 CFNetwork/3860.500.112 Darwin/25.4.0",
        "x-rpc-app_id": "bll8iq97cem8",
        "x-rpc-client_type": "2",
        "x-rpc-device_id": "a1b2c3d4e5f60718",
        "x-rpc-device_fp": rand(13).lower(),
        "x-rpc-device_name": "iPhone",
        "x-rpc-device_model": "iPhone10,2",
        "x-rpc-sys_version": "18.4",
        "x-rpc-game_biz": "bbs_cn",
        "x-rpc-app_version": "2.104.0",
        "x-rpc-sdk_version": "2.44.0",
        "x-rpc-account_version": "2.44.0",
        "x-rpc-lifecycle_id": rand(10).lower(),
        "DS": ds(body),
        "Content-Type": "application/json",
        "Accept": "application/json",
    }


async def exchange(client, stoken, mid, dst, label):
    payload = {"dst_token_type": dst,
               "src_token": {"token": stoken, "token_type": 1}, "mid": mid}
    body = json.dumps(payload, separators=(",", ":"), ensure_ascii=False)
    res = await client.post(URL_EXCHANGE, content=body, headers=exchange_headers(body))
    j = res.json()
    token = ((j.get("data") or {}).get("token") or {}).get("token")
    print(f"[{label}] retcode={j.get('retcode')} msg={j.get('message')!r} "
          f"token={token[:20] + '...' if token else None}", flush=True)
    return token


async def main():
    async with httpx.AsyncClient(timeout=30) as client:
        res = await client.post(URL_CREATE, content="{}", headers=APP_HEADERS)
        data = res.json()["data"]
        qrcode.make(data["url"]).save(
            r"C:\Users\LHC\Documents\Trae-CN\temp_20261212_01\.work\test_qr.png")
        print("二维码已生成 test_qr.png，请用米游社 App 扫码并确认", flush=True)
        ticket = data["ticket"]
        body = json.dumps({"ticket": ticket}, separators=(",", ":"))
        for _ in range(150):
            await asyncio.sleep(2)
            res = await client.post(URL_QUERY, content=body, headers=APP_HEADERS)
            result = res.json()
            status = (result.get("data") or {}).get("status")
            print(f"status={status} retcode={result.get('retcode')}", flush=True)
            if status == "Confirmed":
                d = result["data"]
                ui = d.get("user_info") or {}
                token = (d.get("tokens") or [{}])[0].get("token")
                uid, mid = ui.get("aid"), ui.get("mid")
                print(f"stoken={token[:16]}... uid={uid} mid={mid}", flush=True)
                ct = await exchange(client, token, mid, 4, "cookie_token")
                lt = await exchange(client, token, mid, 2, "ltoken")
                if ct and lt:
                    print("=== 全链路成功: stoken + cookie_token + ltoken 均获取 ===", flush=True)
                return
            if status in (None, "Expired"):
                print("二维码已失效", flush=True)
                return


asyncio.run(main())
