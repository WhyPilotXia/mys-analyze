package B20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public final java.util.Set<B20.a> a;

    public interface a {
        java.io.InputStream getInputStream() throws java.io.IOException;

        boolean hasNext() throws java.io.IOException;

        t20.InterfaceC1576a next();
    }

    public static class b implements B20.c.a {
        public final t20.AbstractC1578c a;
        public t20.InterfaceC1576a b;

        public b(t20.AbstractC1578c abstractC1578c) {
            this.a = abstractC1578c;
        }

        @Override // B20.c.a
        public java.io.InputStream getInputStream() {
            return this.a;
        }

        @Override // B20.c.a
        public boolean hasNext() throws java.io.IOException {
            t20.InterfaceC1576a interfaceC1576aG = this.a.g();
            this.b = interfaceC1576aG;
            return interfaceC1576aG != null;
        }

        @Override // B20.c.a
        public t20.InterfaceC1576a next() {
            return this.b;
        }
    }

    /* renamed from: B20.c$c, reason: collision with other inner class name */
    public static class C0003c implements B20.c.a {
        public final org.apache.commons.compress.archivers.zip.e0 a;
        public final java.util.Enumeration<org.apache.commons.compress.archivers.zip.P> b;
        public org.apache.commons.compress.archivers.zip.P c;

        public C0003c(org.apache.commons.compress.archivers.zip.e0 e0Var) {
            this.a = e0Var;
            this.b = e0Var.x();
        }

        @Override // B20.c.a
        public java.io.InputStream getInputStream() throws java.io.IOException {
            return this.a.B(this.c);
        }

        @Override // B20.c.a
        public boolean hasNext() {
            return this.b.hasMoreElements();
        }

        @Override // B20.c.a
        public t20.InterfaceC1576a next() {
            org.apache.commons.compress.archivers.zip.P pNextElement = this.b.nextElement();
            this.c = pNextElement;
            return pNextElement;
        }
    }

    public c(B20.b bVar) {
        this.a = bVar.g();
    }

    public final void a(java.io.InputStream inputStream, t20.AbstractC1579d abstractC1579d, t20.InterfaceC1576a interfaceC1576a) throws java.io.IOException {
        abstractC1579d.o(interfaceC1576a);
        Y20.r.b(inputStream, abstractC1579d);
        abstractC1579d.b();
    }

    public final boolean b(java.util.Set<B20.a> set, t20.InterfaceC1576a interfaceC1576a) {
        java.lang.String name = interfaceC1576a.getName();
        if (set.isEmpty()) {
            return false;
        }
        for (B20.a aVar : set) {
            int iE = aVar.e();
            java.lang.String strD = aVar.d();
            if (iE == 1 && name.equals(strD)) {
                return true;
            }
            if (iE == 4) {
                if (name.startsWith(strD + K50.c.r)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final B20.d c(B20.c.a aVar, t20.AbstractC1579d abstractC1579d) throws java.io.IOException {
        B20.d dVar = new B20.d();
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(this.a);
        java.util.Iterator<B20.a> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            B20.a next = it.next();
            if (next.e() == 2 && next.c()) {
                a(next.b(), abstractC1579d, next.a());
                it.remove();
                dVar.a(next.a().getName());
            }
        }
        while (aVar.hasNext()) {
            t20.InterfaceC1576a next2 = aVar.next();
            java.util.Iterator<B20.a> it2 = linkedHashSet.iterator();
            while (true) {
                if (it2.hasNext()) {
                    B20.a next3 = it2.next();
                    int iE = next3.e();
                    java.lang.String name = next2.getName();
                    if (iE != 1 || name == null) {
                        if (iE == 4 && name != null) {
                            if (name.startsWith(next3.d() + K50.c.r)) {
                                dVar.c(name);
                                break;
                            }
                        }
                    } else if (name.equals(next3.d())) {
                        it2.remove();
                        dVar.c(name);
                        break;
                    }
                } else if (!b(linkedHashSet, next2) && !dVar.g(next2.getName())) {
                    a(aVar.getInputStream(), abstractC1579d, next2);
                    dVar.b(next2.getName());
                }
            }
        }
        java.util.Iterator<B20.a> it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            B20.a next4 = it3.next();
            if (next4.e() == 2 && !next4.c() && !dVar.g(next4.a().getName())) {
                a(next4.b(), abstractC1579d, next4.a());
                it3.remove();
                dVar.a(next4.a().getName());
            }
        }
        abstractC1579d.g();
        return dVar;
    }

    public B20.d d(org.apache.commons.compress.archivers.zip.e0 e0Var, t20.AbstractC1579d abstractC1579d) throws java.io.IOException {
        return c(new B20.c.C0003c(e0Var), abstractC1579d);
    }

    public B20.d e(t20.AbstractC1578c abstractC1578c, t20.AbstractC1579d abstractC1579d) throws java.io.IOException {
        return c(new B20.c.b(abstractC1578c), abstractC1579d);
    }
}
