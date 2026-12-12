package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class F extends org.eclipse.jgit.transport.Z {
    public final java.util.List<org.eclipse.jgit.transport.C> f = new java.util.ArrayList();
    public final java.util.Map<java.lang.String, org.eclipse.jgit.transport.F> g = new java.util.HashMap();

    public void k(org.eclipse.jgit.transport.C c) {
        if (c.b) {
            return;
        }
        this.f.add(c);
    }

    public void l(java.lang.String str, org.eclipse.jgit.transport.F f) {
        this.g.put(str, f);
    }

    public java.util.Map<java.lang.String, org.eclipse.jgit.transport.F> m() {
        return java.util.Collections.unmodifiableMap(this.g);
    }
}
