package H50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D extends java.io.IOException {
    public static final long a = 1;

    @java.lang.Deprecated
    public D(java.io.File file) {
        this(file, (java.lang.Throwable) null);
    }

    public D(java.io.File file, java.lang.Throwable th) {
        this(file.getAbsolutePath(), th);
    }

    @java.lang.Deprecated
    public D(java.lang.String str) {
        this(str, (java.lang.Throwable) null);
    }

    public D(java.lang.String str, java.lang.Throwable th) {
        super(java.text.MessageFormat.format(P50.a.d().H8, str), th);
    }
}
