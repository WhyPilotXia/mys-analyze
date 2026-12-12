package T60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements T60.f, T60.a {
    public static java.lang.String c = "T60.b";
    public S60.a a;
    public R60.c b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[S60.e.values().length];
            a = iArr;
            try {
                iArr[S60.e.TRACE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[S60.e.DEBUG.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[S60.e.INFO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[S60.e.WARN.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                a[S60.e.ERROR.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
        }
    }

    public b(R60.c cVar, S60.e eVar) {
        this.b = cVar;
        this.a = new S60.a(eVar, cVar);
    }

    @Override // T60.a
    public void a(java.lang.String str) {
        this.a.p(str);
    }

    @Override // T60.f
    public T60.f b(java.lang.Throwable th) {
        this.a.r(th);
        return this;
    }

    @Override // T60.f
    public T60.f c(java.lang.String str, java.util.function.Supplier<java.lang.Object> supplier) {
        this.a.l(str, supplier.get());
        return this;
    }

    @Override // T60.f
    public T60.f d(java.lang.Object obj) {
        this.a.a(obj);
        return this;
    }

    @Override // T60.f
    public T60.f e(java.util.function.Supplier<java.lang.String> supplier) {
        this.a.q(supplier.get());
        return this;
    }

    @Override // T60.f
    public T60.f f(R60.h hVar) {
        this.a.m(hVar);
        return this;
    }

    @Override // T60.f
    public void g(java.lang.String str, java.lang.Object obj) {
        this.a.q(str);
        this.a.a(obj);
        o(this.a);
    }

    @Override // T60.f
    public void h() {
        o(this.a);
    }

    @Override // T60.f
    public void i(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        this.a.q(str);
        this.a.a(obj);
        this.a.a(obj2);
        o(this.a);
    }

    @Override // T60.f
    public void j(java.util.function.Supplier<java.lang.String> supplier) {
        if (supplier == null) {
            log(null);
        } else {
            log(supplier.get());
        }
    }

    @Override // T60.f
    public void k(java.lang.String str, java.lang.Object... objArr) {
        this.a.q(str);
        this.a.b(objArr);
        o(this.a);
    }

    @Override // T60.f
    public T60.f l(java.util.function.Supplier<?> supplier) {
        this.a.a(supplier.get());
        return this;
    }

    @Override // T60.f
    public void log(java.lang.String str) {
        this.a.q(str);
        o(this.a);
    }

    @Override // T60.f
    public T60.f m(java.lang.String str) {
        this.a.q(str);
        return this;
    }

    @Override // T60.f
    public T60.f n(java.lang.String str, java.lang.Object obj) {
        this.a.l(str, obj);
        return this;
    }

    public void o(S60.f fVar) {
        if (fVar.e() == null) {
            a(c);
        }
        R60.c cVar = this.b;
        if (cVar instanceof T60.e) {
            ((T60.e) cVar).a(fVar);
        } else if (cVar instanceof T60.c) {
            p((T60.c) cVar, fVar);
        } else {
            q(fVar);
        }
    }

    public final void p(T60.c cVar, S60.f fVar) {
        fVar.getMessage();
        fVar.f();
        cVar.L(null, fVar.e(), fVar.getLevel().toInt(), t(fVar), fVar.d(), fVar.k());
    }

    public final void q(S60.f fVar) {
        java.lang.Object[] objArrD = fVar.d();
        int length = objArrD == null ? 0 : objArrD.length;
        java.lang.Throwable thK = fVar.k();
        java.lang.Object[] objArr = new java.lang.Object[(thK == null ? 0 : 1) + length];
        if (objArrD != null) {
            java.lang.System.arraycopy(objArrD, 0, objArr, 0, length);
        }
        if (thK != null) {
            objArr[length] = thK;
        }
        java.lang.String strT = t(fVar);
        int i = T60.b.a.a[fVar.getLevel().ordinal()];
        if (i == 1) {
            this.b.d0(strT, objArr);
            return;
        }
        if (i == 2) {
            this.b.debug(strT, objArr);
            return;
        }
        if (i == 3) {
            this.b.info(strT, objArr);
        } else if (i == 4) {
            this.b.warn(strT, objArr);
        } else {
            if (i != 5) {
                return;
            }
            this.b.error(strT, objArr);
        }
    }

    public final java.lang.StringBuilder r(java.util.List<S60.d> list, java.lang.StringBuilder sb) {
        if (list != null && !list.isEmpty()) {
            if (sb == null) {
                sb = new java.lang.StringBuilder();
            }
            for (S60.d dVar : list) {
                sb.append(dVar.a);
                sb.append('=');
                sb.append(dVar.b);
                sb.append(' ');
            }
        }
        return sb;
    }

    public final java.lang.StringBuilder s(java.util.List<R60.h> list, java.lang.StringBuilder sb) {
        if (list != null && !list.isEmpty()) {
            if (sb == null) {
                sb = new java.lang.StringBuilder();
            }
            java.util.Iterator<R60.h> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(' ');
            }
        }
        return sb;
    }

    public final java.lang.String t(S60.f fVar) {
        return u(fVar.getMessage(), r(fVar.h(), s(fVar.f(), null)));
    }

    public final java.lang.String u(java.lang.String str, java.lang.StringBuilder sb) {
        if (sb == null) {
            return str;
        }
        sb.append(str);
        return sb.toString();
    }
}
