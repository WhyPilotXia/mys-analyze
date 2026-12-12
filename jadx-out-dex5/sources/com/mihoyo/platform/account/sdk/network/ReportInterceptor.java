package com.mihoyo.platform.account.sdk.network;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ReportInterceptor implements Q10.w {
    private final java.nio.charset.Charset utf8 = java.nio.charset.Charset.forName("UTF-8");

    @D60.l
    private final java.lang.String binaryTips = "binary content";

    private final boolean bodyEncoded(Q10.u uVar) {
        java.lang.String strI = uVar.i("Content-Encoding");
        return (strI == null || JA.K.c2(strI, y40.C1889e.s, true)) ? false : true;
    }

    private final boolean isPlaintext(k20.l lVar) {
        try {
            k20.l lVar2 = new k20.l();
            lVar.s(lVar2, 0L, lVar.size() < 64 ? lVar.size() : 64L);
            for (int i = 0; i < 16; i++) {
                if (lVar2.exhausted()) {
                    return true;
                }
                int utf8CodePoint = lVar2.readUtf8CodePoint();
                if (java.lang.Character.isISOControl(utf8CodePoint) && !java.lang.Character.isWhitespace(utf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (java.io.EOFException unused) {
            return false;
        }
    }

    private final boolean needReport(Q10.E e, Q10.G g, java.lang.Exception exc) {
        com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig;
        java.util.List<java.lang.Integer> disableStatusCode;
        java.util.List<java.lang.String> disabledModules;
        if (kotlin.jvm.internal.K.g("true", e.i("skip_report"))) {
            return false;
        }
        java.lang.String string = e.q().a0().toString();
        kotlin.jvm.internal.K.o(string, "request.url.toUrl().toString()");
        java.lang.Integer numValueOf = g != null ? java.lang.Integer.valueOf(g.R()) : null;
        if (JA.P.n3(string, "dataUpload", false, 2, (java.lang.Object) null)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.config.PorteBoxConfig porteBoxConfigObtain = com.mihoyo.platform.account.sdk.config.PorteBoxConfigManager.INSTANCE.obtain();
        if (porteBoxConfigObtain == null) {
            return true;
        }
        try {
            h5logConfig = porteBoxConfigObtain.getH5logConfig();
        } catch (java.lang.Exception e2) {
            e2.printStackTrace();
        }
        if (h5logConfig != null && h5logConfig.getDisabled()) {
            return false;
        }
        com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig2 = porteBoxConfigObtain.getH5logConfig();
        if (h5logConfig2 != null && (disabledModules = h5logConfig2.getDisabledModules()) != null && disabledModules.contains("network")) {
            return false;
        }
        com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig3 = porteBoxConfigObtain.getH5logConfig();
        java.util.List<java.lang.String> disabledUrlPaths = h5logConfig3 != null ? h5logConfig3.getDisabledUrlPaths() : null;
        java.util.List<java.lang.String> list = disabledUrlPaths;
        if (list != null && !list.isEmpty()) {
            java.util.Iterator<java.lang.String> it = disabledUrlPaths.iterator();
            while (it.hasNext()) {
                if (JA.P.n3(string, it.next(), false, 2, (java.lang.Object) null)) {
                    return false;
                }
            }
        }
        com.mihoyo.platform.account.sdk.config.H5logConfig h5logConfig4 = porteBoxConfigObtain.getH5logConfig();
        if (h5logConfig4 != null && (disableStatusCode = h5logConfig4.getDisableStatusCode()) != null) {
            if (Ny.S.Y1(disableStatusCode, numValueOf)) {
                return false;
            }
        }
        return true;
    }

    private final void reportNetworkAlarm(int i, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.Object obj, long j, long j2) {
        java.util.Map<java.lang.String, ? extends java.lang.Object> mapJ0 = Ny.o0.j0(new Ky.V[]{Ky.r0.a("tk_code", java.lang.Integer.valueOf(i)), Ky.r0.a("tk_message", str), Ky.r0.a("tk_request_id", str2), Ky.r0.a("network_url", str3), Ky.r0.a("network_status_code", str4), Ky.r0.a("network_error_code", str5), Ky.r0.a(com.mihoyo.platform.account.sdk.constant.KibanaAlarmKeys.KEY_REQUEST_PARAMS, str6), Ky.r0.a("network_data", obj), Ky.r0.a(com.mihoyo.platform.account.sdk.constant.KibanaAlarmKeys.KEY_SENT_REQUEST_TIMESTAMP, java.lang.String.valueOf(j)), Ky.r0.a(com.mihoyo.platform.account.sdk.constant.KibanaAlarmKeys.KEY_RECEIVE_RESPONSE_TIMESTAMP, java.lang.String.valueOf(j2))});
        callbackReport(mapJ0);
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("network", "ReportInterceptor", mapJ0);
    }

    public static /* synthetic */ void reportNetworkAlarm$default(com.mihoyo.platform.account.sdk.network.ReportInterceptor reportInterceptor, int i, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.Object obj, long j, long j2, int i2, java.lang.Object obj2) {
        if (obj2 != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportNetworkAlarm");
        }
        reportInterceptor.reportNetworkAlarm(i, str, str2, str3, str4, str5, str6, obj, (i2 & 256) != 0 ? -1L : j, (i2 & 512) != 0 ? -1L : j2);
    }

    private final java.lang.String requestBodyToString(Q10.E e) {
        try {
            if (kotlin.jvm.internal.K.g(e.m(), "GET")) {
                return "";
            }
            Q10.E eB = e.n().b();
            k20.l lVar = new k20.l();
            Q10.F f = eB.f();
            if (f != null) {
                f.writeTo(lVar);
            }
            return lVar.readUtf8();
        } catch (java.lang.Exception unused) {
            return "";
        }
    }

    public void callbackReport(@D60.l java.util.Map<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(map, "reportDataMap");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019d  */
    @D60.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Q10.G intercept(@D60.l Q10.w.a aVar) throws java.lang.Exception {
        java.lang.String str;
        Q10.E e;
        java.lang.String str2;
        java.lang.String str3;
        Q10.G g;
        java.lang.Object obj;
        Q10.G gProceed;
        java.lang.String str4;
        com.mihoyo.platform.account.sdk.constant.KibanaAlarmCode kibanaAlarmCode;
        java.lang.String str5;
        java.lang.Object obj2;
        java.lang.String str6;
        java.lang.Object obj3;
        java.lang.Object jSONObject;
        java.nio.charset.Charset charsetF;
        kotlin.jvm.internal.K.p(aVar, "chain");
        Q10.E eRequest = aVar.request();
        java.lang.String str7 = "";
        com.mihoyo.platform.account.sdk.network.NetworkErrCode networkErrCode = com.mihoyo.platform.account.sdk.network.NetworkErrCode.NO_ERROR;
        com.mihoyo.platform.account.sdk.constant.KibanaAlarmCode kibanaAlarmCode2 = com.mihoyo.platform.account.sdk.constant.KibanaAlarmCode.CODE_SUCCESS;
        try {
            gProceed = aVar.proceed(eRequest);
        } catch (java.lang.Exception e2) {
            e = e2;
            str = "request.url.toUrl().toString()";
            e = eRequest;
            str2 = "0";
            str3 = "";
        }
        if (!needReport(eRequest, gProceed, null)) {
            return gProceed;
        }
        java.lang.String string = eRequest.q().a0().toString();
        kotlin.jvm.internal.K.o(string, "request.url.toUrl().toString()");
        java.lang.String strValueOf = java.lang.String.valueOf(gProceed.R());
        try {
            int iR = gProceed.R();
            try {
                if (iR == 200) {
                    kibanaAlarmCode = kibanaAlarmCode2;
                } else {
                    kibanaAlarmCode = (400 > iR || iR >= 500) ? (500 > iR || iR >= 600) ? com.mihoyo.platform.account.sdk.constant.KibanaAlarmCode.CODE_NET_OTHER : com.mihoyo.platform.account.sdk.constant.KibanaAlarmCode.CODE_NET_5XX : com.mihoyo.platform.account.sdk.constant.KibanaAlarmCode.CODE_NET_4XX;
                }
                if (kibanaAlarmCode != kibanaAlarmCode2) {
                    str5 = "status_code:" + strValueOf + ",url:" + string;
                } else {
                    str5 = "";
                }
                java.util.Map mapU = gProceed.m0().u();
                java.lang.String strValueOf2 = mapU.containsKey("x-trace-id") ? java.lang.String.valueOf(mapU.get("x-trace-id")) : "";
                try {
                    Q10.H hZ = gProceed.z();
                    if (bodyEncoded(gProceed.m0()) || hZ == null) {
                        obj2 = null;
                    } else {
                        try {
                            k20.n nVarSource = hZ.source();
                            nVarSource.request(Long.MAX_VALUE);
                            k20.l buffer = nVarSource.getBuffer();
                            java.nio.charset.Charset charset = this.utf8;
                            kotlin.jvm.internal.K.o(charset, "utf8");
                            Q10.z zVarContentType = hZ.contentType();
                            if (zVarContentType != null && (charsetF = zVarContentType.f(this.utf8)) != null) {
                                charset = charsetF;
                            }
                            if (hZ.contentLength() == 0) {
                                jSONObject = null;
                            } else if (isPlaintext(buffer)) {
                                try {
                                    jSONObject = new org.json.JSONObject(buffer.d().readString(charset));
                                } catch (org.json.JSONException e3) {
                                    org.json.JSONObject jSONObject2 = new org.json.JSONObject();
                                    jSONObject2.put("json_error", e3.getMessage());
                                    jSONObject = jSONObject2;
                                }
                            } else {
                                jSONObject = this.binaryTips;
                            }
                            obj2 = jSONObject;
                        } catch (java.lang.Exception e4) {
                            e = e4;
                            str2 = strValueOf;
                            str = "request.url.toUrl().toString()";
                            str3 = strValueOf2;
                            g = null;
                            obj = null;
                            e = eRequest;
                            if (needReport(e, g, e)) {
                            }
                            throw e;
                        }
                    }
                    if (obj2 instanceof org.json.JSONObject) {
                        java.lang.String strOptString = ((org.json.JSONObject) obj2).optString("retcode");
                        if (android.text.TextUtils.isEmpty(strOptString) || kotlin.jvm.internal.K.g(strOptString, "0")) {
                            str7 = str5;
                        } else {
                            kibanaAlarmCode = com.mihoyo.platform.account.sdk.constant.KibanaAlarmCode.CODE_RESPONSE_ERROR;
                            if (strOptString != null) {
                                str7 = strOptString;
                            }
                        }
                        try {
                            str6 = strValueOf;
                            obj3 = obj2;
                            str = "request.url.toUrl().toString()";
                            e = eRequest;
                        } catch (java.lang.Exception e5) {
                            e = e5;
                            str6 = strValueOf;
                            obj3 = obj2;
                            str = "request.url.toUrl().toString()";
                            e = eRequest;
                        }
                        try {
                            reportNetworkAlarm(kibanaAlarmCode.getCode(), str7, strValueOf2, string, strValueOf, networkErrCode.getCode(), requestBodyToString(eRequest), java.lang.String.valueOf(obj2), gProceed.a1(), gProceed.U0());
                            return gProceed;
                        } catch (java.lang.Exception e6) {
                            e = e6;
                            str3 = strValueOf2;
                            obj = obj3;
                            str2 = str6;
                            g = null;
                            if (needReport(e, g, e)) {
                            }
                            throw e;
                        }
                    }
                } catch (java.lang.Exception e7) {
                    e = e7;
                    str4 = strValueOf;
                    str = "request.url.toUrl().toString()";
                    e = eRequest;
                    str3 = strValueOf2;
                    str2 = str4;
                    g = null;
                    obj = null;
                    if (needReport(e, g, e)) {
                    }
                    throw e;
                }
            } catch (java.lang.Exception e8) {
                e = e8;
                str3 = "";
                str2 = strValueOf;
                g = null;
                obj = null;
                str = "request.url.toUrl().toString()";
            }
        } catch (java.lang.Exception e9) {
            e = e9;
            str4 = strValueOf;
            str = "request.url.toUrl().toString()";
            e = eRequest;
            str3 = "";
        }
        if (needReport(e, g, e)) {
            com.mihoyo.platform.account.sdk.network.NetworkErrCode networkErrCode2 = !(e instanceof W10.j) ? !(e instanceof java.net.UnknownHostException) ? !(e instanceof java.net.SocketTimeoutException) ? e instanceof java.io.IOException ? com.mihoyo.platform.account.sdk.network.NetworkErrCode.IO_EXCEPTION : com.mihoyo.platform.account.sdk.network.NetworkErrCode.UNKONOWN_EXCEPTION : com.mihoyo.platform.account.sdk.network.NetworkErrCode.TIMEOUT_EXCEPTION : com.mihoyo.platform.account.sdk.network.NetworkErrCode.HOST_EXCEPTION : com.mihoyo.platform.account.sdk.network.NetworkErrCode.ROUTE_EXCEPTION;
            com.mihoyo.platform.account.sdk.constant.KibanaAlarmCode kibanaAlarmCode3 = com.mihoyo.platform.account.sdk.constant.KibanaAlarmCode.CODE_NET_EXCEPTION;
            java.lang.String string2 = e.q().a0().toString();
            kotlin.jvm.internal.K.o(string2, str);
            reportNetworkAlarm$default(this, kibanaAlarmCode3.getCode(), java.lang.String.valueOf(e.getMessage()), str3, string2, str2, networkErrCode2.getCode(), requestBodyToString(e), obj, 0L, 0L, N20.e.e, null);
        }
        throw e;
    }
}
