package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class Z {
    public org.eclipse.jgit.transport.G1 b;
    public java.lang.StringBuilder d;
    public java.lang.String e;
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> a = java.util.Collections.emptyMap();
    public final java.util.SortedMap<java.lang.String, org.eclipse.jgit.transport.C1357o1> c = new java.util.TreeMap();

    public void a(org.eclipse.jgit.transport.C1357o1 c1357o1) {
        this.c.put(c1357o1.c(), c1357o1);
    }

    public void b(java.lang.String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        if (this.d == null) {
            this.d = new java.lang.StringBuilder();
        }
        this.d.append(str);
        if (str.endsWith(b60.C0535b.h)) {
            return;
        }
        this.d.append('\n');
    }

    public final e60.InterfaceC0783b0 c(java.lang.String str) {
        return this.a.get(str);
    }

    public java.util.Collection<e60.InterfaceC0783b0> d() {
        return java.util.Collections.unmodifiableCollection(this.a.values());
    }

    public java.lang.String e() {
        java.lang.StringBuilder sb = this.d;
        return sb != null ? sb.toString() : "";
    }

    public java.lang.String f() {
        return this.e;
    }

    public org.eclipse.jgit.transport.C1357o1 g(java.lang.String str) {
        return this.c.get(str);
    }

    public java.util.Collection<org.eclipse.jgit.transport.C1357o1> h() {
        return java.util.Collections.unmodifiableCollection(this.c.values());
    }

    public org.eclipse.jgit.transport.G1 i() {
        return this.b;
    }

    public void j(org.eclipse.jgit.transport.G1 g1, java.util.Map<java.lang.String, e60.InterfaceC0783b0> map) {
        this.b = g1;
        this.a = map;
    }
}
