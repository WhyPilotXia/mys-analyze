package y20;

/* renamed from: y20.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1877c extends org.apache.commons.compress.archivers.zip.V {
    public boolean S3;

    public C1877c(java.io.OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.apache.commons.compress.archivers.zip.V, t20.AbstractC1579d
    public void o(t20.InterfaceC1576a interfaceC1576a) throws java.io.IOException {
        if (!this.S3) {
            ((org.apache.commons.compress.archivers.zip.P) interfaceC1576a).d(org.apache.commons.compress.archivers.zip.C1265l.h());
            this.S3 = true;
        }
        super.o(interfaceC1576a);
    }

    public C1877c(java.io.OutputStream outputStream, java.lang.String str) {
        super(outputStream);
        m1(str);
    }
}
