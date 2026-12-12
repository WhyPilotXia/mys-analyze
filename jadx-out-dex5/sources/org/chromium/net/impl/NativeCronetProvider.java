package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class NativeCronetProvider extends org.chromium.net.AbstractC1307u {
    public static final java.lang.String k = "Cronet_OverrideNativeCronetWithHttpEngine";
    public final org.chromium.net.impl.HttpEngineNativeProvider j;

    @Lw.s("CronetProvider.java")
    public NativeCronetProvider(android.content.Context context) {
        super(context);
        this.j = new org.chromium.net.impl.HttpEngineNativeProvider(this.a);
    }

    @Override // org.chromium.net.AbstractC1307u
    public org.chromium.net.AbstractC1305s.a c() {
        return j() ? this.j.c() : new org.chromium.net.AbstractC1311y.a(new org.chromium.net.impl.v(this.a));
    }

    public boolean equals(java.lang.Object other) {
        return other == this || ((other instanceof org.chromium.net.impl.NativeCronetProvider) && this.a.equals(((org.chromium.net.impl.NativeCronetProvider) other).a));
    }

    @Override // org.chromium.net.AbstractC1307u
    public java.lang.String f() {
        return org.chromium.net.AbstractC1307u.b;
    }

    @Override // org.chromium.net.AbstractC1307u
    public java.lang.String g() {
        return j() ? this.j.g() : org.chromium.net.impl.ImplVersion.getCronetVersion();
    }

    @Override // org.chromium.net.AbstractC1307u
    public boolean h() {
        return true;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{org.chromium.net.impl.NativeCronetProvider.class, this.a});
    }

    public final boolean j() {
        u50.C1635q.b bVar;
        return org.chromium.net.impl.HttpEngineNativeProvider.j() && (bVar = org.chromium.net.impl.r.a(this.a, org.chromium.net.impl.k.d.CRONET_SOURCE_STATICALLY_LINKED).b().get(k)) != null && bVar.d();
    }
}
