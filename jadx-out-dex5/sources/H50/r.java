package H50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r extends java.lang.Exception {
    public static final long b = 1;
    public final java.lang.String a;

    public r(java.lang.String str, java.lang.String str2) {
        super(str);
        this.a = str2;
    }

    public java.lang.String a() {
        return this.a;
    }

    public r(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        this(str, str2);
        initCause(th);
    }
}
