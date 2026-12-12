package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s {
    public static final int j = 100;
    public static final java.util.Comparator<F50.e> k = new F50.s.a();
    public static volatile /* synthetic */ int[] l;
    public java.util.List<F50.e> a;
    public java.util.List<F50.e> b;
    public java.util.List<F50.e> c;
    public boolean d;
    public final e60.V e;
    public int f;
    public int g;
    public int h;
    public boolean i;

    public class a implements java.util.Comparator<F50.e> {
        public static volatile /* synthetic */ int[] a;

        public static /* synthetic */ int[] a() {
            int[] iArr = a;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[F50.e.a.valuesCustom().length];
            try {
                iArr2[F50.e.a.ADD.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr2[F50.e.a.COPY.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr2[F50.e.a.DELETE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr2[F50.e.a.MODIFY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr2[F50.e.a.RENAME.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            a = iArr2;
            return iArr2;
        }

        @Override // java.util.Comparator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(F50.e eVar, F50.e eVar2) {
            int iCompareTo = c(eVar).compareTo(c(eVar2));
            return iCompareTo == 0 ? d(eVar.e()) - d(eVar2.e()) : iCompareTo;
        }

        public final java.lang.String c(F50.e eVar) {
            return eVar.f == F50.e.a.DELETE ? eVar.a : eVar.b;
        }

        public final int d(F50.e.a aVar) {
            int i = a()[aVar.ordinal()];
            if (i != 1) {
                return i != 3 ? 10 : 1;
            }
            return 2;
        }
    }

    public s(e60.n0 n0Var) {
        this(n0Var.m1(), (F50.d) n0Var.z().l(F50.d.d));
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = l;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[F50.e.a.valuesCustom().length];
        try {
            iArr2[F50.e.a.ADD.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[F50.e.a.COPY.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[F50.e.a.DELETE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[F50.e.a.MODIFY.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[F50.e.a.RENAME.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        l = iArr2;
        return iArr2;
    }

    public static F50.e e(F50.e eVar, java.util.List<F50.e> list) {
        int iO;
        F50.e eVar2 = null;
        int i = -1;
        for (F50.e eVar3 : list) {
            if (z(u(eVar3), u(eVar)) && (iO = F50.w.o(v(eVar3), v(eVar))) > i) {
                eVar2 = eVar3;
                i = iO;
            }
        }
        return eVar2;
    }

    public static F50.e l(F50.e eVar, F50.e eVar2) {
        return F50.e.t(F50.e.a.COPY, eVar, eVar2, 100);
    }

    public static F50.e m(F50.e eVar, F50.e eVar2) {
        return F50.e.t(F50.e.a.RENAME, eVar, eVar2, 100);
    }

    public static e60.C0780a s(F50.e eVar) {
        return eVar.f == F50.e.a.DELETE ? eVar.h : eVar.i;
    }

    public static e60.AbstractC0773A u(F50.e eVar) {
        return eVar.f == F50.e.a.DELETE ? eVar.d : eVar.e;
    }

    public static java.lang.String v(F50.e eVar) {
        return eVar.f == F50.e.a.DELETE ? eVar.a : eVar.b;
    }

    public static boolean z(e60.AbstractC0773A abstractC0773A, e60.AbstractC0773A abstractC0773A2) {
        return (abstractC0773A.f() & 61440) == (abstractC0773A2.f() & 61440);
    }

    public void A(int i) {
        this.g = i;
    }

    public void B(int i) {
        this.h = i;
    }

    public void C(int i) {
        if (i < 0 || i > 100) {
            throw new java.lang.IllegalArgumentException(P50.a.d().Wa);
        }
        this.f = i;
    }

    public void b(F50.e eVar) {
        c(java.util.Collections.singletonList(eVar));
    }

    public void c(java.util.Collection<F50.e> collection) {
        if (this.d) {
            throw new java.lang.IllegalStateException(P50.a.d().da);
        }
        for (F50.e eVar : collection) {
            int i = a()[eVar.e().ordinal()];
            if (i == 1) {
                this.c.add(eVar);
            } else if (i != 2) {
                if (i != 3) {
                    this.a.add(eVar);
                } else {
                    this.b.add(eVar);
                }
            } else if (z(eVar.m(), eVar.j())) {
                this.a.add(eVar);
            } else {
                java.util.List<F50.e> listC = F50.e.c(eVar);
                this.b.add(listC.get(0));
                this.c.add(listC.get(1));
            }
        }
    }

    public final void d(e60.Y y) throws H50.C0242c {
        if (y.isCancelled()) {
            throw new H50.C0242c(P50.a.d().ba);
        }
        y.update(1);
    }

    public final void f(F50.a.b bVar, e60.Y y) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList(this.a.size());
        y.b(P50.a.d().ea, this.a.size());
        for (int i = 0; i < this.a.size(); i++) {
            F50.e eVar = this.a.get(i);
            if (eVar.e() == F50.e.a.MODIFY) {
                int iG = g(bVar, eVar);
                if (iG < this.g) {
                    java.util.List<F50.e> listC = F50.e.c(eVar);
                    F50.e eVar2 = listC.get(0);
                    eVar2.g = iG;
                    this.b.add(eVar2);
                    this.c.add(listC.get(1));
                } else {
                    arrayList.add(eVar);
                }
            } else {
                arrayList.add(eVar);
            }
            d(y);
        }
        this.a = arrayList;
    }

    public final int g(F50.a.b bVar, F50.e eVar) throws java.io.IOException {
        try {
            F50.v vVar = new F50.v();
            vVar.k(bVar.b(F50.e.b.OLD, eVar));
            vVar.v();
            F50.v vVar2 = new F50.v();
            vVar2.k(bVar.b(F50.e.b.NEW, eVar));
            vVar2.v();
            return vVar.s(vVar2, 100);
        } catch (F50.v.a unused) {
            this.i = true;
            return this.g + 1;
        }
    }

    public java.util.List<F50.e> h() throws java.io.IOException {
        return k(e60.J.b);
    }

    public java.util.List<F50.e> i(F50.a.b bVar, e60.Y y) throws java.io.IOException {
        if (!this.d) {
            this.d = true;
            if (y == null) {
                y = e60.J.b;
            }
            if (this.g > 0) {
                f(bVar, y);
            }
            if (!this.c.isEmpty() && !this.b.isEmpty()) {
                o(y);
            }
            if (!this.c.isEmpty() && !this.b.isEmpty()) {
                n(bVar, y);
            }
            if (this.g > 0 && !this.c.isEmpty() && !this.b.isEmpty()) {
                x(y);
            }
            this.a.addAll(this.c);
            this.c = null;
            this.a.addAll(this.b);
            this.b = null;
            java.util.Collections.sort(this.a, k);
        }
        return java.util.Collections.unmodifiableList(this.a);
    }

    public java.util.List<F50.e> j(e60.V v, e60.Y y) throws java.io.IOException {
        F50.a aVarA = F50.a.a(v);
        return i(new F50.a.b(aVarA, aVarA), y);
    }

    public java.util.List<F50.e> k(e60.Y y) throws java.io.IOException {
        if (this.d) {
            return java.util.Collections.unmodifiableList(this.a);
        }
        try {
            return j(this.e, y);
        } finally {
            this.e.close();
        }
    }

    public final void n(F50.a.b bVar, e60.Y y) throws java.io.IOException {
        int iMax = java.lang.Math.max(this.c.size(), this.b.size());
        if (q() != 0 && iMax > q()) {
            this.i = true;
            return;
        }
        F50.w wVar = new F50.w(bVar, this.b, this.c);
        wVar.q(r());
        wVar.d(y);
        this.i |= wVar.n();
        this.b = wVar.j();
        this.c = wVar.i();
        this.a.addAll(wVar.k());
    }

    public final void o(e60.Y y) throws H50.C0242c {
        F50.e.a aVar;
        y.b(P50.a.d().ga, this.c.size() + this.c.size() + this.b.size() + (this.c.size() * this.b.size()));
        java.util.HashMap<e60.C0780a, java.lang.Object> mapW = w(this.b, y);
        java.util.HashMap<e60.C0780a, java.lang.Object> mapW2 = w(this.c, y);
        java.util.ArrayList arrayList = new java.util.ArrayList(this.c.size());
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.lang.Object obj : mapW2.values()) {
            if (obj instanceof F50.e) {
                arrayList.add((F50.e) obj);
            } else {
                arrayList2.add((java.util.List) obj);
            }
        }
        java.util.ArrayList arrayList3 = new java.util.ArrayList(this.c.size());
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            F50.e eVar = (F50.e) it.next();
            java.lang.Object obj2 = mapW.get(eVar.i);
            if (obj2 instanceof F50.e) {
                F50.e eVar2 = (F50.e) obj2;
                if (z(eVar2.d, eVar.e)) {
                    eVar2.f = F50.e.a.RENAME;
                    this.a.add(m(eVar2, eVar));
                } else {
                    arrayList3.add(eVar);
                }
            } else if (obj2 != null) {
                F50.e eVarE = e(eVar, (java.util.List) obj2);
                if (eVarE != null) {
                    eVarE.f = F50.e.a.RENAME;
                    this.a.add(m(eVarE, eVar));
                } else {
                    arrayList3.add(eVar);
                }
            } else {
                arrayList3.add(eVar);
            }
            d(y);
        }
        java.util.Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            java.util.List<F50.e> list = (java.util.List) it2.next();
            java.lang.Object obj3 = mapW.get(((F50.e) list.get(0)).i);
            if (obj3 instanceof F50.e) {
                F50.e eVar3 = (F50.e) obj3;
                F50.e eVarE2 = e(eVar3, list);
                if (eVarE2 != null) {
                    eVar3.f = F50.e.a.RENAME;
                    this.a.add(m(eVar3, eVarE2));
                    for (F50.e eVar4 : list) {
                        if (eVar4 != eVarE2) {
                            if (z(eVar3.d, eVar4.e)) {
                                this.a.add(l(eVar3, eVar4));
                            } else {
                                arrayList3.add(eVar4);
                            }
                        }
                    }
                } else {
                    arrayList3.addAll(list);
                }
            } else if (obj3 != null) {
                java.util.List list2 = (java.util.List) obj3;
                long[] jArr = new long[list2.size() * list.size()];
                int i = 0;
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    java.lang.String str = ((F50.e) list2.get(i2)).a;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        jArr[i] = F50.w.g(F50.w.o(((F50.e) list.get(i3)).b, str), i2, i3);
                        i++;
                        if (y.isCancelled()) {
                            throw new H50.C0242c(P50.a.d().ba);
                        }
                    }
                }
                java.util.Arrays.sort(jArr);
                while (true) {
                    i--;
                    if (i < 0) {
                        break;
                    }
                    long j2 = jArr[i];
                    int iS = F50.w.s(j2);
                    int iF = F50.w.f(j2);
                    F50.e eVar5 = (F50.e) list2.get(iS);
                    F50.e eVar6 = (F50.e) list.get(iF);
                    if (eVar6 == null) {
                        d(y);
                    } else {
                        if (eVar5.f == F50.e.a.DELETE) {
                            aVar = F50.e.a.RENAME;
                            eVar5.f = aVar;
                        } else {
                            aVar = F50.e.a.COPY;
                        }
                        this.a.add(F50.e.t(aVar, eVar5, eVar6, 100));
                        list.set(iF, null);
                        d(y);
                    }
                }
            } else {
                arrayList3.addAll(list);
            }
            d(y);
        }
        this.c = arrayList3;
        this.b = new java.util.ArrayList(mapW.size());
        for (java.lang.Object obj4 : mapW.values()) {
            if (obj4 instanceof F50.e) {
                F50.e eVar7 = (F50.e) obj4;
                if (eVar7.f == F50.e.a.DELETE) {
                    this.b.add(eVar7);
                }
            } else {
                for (F50.e eVar8 : (java.util.List) obj4) {
                    if (eVar8.f == F50.e.a.DELETE) {
                        this.b.add(eVar8);
                    }
                }
            }
        }
        y.c();
    }

    public int p() {
        return this.g;
    }

    public int q() {
        return this.h;
    }

    public int r() {
        return this.f;
    }

    public boolean t() {
        if (this.d) {
            return this.i;
        }
        return q() != 0 && q() < java.lang.Math.max(this.c.size(), this.b.size());
    }

    public final java.util.HashMap<e60.C0780a, java.lang.Object> w(java.util.List<F50.e> list, e60.Y y) throws H50.C0242c {
        java.util.HashMap<e60.C0780a, java.lang.Object> map = new java.util.HashMap<>();
        for (F50.e eVar : list) {
            java.lang.Object objPut = map.put(s(eVar), eVar);
            if (objPut instanceof F50.e) {
                java.util.ArrayList arrayList = new java.util.ArrayList(2);
                arrayList.add((F50.e) objPut);
                arrayList.add(eVar);
                map.put(s(eVar), arrayList);
            } else if (objPut != null) {
                ((java.util.List) objPut).add(eVar);
                map.put(s(eVar), objPut);
            }
            d(y);
        }
        return map;
    }

    public final void x(e60.Y y) throws H50.C0242c {
        java.util.HashMap map = new java.util.HashMap();
        java.util.ArrayList arrayList = new java.util.ArrayList(this.c.size());
        y.b(P50.a.d().ha, this.c.size() + this.b.size());
        for (F50.e eVar : this.b) {
            map.put(eVar.a, eVar);
            d(y);
        }
        for (F50.e eVar2 : this.c) {
            F50.e eVar3 = (F50.e) map.remove(eVar2.b);
            if (eVar3 == null) {
                arrayList.add(eVar2);
            } else if (z(eVar3.d, eVar2.e)) {
                this.a.add(F50.e.t(F50.e.a.MODIFY, eVar3, eVar2, eVar3.g));
            } else {
                map.put(eVar3.a, eVar3);
                arrayList.add(eVar2);
            }
            d(y);
        }
        this.c = arrayList;
        this.b = new java.util.ArrayList(map.values());
    }

    public void y() {
        this.a = new java.util.ArrayList();
        this.b = new java.util.ArrayList();
        this.c = new java.util.ArrayList();
        this.d = false;
    }

    public s(e60.V v, F50.d dVar) {
        this.f = 60;
        this.g = -1;
        this.e = v.Q();
        this.h = dVar.c();
        y();
    }
}
