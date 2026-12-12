package com.mihoyo.platform.h5log.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface IReportModule {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void report$default(com.mihoyo.platform.h5log.sdk.IReportModule iReportModule, java.lang.String str, java.lang.String str2, java.util.Map map, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                map = null;
            }
            iReportModule.report(str, str2, map);
        }
    }

    void report(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.util.Map<java.lang.String, ? extends java.lang.Object> map);
}
