package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class L0 extends org.eclipse.jgit.transport.Z {
    public java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> f = java.util.Collections.emptyMap();

    public org.eclipse.jgit.transport.X0 k(java.lang.String str) {
        return this.f.get(str);
    }

    public java.util.Collection<org.eclipse.jgit.transport.X0> l() {
        return java.util.Collections.unmodifiableCollection(this.f.values());
    }

    public void m(java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> map) {
        this.f = map;
    }
}
