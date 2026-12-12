package v50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H1 extends org.chromium.net.t0 {
    public final java.lang.String d;
    public final java.util.Collection<java.lang.Object> e;
    public final org.chromium.net.t0.b f;
    public final int g;

    @i.Q
    public final org.chromium.net.E0 h;

    @i.Q
    public final org.chromium.net.AbstractC1306t i;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface a {
    }

    public H1(java.lang.String url, java.util.Collection<java.lang.Object> annotations, org.chromium.net.t0.b metrics, int finishedReason, @i.Q org.chromium.net.E0 responseInfo, @i.Q org.chromium.net.AbstractC1306t exception) {
        this.d = url;
        this.e = annotations;
        this.f = metrics;
        this.g = finishedReason;
        this.h = responseInfo;
        this.i = exception;
    }

    @Override // org.chromium.net.t0
    public java.util.Collection<java.lang.Object> a() {
        java.util.Collection<java.lang.Object> collection = this.e;
        return collection == null ? java.util.Collections.emptyList() : collection;
    }

    @Override // org.chromium.net.t0
    @i.Q
    public org.chromium.net.AbstractC1306t b() {
        return this.i;
    }

    @Override // org.chromium.net.t0
    public int c() {
        return this.g;
    }

    @Override // org.chromium.net.t0
    public org.chromium.net.t0.b d() {
        return this.f;
    }

    @Override // org.chromium.net.t0
    @i.Q
    public org.chromium.net.E0 e() {
        return this.h;
    }

    @Override // org.chromium.net.t0
    public java.lang.String f() {
        return this.d;
    }
}
