package f30;

/* renamed from: f30.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0855h {
    public final f30.C0848a a;
    public final byte[] b;
    public final byte[] c;
    public final java.io.InputStream d;

    public AbstractC0855h(f30.C0848a c0848a, byte[] bArr, byte[] bArr2) {
        this.a = c0848a;
        this.b = bArr;
        this.c = bArr2;
        this.d = new java.io.ByteArrayInputStream(bArr2);
    }

    public int a(int i) {
        int i2 = i * 4;
        byte[] bArr = this.b;
        return ((bArr[i2 + 2] & v60.C1740a.b) << 16) | (-16777216) | ((bArr[i2 + 1] & v60.C1740a.b) << 8) | (bArr[i2] & v60.C1740a.b);
    }

    public abstract void b(b30.j jVar) throws Z20.h, java.io.IOException;
}
