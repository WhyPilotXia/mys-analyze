package Xs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i {
    @D60.m
    public static final java.lang.Object a(@D60.m java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4) {
        kotlin.jvm.internal.K.p(str2, "metricsId");
        kotlin.jvm.internal.K.p(str3, "page");
        kotlin.jvm.internal.K.p(str4, e60.C0805v.i);
        return (str == null || !(JA.K.J2(str, "http://", false, 2, (java.lang.Object) null) || JA.K.J2(str, "https://", false, 2, (java.lang.Object) null))) ? str : new Xs.h(str, str2, str3, str4);
    }

    public static /* synthetic */ java.lang.Object b(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str2 = "";
        }
        if ((i & 2) != 0) {
            str3 = "";
        }
        if ((i & 4) != 0) {
            str4 = "";
        }
        return a(str, str2, str3, str4);
    }
}
