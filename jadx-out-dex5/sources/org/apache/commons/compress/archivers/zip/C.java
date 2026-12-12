package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C extends L20.a {
    public static final int p = 13;
    public static final int q = 8192;
    public final boolean[] o;

    public C(java.io.InputStream inputStream) throws java.io.IOException {
        super(inputStream, java.nio.ByteOrder.LITTLE_ENDIAN);
        m0(9);
        R(13);
        this.o = new boolean[B()];
        for (int i = 0; i < 256; i++) {
            this.o[i] = true;
        }
        v0(w() + 1);
    }

    @Override // L20.a
    public int g(int i, byte b) throws java.io.IOException {
        int iP = P();
        while (iP < 8192 && this.o[iP]) {
            iP++;
        }
        v0(iP);
        int iJ = j(i, b, 8192);
        if (iJ >= 0) {
            this.o[iJ] = true;
        }
        return iJ;
    }

    @Override // L20.a
    public int r() throws java.io.IOException {
        int iA0 = a0();
        if (iA0 < 0) {
            return -1;
        }
        boolean z = false;
        if (iA0 != w()) {
            if (!this.o[iA0]) {
                iA0 = o();
                z = true;
            }
            return s(iA0, z);
        }
        int iA02 = a0();
        if (iA02 < 0) {
            throw new java.io.IOException("Unexpected EOF;");
        }
        if (iA02 == 1) {
            if (x() >= 13) {
                throw new java.io.IOException("Attempt to increase code size beyond maximum");
            }
            Q();
        } else {
            if (iA02 != 2) {
                throw new java.io.IOException("Invalid clear code subcode " + iA02);
            }
            w0();
            v0(w() + 1);
        }
        return 0;
    }

    public final void w0() {
        boolean[] zArr = new boolean[8192];
        int i = 0;
        while (true) {
            boolean[] zArr2 = this.o;
            if (i >= zArr2.length) {
                break;
            }
            if (zArr2[i] && z(i) != -1) {
                zArr[z(i)] = true;
            }
            i++;
        }
        for (int iW = w() + 1; iW < 8192; iW++) {
            if (!zArr[iW]) {
                this.o[iW] = false;
                p0(iW, -1);
            }
        }
    }
}
