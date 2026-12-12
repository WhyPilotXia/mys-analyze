package H50;

/* renamed from: H50.v, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0260v extends java.io.IOException {
    public static final long b = 1;
    public final e60.M a;

    public C0260v(e60.M m, java.lang.String str) {
        super(java.text.MessageFormat.format(P50.a.d().t7, str, m.Q()));
        this.a = m.e();
    }

    public e60.M a() {
        return this.a;
    }

    public C0260v(e60.M m, int i) {
        this(m, e60.C0805v.g(i));
    }

    public C0260v(e60.C0780a c0780a, int i) {
        super(java.text.MessageFormat.format(P50.a.d().t7, e60.C0805v.g(i), c0780a.l()));
        this.a = null;
    }
}
