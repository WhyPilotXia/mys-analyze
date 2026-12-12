package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class G extends org.apache.commons.compress.archivers.zip.AbstractC1267n {
    public int d;
    public org.apache.commons.compress.archivers.zip.AbstractC1267n.b e;

    public G() {
        super(new org.apache.commons.compress.archivers.zip.h0(21));
    }

    @Override // org.apache.commons.compress.archivers.zip.AbstractC1267n, org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        h(4, i2);
        super.b(bArr, i, i2);
        this.d = org.apache.commons.compress.archivers.zip.h0.e(bArr, i);
        this.e = org.apache.commons.compress.archivers.zip.AbstractC1267n.b.getAlgorithmByCode(org.apache.commons.compress.archivers.zip.h0.e(bArr, i + 2));
    }

    public org.apache.commons.compress.archivers.zip.AbstractC1267n.b k() {
        return this.e;
    }

    public int l() {
        return this.d;
    }
}
