package G50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n extends java.lang.IllegalArgumentException {
    public static final long a = 1;

    public n(java.lang.String str) {
        this(P50.a.d().g6, str);
    }

    public n(java.lang.String str, java.lang.Object... objArr) {
        super(java.text.MessageFormat.format(str, objArr));
    }
}
