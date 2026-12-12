package m60;

/* renamed from: m60.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1153l extends m60.AbstractC1161u {
    public static final int j = 6;
    public final m60.AbstractC1161u g;
    public final m60.C1157p h;
    public int i;

    public C1153l(m60.AbstractC1161u abstractC1161u) {
        super(abstractC1161u.a);
        this.g = abstractC1161u;
        this.h = new m60.C1157p();
    }

    @Override // m60.AbstractC1161u
    public m60.F a() throws java.io.IOException {
        m60.F fA;
        while (this.i < 6 && (fA = this.g.a()) != null) {
            this.h.d(fA);
            this.i++;
        }
        m60.F fA2 = this.h.a();
        if (fA2 == null) {
            return null;
        }
        this.i--;
        return fA2;
    }

    @Override // m60.AbstractC1161u
    public int b() {
        return this.g.b();
    }
}
