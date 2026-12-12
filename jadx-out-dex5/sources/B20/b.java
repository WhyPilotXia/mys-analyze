package B20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {
    public final java.util.Set<B20.a> a = new java.util.LinkedHashSet();

    public void a(t20.InterfaceC1576a interfaceC1576a, java.io.InputStream inputStream) {
        b(interfaceC1576a, inputStream, true);
    }

    public void b(t20.InterfaceC1576a interfaceC1576a, java.io.InputStream inputStream, boolean z) {
        c(new B20.a(interfaceC1576a, inputStream, z));
    }

    public final void c(B20.a aVar) {
        if (2 != aVar.e() || aVar.b() == null) {
            return;
        }
        if (!this.a.isEmpty()) {
            java.util.Iterator<B20.a> it = this.a.iterator();
            while (it.hasNext()) {
                B20.a next = it.next();
                if (next.e() == 2 && next.a() != null && next.a().equals(aVar.a())) {
                    if (aVar.c()) {
                        it.remove();
                        this.a.add(aVar);
                        return;
                    }
                    return;
                }
            }
        }
        this.a.add(aVar);
    }

    public final void d(B20.a aVar) {
        java.lang.String name;
        if ((1 == aVar.e() || 4 == aVar.e()) && aVar.d() != null) {
            java.lang.String strD = aVar.d();
            if (strD != null && !this.a.isEmpty()) {
                java.util.Iterator<B20.a> it = this.a.iterator();
                while (it.hasNext()) {
                    B20.a next = it.next();
                    if (next.e() == 2 && next.a() != null && (name = next.a().getName()) != null) {
                        if (1 != aVar.e() || !strD.equals(name)) {
                            if (4 == aVar.e()) {
                                if (name.matches(strD + "/.*")) {
                                }
                            }
                        }
                        it.remove();
                    }
                }
            }
            this.a.add(aVar);
        }
    }

    public void e(java.lang.String str) {
        d(new B20.a(str, 1));
    }

    public void f(java.lang.String str) {
        d(new B20.a(str, 4));
    }

    public java.util.Set<B20.a> g() {
        return new java.util.LinkedHashSet(this.a);
    }
}
