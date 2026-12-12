package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HTTPMetricsData {
    private final double connectTime;

    @D60.l
    private final java.lang.String cronetNetworkInfo;
    private final double cronetRetryErrorCode;
    private final double customErrorCode;
    private final int dispatcherQueuedCallsCount;
    private final int dispatcherRunningCallsCount;
    private final double dnsTime;
    private final int extraLength;

    @D60.l
    private final java.lang.String host;

    @D60.l
    private final java.lang.String httpMethod;

    @D60.m
    private final java.lang.Boolean isCellular;
    private final int isCronetRetry;

    @D60.m
    private final java.lang.Boolean isProxyConnection;

    @D60.l
    private final java.lang.String isReusedConnection;
    private final boolean netSuccess;

    @D60.l
    private final java.lang.String networkProtocol;

    @D60.l
    private final java.lang.String okhttpNetworkInfo;

    @D60.l
    private final java.lang.String path;

    @D60.l
    private final java.lang.String platform;
    private final int poolConnectionCount;
    private final int poolIdleConnectionCount;
    private final double quicForbidReason;
    private final double requestBodyBytes;

    @D60.m
    private final java.lang.Double requestBodyBytesBeforeEncoding;

    @D60.m
    private final java.lang.Double requestHeaderBytes;

    @D60.l
    private final java.lang.String requestId;
    private final double requestTime;

    @D60.l
    private final java.lang.String resolvedIps;

    @D60.m
    private final java.lang.Integer resourceFetchType;

    @D60.l
    private final java.lang.String respMessage;
    private final double responseBodyBytes;

    @D60.m
    private final java.lang.Double responseBodyBytesAfterDecoding;

    @D60.m
    private final java.lang.Double responseHeaderBytes;
    private final double responseTime;
    private final double serverProcessingTime;
    private final int statusCode;

    @D60.l
    private final java.lang.String systemNetworkInfo;
    private final double tlsTime;
    private final double totalTime;

    @D60.l
    private final java.lang.String url;
    private final double waitTime;

    public HTTPMetricsData(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, @D60.m java.lang.Double d9, double d10, @D60.m java.lang.Double d11, double d12, double d13, double d14, int i, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, boolean z, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9, int i2, @D60.l java.lang.String str10, @D60.l java.lang.String str11, @D60.l java.lang.String str12, int i3, int i4, int i5, int i6, @D60.l java.lang.String str13, int i7, double d15, @D60.m java.lang.Double d16, @D60.m java.lang.Double d17, @D60.m java.lang.Boolean bool, @D60.m java.lang.Boolean bool2, @D60.m java.lang.Integer num) {
        kotlin.jvm.internal.K.p(str, "systemNetworkInfo");
        kotlin.jvm.internal.K.p(str2, "cronetNetworkInfo");
        kotlin.jvm.internal.K.p(str3, "okhttpNetworkInfo");
        kotlin.jvm.internal.K.p(str4, "httpMethod");
        kotlin.jvm.internal.K.p(str5, "host");
        kotlin.jvm.internal.K.p(str6, "path");
        kotlin.jvm.internal.K.p(str7, "url");
        kotlin.jvm.internal.K.p(str8, "networkProtocol");
        kotlin.jvm.internal.K.p(str9, "isReusedConnection");
        kotlin.jvm.internal.K.p(str10, "respMessage");
        kotlin.jvm.internal.K.p(str11, "platform");
        kotlin.jvm.internal.K.p(str12, "requestId");
        kotlin.jvm.internal.K.p(str13, "resolvedIps");
        this.dnsTime = d;
        this.connectTime = d2;
        this.tlsTime = d3;
        this.requestTime = d4;
        this.serverProcessingTime = d5;
        this.responseTime = d6;
        this.totalTime = d7;
        this.requestBodyBytes = d8;
        this.requestHeaderBytes = d9;
        this.responseBodyBytes = d10;
        this.responseHeaderBytes = d11;
        this.cronetRetryErrorCode = d12;
        this.customErrorCode = d13;
        this.quicForbidReason = d14;
        this.extraLength = i;
        this.systemNetworkInfo = str;
        this.cronetNetworkInfo = str2;
        this.okhttpNetworkInfo = str3;
        this.netSuccess = z;
        this.httpMethod = str4;
        this.host = str5;
        this.path = str6;
        this.url = str7;
        this.networkProtocol = str8;
        this.isReusedConnection = str9;
        this.statusCode = i2;
        this.respMessage = str10;
        this.platform = str11;
        this.requestId = str12;
        this.poolConnectionCount = i3;
        this.poolIdleConnectionCount = i4;
        this.dispatcherRunningCallsCount = i5;
        this.dispatcherQueuedCallsCount = i6;
        this.resolvedIps = str13;
        this.isCronetRetry = i7;
        this.waitTime = d15;
        this.requestBodyBytesBeforeEncoding = d16;
        this.responseBodyBytesAfterDecoding = d17;
        this.isCellular = bool;
        this.isProxyConnection = bool2;
        this.resourceFetchType = num;
    }

    public static /* synthetic */ com.mihoyo.metrics.bean.HTTPMetricsData copy$default(com.mihoyo.metrics.bean.HTTPMetricsData hTTPMetricsData, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, java.lang.Double d9, double d10, java.lang.Double d11, double d12, double d13, double d14, int i, java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, java.lang.String str9, int i2, java.lang.String str10, java.lang.String str11, java.lang.String str12, int i3, int i4, int i5, int i6, java.lang.String str13, int i7, double d15, java.lang.Double d16, java.lang.Double d17, java.lang.Boolean bool, java.lang.Boolean bool2, java.lang.Integer num, int i8, int i9, java.lang.Object obj) {
        double d18 = (i8 & 1) != 0 ? hTTPMetricsData.dnsTime : d;
        double d19 = (i8 & 2) != 0 ? hTTPMetricsData.connectTime : d2;
        double d20 = (i8 & 4) != 0 ? hTTPMetricsData.tlsTime : d3;
        double d21 = (i8 & 8) != 0 ? hTTPMetricsData.requestTime : d4;
        double d22 = (i8 & 16) != 0 ? hTTPMetricsData.serverProcessingTime : d5;
        double d23 = (i8 & 32) != 0 ? hTTPMetricsData.responseTime : d6;
        double d24 = (i8 & 64) != 0 ? hTTPMetricsData.totalTime : d7;
        double d25 = (i8 & 128) != 0 ? hTTPMetricsData.requestBodyBytes : d8;
        java.lang.Double d26 = (i8 & 256) != 0 ? hTTPMetricsData.requestHeaderBytes : d9;
        double d27 = d25;
        double d28 = (i8 & 512) != 0 ? hTTPMetricsData.responseBodyBytes : d10;
        return hTTPMetricsData.copy(d18, d19, d20, d21, d22, d23, d24, d27, d26, d28, (i8 & 1024) != 0 ? hTTPMetricsData.responseHeaderBytes : d11, (i8 & 2048) != 0 ? hTTPMetricsData.cronetRetryErrorCode : d12, (i8 & 4096) != 0 ? hTTPMetricsData.customErrorCode : d13, (i8 & 8192) != 0 ? hTTPMetricsData.quicForbidReason : d14, (i8 & 16384) != 0 ? hTTPMetricsData.extraLength : i, (i8 & 32768) != 0 ? hTTPMetricsData.systemNetworkInfo : str, (i8 & 65536) != 0 ? hTTPMetricsData.cronetNetworkInfo : str2, (i8 & 131072) != 0 ? hTTPMetricsData.okhttpNetworkInfo : str3, (i8 & x60.c.s) != 0 ? hTTPMetricsData.netSuccess : z, (i8 & 524288) != 0 ? hTTPMetricsData.httpMethod : str4, (i8 & 1048576) != 0 ? hTTPMetricsData.host : str5, (i8 & 2097152) != 0 ? hTTPMetricsData.path : str6, (i8 & x60.c.w) != 0 ? hTTPMetricsData.url : str7, (i8 & 8388608) != 0 ? hTTPMetricsData.networkProtocol : str8, (i8 & 16777216) != 0 ? hTTPMetricsData.isReusedConnection : str9, (i8 & 33554432) != 0 ? hTTPMetricsData.statusCode : i2, (i8 & x60.c.A) != 0 ? hTTPMetricsData.respMessage : str10, (i8 & x60.c.B) != 0 ? hTTPMetricsData.platform : str11, (i8 & x60.c.C) != 0 ? hTTPMetricsData.requestId : str12, (i8 & 536870912) != 0 ? hTTPMetricsData.poolConnectionCount : i3, (i8 & 1073741824) != 0 ? hTTPMetricsData.poolIdleConnectionCount : i4, (i8 & Integer.MIN_VALUE) != 0 ? hTTPMetricsData.dispatcherRunningCallsCount : i5, (i9 & 1) != 0 ? hTTPMetricsData.dispatcherQueuedCallsCount : i6, (i9 & 2) != 0 ? hTTPMetricsData.resolvedIps : str13, (i9 & 4) != 0 ? hTTPMetricsData.isCronetRetry : i7, (i9 & 8) != 0 ? hTTPMetricsData.waitTime : d15, (i9 & 16) != 0 ? hTTPMetricsData.requestBodyBytesBeforeEncoding : d16, (i9 & 32) != 0 ? hTTPMetricsData.responseBodyBytesAfterDecoding : d17, (i9 & 64) != 0 ? hTTPMetricsData.isCellular : bool, (i9 & 128) != 0 ? hTTPMetricsData.isProxyConnection : bool2, (i9 & 256) != 0 ? hTTPMetricsData.resourceFetchType : num);
    }

    public final double component1() {
        return this.dnsTime;
    }

    public final double component10() {
        return this.responseBodyBytes;
    }

    @D60.m
    public final java.lang.Double component11() {
        return this.responseHeaderBytes;
    }

    public final double component12() {
        return this.cronetRetryErrorCode;
    }

    public final double component13() {
        return this.customErrorCode;
    }

    public final double component14() {
        return this.quicForbidReason;
    }

    public final int component15() {
        return this.extraLength;
    }

    @D60.l
    public final java.lang.String component16() {
        return this.systemNetworkInfo;
    }

    @D60.l
    public final java.lang.String component17() {
        return this.cronetNetworkInfo;
    }

    @D60.l
    public final java.lang.String component18() {
        return this.okhttpNetworkInfo;
    }

    public final boolean component19() {
        return this.netSuccess;
    }

    public final double component2() {
        return this.connectTime;
    }

    @D60.l
    public final java.lang.String component20() {
        return this.httpMethod;
    }

    @D60.l
    public final java.lang.String component21() {
        return this.host;
    }

    @D60.l
    public final java.lang.String component22() {
        return this.path;
    }

    @D60.l
    public final java.lang.String component23() {
        return this.url;
    }

    @D60.l
    public final java.lang.String component24() {
        return this.networkProtocol;
    }

    @D60.l
    public final java.lang.String component25() {
        return this.isReusedConnection;
    }

    public final int component26() {
        return this.statusCode;
    }

    @D60.l
    public final java.lang.String component27() {
        return this.respMessage;
    }

    @D60.l
    public final java.lang.String component28() {
        return this.platform;
    }

    @D60.l
    public final java.lang.String component29() {
        return this.requestId;
    }

    public final double component3() {
        return this.tlsTime;
    }

    public final int component30() {
        return this.poolConnectionCount;
    }

    public final int component31() {
        return this.poolIdleConnectionCount;
    }

    public final int component32() {
        return this.dispatcherRunningCallsCount;
    }

    public final int component33() {
        return this.dispatcherQueuedCallsCount;
    }

    @D60.l
    public final java.lang.String component34() {
        return this.resolvedIps;
    }

    public final int component35() {
        return this.isCronetRetry;
    }

    public final double component36() {
        return this.waitTime;
    }

    @D60.m
    public final java.lang.Double component37() {
        return this.requestBodyBytesBeforeEncoding;
    }

    @D60.m
    public final java.lang.Double component38() {
        return this.responseBodyBytesAfterDecoding;
    }

    @D60.m
    public final java.lang.Boolean component39() {
        return this.isCellular;
    }

    public final double component4() {
        return this.requestTime;
    }

    @D60.m
    public final java.lang.Boolean component40() {
        return this.isProxyConnection;
    }

    @D60.m
    public final java.lang.Integer component41() {
        return this.resourceFetchType;
    }

    public final double component5() {
        return this.serverProcessingTime;
    }

    public final double component6() {
        return this.responseTime;
    }

    public final double component7() {
        return this.totalTime;
    }

    public final double component8() {
        return this.requestBodyBytes;
    }

    @D60.m
    public final java.lang.Double component9() {
        return this.requestHeaderBytes;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.HTTPMetricsData copy(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, @D60.m java.lang.Double d9, double d10, @D60.m java.lang.Double d11, double d12, double d13, double d14, int i, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, boolean z, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9, int i2, @D60.l java.lang.String str10, @D60.l java.lang.String str11, @D60.l java.lang.String str12, int i3, int i4, int i5, int i6, @D60.l java.lang.String str13, int i7, double d15, @D60.m java.lang.Double d16, @D60.m java.lang.Double d17, @D60.m java.lang.Boolean bool, @D60.m java.lang.Boolean bool2, @D60.m java.lang.Integer num) {
        kotlin.jvm.internal.K.p(str, "systemNetworkInfo");
        kotlin.jvm.internal.K.p(str2, "cronetNetworkInfo");
        kotlin.jvm.internal.K.p(str3, "okhttpNetworkInfo");
        kotlin.jvm.internal.K.p(str4, "httpMethod");
        kotlin.jvm.internal.K.p(str5, "host");
        kotlin.jvm.internal.K.p(str6, "path");
        kotlin.jvm.internal.K.p(str7, "url");
        kotlin.jvm.internal.K.p(str8, "networkProtocol");
        kotlin.jvm.internal.K.p(str9, "isReusedConnection");
        kotlin.jvm.internal.K.p(str10, "respMessage");
        kotlin.jvm.internal.K.p(str11, "platform");
        kotlin.jvm.internal.K.p(str12, "requestId");
        kotlin.jvm.internal.K.p(str13, "resolvedIps");
        return new com.mihoyo.metrics.bean.HTTPMetricsData(d, d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, d12, d13, d14, i, str, str2, str3, z, str4, str5, str6, str7, str8, str9, i2, str10, str11, str12, i3, i4, i5, i6, str13, i7, d15, d16, d17, bool, bool2, num);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.HTTPMetricsData)) {
            return false;
        }
        com.mihoyo.metrics.bean.HTTPMetricsData hTTPMetricsData = (com.mihoyo.metrics.bean.HTTPMetricsData) obj;
        return java.lang.Double.compare(this.dnsTime, hTTPMetricsData.dnsTime) == 0 && java.lang.Double.compare(this.connectTime, hTTPMetricsData.connectTime) == 0 && java.lang.Double.compare(this.tlsTime, hTTPMetricsData.tlsTime) == 0 && java.lang.Double.compare(this.requestTime, hTTPMetricsData.requestTime) == 0 && java.lang.Double.compare(this.serverProcessingTime, hTTPMetricsData.serverProcessingTime) == 0 && java.lang.Double.compare(this.responseTime, hTTPMetricsData.responseTime) == 0 && java.lang.Double.compare(this.totalTime, hTTPMetricsData.totalTime) == 0 && java.lang.Double.compare(this.requestBodyBytes, hTTPMetricsData.requestBodyBytes) == 0 && kotlin.jvm.internal.K.g(this.requestHeaderBytes, hTTPMetricsData.requestHeaderBytes) && java.lang.Double.compare(this.responseBodyBytes, hTTPMetricsData.responseBodyBytes) == 0 && kotlin.jvm.internal.K.g(this.responseHeaderBytes, hTTPMetricsData.responseHeaderBytes) && java.lang.Double.compare(this.cronetRetryErrorCode, hTTPMetricsData.cronetRetryErrorCode) == 0 && java.lang.Double.compare(this.customErrorCode, hTTPMetricsData.customErrorCode) == 0 && java.lang.Double.compare(this.quicForbidReason, hTTPMetricsData.quicForbidReason) == 0 && this.extraLength == hTTPMetricsData.extraLength && kotlin.jvm.internal.K.g(this.systemNetworkInfo, hTTPMetricsData.systemNetworkInfo) && kotlin.jvm.internal.K.g(this.cronetNetworkInfo, hTTPMetricsData.cronetNetworkInfo) && kotlin.jvm.internal.K.g(this.okhttpNetworkInfo, hTTPMetricsData.okhttpNetworkInfo) && this.netSuccess == hTTPMetricsData.netSuccess && kotlin.jvm.internal.K.g(this.httpMethod, hTTPMetricsData.httpMethod) && kotlin.jvm.internal.K.g(this.host, hTTPMetricsData.host) && kotlin.jvm.internal.K.g(this.path, hTTPMetricsData.path) && kotlin.jvm.internal.K.g(this.url, hTTPMetricsData.url) && kotlin.jvm.internal.K.g(this.networkProtocol, hTTPMetricsData.networkProtocol) && kotlin.jvm.internal.K.g(this.isReusedConnection, hTTPMetricsData.isReusedConnection) && this.statusCode == hTTPMetricsData.statusCode && kotlin.jvm.internal.K.g(this.respMessage, hTTPMetricsData.respMessage) && kotlin.jvm.internal.K.g(this.platform, hTTPMetricsData.platform) && kotlin.jvm.internal.K.g(this.requestId, hTTPMetricsData.requestId) && this.poolConnectionCount == hTTPMetricsData.poolConnectionCount && this.poolIdleConnectionCount == hTTPMetricsData.poolIdleConnectionCount && this.dispatcherRunningCallsCount == hTTPMetricsData.dispatcherRunningCallsCount && this.dispatcherQueuedCallsCount == hTTPMetricsData.dispatcherQueuedCallsCount && kotlin.jvm.internal.K.g(this.resolvedIps, hTTPMetricsData.resolvedIps) && this.isCronetRetry == hTTPMetricsData.isCronetRetry && java.lang.Double.compare(this.waitTime, hTTPMetricsData.waitTime) == 0 && kotlin.jvm.internal.K.g(this.requestBodyBytesBeforeEncoding, hTTPMetricsData.requestBodyBytesBeforeEncoding) && kotlin.jvm.internal.K.g(this.responseBodyBytesAfterDecoding, hTTPMetricsData.responseBodyBytesAfterDecoding) && kotlin.jvm.internal.K.g(this.isCellular, hTTPMetricsData.isCellular) && kotlin.jvm.internal.K.g(this.isProxyConnection, hTTPMetricsData.isProxyConnection) && kotlin.jvm.internal.K.g(this.resourceFetchType, hTTPMetricsData.resourceFetchType);
    }

    public final double getConnectTime() {
        return this.connectTime;
    }

    @D60.l
    public final java.lang.String getCronetNetworkInfo() {
        return this.cronetNetworkInfo;
    }

    public final double getCronetRetryErrorCode() {
        return this.cronetRetryErrorCode;
    }

    public final double getCustomErrorCode() {
        return this.customErrorCode;
    }

    public final int getDispatcherQueuedCallsCount() {
        return this.dispatcherQueuedCallsCount;
    }

    public final int getDispatcherRunningCallsCount() {
        return this.dispatcherRunningCallsCount;
    }

    public final double getDnsTime() {
        return this.dnsTime;
    }

    public final int getExtraLength() {
        return this.extraLength;
    }

    @D60.l
    public final java.lang.String getHost() {
        return this.host;
    }

    @D60.l
    public final java.lang.String getHttpMethod() {
        return this.httpMethod;
    }

    public final boolean getNetSuccess() {
        return this.netSuccess;
    }

    @D60.l
    public final java.lang.String getNetworkProtocol() {
        return this.networkProtocol;
    }

    @D60.l
    public final java.lang.String getOkhttpNetworkInfo() {
        return this.okhttpNetworkInfo;
    }

    @D60.l
    public final java.lang.String getPath() {
        return this.path;
    }

    @D60.l
    public final java.lang.String getPlatform() {
        return this.platform;
    }

    public final int getPoolConnectionCount() {
        return this.poolConnectionCount;
    }

    public final int getPoolIdleConnectionCount() {
        return this.poolIdleConnectionCount;
    }

    public final double getQuicForbidReason() {
        return this.quicForbidReason;
    }

    public final double getRequestBodyBytes() {
        return this.requestBodyBytes;
    }

    @D60.m
    public final java.lang.Double getRequestBodyBytesBeforeEncoding() {
        return this.requestBodyBytesBeforeEncoding;
    }

    @D60.m
    public final java.lang.Double getRequestHeaderBytes() {
        return this.requestHeaderBytes;
    }

    @D60.l
    public final java.lang.String getRequestId() {
        return this.requestId;
    }

    public final double getRequestTime() {
        return this.requestTime;
    }

    @D60.l
    public final java.lang.String getResolvedIps() {
        return this.resolvedIps;
    }

    @D60.m
    public final java.lang.Integer getResourceFetchType() {
        return this.resourceFetchType;
    }

    @D60.l
    public final java.lang.String getRespMessage() {
        return this.respMessage;
    }

    public final double getResponseBodyBytes() {
        return this.responseBodyBytes;
    }

    @D60.m
    public final java.lang.Double getResponseBodyBytesAfterDecoding() {
        return this.responseBodyBytesAfterDecoding;
    }

    @D60.m
    public final java.lang.Double getResponseHeaderBytes() {
        return this.responseHeaderBytes;
    }

    public final double getResponseTime() {
        return this.responseTime;
    }

    public final double getServerProcessingTime() {
        return this.serverProcessingTime;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @D60.l
    public final java.lang.String getSystemNetworkInfo() {
        return this.systemNetworkInfo;
    }

    public final double getTlsTime() {
        return this.tlsTime;
    }

    public final double getTotalTime() {
        return this.totalTime;
    }

    @D60.l
    public final java.lang.String getUrl() {
        return this.url;
    }

    public final double getWaitTime() {
        return this.waitTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((((((((java.lang.Double.hashCode(this.dnsTime) * 31) + java.lang.Double.hashCode(this.connectTime)) * 31) + java.lang.Double.hashCode(this.tlsTime)) * 31) + java.lang.Double.hashCode(this.requestTime)) * 31) + java.lang.Double.hashCode(this.serverProcessingTime)) * 31) + java.lang.Double.hashCode(this.responseTime)) * 31) + java.lang.Double.hashCode(this.totalTime)) * 31) + java.lang.Double.hashCode(this.requestBodyBytes)) * 31;
        java.lang.Double d = this.requestHeaderBytes;
        int iHashCode2 = (((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + java.lang.Double.hashCode(this.responseBodyBytes)) * 31;
        java.lang.Double d2 = this.responseHeaderBytes;
        int iHashCode3 = (((((((((((((((iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31) + java.lang.Double.hashCode(this.cronetRetryErrorCode)) * 31) + java.lang.Double.hashCode(this.customErrorCode)) * 31) + java.lang.Double.hashCode(this.quicForbidReason)) * 31) + java.lang.Integer.hashCode(this.extraLength)) * 31) + this.systemNetworkInfo.hashCode()) * 31) + this.cronetNetworkInfo.hashCode()) * 31) + this.okhttpNetworkInfo.hashCode()) * 31;
        boolean z = this.netSuccess;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode4 = (((((((((((((((((((((((((((((((((((iHashCode3 + i) * 31) + this.httpMethod.hashCode()) * 31) + this.host.hashCode()) * 31) + this.path.hashCode()) * 31) + this.url.hashCode()) * 31) + this.networkProtocol.hashCode()) * 31) + this.isReusedConnection.hashCode()) * 31) + java.lang.Integer.hashCode(this.statusCode)) * 31) + this.respMessage.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.requestId.hashCode()) * 31) + java.lang.Integer.hashCode(this.poolConnectionCount)) * 31) + java.lang.Integer.hashCode(this.poolIdleConnectionCount)) * 31) + java.lang.Integer.hashCode(this.dispatcherRunningCallsCount)) * 31) + java.lang.Integer.hashCode(this.dispatcherQueuedCallsCount)) * 31) + this.resolvedIps.hashCode()) * 31) + java.lang.Integer.hashCode(this.isCronetRetry)) * 31) + java.lang.Double.hashCode(this.waitTime)) * 31;
        java.lang.Double d3 = this.requestBodyBytesBeforeEncoding;
        int iHashCode5 = (iHashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
        java.lang.Double d4 = this.responseBodyBytesAfterDecoding;
        int iHashCode6 = (iHashCode5 + (d4 == null ? 0 : d4.hashCode())) * 31;
        java.lang.Boolean bool = this.isCellular;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        java.lang.Boolean bool2 = this.isProxyConnection;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        java.lang.Integer num = this.resourceFetchType;
        return iHashCode8 + (num != null ? num.hashCode() : 0);
    }

    @D60.m
    public final java.lang.Boolean isCellular() {
        return this.isCellular;
    }

    public final int isCronetRetry() {
        return this.isCronetRetry;
    }

    @D60.m
    public final java.lang.Boolean isProxyConnection() {
        return this.isProxyConnection;
    }

    @D60.l
    public final java.lang.String isReusedConnection() {
        return this.isReusedConnection;
    }

    @D60.l
    public java.lang.String toString() {
        return "HTTPMetricsData(dnsTime=" + this.dnsTime + ", connectTime=" + this.connectTime + ", tlsTime=" + this.tlsTime + ", requestTime=" + this.requestTime + ", serverProcessingTime=" + this.serverProcessingTime + ", responseTime=" + this.responseTime + ", totalTime=" + this.totalTime + ", requestBodyBytes=" + this.requestBodyBytes + ", requestHeaderBytes=" + this.requestHeaderBytes + ", responseBodyBytes=" + this.responseBodyBytes + ", responseHeaderBytes=" + this.responseHeaderBytes + ", cronetRetryErrorCode=" + this.cronetRetryErrorCode + ", customErrorCode=" + this.customErrorCode + ", quicForbidReason=" + this.quicForbidReason + ", extraLength=" + this.extraLength + ", systemNetworkInfo=" + this.systemNetworkInfo + ", cronetNetworkInfo=" + this.cronetNetworkInfo + ", okhttpNetworkInfo=" + this.okhttpNetworkInfo + ", netSuccess=" + this.netSuccess + ", httpMethod=" + this.httpMethod + ", host=" + this.host + ", path=" + this.path + ", url=" + this.url + ", networkProtocol=" + this.networkProtocol + ", isReusedConnection=" + this.isReusedConnection + ", statusCode=" + this.statusCode + ", respMessage=" + this.respMessage + ", platform=" + this.platform + ", requestId=" + this.requestId + ", poolConnectionCount=" + this.poolConnectionCount + ", poolIdleConnectionCount=" + this.poolIdleConnectionCount + ", dispatcherRunningCallsCount=" + this.dispatcherRunningCallsCount + ", dispatcherQueuedCallsCount=" + this.dispatcherQueuedCallsCount + ", resolvedIps=" + this.resolvedIps + ", isCronetRetry=" + this.isCronetRetry + ", waitTime=" + this.waitTime + ", requestBodyBytesBeforeEncoding=" + this.requestBodyBytesBeforeEncoding + ", responseBodyBytesAfterDecoding=" + this.responseBodyBytesAfterDecoding + ", isCellular=" + this.isCellular + ", isProxyConnection=" + this.isProxyConnection + ", resourceFetchType=" + this.resourceFetchType + ')';
    }

    public /* synthetic */ HTTPMetricsData(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, java.lang.Double d9, double d10, java.lang.Double d11, double d12, double d13, double d14, int i, java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, java.lang.String str9, int i2, java.lang.String str10, java.lang.String str11, java.lang.String str12, int i3, int i4, int i5, int i6, java.lang.String str13, int i7, double d15, java.lang.Double d16, java.lang.Double d17, java.lang.Boolean bool, java.lang.Boolean bool2, java.lang.Integer num, int i8, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, (i8 & 2048) != 0 ? 0.0d : d12, (i8 & 4096) != 0 ? 0.0d : d13, (i8 & 8192) != 0 ? -0.0d : d14, (i8 & 16384) != 0 ? 0 : i, (32768 & i8) != 0 ? "" : str, (65536 & i8) != 0 ? "" : str2, (131072 & i8) != 0 ? "" : str3, z, str4, str5, str6, str7, str8, str9, i2, str10, (134217728 & i8) != 0 ? com.mihoyo.metrics.bean.PlatformConstant.NATIVE : str11, (268435456 & i8) != 0 ? "" : str12, (536870912 & i8) != 0 ? -1 : i3, (1073741824 & i8) != 0 ? -1 : i4, (i8 & Integer.MIN_VALUE) != 0 ? -1 : i5, (i9 & 1) != 0 ? -1 : i6, (i9 & 2) != 0 ? "" : str13, (i9 & 4) != 0 ? 0 : i7, (i9 & 8) != 0 ? 0.0d : d15, (i9 & 16) != 0 ? java.lang.Double.valueOf(0.0d) : d16, (i9 & 32) != 0 ? null : d17, (i9 & 64) != 0 ? null : bool, (i9 & 128) != 0 ? null : bool2, (i9 & 256) != 0 ? null : num);
    }
}
