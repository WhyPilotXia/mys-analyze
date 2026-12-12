package l60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends m60.O {
    public java.util.Map<e60.AbstractC0782b, java.util.Set<e60.InterfaceC0783b0>> C;
    public java.util.Map<e60.AbstractC0782b, java.util.Set<e60.InterfaceC0783b0>> D;
    public e60.n0 E;

    public class a implements java.util.Comparator<e60.InterfaceC0783b0> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
            long jC;
            long jC2;
            try {
                m60.J jB2 = l60.e.this.B2(interfaceC0783b0.a());
                m60.J jB22 = l60.e.this.B2(interfaceC0783b02.a());
                jC = c(jB2);
                jC2 = c(jB22);
            } catch (java.io.IOException unused) {
            }
            if (jC > jC2) {
                return -1;
            }
            if (jC < jC2) {
                return 1;
            }
            int iB = b(interfaceC0783b0) - b(interfaceC0783b02);
            return iB == 0 ? interfaceC0783b0.getName().compareTo(interfaceC0783b02.getName()) : iB;
        }

        public int b(e60.InterfaceC0783b0 interfaceC0783b0) {
            if (interfaceC0783b0.getName().startsWith(e60.C0805v.D)) {
                return 0;
            }
            if (interfaceC0783b0.getName().startsWith(e60.C0805v.B)) {
                return 1;
            }
            return interfaceC0783b0.getName().startsWith(e60.C0805v.C) ? 2 : 3;
        }

        public long c(m60.J j) {
            if (j instanceof m60.F) {
                return ((m60.F) j).l1();
            }
            if (!(j instanceof m60.M)) {
                return 0L;
            }
            m60.M m = (m60.M) j;
            try {
                l60.e.this.C2(m);
                e60.X xI1 = m.i1();
                if (xI1 != null) {
                    return xI1.g().getTime();
                }
                return 0L;
            } catch (java.io.IOException unused) {
                return 0L;
            }
        }
    }

    public e(e60.n0 n0Var) {
        super(n0Var);
        super.V2(m60.L.TOPO, true);
        this.C = new java.util.HashMap();
        this.E = n0Var;
    }

    @Override // m60.O
    public void V2(m60.L l, boolean z) {
        if (l == m60.L.TOPO && !z) {
            throw new java.lang.IllegalArgumentException(P50.a.d().Zb);
        }
        super.V2(l, z);
    }

    public void X2(java.lang.Iterable<e60.InterfaceC0783b0> iterable) throws java.io.IOException {
        java.util.Set<e60.InterfaceC0783b0> setSingleton;
        for (e60.InterfaceC0783b0 interfaceC0783b0 : iterable) {
            java.util.Set<e60.InterfaceC0783b0> set = this.C.get(interfaceC0783b0.a());
            if (set == null) {
                setSingleton = java.util.Collections.singleton(interfaceC0783b0);
            } else {
                java.util.HashSet hashSet = new java.util.HashSet(set);
                hashSet.add(interfaceC0783b0);
                setSingleton = hashSet;
            }
            this.C.put(interfaceC0783b0.a(), setSingleton);
        }
    }

    public final e60.InterfaceC0783b0[] Y2(e60.AbstractC0782b abstractC0782b) {
        if (this.D == null) {
            this.D = this.E.w();
            for (java.util.Map.Entry<e60.AbstractC0782b, java.util.Set<e60.InterfaceC0783b0>> entry : this.C.entrySet()) {
                java.util.Set<e60.InterfaceC0783b0> set = this.D.get(entry.getKey());
                java.util.Set<e60.InterfaceC0783b0> value = entry.getValue();
                if (set != null) {
                    if (value.size() == 1) {
                        value = new java.util.HashSet(value);
                    }
                    value.addAll(set);
                }
                this.D.put(entry.getKey(), value);
            }
            this.C.clear();
            this.C = null;
        }
        java.util.Set<e60.InterfaceC0783b0> set2 = this.D.get(abstractC0782b);
        if (set2 == null) {
            return l60.C1113b.C;
        }
        e60.InterfaceC0783b0[] interfaceC0783b0Arr = (e60.InterfaceC0783b0[]) set2.toArray(new e60.InterfaceC0783b0[0]);
        java.util.Arrays.sort(interfaceC0783b0Arr, new l60.e.a());
        return interfaceC0783b0Arr;
    }

    @Override // m60.O
    public void dispose() {
        super.dispose();
        java.util.Map<e60.AbstractC0782b, java.util.Set<e60.InterfaceC0783b0>> map = this.D;
        if (map != null) {
            map.clear();
            this.D = null;
        }
        java.util.Map<e60.AbstractC0782b, java.util.Set<e60.InterfaceC0783b0>> map2 = this.C;
        if (map2 != null) {
            map2.clear();
            this.C = null;
        }
        this.E = null;
    }

    @Override // m60.O
    public m60.F p0(e60.AbstractC0782b abstractC0782b) {
        return new l60.C1113b(abstractC0782b);
    }

    @Override // m60.O
    public m60.F y2() throws java.io.IOException {
        l60.C1113b c1113b = (l60.C1113b) super.y2();
        if (c1113b != null) {
            c1113b.z = Y2(c1113b);
        }
        return c1113b;
    }
}
