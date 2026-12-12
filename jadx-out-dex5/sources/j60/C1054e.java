package j60;

/* renamed from: j60.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1054e extends e60.M {
    public final byte[] k;
    public final e60.AbstractC0773A l;
    public j60.C1054e m;

    public C1054e(byte[] bArr, e60.AbstractC0773A abstractC0773A, e60.AbstractC0782b abstractC0782b) {
        super(abstractC0782b);
        this.k = bArr;
        this.l = abstractC0773A;
    }

    public void Q0(e60.A0 a0) {
        a0.h(this.k, this.l, this);
    }

    public int S0(byte[] bArr, int i, int i2, e60.AbstractC0773A abstractC0773A) {
        byte[] bArr2 = this.k;
        return v60.J.a(bArr2, 0, bArr2.length, this.l.f(), bArr, i, i2, abstractC0773A.f());
    }

    public int T0() {
        return e60.A0.j(this.l, this.k.length);
    }
}
