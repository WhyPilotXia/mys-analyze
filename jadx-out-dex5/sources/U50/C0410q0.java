package U50;

/* renamed from: U50.q0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0410q0 extends U50.G {
    public static final e60.M w = e60.M.P0();
    public e60.AbstractC0782b u;
    public boolean v;

    public C0410q0(java.io.File file) {
        super(file);
        this.u = w;
    }

    public static U50.C0410q0 z(java.io.File file) {
        return new U50.C0410q0(file);
    }

    public void A(e60.AbstractC0782b abstractC0782b) {
        this.u = abstractC0782b;
    }

    public boolean B() {
        return this.v;
    }

    @Override // U50.G
    public boolean e(java.io.File file) {
        if (!super.e(file)) {
            return false;
        }
        if (w() || t() || !v()) {
            return true;
        }
        return x(file);
    }

    @Override // U50.G
    public java.lang.String toString() {
        return "PackFileSnapshot [checksum=" + this.u + org.slf4j.helpers.c.f + super.toString() + "]";
    }

    public boolean x(java.io.File file) {
        e60.AbstractC0782b abstractC0782b = this.u;
        boolean z = (abstractC0782b == w || abstractC0782b.w(y(file))) ? false : true;
        this.v = z;
        return z;
    }

    public final e60.AbstractC0782b y(java.io.File file) {
        java.lang.Throwable th = null;
        try {
            java.io.RandomAccessFile randomAccessFile = new java.io.RandomAccessFile(file, "r");
            try {
                randomAccessFile.seek(randomAccessFile.length() - 20);
                byte[] bArr = new byte[20];
                randomAccessFile.readFully(bArr, 0, 20);
                return e60.M.v0(bArr);
            } finally {
                randomAccessFile.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (java.io.IOException unused) {
                    return w;
                }
            }
            throw null;
        }
    }
}
