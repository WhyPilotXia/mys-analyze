package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends X50.j {
    public final X50.u[] b;

    public class a extends X50.f.d {
        public final e60.AbstractC0782b e;
        public e60.InterfaceC0783b0 f;

        public a(e60.AbstractC0782b abstractC0782b) {
            super();
            this.e = abstractC0782b;
            this.f = null;
        }

        @Override // X50.f.d, X50.i
        public e60.InterfaceC0783b0 a() {
            return this.f;
        }

        @Override // X50.f.d, X50.i
        public boolean b() throws java.io.IOException {
            while (super.b()) {
                try {
                    X50.i iVarP = X50.f.this.P(super.a().getName());
                    try {
                        if (iVarP.b() && this.e.w(iVarP.a().a())) {
                            this.f = iVarP.a();
                            iVarP.close();
                            return true;
                        }
                        iVarP.close();
                    } finally {
                        if (iVarP != null) {
                            iVarP.close();
                        }
                    }
                } finally {
                }
            }
            return false;
        }
    }

    public static class b {
        public final X50.e a;
        public final int b;

        public b(X50.e eVar, int i) {
            this.a = eVar;
            this.b = i;
        }

        public static int a(X50.f.b bVar, X50.f.b bVar2) {
            int iCompareTo = bVar.c().compareTo(bVar2.c());
            if (iCompareTo == 0) {
                iCompareTo = java.lang.Long.signum(bVar2.b() - bVar.b());
            }
            return iCompareTo == 0 ? bVar2.b - bVar.b : iCompareTo;
        }

        public long b() {
            return this.a.c();
        }

        public java.lang.String c() {
            return this.a.a();
        }
    }

    public class c extends X50.e {
        public final java.util.PriorityQueue<X50.f.b> a;
        public java.lang.String b;
        public long c;
        public e60.k0 d;

        public c() {
            this.a = new java.util.PriorityQueue<>(X50.f.this.V(), new java.util.Comparator() { // from class: X50.g
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    return X50.f.b.a((X50.f.b) obj, (X50.f.b) obj2);
                }
            });
        }

        @Override // X50.e
        public java.lang.String a() {
            return this.b;
        }

        @Override // X50.e
        public e60.k0 b() {
            return this.d;
        }

        @Override // X50.e
        public long c() {
            return this.c;
        }

        @Override // X50.e, java.lang.AutoCloseable
        public void close() {
            while (!this.a.isEmpty()) {
                this.a.remove().a.close();
            }
        }

        @Override // X50.e
        public boolean d() throws java.io.IOException {
            boolean z;
            do {
                X50.f.b bVarPoll = this.a.poll();
                if (bVarPoll == null) {
                    return false;
                }
                this.b = bVarPoll.a.a();
                this.c = bVarPoll.a.c();
                e60.k0 k0VarB = bVarPoll.a.b();
                this.d = k0VarB;
                z = X50.f.this.a || k0VarB != null;
                f(this.b, this.c);
                e(bVarPoll);
            } while (!z);
            return true;
        }

        public void e(X50.f.b bVar) throws java.io.IOException {
            if (bVar.a.d()) {
                this.a.add(bVar);
            } else {
                bVar.a.close();
            }
        }

        public final void f(java.lang.String str, long j) throws java.io.IOException {
            while (true) {
                X50.f.b bVarPeek = this.a.peek();
                if (bVarPeek == null || !str.equals(bVarPeek.c()) || j != bVarPeek.b()) {
                    return;
                } else {
                    e(this.a.remove());
                }
            }
        }
    }

    public class d extends X50.i {
        public final java.util.PriorityQueue<X50.f.e> a;
        public X50.f.e b;
        public e60.InterfaceC0783b0 c;

        public d() {
            this.a = new java.util.PriorityQueue<>(X50.f.this.V(), new java.util.Comparator() { // from class: X50.h
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    return X50.f.e.a((X50.f.e) obj, (X50.f.e) obj2);
                }
            });
        }

        @Override // X50.i
        public e60.InterfaceC0783b0 a() {
            return this.c;
        }

        @Override // X50.i
        public boolean b() throws java.io.IOException {
            boolean z;
            do {
                X50.f.e eVarE = e();
                if (eVarE == null) {
                    return false;
                }
                this.c = eVarE.a.a();
                z = X50.f.this.a || !eVarE.a.c();
                d(eVarE);
                f(this.c.getName());
            } while (!z);
            return true;
        }

        @Override // X50.i, java.lang.AutoCloseable
        public void close() {
            X50.f.e eVar = this.b;
            if (eVar != null) {
                eVar.a.close();
                this.b = null;
            }
            while (!this.a.isEmpty()) {
                this.a.remove().a.close();
            }
        }

        public void d(X50.f.e eVar) throws java.io.IOException {
            if (!eVar.a.b()) {
                eVar.a.close();
                return;
            }
            X50.f.e eVar2 = this.b;
            if (eVar2 != null) {
                if (X50.f.e.a(eVar, eVar2) > 0) {
                    this.a.add(eVar);
                    return;
                } else {
                    this.a.add(this.b);
                    this.b = eVar;
                    return;
                }
            }
            X50.f.e eVarPeek = this.a.peek();
            if (eVarPeek == null || X50.f.e.a(eVar, eVarPeek) < 0) {
                this.b = eVar;
            } else {
                this.b = this.a.poll();
                this.a.add(eVar);
            }
        }

        public final X50.f.e e() {
            X50.f.e eVar = this.b;
            if (eVar == null) {
                return this.a.poll();
            }
            this.b = null;
            return eVar;
        }

        public final void f(java.lang.String str) throws java.io.IOException {
            while (true) {
                X50.f.e eVarPeek = this.b;
                if (eVarPeek == null) {
                    eVarPeek = this.a.peek();
                }
                if (eVarPeek == null || !str.equals(eVarPeek.b())) {
                    return;
                } else {
                    d(e());
                }
            }
        }
    }

    public static class e {
        public final X50.i a;
        public final int b;

        public e(X50.i iVar, int i) {
            this.a = iVar;
            this.b = i;
        }

        public static int a(X50.f.e eVar, X50.f.e eVar2) {
            int iCompareTo = eVar.b().compareTo(eVar2.b());
            if (iCompareTo == 0) {
                iCompareTo = java.lang.Long.signum(eVar2.c() - eVar.c());
            }
            return iCompareTo == 0 ? eVar2.b - eVar.b : iCompareTo;
        }

        public java.lang.String b() {
            return this.a.a().getName();
        }

        public long c() {
            return this.a.a().h();
        }
    }

    public f(java.util.List<X50.u> list) {
        X50.u[] uVarArr = (X50.u[]) list.toArray(new X50.u[0]);
        this.b = uVarArr;
        for (X50.u uVar : uVarArr) {
            uVar.R(true);
        }
    }

    @Override // X50.j
    public X50.e B(java.lang.String str, long j) throws java.io.IOException {
        X50.f.c cVar = new X50.f.c();
        int i = 0;
        while (true) {
            X50.u[] uVarArr = this.b;
            if (i >= uVarArr.length) {
                return cVar;
            }
            cVar.e(new X50.f.b(uVarArr[i].B(str, j), i));
            i++;
        }
    }

    @Override // X50.j
    public X50.i P(java.lang.String str) throws java.io.IOException {
        X50.f.d dVar = new X50.f.d();
        int i = 0;
        while (true) {
            X50.u[] uVarArr = this.b;
            if (i >= uVarArr.length) {
                return dVar;
            }
            dVar.d(new X50.f.e(uVarArr[i].P(str), i));
            i++;
        }
    }

    @Override // X50.j
    public X50.i Q(java.lang.String str) throws java.io.IOException {
        X50.f.d dVar = new X50.f.d();
        int i = 0;
        while (true) {
            X50.u[] uVarArr = this.b;
            if (i >= uVarArr.length) {
                return dVar;
            }
            dVar.d(new X50.f.e(uVarArr[i].Q(str), i));
            i++;
        }
    }

    public int V() {
        return java.lang.Math.max(1, this.b.length);
    }

    @Override // X50.j
    public X50.e a() throws java.io.IOException {
        X50.f.c cVar = new X50.f.c();
        int i = 0;
        while (true) {
            X50.u[] uVarArr = this.b;
            if (i >= uVarArr.length) {
                return cVar;
            }
            cVar.e(new X50.f.b(uVarArr[i].a(), i));
            i++;
        }
    }

    @Override // X50.j
    public X50.i b() throws java.io.IOException {
        X50.f.d dVar = new X50.f.d();
        int i = 0;
        while (true) {
            X50.u[] uVarArr = this.b;
            if (i >= uVarArr.length) {
                return dVar;
            }
            dVar.d(new X50.f.e(uVarArr[i].b(), i));
            i++;
        }
    }

    @Override // X50.j
    public X50.i c(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        X50.f.a aVar = new X50.f.a(abstractC0782b);
        int i = 0;
        while (true) {
            X50.u[] uVarArr = this.b;
            if (i >= uVarArr.length) {
                return aVar;
            }
            aVar.d(new X50.f.e(uVarArr[i].c(abstractC0782b), i));
            i++;
        }
    }

    @Override // X50.j
    public boolean g() throws java.io.IOException {
        boolean z = true;
        int i = 0;
        while (z) {
            X50.u[] uVarArr = this.b;
            if (i >= uVarArr.length) {
                break;
            }
            z = z && uVarArr[i].g();
            i++;
        }
        return z;
    }

    @Override // X50.j
    public long r() throws java.io.IOException {
        X50.u[] uVarArr = this.b;
        if (uVarArr.length == 0) {
            return 0L;
        }
        long jR = uVarArr[uVarArr.length - 1].r();
        for (int length = this.b.length - 2; length >= 0; length--) {
            if (jR < this.b[length].r()) {
                jR = this.b[length].r();
            }
        }
        return jR;
    }

    @Override // X50.j
    public long s() throws java.io.IOException {
        X50.u[] uVarArr = this.b;
        if (uVarArr.length == 0) {
            return 0L;
        }
        long jS = uVarArr[0].s();
        int i = 1;
        while (true) {
            X50.u[] uVarArr2 = this.b;
            if (i >= uVarArr2.length) {
                return jS;
            }
            if (uVarArr2[i].s() < jS) {
                jS = this.b[i].s();
            }
            i++;
        }
    }
}
