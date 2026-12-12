package f30;

/* renamed from: f30.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0859l extends f30.AbstractC0855h {
    public AbstractC0859l(f30.C0848a c0848a, byte[] bArr, byte[] bArr2) {
        super(c0848a, bArr, bArr2);
    }

    @Override // f30.AbstractC0855h
    public void b(b30.j jVar) throws Z20.h, java.io.IOException {
        for (int i = this.a.h - 1; i >= 0; i--) {
            for (int i2 = 0; i2 < this.a.g; i2++) {
                jVar.j(i2, i, c());
            }
            d();
        }
    }

    public abstract int c() throws Z20.h, java.io.IOException;

    public abstract void d() throws Z20.h, java.io.IOException;
}
