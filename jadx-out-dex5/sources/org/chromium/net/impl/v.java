package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v extends org.chromium.net.impl.u {
    public org.chromium.net.impl.VersionSafeCallbacks.c z;

    public v(android.content.Context context) {
        super(context);
    }

    @Override // org.chromium.net.impl.h
    public org.chromium.net.impl.VersionSafeCallbacks.c P() {
        return this.z;
    }

    @Override // org.chromium.net.impl.u, org.chromium.net.impl.h, org.chromium.net.I
    /* renamed from: Z */
    public org.chromium.net.impl.h q(org.chromium.net.AbstractC1305s.a.b loader) {
        this.z = new org.chromium.net.impl.VersionSafeCallbacks.c(loader);
        return this;
    }
}
