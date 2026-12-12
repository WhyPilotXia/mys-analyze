package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1257d extends Y20.b {
    public C1257d(java.io.InputStream inputStream) {
        super(inputStream, java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    public int r() throws java.io.IOException {
        return (int) j(1);
    }

    public long s(int i) throws java.io.IOException {
        if (i >= 0 && i <= 8) {
            return j(i);
        }
        throw new java.io.IOException("Trying to read " + i + " bits, at most 8 are allowed");
    }

    public int w() throws java.io.IOException {
        return (int) j(8);
    }
}
