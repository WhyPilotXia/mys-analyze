package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u {
    public static final int b = 32;
    public static final int c = 4;
    public static final int d = 512;
    public static final int e = 1024;
    public static final int f = 2;
    public static final int g = 1024;
    public static final int h = 16;
    public static final int i = 64;
    public static final int j = 128;
    public static final int k = 256;
    public static final int l = 2048;
    public static final int m = 1;
    public static final int n = -8184;
    public final int a;

    public u(int i2) throws S20.G {
        if ((i2 & n) != 0) {
            throw new S20.G("Some unused flags are non-zero");
        }
        this.a = i2;
    }

    public boolean a() {
        return (this.a & 4) != 0;
    }

    public boolean b() {
        return (this.a & 16) != 0;
    }

    public boolean c() {
        return (this.a & 2) != 0;
    }

    public boolean d() {
        return (this.a & 512) != 0;
    }

    public boolean e() {
        return (this.a & 1024) != 0;
    }

    public boolean f() {
        return (this.a & 1024) != 0;
    }

    public boolean g() {
        return (this.a & 64) != 0;
    }

    public boolean h() {
        return (this.a & 128) != 0;
    }

    public boolean i() {
        return (this.a & 256) != 0;
    }

    public boolean j() {
        return (this.a & 2048) != 0;
    }

    public boolean k() {
        return (this.a & 1) != 0;
    }

    public boolean l() {
        return (this.a & 32) != 0;
    }
}
