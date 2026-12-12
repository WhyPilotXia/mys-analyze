package t30;

/* renamed from: t30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1587a extends b30.C0521c {
    public final byte[] c;

    public AbstractC1587a(byte[] bArr) {
        this.c = (byte[]) bArr.clone();
    }

    public abstract int o(int i, int i2) throws Z20.h, java.io.IOException;

    public byte p(int i) {
        return this.c[i];
    }

    public int q() {
        return this.c.length;
    }
}
