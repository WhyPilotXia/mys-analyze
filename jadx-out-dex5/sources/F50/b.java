package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class b {
    public static volatile /* synthetic */ int[] a;
    public static volatile /* synthetic */ int[] b;

    public enum a {
        MYERS,
        HISTOGRAM;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static F50.b.a[] valuesCustom() {
            F50.b.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            F50.b.a[] aVarArr = new F50.b.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = a;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[F50.b.a.valuesCustom().length];
        try {
            iArr2[F50.b.a.HISTOGRAM.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[F50.b.a.MYERS.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        a = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] b() {
        int[] iArr = b;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[F50.g.a.valuesCustom().length];
        try {
            iArr2[F50.g.a.DELETE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[F50.g.a.EMPTY.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[F50.g.a.INSERT.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[F50.g.a.REPLACE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        b = iArr2;
        return iArr2;
    }

    public static <S extends F50.t> F50.g c(S s, S s2) {
        return new F50.g(0, s.a(), 0, s2.a());
    }

    public static F50.b f(F50.b.a aVar) {
        int i = a()[aVar.ordinal()];
        if (i == 1) {
            return F50.o.f;
        }
        if (i == 2) {
            return new F50.l();
        }
        throw new java.lang.IllegalArgumentException();
    }

    public static <S extends F50.t> F50.h g(F50.u<? super S> uVar, F50.h hVar, S s, S s2) {
        int i;
        int size = hVar.size() - 1;
        F50.g gVar = null;
        while (size >= 0) {
            F50.g gVar2 = hVar.get(size);
            F50.g.a aVarK = gVar2.k();
            int iA = gVar == null ? s.a() : gVar.a;
            int iA2 = gVar == null ? s2.a() : gVar.c;
            if (aVarK == F50.g.a.INSERT) {
                while (gVar2.b < iA && (i = gVar2.d) < iA2 && uVar.a(s2, gVar2.c, s2, i)) {
                    gVar2.m(1);
                }
            } else if (aVarK == F50.g.a.DELETE) {
                while (true) {
                    int i2 = gVar2.b;
                    if (i2 >= iA || gVar2.d >= iA2 || !uVar.a(s, gVar2.a, s, i2)) {
                        break;
                    }
                    gVar2.m(1);
                }
            }
            size--;
            gVar = gVar2;
        }
        return hVar;
    }

    public <S extends F50.t> F50.h d(F50.u<? super S> uVar, S s, S s2) {
        F50.g gVarC = uVar.c(s, s2, c(s, s2));
        int i = b()[gVarC.k().ordinal()];
        if (i == 1 || i == 2) {
            return F50.h.c(gVarC);
        }
        if (i != 3) {
            if (i == 4) {
                return new F50.h(0);
            }
            throw new java.lang.IllegalStateException();
        }
        if (gVarC.i() == 1 && gVarC.j() == 1) {
            return F50.h.c(gVarC);
        }
        F50.y yVar = new F50.y(uVar);
        F50.x xVarB = F50.x.b(s, gVarC);
        F50.x xVarC = F50.x.c(s2, gVarC);
        return g(uVar, F50.x.d(e(yVar, xVarB, xVarC), xVarB, xVarC), s, s2);
    }

    public abstract <S extends F50.t> F50.h e(F50.u<? super S> uVar, S s, S s2);
}
