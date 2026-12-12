package com.mihoyo.platform.h5log.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ReportConfig {

    @D60.l
    private final com.mihoyo.platform.h5log.sdk.H5LogEnv env;

    @D60.l
    private final com.mihoyo.platform.h5log.sdk.H5LogTopic topic;

    public ReportConfig(@D60.l com.mihoyo.platform.h5log.sdk.H5LogEnv h5LogEnv, @D60.l com.mihoyo.platform.h5log.sdk.H5LogTopic h5LogTopic) {
        kotlin.jvm.internal.K.p(h5LogEnv, "env");
        kotlin.jvm.internal.K.p(h5LogTopic, "topic");
        this.env = h5LogEnv;
        this.topic = h5LogTopic;
    }

    public static /* synthetic */ com.mihoyo.platform.h5log.sdk.ReportConfig copy$default(com.mihoyo.platform.h5log.sdk.ReportConfig reportConfig, com.mihoyo.platform.h5log.sdk.H5LogEnv h5LogEnv, com.mihoyo.platform.h5log.sdk.H5LogTopic h5LogTopic, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            h5LogEnv = reportConfig.env;
        }
        if ((i & 2) != 0) {
            h5LogTopic = reportConfig.topic;
        }
        return reportConfig.copy(h5LogEnv, h5LogTopic);
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.H5LogEnv component1() {
        return this.env;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.H5LogTopic component2() {
        return this.topic;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.ReportConfig copy(@D60.l com.mihoyo.platform.h5log.sdk.H5LogEnv h5LogEnv, @D60.l com.mihoyo.platform.h5log.sdk.H5LogTopic h5LogTopic) {
        kotlin.jvm.internal.K.p(h5LogEnv, "env");
        kotlin.jvm.internal.K.p(h5LogTopic, "topic");
        return new com.mihoyo.platform.h5log.sdk.ReportConfig(h5LogEnv, h5LogTopic);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.h5log.sdk.ReportConfig)) {
            return false;
        }
        com.mihoyo.platform.h5log.sdk.ReportConfig reportConfig = (com.mihoyo.platform.h5log.sdk.ReportConfig) obj;
        return this.env == reportConfig.env && this.topic == reportConfig.topic;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.H5LogEnv getEnv() {
        return this.env;
    }

    @D60.l
    public final com.mihoyo.platform.h5log.sdk.H5LogTopic getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return (this.env.hashCode() * 31) + this.topic.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "ReportConfig(env=" + this.env + ", topic=" + this.topic + ')';
    }
}
