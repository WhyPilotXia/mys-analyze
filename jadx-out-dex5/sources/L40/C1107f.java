package l40;

@Q30.b
/* renamed from: l40.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1107f implements P30.x {
    public final P30.J a;

    public C1107f(P30.J j) {
        if (j == null) {
            throw new java.lang.IllegalArgumentException("Reason phrase catalog must not be null.");
        }
        this.a = j;
    }

    @Override // P30.x
    public P30.w a(P30.I i, int i2, y40.InterfaceC1890f interfaceC1890f) {
        if (i == null) {
            throw new java.lang.IllegalArgumentException("HTTP version may not be null");
        }
        java.util.Locale localeC = c(interfaceC1890f);
        return new v40.C1661j(new v40.C1667p(i, i2, this.a.a(i2, localeC)), this.a, localeC);
    }

    @Override // P30.x
    public P30.w b(P30.L l, y40.InterfaceC1890f interfaceC1890f) {
        if (l == null) {
            throw new java.lang.IllegalArgumentException("Status line may not be null");
        }
        return new v40.C1661j(l, this.a, c(interfaceC1890f));
    }

    public java.util.Locale c(y40.InterfaceC1890f interfaceC1890f) {
        return java.util.Locale.getDefault();
    }

    public C1107f() {
        this(l40.C1109h.a);
    }
}
