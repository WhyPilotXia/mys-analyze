package H20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public long b;
    public java.lang.String c;
    public java.lang.String d;
    public int a = -1;
    public int e = 255;
    public int f = 512;

    public int a() {
        return this.f;
    }

    public java.lang.String b() {
        return this.d;
    }

    public int c() {
        return this.a;
    }

    public java.lang.String d() {
        return this.c;
    }

    public long e() {
        return this.b;
    }

    public int f() {
        return this.e;
    }

    public void g(int i) {
        if (i > 0) {
            this.f = i;
            return;
        }
        throw new java.lang.IllegalArgumentException("invalid buffer size: " + i);
    }

    public void h(java.lang.String str) {
        this.d = str;
    }

    public void i(int i) {
        if (i >= -1 && i <= 9) {
            this.a = i;
            return;
        }
        throw new java.lang.IllegalArgumentException("Invalid gzip compression level: " + i);
    }

    public void j(java.lang.String str) {
        this.c = str;
    }

    public void k(long j) {
        this.b = j;
    }

    public void l(int i) {
        this.e = i;
    }
}
