package u60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends u60.l {
    public final int c;

    public e(int i) {
        this.c = i;
    }

    @Override // u60.l
    /* renamed from: a */
    public u60.l clone() {
        return this;
    }

    @Override // u60.l
    public boolean b(t60.C1601g c1601g) throws java.io.IOException {
        t60.AbstractC1603i abstractC1603i = (t60.AbstractC1603i) c1601g.v0(this.c, t60.AbstractC1603i.class);
        return abstractC1603i == null || !abstractC1603i.v0();
    }

    @Override // u60.l
    public boolean e() {
        return false;
    }

    @Override // u60.l
    public java.lang.String toString() {
        return "NotIgnored(" + this.c + ")";
    }
}
