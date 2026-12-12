package C20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class b extends java.io.InputStream {
    public long a;

    public long b() {
        return e();
    }

    public void c(int i) {
        d(i);
    }

    public void d(long j) {
        if (j != -1) {
            this.a += j;
        }
    }

    public long e() {
        return this.a;
    }

    public void f(long j) {
        this.a -= j;
    }

    @java.lang.Deprecated
    public int getCount() {
        return (int) this.a;
    }
}
