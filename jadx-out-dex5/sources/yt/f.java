package yt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f extends java.lang.Exception {

    @D60.m
    public final java.lang.String a;

    /* JADX WARN: Illegal instructions before constructor call */
    public f() {
        java.lang.String str = null;
        this(str, 1, str);
    }

    @Override // java.lang.Throwable
    @D60.m
    public java.lang.String getMessage() {
        return this.a;
    }

    public f(@D60.m java.lang.String str) {
        super(str);
        this.a = str;
    }

    public /* synthetic */ f(java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
