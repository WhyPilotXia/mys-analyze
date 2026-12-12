package H50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class P extends java.lang.RuntimeException {
    public static final long c = 1;
    public final java.lang.Class a;
    public final java.util.Locale b;

    public P(java.lang.String str, java.lang.Class cls, java.util.Locale locale, java.lang.Exception exc) {
        super(str, exc);
        this.a = cls;
        this.b = locale;
    }

    public final java.lang.Class a() {
        return this.a;
    }

    public final java.util.Locale b() {
        return this.b;
    }
}
