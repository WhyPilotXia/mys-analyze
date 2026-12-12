package org.chromium.base;

@Lw.m
@Mw.d("base::android")
@com.google.errorprone.annotations.DoNotMock("This is a simple value object.")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class Token extends org.chromium.base.TokenBase {
    public static final java.lang.String c = "low";
    public static final java.lang.String d = "high";

    @i.n0
    public interface a {
        org.chromium.base.Token a();
    }

    @internal.org.jni_zero.CalledByNative
    public Token(long high, long low) {
        super(high, low);
    }

    public static org.chromium.base.Token a() {
        return org.chromium.base.k.b().a();
    }

    public static org.chromium.base.Token f(android.os.Bundle bundle) {
        if (bundle != null && bundle.containsKey(d) && bundle.containsKey(c)) {
            return new org.chromium.base.Token(bundle.getLong(d), bundle.getLong(c));
        }
        return null;
    }

    public long b() {
        return this.a;
    }

    public long c() {
        return this.b;
    }

    public boolean e() {
        return this.a == 0 && this.b == 0;
    }

    public android.os.Bundle g() {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putLong(d, b());
        bundle.putLong(c, c());
        return bundle;
    }

    public java.lang.String toString() {
        return java.lang.String.format("%016X%016X", java.lang.Long.valueOf(this.a), java.lang.Long.valueOf(this.b));
    }
}
