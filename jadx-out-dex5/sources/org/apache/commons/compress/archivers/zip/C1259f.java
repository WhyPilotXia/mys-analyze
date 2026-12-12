package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1259f {
    public final int a;
    public final byte[] b;
    public int c;
    public int d;

    public C1259f(int i) {
        this.a = i;
        this.b = new byte[i];
    }

    public boolean a() {
        return this.c != this.d;
    }

    public void b(int i, int i2) {
        int i3 = this.d - i;
        int i4 = i2 + i3;
        while (i3 < i4) {
            byte[] bArr = this.b;
            int i5 = this.d;
            int i6 = this.a;
            bArr[i5] = bArr[(i3 + i6) % i6];
            this.d = (i5 + 1) % i6;
            i3++;
        }
    }

    public int c() {
        if (!a()) {
            return -1;
        }
        byte[] bArr = this.b;
        int i = this.c;
        byte b = bArr[i];
        this.c = (i + 1) % this.a;
        return b & v60.C1740a.b;
    }

    public void d(int i) {
        byte[] bArr = this.b;
        int i2 = this.d;
        bArr[i2] = (byte) i;
        this.d = (i2 + 1) % this.a;
    }
}
