package t20;

/* renamed from: t20.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1578c extends java.io.InputStream {
    public static final int c = 255;
    public final byte[] a = new byte[1];
    public long b;

    public boolean c(t20.InterfaceC1576a interfaceC1576a) {
        return true;
    }

    public void d(int i) {
        e(i);
    }

    public void e(long j) {
        if (j != -1) {
            this.b += j;
        }
    }

    public long f() {
        return this.b;
    }

    public abstract t20.InterfaceC1576a g() throws java.io.IOException;

    @java.lang.Deprecated
    public int getCount() {
        return (int) this.b;
    }

    public void j(long j) {
        this.b -= j;
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (read(this.a, 0, 1) == -1) {
            return -1;
        }
        return this.a[0] & v60.C1740a.b;
    }
}
