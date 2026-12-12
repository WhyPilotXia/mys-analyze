package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l extends F50.n {
    public F50.b c = F50.o.f;
    public int d = 64;

    public class a<S extends F50.t> {
        public static volatile /* synthetic */ int[] g;
        public final F50.j<S> a;
        public final F50.i<S> b;
        public final F50.i<S> c;
        public final java.util.List<F50.g> d = new java.util.ArrayList();
        public final F50.h e;

        public a(F50.h hVar, F50.j<S> jVar, F50.i<S> iVar, F50.i<S> iVar2) {
            this.a = jVar;
            this.b = iVar;
            this.c = iVar2;
            this.e = hVar;
        }

        public static /* synthetic */ int[] a() {
            int[] iArr = g;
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
            g = iArr2;
            return iArr2;
        }

        public final void b(F50.g gVar) {
            int i = a()[gVar.k().ordinal()];
            if (i == 1 || i == 2) {
                this.e.add(gVar);
                return;
            }
            if (i != 3) {
                throw new java.lang.IllegalStateException();
            }
            if (gVar.i() == 1 && gVar.j() == 1) {
                this.e.add(gVar);
            } else {
                d(gVar);
            }
        }

        public void c(F50.g gVar) {
            d(gVar);
            while (!this.d.isEmpty()) {
                b(this.d.remove(r2.size() - 1));
            }
        }

        public final void d(F50.g gVar) {
            F50.g gVarA = new F50.m(F50.l.this.d, this.a, this.b, this.c, gVar).a();
            if (gVarA != null) {
                if (gVarA.l()) {
                    this.e.add(gVar);
                    return;
                } else {
                    this.d.add(gVar.a(gVarA));
                    this.d.add(gVar.b(gVarA));
                    return;
                }
            }
            F50.b bVar = F50.l.this.c;
            if (bVar instanceof F50.n) {
                ((F50.n) bVar).h(this.e, this.a, this.b, this.c, gVar);
                return;
            }
            if (bVar == null) {
                this.e.add(gVar);
                return;
            }
            F50.y<F50.i<S>> yVarE = e();
            F50.x xVarB = F50.x.b(this.b, gVar);
            F50.x xVarC = F50.x.c(this.c, gVar);
            this.e.addAll(F50.x.d(F50.l.this.c.e(yVarE, xVarB, xVarC), xVarB, xVarC));
        }

        public final F50.y<F50.i<S>> e() {
            return new F50.y<>(this.a);
        }
    }

    @Override // F50.n
    public <S extends F50.t> void h(F50.h hVar, F50.j<S> jVar, F50.i<S> iVar, F50.i<S> iVar2, F50.g gVar) {
        new F50.l.a(hVar, jVar, iVar, iVar2).c(gVar);
    }

    public void i(F50.b bVar) {
        this.c = bVar;
    }

    public void j(int i) {
        this.d = i;
    }
}
