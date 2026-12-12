package com.mihoyo.metrics.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MetricsResult {

    @D60.l
    private final java.util.HashMap<java.lang.String, java.lang.String> dimensions;

    @D60.l
    private final java.util.HashMap<java.lang.String, java.lang.Object> extra;

    @D60.l
    private final java.util.HashMap<java.lang.String, java.lang.Double> metrics;

    public MetricsResult(@D60.l java.util.HashMap<java.lang.String, java.lang.Double> map, @D60.l java.util.HashMap<java.lang.String, java.lang.String> map2, @D60.l java.util.HashMap<java.lang.String, java.lang.Object> map3) {
        kotlin.jvm.internal.K.p(map, "metrics");
        kotlin.jvm.internal.K.p(map2, "dimensions");
        kotlin.jvm.internal.K.p(map3, "extra");
        this.metrics = map;
        this.dimensions = map2;
        this.extra = map3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.metrics.bean.MetricsResult copy$default(com.mihoyo.metrics.bean.MetricsResult metricsResult, java.util.HashMap map, java.util.HashMap map2, java.util.HashMap map3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            map = metricsResult.metrics;
        }
        if ((i & 2) != 0) {
            map2 = metricsResult.dimensions;
        }
        if ((i & 4) != 0) {
            map3 = metricsResult.extra;
        }
        return metricsResult.copy(map, map2, map3);
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.Double> component1() {
        return this.metrics;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.String> component2() {
        return this.dimensions;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.Object> component3() {
        return this.extra;
    }

    @D60.l
    public final com.mihoyo.metrics.bean.MetricsResult copy(@D60.l java.util.HashMap<java.lang.String, java.lang.Double> map, @D60.l java.util.HashMap<java.lang.String, java.lang.String> map2, @D60.l java.util.HashMap<java.lang.String, java.lang.Object> map3) {
        kotlin.jvm.internal.K.p(map, "metrics");
        kotlin.jvm.internal.K.p(map2, "dimensions");
        kotlin.jvm.internal.K.p(map3, "extra");
        return new com.mihoyo.metrics.bean.MetricsResult(map, map2, map3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.metrics.bean.MetricsResult)) {
            return false;
        }
        com.mihoyo.metrics.bean.MetricsResult metricsResult = (com.mihoyo.metrics.bean.MetricsResult) obj;
        return kotlin.jvm.internal.K.g(this.metrics, metricsResult.metrics) && kotlin.jvm.internal.K.g(this.dimensions, metricsResult.dimensions) && kotlin.jvm.internal.K.g(this.extra, metricsResult.extra);
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.String> getDimensions() {
        return this.dimensions;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.Object> getExtra() {
        return this.extra;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.Double> getMetrics() {
        return this.metrics;
    }

    public int hashCode() {
        return (((this.metrics.hashCode() * 31) + this.dimensions.hashCode()) * 31) + this.extra.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "MetricsResult(metrics=" + this.metrics + ", dimensions=" + this.dimensions + ", extra=" + this.extra + ')';
    }
}
