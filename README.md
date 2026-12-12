# 米游社 App 登录流程分析

针对米游社（miHoYo BBS）App 的登录链路逆向分析记录，以及新版本 APK 的复用分析方法。

## 目录结构

| 路径 | 说明 |
|---|---|
| `米游社.apk` | 分析对象（2026-12 版本） |
| `jadx/` | jadx 反编译工具（不入库，需自行下载，见下） |

> **工具准备**：下载 [jadx 1.5.3](https://github.com/skylot/jadx/releases/download/v1.5.3/jadx-1.5.3.zip)
> （发布页：https://github.com/skylot/jadx/releases/tag/v1.5.3 ），解压为本目录下的 `jadx/`，
> 入口 `jadx/bin/jadx.bat`，需 Java 17+。版本请保持 1.5.3 以保证反编译结果可对照。
| `jadx-out-dex5/` | 登录相关 `classes5.dex` 的反编译输出（账号 SDK 全部源码） |
| `dex5-strings.txt` | classes5.dex 中提取的登录相关字符串索引 |
| `scripts/find_dex.ps1` | 在各 classesN.dex 中定位关键字符串，找出目标 dex |
| `scripts/dex_strings.ps1` | 从 dex 提取含关键字的字符串（简易 strings） |
| `scripts/test_full_chain.py` | 登录全链路实测脚本（建码→扫码→确认→exchange 换凭证） |

## 当前登录流程（2026-12 版本）

### V2 现行链路（App 正在使用）

```
1. POST https://passport-api.mihoyo.com/account/ma-cn-passport/app/createQRLogin
   头: User-Agent: HYPContainer/1.3.3.182, x-rpc-app_id: ddxf5dufpuyo, x-rpc-client_type: 3
   体: {}
   返: { url(二维码链接, token_types=1), ticket }

2. POST .../app/queryQRLoginStatus   （轮询，体: {"ticket": "..."}）
   状态: Created → Scanned → Confirmed
   Confirmed 后 tokens[0] = { token_type: 1, token: v2_... (stoken) }
   user_info = { aid, mid }
   ⚠️ 不下发 Set-Cookie，只给 stoken

3. POST https://passport-api.mihoyo.com/account/ma-cn-session/app/exchange  ← 关键！
   体: {"dst_token_type": 4, "src_token": {"token": <stoken>, "token_type": 1}, "mid": <mid>}
   头: DS(见下) + App 标准头(见下)
   dst_token_type: 4=cookie_token, 2=ltoken（各调一次）
   返: data.token.token = v2_... (cookie_token_v2 / ltoken_v2)
```

TokenType 枚举（见 `jadx-out-dex5/.../sdk/constant/TokenType.java`）：
`STOKEN=1, LTOKEN=2, COOKIE_TOKEN=4, LOGIN_TICKET=8, GAME_TOKEN=16`

**DS 签名**（RequestUtils.createSign，SALT_PROD = `JwYDpKvLj6MrMqqYU6jTKF17KNO2PXoS`）：
```
t = 秒级时间戳, r = 6位随机字母数字
DS = "{t},{r},md5(salt={SALT}&t={t}&r={r}&b={body原文}&q=)"
```
注意 `b=` 是**请求体原文**（GET 或空体时为空串），签名体必须与发送体逐字节一致。

**App 标准请求头**（RequestUtils.getHeader，全部都要）：
```
User-Agent: Hyperion/550 CFNetwork/3860.500.112 Darwin/25.4.0
x-rpc-app_id: bll8iq97cem8        # 米游社主 App
x-rpc-client_type: 2
x-rpc-device_id / x-rpc-device_fp / x-rpc-device_name / x-rpc-device_model
x-rpc-sys_version / x-rpc-game_biz: bbs_cn / x-rpc-app_version: 2.104.0
x-rpc-sdk_version: 2.44.0         # 写死
x-rpc-account_version: 2.44.0     # 写死，缺了会被风控
x-rpc-lifecycle_id: 随机串         # 写死会缺，建议生成
x-rpc-device_fp: 真实指纹          # POST public-data-api.mihoyo.com/device-fp/api/getFp 获取（app_name=account_cn, platform=5）
```

### V1 遗留链路（已失效，勿用）

App 源码中保留为 `*V1` 兜底方法，服务端已拒绝：
- `GET account/auth/api/getCookieAccountInfoBySToken` → **-464**「请使用最新版本产品」
- `GET account/auth/api/getLTokenBySToken` → **1002**「系统请求失败」
- 实测换 client_type(1/2/4)、加 DS、加真实 device_fp 均无效

### 官网 Web 扫码链路（另一套，备用）

```
POST https://passport-api.miyoushe.com/account/ma-cn-passport/web/createQRLogin   (client_type: 4)
POST .../web/queryQRLoginStatus
```
确认后 **tokens 为空**，凭证直接由 **Set-Cookie** 下发：`cookie_token_v2 / ltoken_v2 / account_mid_v2 / account_id_v2`。
**没有 stoken**。之后 BBS 接口只带 v2 系列 cookie（参考 `miyoushe.saz` 抓包，已删除可重新抓取）。

### 凭证用途

- 插件业务接口（签到/米游币/便笺）只需 `cookie_token`(+v2 名) + `mid` + `uid`
- BBS 请求同时携带新旧两种 cookie 名即可：`cookie_token` 与 `cookie_token_v2`（值相同）
- 已实测：`getGameRecordCard`、`dailyNote`（原神便笺）接受 v2 凭证

## 新版本 APK 分析方法（复用流程）

1. **定位登录代码所在 dex**
   APK 改名 zip 解压，运行：
   ```powershell
   powershell -File scripts/find_dex.ps1   # 改脚本里的目录和关键字
   ```
   关键字建议：`ma-cn-passport`、`exchange`、`BySToken`、`loginByPassword`、`token_types`。
   登录 SDK 包名固定为 `com.mihoyo.platform.account.sdk`。

2. **反编译目标 dex**（不必全量反编译 130MB APK）
   ```powershell
   jadx\bin\jadx.bat -d jadx-out-dexN --no-res --no-imports -j 8 apk-unzipped\classesN.dex
   ```

3. **先看字符串地图**：`scripts/dex_strings.ps1` 提取关键字字符串，
   快速确认端点路径、类名、错误码文案是否变化。

4. **重点阅读**（按此顺序最快）：
   - `sdk/login/LoginApiService.java` — Retrofit 接口，所有端点/方法/参数注解
   - `sdk/network/RequestUtils.java` — DS 签名算法 + 标准请求头 + SALT
   - `sdk/login/LoginManager.java` — 各 login/refresh 方法，看**主链路调哪个接口**（V2 后缀、日志事件名如 `cookie_token_refresh_V2` 是线索）
   - `sdk/constant/TokenType.java` — token_type 枚举
   - `sdk/PorteInfo.java` — app_id / client_type / app_version 来源

5. **实测验证**：改 `scripts/test_full_chain.py` 的端点/参数跑真实扫码，
   确认 retcode=0 且能拿到全套凭证。

### 变化信号（判断服务端是否改版）

- `-464 请使用最新版本产品` → 接口/版本被废弃，去 SDK 找新版替代端点（通常带 V2 日志事件名）
- `1002 系统请求失败` → 同上，或请求头缺 `x-rpc-account_version`/`lifecycle_id`
- `tokens: []` 且 Set-Cookie 出现 v2 凭证 → 服务端改成 cookie 直发模式（web 链路现状）

## 备注

- craft-anything（storytold）评估过：无 Windows 预编译、APK 反编译依赖 JEB/apktool、无 SSL 去 pinning 能力，对本场景过重，已移除；jadx 足够。
- 抓包工具：Fiddler Classic（.saz），HTTPS 解密对**网页端**有效；App 本身有证书固定，未做去 pinning（本次通过网页端抓包 + 静态分析绕过了这个需求）。

## 图示

<img width="1280" height="2816" alt="c7053f61316ef4f8a023a971d26dd7f2_720" src="https://github.com/user-attachments/assets/3019b7e9-f0bf-442b-ac44-bd784b935935" />

<img width="1280" height="2816" alt="72ba5eb541b5c4358d1b5048f5197851_720" src="https://github.com/user-attachments/assets/dcf12a1b-ea06-46a5-a4ec-b643d32ada4c" />

<img width="563" height="375" alt="image" src="https://github.com/user-attachments/assets/6323588f-0fa8-4a39-9ba7-52dd55accce4" />



