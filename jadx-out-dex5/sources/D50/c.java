package D50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final java.lang.String e = "[attr]";
    public static final java.lang.String f = "binary";
    public static final java.util.List<D50.a> g = new D50.g("[attr]binary", "-diff -merge -text").a();
    public static volatile /* synthetic */ int[] h;
    public static volatile /* synthetic */ int[] i;
    public final t60.C1601g a;
    public final D50.d b;
    public final D50.d c;
    public final java.util.Map<java.lang.String, java.util.List<D50.a>> d;

    public c(t60.C1601g c1601g) throws java.io.IOException {
        java.util.HashMap map = new java.util.HashMap();
        this.d = map;
        this.a = c1601g;
        D50.e eVarR = c1601g.r();
        D50.d dVarB = eVarR != null ? eVarR.b() : null;
        this.b = dVarB;
        D50.d dVarA = eVarR != null ? eVarR.a() : null;
        this.c = dVarA;
        D50.d dVarC = c(c1601g, (t60.AbstractC1603i) k((t60.AbstractC1603i) c1601g.w0(t60.AbstractC1603i.class)), (G50.k) k((G50.k) c1601g.w0(G50.k.class)), (t60.C1596b) k((t60.C1596b) c1601g.w0(t60.C1596b.class)));
        map.put("binary", g);
        D50.d[] dVarArr = {dVarB, dVarC, dVarA};
        for (int i2 = 0; i2 < 3; i2++) {
            D50.d dVar = dVarArr[i2];
            if (dVar != null) {
                for (D50.g gVar : dVar.b()) {
                    if (gVar.b().startsWith(e)) {
                        this.d.put(gVar.b().substring(6).trim(), gVar.a());
                    }
                }
            }
        }
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = h;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[D50.a.EnumC0012a.valuesCustom().length];
        try {
            iArr2[D50.a.EnumC0012a.CUSTOM.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[D50.a.EnumC0012a.SET.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[D50.a.EnumC0012a.UNSET.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[D50.a.EnumC0012a.UNSPECIFIED.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        h = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] b() {
        int[] iArr = i;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[t60.C1601g.a.valuesCustom().length];
        try {
            iArr2[t60.C1601g.a.CHECKIN_OP.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[t60.C1601g.a.CHECKOUT_OP.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        i = iArr2;
        return iArr2;
    }

    public static D50.d c(t60.C1601g c1601g, @A50.b t60.AbstractC1603i abstractC1603i, @A50.b G50.k kVar, @A50.b t60.C1596b c1596b) throws java.io.IOException {
        D50.d dVarP;
        int i2 = b()[c1601g.k0().ordinal()];
        if (i2 == 1) {
            dVarP = c1596b != null ? c1596b.P(c1601g.a0()) : null;
            if (dVarP == null && kVar != null) {
                dVarP = kVar.M(c1601g.a0());
            }
            return (dVarP != null || abstractC1603i == null) ? dVarP : abstractC1603i.Z();
        }
        if (i2 == 2) {
            dVarP = abstractC1603i != null ? abstractC1603i.Z() : null;
            if (dVarP == null && kVar != null) {
                dVarP = kVar.M(c1601g.a0());
            }
            return (dVarP != null || c1596b == null) ? dVarP : c1596b.P(c1601g.a0());
        }
        throw new java.lang.IllegalStateException("The only supported operation types are:" + t60.C1601g.a.CHECKIN_OP + "," + t60.C1601g.a.CHECKOUT_OP);
    }

    public static <T extends t60.AbstractC1595a> T j(@A50.b T t) {
        if (t == null) {
            return null;
        }
        java.lang.Class<?> cls = t.getClass();
        t60.AbstractC1595a abstractC1595a = t.a;
        if (cls.isInstance(abstractC1595a)) {
            return (T) cls.cast(abstractC1595a);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [t60.a] */
    public static <T extends t60.AbstractC1595a> T k(@A50.b T t) {
        if (t == null) {
            return null;
        }
        T t2 = t;
        while (t2 != null) {
            ?? r2 = t2.a;
            if (r2 == 0) {
                break;
            }
            t2 = r2;
        }
        java.lang.Class<?> cls = t.getClass();
        if (cls.isInstance(t2)) {
            return (T) cls.cast(t2);
        }
        return null;
    }

    public void d(D50.a aVar, D50.b bVar) {
        if (bVar.b(aVar.b())) {
            return;
        }
        bVar.l(aVar);
        java.util.List<D50.a> list = this.d.get(aVar.b());
        if (list == null) {
            return;
        }
        int i2 = a()[aVar.c().ordinal()];
        if (i2 == 2) {
            for (D50.a aVar2 : list) {
                int i3 = a()[aVar2.c().ordinal()];
                if (i3 == 1) {
                    d(new D50.a(aVar2.b(), D50.a.EnumC0012a.UNSET), bVar);
                } else if (i3 == 2) {
                    d(new D50.a(aVar2.b(), D50.a.EnumC0012a.SET), bVar);
                } else if (i3 != 3) {
                    d(aVar2, bVar);
                } else {
                    d(new D50.a(aVar2.b(), D50.a.EnumC0012a.UNSPECIFIED), bVar);
                }
            }
            return;
        }
        if (i2 == 3) {
            java.util.Iterator<D50.a> it = list.iterator();
            while (it.hasNext()) {
                d(new D50.a(it.next().b(), D50.a.EnumC0012a.UNSPECIFIED), bVar);
            }
        } else {
            if (i2 != 4) {
                java.util.Iterator<D50.a> it2 = list.iterator();
                while (it2.hasNext()) {
                    d(it2.next(), bVar);
                }
                return;
            }
            for (D50.a aVar3 : list) {
                int i4 = a()[aVar3.c().ordinal()];
                if (i4 == 1 || i4 == 2 || i4 == 3) {
                    d(aVar3, bVar);
                } else {
                    d(new D50.a(aVar3.b(), aVar.d()), bVar);
                }
            }
        }
    }

    public D50.b e() throws java.io.IOException {
        java.lang.String strM0 = this.a.m0();
        boolean z = this.a.x() == e60.AbstractC0773A.j;
        D50.b bVar = new D50.b(new D50.a[0]);
        h(strM0, z, bVar);
        i(strM0, strM0.lastIndexOf(47), z, (t60.AbstractC1603i) this.a.w0(t60.AbstractC1603i.class), (G50.k) this.a.w0(G50.k.class), (t60.C1596b) this.a.w0(t60.C1596b.class), bVar);
        g(strM0, z, bVar);
        for (D50.a aVar : bVar.d()) {
            if (aVar.c() == D50.a.EnumC0012a.UNSPECIFIED) {
                bVar.m(aVar.b());
            }
        }
        return bVar;
    }

    public void f(@A50.b D50.d dVar, java.lang.String str, boolean z, D50.b bVar) {
        if (dVar == null) {
            return;
        }
        java.util.List<D50.g> listB = dVar.b();
        java.util.ListIterator<D50.g> listIterator = listB.listIterator(listB.size());
        while (listIterator.hasPrevious()) {
            D50.g gVarPrevious = listIterator.previous();
            if (gVarPrevious.d(str, z)) {
                java.util.ListIterator<D50.a> listIterator2 = gVarPrevious.a().listIterator(gVarPrevious.a().size());
                while (listIterator2.hasPrevious()) {
                    d(listIterator2.previous(), bVar);
                }
            }
        }
    }

    public final void g(java.lang.String str, boolean z, D50.b bVar) {
        f(this.b, str, z, bVar);
    }

    public final void h(java.lang.String str, boolean z, D50.b bVar) {
        f(this.c, str, z, bVar);
    }

    public final void i(java.lang.String str, int i2, boolean z, @A50.b t60.AbstractC1603i abstractC1603i, @A50.b G50.k kVar, @A50.b t60.C1596b c1596b, D50.b bVar) throws java.io.IOException {
        if (abstractC1603i == null && kVar == null && c1596b == null) {
            return;
        }
        D50.d dVarC = c(this.a, abstractC1603i, kVar, c1596b);
        if (dVarC != null) {
            f(dVarC, str.substring(i2 + 1), z, bVar);
        }
        i(str, str.lastIndexOf(47, i2 - 1), z, (t60.AbstractC1603i) j(abstractC1603i), (G50.k) j(kVar), (t60.C1596b) j(c1596b), bVar);
    }
}
