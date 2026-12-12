package v50;

@i.n0
/* renamed from: v50.y0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1737y0 {
    public static v50.C1737y0 b;
    public final java.lang.String a;

    /* renamed from: v50.y0$a */
    public static final class a implements java.lang.AutoCloseable {
        public static final /* synthetic */ boolean a = false;

        public a(v50.C1737y0 override) {
            v50.C1737y0.b = override;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            v50.C1737y0.b = null;
        }
    }

    public C1737y0(java.lang.String type) {
        this.a = type;
    }

    public static v50.C1737y0 c() {
        v50.C1737y0 c1737y0 = b;
        return c1737y0 != null ? c1737y0 : new v50.C1737y0(android.os.Build.TYPE);
    }

    public java.lang.String d() {
        return this.a;
    }
}
