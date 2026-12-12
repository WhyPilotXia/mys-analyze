package Ms;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {

    @D60.l
    public static final Ms.a a = new Ms.a();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(Ms.a aVar, com.mihoyo.metrics.bean.HTTPMetricsData hTTPMetricsData, java.util.HashMap map, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            map = new java.util.HashMap();
        }
        aVar.a(hTTPMetricsData, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(Ms.a aVar, com.mihoyo.metrics.bean.HTTPMetricsData hTTPMetricsData, java.util.HashMap map, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            map = new java.util.HashMap();
        }
        aVar.c(hTTPMetricsData, map);
    }

    public final void a(@D60.l com.mihoyo.metrics.bean.HTTPMetricsData hTTPMetricsData, @D60.l java.util.HashMap<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(hTTPMetricsData, "data");
        kotlin.jvm.internal.K.p(map, "extra");
        if (hTTPMetricsData.getPath().length() == 0) {
            return;
        }
        java.util.HashMap map2 = new java.util.HashMap();
        map2.put("wait_time", java.lang.Double.valueOf(hTTPMetricsData.getWaitTime()));
        map2.put("dns_time", java.lang.Double.valueOf(hTTPMetricsData.getDnsTime()));
        map2.put("connect_time", java.lang.Double.valueOf(hTTPMetricsData.getConnectTime()));
        map2.put("tls_time", java.lang.Double.valueOf(hTTPMetricsData.getTlsTime()));
        map2.put("request_time", java.lang.Double.valueOf(hTTPMetricsData.getRequestTime()));
        map2.put("server_processing_time", java.lang.Double.valueOf(hTTPMetricsData.getServerProcessingTime()));
        map2.put("response_time", java.lang.Double.valueOf(hTTPMetricsData.getResponseTime()));
        map2.put("total_time", java.lang.Double.valueOf(hTTPMetricsData.getTotalTime()));
        java.lang.Double requestBodyBytesBeforeEncoding = hTTPMetricsData.getRequestBodyBytesBeforeEncoding();
        map2.put("request_body_bytes_before_encoding", java.lang.Double.valueOf(requestBodyBytesBeforeEncoding != null ? requestBodyBytesBeforeEncoding.doubleValue() : 0.0d));
        map2.put("request_body_bytes", java.lang.Double.valueOf(hTTPMetricsData.getRequestBodyBytes()));
        java.lang.Double requestHeaderBytes = hTTPMetricsData.getRequestHeaderBytes();
        map2.put("request_header_bytes", java.lang.Double.valueOf(requestHeaderBytes != null ? requestHeaderBytes.doubleValue() : 0.0d));
        java.lang.Double responseBodyBytesAfterDecoding = hTTPMetricsData.getResponseBodyBytesAfterDecoding();
        map2.put("response_body_bytes_after_decoding", java.lang.Double.valueOf(responseBodyBytesAfterDecoding != null ? responseBodyBytesAfterDecoding.doubleValue() : 0.0d));
        map2.put("response_body_bytes", java.lang.Double.valueOf(hTTPMetricsData.getResponseBodyBytes()));
        java.lang.Double responseHeaderBytes = hTTPMetricsData.getResponseHeaderBytes();
        map2.put("response_header_bytes", java.lang.Double.valueOf(responseHeaderBytes != null ? responseHeaderBytes.doubleValue() : 0.0d));
        map2.put("extra_length", java.lang.Double.valueOf(hTTPMetricsData.getExtraLength()));
        map2.put("cronet_retry_error_code", java.lang.Double.valueOf(hTTPMetricsData.getCronetRetryErrorCode()));
        map2.put("custom_error_code", java.lang.Double.valueOf(hTTPMetricsData.getCustomErrorCode()));
        map2.put("forbid_reason", java.lang.Double.valueOf(hTTPMetricsData.getQuicForbidReason()));
        boolean z = false;
        boolean z2 = hTTPMetricsData.getStatusCode() >= 200 && hTTPMetricsData.getStatusCode() < 400;
        java.util.HashMap map3 = new java.util.HashMap();
        if (z2 && hTTPMetricsData.getNetSuccess()) {
            z = true;
        }
        map3.put(Xs.h.u, java.lang.String.valueOf(z));
        map3.put("net_success", java.lang.String.valueOf(hTTPMetricsData.getNetSuccess()));
        map3.put("http_success", java.lang.String.valueOf(z2));
        map3.put("http_method", hTTPMetricsData.getHttpMethod());
        map3.put("host", hTTPMetricsData.getHost());
        map3.put("path", hTTPMetricsData.getPath());
        map3.put("url", hTTPMetricsData.getUrl());
        map3.put("network_protocol", hTTPMetricsData.getNetworkProtocol());
        map3.put("is_cellular", java.lang.String.valueOf(hTTPMetricsData.isCellular()));
        map3.put("is_proxy_connection", java.lang.String.valueOf(hTTPMetricsData.isProxyConnection()));
        map3.put("is_reused_connection", hTTPMetricsData.isReusedConnection().toString());
        map3.put("resource_fetch_type", java.lang.String.valueOf(hTTPMetricsData.getResourceFetchType()));
        map3.put("status_code", java.lang.String.valueOf(hTTPMetricsData.getStatusCode()));
        map3.put("error_type", !hTTPMetricsData.getNetSuccess() ? "网络" : !z2 ? P30.B.f : "null");
        map3.put(Xs.h.v, !z2 ? java.lang.String.valueOf(hTTPMetricsData.getStatusCode()) : "null");
        map3.put(Xs.h.w, z2 ? "null" : hTTPMetricsData.getRespMessage().toString());
        map3.put("platform", hTTPMetricsData.getPlatform());
        map3.put("transaction_trace_id", hTTPMetricsData.getRequestId());
        map3.put("pool_connection_count", java.lang.String.valueOf(hTTPMetricsData.getPoolConnectionCount()));
        map3.put("pool_idle_connection_count", java.lang.String.valueOf(hTTPMetricsData.getPoolIdleConnectionCount()));
        map3.put("dispatcher_running_calls_count", java.lang.String.valueOf(hTTPMetricsData.getDispatcherRunningCallsCount()));
        map3.put("dispatcher_queued_calls_count", java.lang.String.valueOf(hTTPMetricsData.getDispatcherQueuedCallsCount()));
        map3.put("resolvedIps", hTTPMetricsData.getResolvedIps());
        map3.put("is_cronet_retry_request", hTTPMetricsData.isCronetRetry() == 0 ? "false" : "true");
        kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = Gs.a.a.b();
        if (function2B != null) {
            function2B.invoke("http_metrics_v2", new com.mihoyo.metrics.bean.MetricsResult(map2, map3, map));
        }
    }

    public final void c(@D60.l com.mihoyo.metrics.bean.HTTPMetricsData hTTPMetricsData, @D60.l java.util.HashMap<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.K.p(hTTPMetricsData, "data");
        kotlin.jvm.internal.K.p(map, "extra");
        Gs.a.a.g("HTTPMetrics", "HTTPMetricsData: " + hTTPMetricsData);
        a(hTTPMetricsData, map);
    }
}
