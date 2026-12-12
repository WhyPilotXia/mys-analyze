package com.mihoyo.reactlibrary.bean;

@androidx.annotation.Keep
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYDownLoadInfo {

    @D60.l
    private final java.lang.String bundleName;

    @D60.l
    private final java.lang.String downLoadUrl;

    @D60.m
    private com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo downloadCostInfo;

    @D60.l
    private com.mihoyo.reactlibrary.bean.MHYPreRequestInfo preRequestInfo;

    @D60.l
    private final java.lang.String sha1;

    @D60.l
    private final java.lang.String version;

    public MHYDownLoadInfo(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.m com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo, @D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo) {
        kotlin.jvm.internal.K.p(str, "bundleName");
        kotlin.jvm.internal.K.p(str2, "downLoadUrl");
        kotlin.jvm.internal.K.p(str3, "version");
        kotlin.jvm.internal.K.p(str4, "sha1");
        kotlin.jvm.internal.K.p(mHYPreRequestInfo, "preRequestInfo");
        this.bundleName = str;
        this.downLoadUrl = str2;
        this.version = str3;
        this.sha1 = str4;
        this.downloadCostInfo = mHYDownLoadCostInfo;
        this.preRequestInfo = mHYPreRequestInfo;
    }

    public static /* synthetic */ com.mihoyo.reactlibrary.bean.MHYDownLoadInfo copy$default(com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo, com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = mHYDownLoadInfo.bundleName;
        }
        if ((i & 2) != 0) {
            str2 = mHYDownLoadInfo.downLoadUrl;
        }
        java.lang.String str5 = str2;
        if ((i & 4) != 0) {
            str3 = mHYDownLoadInfo.version;
        }
        java.lang.String str6 = str3;
        if ((i & 8) != 0) {
            str4 = mHYDownLoadInfo.sha1;
        }
        java.lang.String str7 = str4;
        if ((i & 16) != 0) {
            mHYDownLoadCostInfo = mHYDownLoadInfo.downloadCostInfo;
        }
        com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo2 = mHYDownLoadCostInfo;
        if ((i & 32) != 0) {
            mHYPreRequestInfo = mHYDownLoadInfo.preRequestInfo;
        }
        return mHYDownLoadInfo.copy(str, str5, str6, str7, mHYDownLoadCostInfo2, mHYPreRequestInfo);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.bundleName;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.downLoadUrl;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.version;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.sha1;
    }

    @D60.m
    public final com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo component5() {
        return this.downloadCostInfo;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo component6() {
        return this.preRequestInfo;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.MHYDownLoadInfo copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.m com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo, @D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo) {
        kotlin.jvm.internal.K.p(str, "bundleName");
        kotlin.jvm.internal.K.p(str2, "downLoadUrl");
        kotlin.jvm.internal.K.p(str3, "version");
        kotlin.jvm.internal.K.p(str4, "sha1");
        kotlin.jvm.internal.K.p(mHYPreRequestInfo, "preRequestInfo");
        return new com.mihoyo.reactlibrary.bean.MHYDownLoadInfo(str, str2, str3, str4, mHYDownLoadCostInfo, mHYPreRequestInfo);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.reactlibrary.bean.MHYDownLoadInfo)) {
            return false;
        }
        com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo = (com.mihoyo.reactlibrary.bean.MHYDownLoadInfo) obj;
        return kotlin.jvm.internal.K.g(this.bundleName, mHYDownLoadInfo.bundleName) && kotlin.jvm.internal.K.g(this.downLoadUrl, mHYDownLoadInfo.downLoadUrl) && kotlin.jvm.internal.K.g(this.version, mHYDownLoadInfo.version) && kotlin.jvm.internal.K.g(this.sha1, mHYDownLoadInfo.sha1) && kotlin.jvm.internal.K.g(this.downloadCostInfo, mHYDownLoadInfo.downloadCostInfo) && kotlin.jvm.internal.K.g(this.preRequestInfo, mHYDownLoadInfo.preRequestInfo);
    }

    @D60.l
    public final java.lang.String getBundleName() {
        return this.bundleName;
    }

    @D60.l
    public final java.lang.String getDownLoadUrl() {
        return this.downLoadUrl;
    }

    @D60.m
    public final com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo getDownloadCostInfo() {
        return this.downloadCostInfo;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo getPreRequestInfo() {
        return this.preRequestInfo;
    }

    @D60.l
    public final java.lang.String getSha1() {
        return this.sha1;
    }

    @D60.l
    public final java.lang.String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((((((this.bundleName.hashCode() * 31) + this.downLoadUrl.hashCode()) * 31) + this.version.hashCode()) * 31) + this.sha1.hashCode()) * 31;
        com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo = this.downloadCostInfo;
        return ((iHashCode + (mHYDownLoadCostInfo == null ? 0 : mHYDownLoadCostInfo.hashCode())) * 31) + this.preRequestInfo.hashCode();
    }

    public final void setDownloadCostInfo(@D60.m com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo) {
        this.downloadCostInfo = mHYDownLoadCostInfo;
    }

    public final void setPreRequestInfo(@D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo) {
        kotlin.jvm.internal.K.p(mHYPreRequestInfo, "<set-?>");
        this.preRequestInfo = mHYPreRequestInfo;
    }

    @D60.l
    public java.lang.String toString() {
        return "MHYDownLoadInfo(bundleName=" + this.bundleName + ", downLoadUrl=" + this.downLoadUrl + ", version=" + this.version + ", sha1=" + this.sha1 + ", downloadCostInfo=" + this.downloadCostInfo + ", preRequestInfo=" + this.preRequestInfo + ")";
    }

    public /* synthetic */ MHYDownLoadInfo(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo mHYDownLoadCostInfo, com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? new com.mihoyo.reactlibrary.bean.MHYDownLoadCostInfo(0L, 0L, 0L, 7, null) : mHYDownLoadCostInfo, (i & 32) != 0 ? new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo(null, null, null, null, null, 31, null) : mHYPreRequestInfo);
    }
}
