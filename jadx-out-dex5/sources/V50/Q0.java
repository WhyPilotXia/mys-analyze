package v50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Q0 extends org.chromium.net.AbstractC1310x.a {
    public final v50.AbstractC1679a1 f;
    public final java.lang.String g;
    public final org.chromium.net.AbstractC1285d.b h;
    public final java.util.concurrent.Executor i;
    public boolean m;
    public java.util.Collection<java.lang.Object> n;
    public boolean o;
    public int p;
    public boolean q;
    public int r;
    public final java.util.ArrayList<java.util.Map.Entry<java.lang.String, java.lang.String>> j = new java.util.ArrayList<>();
    public java.lang.String k = "POST";
    public int l = 3;
    public long s = -1;

    public Q0(java.lang.String url, org.chromium.net.AbstractC1285d.b callback, java.util.concurrent.Executor executor, v50.AbstractC1679a1 cronetEngine) {
        java.util.Objects.requireNonNull(url, "URL is required.");
        this.g = url;
        java.util.Objects.requireNonNull(callback, "Callback is required.");
        this.h = callback;
        java.util.Objects.requireNonNull(executor, "Executor is required.");
        this.i = executor;
        java.util.Objects.requireNonNull(cronetEngine, "CronetEngine is required.");
        this.f = cronetEngine;
    }

    @Override // org.chromium.net.AbstractC1310x.a, org.chromium.net.AbstractC1285d.a
    /* renamed from: k */
    public org.chromium.net.AbstractC1310x.a b(java.lang.Object annotation) {
        java.util.Objects.requireNonNull(annotation, "Invalid metrics annotation.");
        if (this.n == null) {
            this.n = new java.util.ArrayList();
        }
        this.n.add(annotation);
        return this;
    }

    @Override // org.chromium.net.AbstractC1310x.a, org.chromium.net.AbstractC1285d.a
    @android.annotation.SuppressLint({"WrongConstant"})
    /* renamed from: l */
    public org.chromium.net.AbstractC1310x d() {
        return this.f.B(this.g, this.h, this.i, this.k, this.j, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
    }

    @Override // org.chromium.net.AbstractC1310x.a, org.chromium.net.AbstractC1285d.a
    /* renamed from: p */
    public org.chromium.net.AbstractC1310x.a h(int tag) {
        this.o = true;
        this.p = tag;
        return this;
    }

    @Override // org.chromium.net.AbstractC1310x.a, org.chromium.net.AbstractC1285d.a
    /* renamed from: q */
    public org.chromium.net.AbstractC1310x.a i(int uid) {
        this.q = true;
        this.r = uid;
        return this;
    }

    @Override // org.chromium.net.AbstractC1310x.a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public v50.Q0 a(java.lang.String header, java.lang.String value) {
        java.util.Objects.requireNonNull(header, "Invalid header name.");
        java.util.Objects.requireNonNull(value, "Invalid header value.");
        this.j.add(new java.util.AbstractMap.SimpleImmutableEntry(header, value));
        return this;
    }

    @Override // org.chromium.net.AbstractC1285d.a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.AbstractC1310x.a c(long networkHandle) {
        this.s = networkHandle;
        return this;
    }

    @Override // org.chromium.net.AbstractC1310x.a
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public v50.Q0 e(boolean delayRequestHeadersUntilFirstFlush) {
        this.m = delayRequestHeadersUntilFirstFlush;
        return this;
    }

    @Override // org.chromium.net.AbstractC1310x.a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public v50.Q0 f(java.lang.String method) {
        java.util.Objects.requireNonNull(method, "Method is required.");
        this.k = method;
        return this;
    }

    @Override // org.chromium.net.AbstractC1310x.a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public v50.Q0 g(int priority) {
        this.l = priority;
        return this;
    }
}
