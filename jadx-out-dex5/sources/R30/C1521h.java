package r30;

/* renamed from: r30.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1521h extends r30.C1514a {
    public final int[] l;

    public C1521h(int i, int i2, int i3, byte[] bArr) throws Z20.h, java.io.IOException {
        super(i, i2, i3, bArr);
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
        if (i % 3 != 0) {
            throw new Z20.h("PLTE: wrong length: " + i);
        }
        int i4 = i / 3;
        this.l = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            this.l[i5] = ((b30.C0522d.r("red[" + i5 + "]", byteArrayInputStream, "Not a Valid Png File: PLTE Corrupt") & v60.C1740a.b) << 16) | (-16777216) | ((b30.C0522d.r("green[" + i5 + "]", byteArrayInputStream, "Not a Valid Png File: PLTE Corrupt") & v60.C1740a.b) << 8) | (b30.C0522d.r("blue[" + i5 + "]", byteArrayInputStream, "Not a Valid Png File: PLTE Corrupt") & v60.C1740a.b);
        }
    }

    public void r(org.apache.commons.imaging.formats.png.d dVar) {
        int i = 0;
        while (true) {
            int[] iArr = this.l;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = dVar.a(iArr[i]);
            i++;
        }
    }

    public int s(int i) throws Z20.h {
        if (i >= 0) {
            int[] iArr = this.l;
            if (i < iArr.length) {
                return iArr[i];
            }
        }
        throw new Z20.h("PNG: unknown Palette reference: " + i);
    }

    public int[] u() {
        return (int[]) this.l.clone();
    }
}
