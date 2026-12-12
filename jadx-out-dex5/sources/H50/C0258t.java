package H50;

/* renamed from: H50.t, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0258t extends java.io.IOException {
    public static final long b = 1;
    public java.io.File a;

    public C0258t(java.io.File file, java.lang.String str, java.lang.Throwable th) {
        super(str, th);
        this.a = file;
    }

    public java.io.File a() {
        return this.a;
    }

    public C0258t(java.io.File file, java.lang.String str) {
        super(str);
        this.a = file;
    }

    public C0258t(java.io.File file) {
        this(file, java.text.MessageFormat.format(P50.a.d().C0, file));
    }
}
