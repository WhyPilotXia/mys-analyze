package y20;

/* renamed from: y20.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1876b extends org.apache.commons.compress.archivers.zip.U {
    public C1876b(java.io.InputStream inputStream) {
        super(inputStream);
    }

    public static boolean m0(byte[] bArr, int i) {
        return org.apache.commons.compress.archivers.zip.U.m0(bArr, i);
    }

    @Override // org.apache.commons.compress.archivers.zip.U, t20.AbstractC1578c
    public t20.InterfaceC1576a g() throws java.io.IOException {
        return m1();
    }

    public y20.C1875a m1() throws java.util.zip.DataFormatException, java.io.IOException {
        org.apache.commons.compress.archivers.zip.P pA0 = a0();
        if (pA0 == null) {
            return null;
        }
        return new y20.C1875a(pA0);
    }

    public C1876b(java.io.InputStream inputStream, java.lang.String str) {
        super(inputStream, str);
    }
}
