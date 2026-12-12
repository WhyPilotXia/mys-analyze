package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public static final e60.C0780a k = e60.C0780a.b(e60.M.P0());
    public static final java.lang.String l = "/dev/null";
    public static volatile /* synthetic */ int[] m;
    public java.lang.String a;
    public java.lang.String b;
    public D50.a c;
    public e60.AbstractC0773A d;
    public e60.AbstractC0773A e;
    public F50.e.a f;
    public int g;
    public e60.C0780a h;
    public e60.C0780a i;
    public int j = 0;

    public enum a {
        ADD,
        MODIFY,
        DELETE,
        RENAME,
        COPY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static F50.e.a[] valuesCustom() {
            F50.e.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            F50.e.a[] aVarArr = new F50.e.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public enum b {
        OLD,
        NEW;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static F50.e.b[] valuesCustom() {
            F50.e.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            F50.e.b[] bVarArr = new F50.e.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = m;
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
        m = iArr2;
        return iArr2;
    }

    public static F50.e b(java.lang.String str, e60.AbstractC0782b abstractC0782b) {
        F50.e eVar = new F50.e();
        eVar.h = k;
        eVar.d = e60.AbstractC0773A.o;
        eVar.a = l;
        eVar.i = e60.C0780a.b(abstractC0782b);
        eVar.e = e60.AbstractC0773A.l;
        eVar.b = str;
        eVar.f = F50.e.a.ADD;
        return eVar;
    }

    public static java.util.List<F50.e> c(F50.e eVar) {
        F50.e eVar2 = new F50.e();
        eVar2.h = eVar.l();
        eVar2.d = eVar.m();
        eVar2.a = eVar.n();
        e60.C0780a c0780a = k;
        eVar2.i = c0780a;
        e60.AbstractC0773A abstractC0773A = e60.AbstractC0773A.o;
        eVar2.e = abstractC0773A;
        eVar2.b = l;
        eVar2.f = F50.e.a.DELETE;
        eVar2.c = eVar.c;
        F50.e eVar3 = new F50.e();
        eVar3.h = c0780a;
        eVar3.d = abstractC0773A;
        eVar3.a = l;
        eVar3.i = eVar.i();
        eVar3.e = eVar.j();
        eVar3.b = eVar.k();
        eVar3.f = F50.e.a.ADD;
        eVar3.c = eVar.c;
        return java.util.Arrays.asList(eVar2, eVar3);
    }

    public static F50.e d(java.lang.String str, e60.AbstractC0782b abstractC0782b) {
        F50.e eVar = new F50.e();
        eVar.h = e60.C0780a.b(abstractC0782b);
        eVar.d = e60.AbstractC0773A.l;
        eVar.a = str;
        eVar.i = k;
        eVar.e = e60.AbstractC0773A.o;
        eVar.b = l;
        eVar.f = F50.e.a.DELETE;
        return eVar;
    }

    public static F50.e s(java.lang.String str) {
        F50.e eVar = new F50.e();
        e60.AbstractC0773A abstractC0773A = e60.AbstractC0773A.l;
        eVar.d = abstractC0773A;
        eVar.a = str;
        eVar.e = abstractC0773A;
        eVar.b = str;
        eVar.f = F50.e.a.MODIFY;
        return eVar;
    }

    public static F50.e t(F50.e.a aVar, F50.e eVar, F50.e eVar2, int i) {
        F50.e eVar3 = new F50.e();
        eVar3.h = eVar.h;
        eVar3.d = eVar.d;
        eVar3.a = eVar.a;
        eVar3.i = eVar2.i;
        eVar3.e = eVar2.e;
        eVar3.b = eVar2.b;
        eVar3.c = eVar2.c;
        eVar3.f = aVar;
        eVar3.g = i;
        eVar3.j = eVar.j | eVar2.j;
        return eVar3;
    }

    public static java.util.List<F50.e> u(t60.C1601g c1601g) throws java.io.IOException {
        return v(c1601g, false);
    }

    public static java.util.List<F50.e> v(t60.C1601g c1601g, boolean z) throws java.io.IOException {
        return w(c1601g, z, null);
    }

    public static java.util.List<F50.e> w(t60.C1601g c1601g, boolean z, u60.l[] lVarArr) throws java.io.IOException {
        if (c1601g.F0() != 2) {
            throw new java.lang.IllegalArgumentException(P50.a.d().rc);
        }
        if (z && c1601g.c1()) {
            throw new java.lang.IllegalArgumentException(P50.a.d().Y);
        }
        u60.m mVar = (lVarArr == null || lVarArr.length <= 0) ? null : new u60.m(lVarArr);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        e60.I i = new e60.I();
        while (c1601g.k1()) {
            F50.e eVar = new F50.e();
            c1601g.X(i, 0);
            eVar.h = e60.C0780a.b(i);
            c1601g.X(i, 1);
            eVar.i = e60.C0780a.b(i);
            eVar.d = c1601g.z(0);
            eVar.e = c1601g.z(1);
            java.lang.String strM0 = c1601g.m0();
            eVar.a = strM0;
            eVar.b = strM0;
            if (c1601g.r() != null) {
                eVar.c = c1601g.o().c("diff");
            }
            if (mVar != null) {
                eVar.j = mVar.a(c1601g);
            }
            e60.AbstractC0773A abstractC0773A = eVar.d;
            e60.AbstractC0773A abstractC0773A2 = e60.AbstractC0773A.o;
            if (abstractC0773A == abstractC0773A2) {
                eVar.a = l;
                eVar.f = F50.e.a.ADD;
                arrayList.add(eVar);
            } else if (eVar.e == abstractC0773A2) {
                eVar.b = l;
                eVar.f = F50.e.a.DELETE;
                arrayList.add(eVar);
            } else if (!eVar.h.equals(eVar.i)) {
                eVar.f = F50.e.a.MODIFY;
                if (F50.s.z(eVar.d, eVar.e)) {
                    arrayList.add(eVar);
                } else {
                    arrayList.addAll(c(eVar));
                }
            } else if (eVar.d != eVar.e) {
                eVar.f = F50.e.a.MODIFY;
                arrayList.add(eVar);
            }
            if (z && c1601g.e1()) {
                c1601g.c();
            }
        }
        return arrayList;
    }

    public F50.e.a e() {
        return this.f;
    }

    public D50.a f() {
        return this.c;
    }

    public e60.C0780a g(F50.e.b bVar) {
        return bVar == F50.e.b.OLD ? l() : i();
    }

    public e60.AbstractC0773A h(F50.e.b bVar) {
        return bVar == F50.e.b.OLD ? m() : j();
    }

    public e60.C0780a i() {
        return this.i;
    }

    public e60.AbstractC0773A j() {
        return this.e;
    }

    public java.lang.String k() {
        return this.b;
    }

    public e60.C0780a l() {
        return this.h;
    }

    public e60.AbstractC0773A m() {
        return this.d;
    }

    public java.lang.String n() {
        return this.a;
    }

    public java.lang.String o(F50.e.b bVar) {
        return bVar == F50.e.b.OLD ? n() : k();
    }

    public int p() {
        return this.g;
    }

    public int q() {
        return this.j;
    }

    public boolean r(int i) {
        return (((long) this.j) & (1 << i)) != 0;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("DiffEntry[");
        sb.append(this.f);
        sb.append(org.eclipse.jgit.transport.M.c);
        int i = a()[this.f.ordinal()];
        if (i == 1) {
            sb.append(this.b);
        } else if (i == 2 || i == 3) {
            sb.append(this.a);
        } else if (i == 4) {
            sb.append(java.lang.String.valueOf(this.a) + "->" + this.b);
        } else if (i == 5) {
            sb.append(java.lang.String.valueOf(this.a) + "->" + this.b);
        }
        sb.append("]");
        return sb.toString();
    }
}
