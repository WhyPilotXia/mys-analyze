package z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q {
    public static final int d = Integer.MAX_VALUE;
    public static final boolean e = false;
    public static final boolean f = false;
    public static final z20.q g = new z20.q(Integer.MAX_VALUE, false, false);
    public final int a;
    public final boolean b;
    public final boolean c;

    public static class b {
        public int a = Integer.MAX_VALUE;
        public boolean b = false;
        public boolean c = false;

        public z20.q a() {
            return new z20.q(this.a, this.b, this.c);
        }

        public z20.q.b b(int i) {
            this.a = i;
            return this;
        }

        public z20.q.b c(boolean z) {
            this.c = z;
            return this;
        }

        public z20.q.b d(boolean z) {
            this.b = z;
            return this;
        }
    }

    public static z20.q.b a() {
        return new z20.q.b();
    }

    public int b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }

    public boolean d() {
        return this.b;
    }

    public q(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }
}
