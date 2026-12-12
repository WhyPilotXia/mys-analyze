package H50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H extends H50.T {
    public static final long b = 1;

    public H(java.io.File file) {
        this(file.getPath());
    }

    public static java.lang.String a(java.lang.String str) {
        return java.text.MessageFormat.format(P50.a.d().la, str);
    }

    public H(java.io.File file, java.lang.Throwable th) {
        this(file.getPath(), th);
    }

    public H(java.lang.String str) {
        super(a(str));
    }

    public H(java.lang.String str, java.lang.Throwable th) {
        super(a(str), th);
    }
}
