package org.chromium.base;

@Lw.m
@Mw.d("base::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class TokenBase {
    public final long a;
    public final long b;

    public TokenBase(long high, long low) {
        this.a = high;
        this.b = low;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof org.chromium.base.TokenBase)) {
            return false;
        }
        org.chromium.base.TokenBase tokenBase = (org.chromium.base.TokenBase) obj;
        return tokenBase.a == this.a && tokenBase.b == this.b;
    }

    @internal.org.jni_zero.CalledByNative
    public final long getHighForSerialization() {
        return this.a;
    }

    @internal.org.jni_zero.CalledByNative
    public final long getLowForSerialization() {
        return this.b;
    }

    public int hashCode() {
        long j = this.b;
        long j2 = this.a;
        return (((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }
}
