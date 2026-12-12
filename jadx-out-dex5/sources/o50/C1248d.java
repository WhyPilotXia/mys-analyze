package o50;

/* renamed from: o50.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1248d<T> {
    public final org.chromium.net.E0 a;

    @i.Q
    public final T b;

    public C1248d(org.chromium.net.E0 urlResponseInfo, @i.Q T responseBody) {
        this.a = urlResponseInfo;
        this.b = responseBody;
    }

    @i.Q
    public T a() {
        return this.b;
    }

    public org.chromium.net.E0 b() {
        return this.a;
    }

    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof o50.C1248d)) {
            return false;
        }
        o50.C1248d c1248d = (o50.C1248d) o;
        return java.util.Objects.equals(this.a, c1248d.a) && java.util.Objects.equals(this.b, c1248d.b);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.a, this.b);
    }
}
