package y20;

/* renamed from: y20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1875a extends org.apache.commons.compress.archivers.zip.P {
    public final java.util.jar.Attributes A;
    public final java.security.cert.Certificate[] B;

    public C1875a(java.util.zip.ZipEntry zipEntry) throws java.util.zip.ZipException {
        super(zipEntry);
        this.A = null;
        this.B = null;
    }

    @java.lang.Deprecated
    public java.security.cert.Certificate[] i0() {
        java.security.cert.Certificate[] certificateArr = this.B;
        if (certificateArr == null) {
            return null;
        }
        int length = certificateArr.length;
        java.security.cert.Certificate[] certificateArr2 = new java.security.cert.Certificate[length];
        java.lang.System.arraycopy(certificateArr, 0, certificateArr2, 0, length);
        return certificateArr2;
    }

    @java.lang.Deprecated
    public java.util.jar.Attributes j0() {
        return this.A;
    }

    public C1875a(java.lang.String str) {
        super(str);
        this.A = null;
        this.B = null;
    }

    public C1875a(org.apache.commons.compress.archivers.zip.P p) throws java.util.zip.ZipException {
        super(p);
        this.A = null;
        this.B = null;
    }

    public C1875a(java.util.jar.JarEntry jarEntry) throws java.util.zip.ZipException {
        super(jarEntry);
        this.A = null;
        this.B = null;
    }
}
