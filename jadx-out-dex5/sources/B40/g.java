package b40;

@Q30.d
@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g implements b40.f {
    public static final int c = 2;
    public final java.util.concurrent.ConcurrentHashMap<c40.C0547b, java.lang.Integer> a;
    public volatile int b;

    public g(int i) {
        this.a = new java.util.concurrent.ConcurrentHashMap<>();
        d(i);
    }

    @Override // b40.f
    public int a(c40.C0547b c0547b) {
        if (c0547b == null) {
            throw new java.lang.IllegalArgumentException("HTTP route may not be null.");
        }
        java.lang.Integer num = this.a.get(c0547b);
        return num != null ? num.intValue() : this.b;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.b;
    }

    public void d(int i) {
        if (i < 1) {
            throw new java.lang.IllegalArgumentException("The maximum must be greater than 0.");
        }
        this.b = i;
    }

    public void e(c40.C0547b c0547b, int i) {
        if (c0547b == null) {
            throw new java.lang.IllegalArgumentException("HTTP route may not be null.");
        }
        if (i < 1) {
            throw new java.lang.IllegalArgumentException("The maximum must be greater than 0.");
        }
        this.a.put(c0547b, java.lang.Integer.valueOf(i));
    }

    public void f(java.util.Map<c40.C0547b, java.lang.Integer> map) {
        if (map == null) {
            return;
        }
        this.a.clear();
        this.a.putAll(map);
    }

    public java.lang.String toString() {
        return this.a.toString();
    }

    public g() {
        this(2);
    }
}
