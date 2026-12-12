package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class A {
    public static final int b = 38;

    @i.O
    public final org.chromium.net.n0 a;

    public A(@i.O org.chromium.net.n0 backend) {
        if (!a()) {
            throw new java.lang.AssertionError(java.lang.String.format("This should have not been created: the Cronet API being used has an ApiLevel of %s, but setProxyOptions was added in ApiLevel %s", java.lang.Integer.valueOf(org.chromium.net.impl.VersionSafeCallbacks.a.b()), 38));
        }
        java.util.Objects.requireNonNull(backend);
        this.a = backend;
        if (backend.a().isEmpty()) {
            throw new java.lang.AssertionError("The list of proxies should never be empty, this is checked in the API layer");
        }
    }

    public static boolean a() {
        return org.chromium.net.impl.VersionSafeCallbacks.a.b() >= 38;
    }

    @i.O
    public java.util.List<org.chromium.net.impl.z> b() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<org.chromium.net.C1292g0> it = this.a.a().iterator();
        while (it.hasNext()) {
            org.chromium.net.C1292g0 next = it.next();
            arrayList.add(next == null ? null : new org.chromium.net.impl.z(next.c(), next.b()));
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    @i.O
    public w50.C1783c c() {
        w50.C1783c.b bVarS1 = w50.C1783c.S1();
        for (org.chromium.net.C1292g0 c1292g0 : this.a.a()) {
            w50.C1781a.b bVarP1 = w50.C1781a.P1();
            if (c1292g0 == null) {
                bVarP1.G1(w50.EnumC1787g.DIRECT);
            } else {
                bVarP1.R0(c1292g0.d());
                bVarP1.F1(c1292g0.e());
                int iF = c1292g0.f();
                if (iF == 0) {
                    bVarP1.G1(w50.EnumC1787g.HTTP);
                } else {
                    if (iF != 1) {
                        throw new java.lang.AssertionError(java.lang.String.format("Unknown Proxy.Scheme: %s. This should have been caught by the API layer", java.lang.Integer.valueOf(iF)));
                    }
                    bVarP1.G1(w50.EnumC1787g.HTTPS);
                }
            }
            bVarS1.E1((w50.C1781a) bVarP1.build());
        }
        return (w50.C1783c) bVarS1.build();
    }
}
