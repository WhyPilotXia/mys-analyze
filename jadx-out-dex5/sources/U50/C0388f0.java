package U50;

/* renamed from: U50.f0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0388f0 extends U50.AbstractC0395j {
    public static final R60.c o = R60.e.l(U50.C0388f0.class);
    public static final U50.C0388f0.c p = new U50.C0388f0.c(U50.G.s, new U50.C0408p0[0]);
    public static final int q = 256;
    public final e60.r b;
    public final java.io.File c;
    public final java.io.File d;
    public final java.io.File e;
    public final java.io.File f;
    public final java.io.File g;
    public final v60.AbstractC1745f h;
    public final java.util.concurrent.atomic.AtomicReference<U50.C0388f0.a[]> i;
    public final U50.Q0 j;
    public final java.io.File k;
    public java.util.Set<e60.M> m;
    public final java.util.concurrent.atomic.AtomicReference<U50.C0388f0.c> n;
    public final U50.C0388f0.a a = new U50.C0388f0.a(this);
    public U50.G l = U50.G.s;

    /* renamed from: U50.f0$a */
    public static class a {
        public final U50.C0388f0 a;

        /* renamed from: U50.f0$a$a, reason: collision with other inner class name */
        public static class C0068a {
            public java.lang.String a;

            public C0068a(java.io.File file) {
                try {
                    this.a = file.getCanonicalPath();
                } catch (java.lang.Exception unused) {
                    this.a = null;
                }
            }

            public boolean equals(java.lang.Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj == null || !(obj instanceof U50.C0388f0.a.C0068a)) {
                    return false;
                }
                return java.util.Objects.equals(this.a, ((U50.C0388f0.a.C0068a) obj).a);
            }

            public int hashCode() {
                java.lang.String str = this.a;
                if (str == null) {
                    return 1;
                }
                return str.hashCode();
            }
        }

        public a(U50.C0388f0 c0388f0) {
            this.a = c0388f0;
        }

        public void a() {
            this.a.a();
        }

        public U50.C0388f0.a.C0068a b() {
            return this.a.A();
        }
    }

    /* renamed from: U50.f0$b */
    public static class b extends U50.C0388f0.a {
        public final U50.F b;

        public b(U50.F f) {
            super(f.l0());
            this.b = f;
        }

        @Override // U50.C0388f0.a
        public void a() {
            this.b.close();
        }
    }

    /* renamed from: U50.f0$c */
    public static final class c {
        public final U50.G a;
        public final U50.C0408p0[] b;

        public c(U50.G g, U50.C0408p0[] c0408p0Arr) {
            this.a = g;
            this.b = c0408p0Arr;
        }
    }

    public C0388f0(e60.r rVar, java.io.File file, java.io.File[] fileArr, v60.AbstractC1745f abstractC1745f, java.io.File file2) throws java.io.IOException {
        this.b = rVar;
        this.c = file;
        this.d = new java.io.File(file, "info");
        java.io.File file3 = new java.io.File(file, e60.C0802s.m);
        this.e = file3;
        this.f = new java.io.File(file3, "preserved");
        this.g = new java.io.File(file, e60.C0805v.N);
        this.n = new java.util.concurrent.atomic.AtomicReference<>(p);
        this.j = new U50.Q0();
        this.h = abstractC1745f;
        this.k = file2;
        this.i = new java.util.concurrent.atomic.AtomicReference<>();
        if (fileArr != null) {
            U50.C0388f0.a[] aVarArr = new U50.C0388f0.a[fileArr.length];
            for (int i = 0; i < fileArr.length; i++) {
                aVarArr[i] = T(fileArr[i]);
            }
            this.i.set(aVarArr);
        }
    }

    public static int L(U50.C0408p0[] c0408p0Arr, U50.C0408p0 c0408p0) {
        for (int i = 0; i < c0408p0Arr.length; i++) {
            if (c0408p0Arr[i] == c0408p0) {
                return i;
            }
        }
        return -1;
    }

    public static java.io.BufferedReader S(java.io.File file) throws java.io.IOException {
        return java.nio.file.Files.newBufferedReader(file.toPath(), java.nio.charset.StandardCharsets.UTF_8);
    }

    public static java.util.Map<java.lang.String, U50.C0408p0> a0(U50.C0388f0.c cVar) {
        java.util.HashMap map = new java.util.HashMap();
        for (U50.C0408p0 c0408p0 : cVar.b) {
            if (c0408p0.O()) {
                c0408p0.close();
            } else {
                U50.C0408p0 c0408p02 = (U50.C0408p0) map.put(c0408p0.H().getName(), c0408p0);
                if (c0408p02 != null) {
                    map.put(c0408p02.H().getName(), c0408p02);
                    c0408p0.close();
                }
            }
        }
        return map;
    }

    public U50.C0388f0.a.C0068a A() {
        return new U50.C0388f0.a.C0068a(this.c);
    }

    public final long B(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        java.io.File fileJ = j(abstractC0782b);
        java.lang.Throwable th = null;
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(fileJ);
            try {
                this.j.a(abstractC0782b);
                return U50.P0.c(fileInputStream, abstractC0782b, x0);
            } finally {
                fileInputStream.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (java.io.FileNotFoundException e) {
                    if (fileJ.exists()) {
                        throw e;
                    }
                    this.j.d(abstractC0782b);
                    return -1L;
                }
            }
            throw null;
        }
    }

    public final long C(U50.X0 x0, e60.AbstractC0782b abstractC0782b, java.util.Set<U50.C0388f0.a.C0068a> set) throws java.io.IOException {
        long jB = B(x0, abstractC0782b);
        if (0 <= jB) {
            return jB;
        }
        java.util.Set<U50.C0388f0.a.C0068a> setX = x(set);
        for (U50.C0388f0.a aVar : P()) {
            if (!setX.contains(aVar.b())) {
                long jC = aVar.a.C(x0, abstractC0782b, setX);
                if (0 <= jC) {
                    return jC;
                }
            }
        }
        return -1L;
    }

    public final java.io.File D() {
        return this.e;
    }

    public final long E(U50.X0 x0, e60.AbstractC0782b abstractC0782b) {
        long jE;
        while (true) {
            U50.C0388f0.c cVar = this.n.get();
            U50.C0408p0[] c0408p0Arr = cVar.b;
            int length = c0408p0Arr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    U50.C0408p0 c0408p0 = c0408p0Arr[i];
                    try {
                        jE = c0408p0.E(x0, abstractC0782b);
                        c0408p0.a0();
                    } catch (H50.E unused) {
                        if (d0(cVar)) {
                        }
                    } catch (java.io.IOException e) {
                        H(e, c0408p0);
                    }
                    if (0 <= jE) {
                        return jE;
                    }
                    i++;
                } else if (!d0(cVar)) {
                    return -1L;
                }
            }
        }
    }

    public final long F(U50.X0 x0, e60.AbstractC0782b abstractC0782b, java.util.Set<U50.C0388f0.a.C0068a> set) {
        long jE = E(x0, abstractC0782b);
        if (0 <= jE) {
            return jE;
        }
        java.util.Set<U50.C0388f0.a.C0068a> setX = x(set);
        for (U50.C0388f0.a aVar : P()) {
            if (!setX.contains(aVar.b())) {
                long jF = aVar.a.F(x0, abstractC0782b, setX);
                if (0 <= jF) {
                    return jF;
                }
            }
        }
        return -1L;
    }

    public final java.io.File G() {
        return this.f;
    }

    public final void H(java.io.IOException iOException, U50.C0408p0 c0408p0) {
        java.lang.String str;
        java.lang.String str2 = P50.a.d().m4;
        int iN = 0;
        if ((iOException instanceof H50.C0247h) || (iOException instanceof H50.D)) {
            str = P50.a.d().F2;
            o.s(java.text.MessageFormat.format(str, c0408p0.H().getAbsolutePath()), iOException);
            Y(c0408p0);
        } else {
            str = null;
            if (iOException instanceof java.io.FileNotFoundException) {
                if (c0408p0.H().exists()) {
                    str2 = P50.a.d().M8;
                    iN = c0408p0.N();
                } else {
                    str = P50.a.d().S8;
                    Y(c0408p0);
                }
            } else if (v60.C1758t.s(iOException)) {
                str = P50.a.d().K8;
                Y(c0408p0);
            } else {
                iN = c0408p0.N();
            }
        }
        if (str != null) {
            o.s(java.text.MessageFormat.format(str, c0408p0.H().getAbsolutePath()), iOException);
        } else if (z(iN)) {
            o.b(java.text.MessageFormat.format(str2, c0408p0.H().getAbsolutePath(), java.lang.Integer.valueOf(iN)), iOException);
        }
    }

    public final boolean I(e60.AbstractC0782b abstractC0782b, java.util.Set<U50.C0388f0.a.C0068a> set) {
        if (j(abstractC0782b).exists()) {
            return true;
        }
        java.util.Set<U50.C0388f0.a.C0068a> setX = x(set);
        for (U50.C0388f0.a aVar : P()) {
            if (!setX.contains(aVar.b()) && aVar.a.I(abstractC0782b, setX)) {
                return true;
            }
        }
        return false;
    }

    public final boolean J(e60.AbstractC0782b abstractC0782b, java.util.Set<U50.C0388f0.a.C0068a> set) {
        if (K(abstractC0782b)) {
            return true;
        }
        java.util.Set<U50.C0388f0.a.C0068a> setX = x(set);
        for (U50.C0388f0.a aVar : P()) {
            if (!setX.contains(aVar.b()) && aVar.a.J(abstractC0782b, setX)) {
                return true;
            }
        }
        return false;
    }

    public boolean K(e60.AbstractC0782b abstractC0782b) {
        U50.C0388f0.c cVar;
        do {
            cVar = this.n.get();
            for (U50.C0408p0 c0408p0 : cVar.b) {
                try {
                } catch (java.io.IOException e) {
                    o.s(java.text.MessageFormat.format(P50.a.d().yc, c0408p0.H().getAbsolutePath()), e);
                    Y(c0408p0);
                }
                if (c0408p0.L(abstractC0782b)) {
                    return true;
                }
            }
        } while (d0(cVar));
        return false;
    }

    public final void M(U50.C0408p0 c0408p0) {
        U50.C0388f0.c cVar;
        U50.C0408p0[] c0408p0Arr;
        do {
            cVar = this.n.get();
            U50.C0408p0[] c0408p0Arr2 = cVar.b;
            java.lang.String name = c0408p0.H().getName();
            for (U50.C0408p0 c0408p02 : c0408p0Arr2) {
                if (name.equals(c0408p02.H().getName())) {
                    return;
                }
            }
            c0408p0Arr = new U50.C0408p0[c0408p0Arr2.length + 1];
            c0408p0Arr[0] = c0408p0;
            java.lang.System.arraycopy(c0408p0Arr2, 0, c0408p0Arr, 1, c0408p0Arr2.length);
        } while (!B.s0.a(this.n, cVar, new U50.C0388f0.c(cVar.a, c0408p0Arr)));
    }

    public final java.util.Set<java.lang.String> N() {
        java.lang.String[] list = this.e.list();
        if (list == null) {
            return java.util.Collections.emptySet();
        }
        java.util.HashSet hashSet = new java.util.HashSet(list.length << 1);
        for (java.lang.String str : list) {
            if (str.startsWith("pack-")) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public final U50.C0388f0.a[] O() throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList(4);
        try {
            java.io.BufferedReader bufferedReaderS = S(this.g);
            while (true) {
                try {
                    java.lang.String line = bufferedReaderS.readLine();
                    if (line == null) {
                        bufferedReaderS.close();
                        return (U50.C0388f0.a[]) arrayList.toArray(new U50.C0388f0.a[0]);
                    }
                    arrayList.add(U(line));
                } finally {
                }
            }
        } finally {
        }
    }

    public U50.C0388f0.a[] P() {
        U50.C0388f0.a[] aVarArrO = this.i.get();
        if (aVarArrO == null) {
            synchronized (this.i) {
                aVarArrO = this.i.get();
                if (aVarArrO == null) {
                    try {
                        aVarArrO = O();
                    } catch (java.io.IOException unused) {
                        aVarArrO = new U50.C0388f0.a[0];
                    }
                    this.i.set(aVarArrO);
                }
            }
        }
        return aVarArrO;
    }

    public U50.C0389g Q() {
        return new U50.C0389g(this);
    }

    public U50.C0425y0 R() {
        return new U50.C0425y0(this);
    }

    public final U50.C0388f0.a T(java.io.File file) throws java.io.IOException {
        java.io.File parentFile = file.getParentFile();
        return e60.r0.a.e(parentFile, this.h) ? new U50.C0388f0.b((U50.F) e60.r0.n(e60.r0.a.c(parentFile, this.h))) : new U50.C0388f0.a(new U50.C0388f0(this.b, file, null, this.h, null));
    }

    public final U50.C0388f0.a U(java.lang.String str) throws java.io.IOException {
        return T(this.h.P(this.c, str));
    }

    public final e60.U V(U50.X0 x0, e60.AbstractC0782b abstractC0782b, java.util.Set<U50.C0388f0.a.C0068a> set) throws java.io.IOException {
        e60.U uV;
        e60.U uS = s(x0, abstractC0782b);
        if (uS != null) {
            return uS;
        }
        java.util.Set<U50.C0388f0.a.C0068a> setX = x(set);
        for (U50.C0388f0.a aVar : P()) {
            if (!setX.contains(aVar.b()) && (uV = aVar.a.V(x0, abstractC0782b, setX)) != null) {
                return uV;
            }
        }
        return null;
    }

    public final e60.U W(U50.X0 x0, e60.AbstractC0782b abstractC0782b, java.util.Set<U50.C0388f0.a.C0068a> set) {
        e60.U uW;
        e60.U uX = X(x0, abstractC0782b);
        if (uX != null) {
            return uX;
        }
        java.util.Set<U50.C0388f0.a.C0068a> setX = x(set);
        for (U50.C0388f0.a aVar : P()) {
            if (!setX.contains(aVar.b()) && (uW = aVar.a.W(x0, abstractC0782b, setX)) != null) {
                return uW;
            }
        }
        return null;
    }

    public e60.U X(U50.X0 x0, e60.AbstractC0782b abstractC0782b) {
        e60.U uW;
        while (true) {
            U50.C0388f0.c cVar = this.n.get();
            U50.C0408p0[] c0408p0Arr = cVar.b;
            int length = c0408p0Arr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    U50.C0408p0 c0408p0 = c0408p0Arr[i];
                    try {
                        uW = c0408p0.w(x0, abstractC0782b);
                        c0408p0.a0();
                    } catch (H50.E unused) {
                        if (d0(cVar)) {
                        }
                    } catch (java.io.IOException e) {
                        H(e, c0408p0);
                    }
                    if (uW != null) {
                        return uW;
                    }
                    i++;
                } else if (!d0(cVar)) {
                    return null;
                }
            }
        }
    }

    public final void Y(U50.C0408p0 c0408p0) {
        U50.C0388f0.c cVar;
        U50.C0408p0[] c0408p0Arr;
        do {
            cVar = this.n.get();
            U50.C0408p0[] c0408p0Arr2 = cVar.b;
            int iL = L(c0408p0Arr2, c0408p0);
            if (iL < 0) {
                break;
            }
            int length = c0408p0Arr2.length - 1;
            c0408p0Arr = new U50.C0408p0[length];
            java.lang.System.arraycopy(c0408p0Arr2, 0, c0408p0Arr, 0, iL);
            java.lang.System.arraycopy(c0408p0Arr2, iL + 1, c0408p0Arr, iL, length - iL);
        } while (!B.s0.a(this.n, cVar, new U50.C0388f0.c(cVar.a, c0408p0Arr)));
        c0408p0.close();
    }

    public final void Z(java.util.Set<e60.M> set, e60.C0780a c0780a, java.util.Set<U50.C0388f0.a.C0068a> set2) throws java.io.IOException {
        U50.C0388f0.c cVar;
        int i;
        int size = set.size();
        do {
            cVar = this.n.get();
            for (U50.C0408p0 c0408p0 : cVar.b) {
                try {
                    c0408p0.b0(set, c0780a, 256);
                    c0408p0.a0();
                } catch (java.io.IOException e) {
                    H(e, c0408p0);
                }
                if (set.size() > 256) {
                    return;
                }
            }
            if (set.size() != size) {
                break;
            }
        } while (d0(cVar));
        java.lang.String strSubstring = c0780a.l().substring(0, 2);
        java.lang.String[] list = new java.io.File(l(), strSubstring).list();
        if (list != null) {
            for (java.lang.String str : list) {
                if (str.length() == 38) {
                    try {
                        e60.M mJ0 = e60.M.J0(java.lang.String.valueOf(strSubstring) + str);
                        if (c0780a.m(mJ0) == 0) {
                            set.add(mJ0);
                        }
                        if (set.size() > 256) {
                            return;
                        }
                    } catch (java.lang.IllegalArgumentException unused) {
                        continue;
                    }
                }
            }
        }
        java.util.Set<U50.C0388f0.a.C0068a> setX = x(set2);
        for (U50.C0388f0.a aVar : P()) {
            if (!setX.contains(aVar.b())) {
                aVar.a.Z(set, c0780a, setX);
                if (set.size() > 256) {
                    return;
                }
            }
        }
    }

    @Override // e60.L
    public void a() {
        this.j.b();
        U50.C0388f0.c cVar = this.n.get();
        U50.C0388f0.c cVar2 = p;
        if (cVar != cVar2 && B.s0.a(this.n, cVar, cVar2)) {
            for (U50.C0408p0 c0408p0 : cVar.b) {
                c0408p0.close();
            }
        }
        U50.C0388f0.a[] aVarArr = this.i.get();
        if (aVarArr == null || !B.s0.a(this.i, aVarArr, (java.lang.Object) null)) {
            return;
        }
        for (U50.C0388f0.a aVar : aVarArr) {
            aVar.a();
        }
    }

    @Override // e60.L
    public void b() throws java.io.IOException {
        v60.C1758t.y(this.c);
        v60.C1758t.w(this.d);
        v60.C1758t.w(this.e);
    }

    public final U50.C0388f0.c b0(U50.C0388f0.c cVar) {
        U50.C0388f0.c cVar2;
        U50.C0388f0.c cVarC0;
        synchronized (this.n) {
            do {
                try {
                    cVar2 = this.n.get();
                    if (cVar2 != cVar) {
                        return cVar2;
                    }
                    cVarC0 = c0(cVar2);
                    if (cVarC0 == cVar2) {
                        return cVarC0;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            } while (!B.s0.a(this.n, cVar2, cVarC0));
            return cVarC0;
        }
    }

    @Override // e60.L
    public boolean c() {
        return this.h.o(this.c);
    }

    public final U50.C0388f0.c c0(U50.C0388f0.c cVar) {
        java.util.Map<java.lang.String, U50.C0408p0> mapA0 = a0(cVar);
        U50.G gN = U50.G.n(this.e);
        java.util.Set<java.lang.String> setN = N();
        java.util.ArrayList arrayList = new java.util.ArrayList(setN.size() >> 2);
        int i = 0;
        boolean z = false;
        for (java.lang.String str : setN) {
            if (str.length() == 49 && str.endsWith(".idx")) {
                java.lang.String strSubstring = str.substring(i, str.length() - 3);
                W50.q[] qVarArrE = W50.q.e();
                int length = qVarArrE.length;
                int i2 = i;
                int iA = i2;
                while (i2 < length) {
                    W50.q qVar = qVarArrE[i2];
                    if (setN.contains(java.lang.String.valueOf(strSubstring) + qVar.b())) {
                        iA |= qVar.a();
                    }
                    i2++;
                    i = 0;
                }
                W50.q qVar2 = W50.q.d;
                if ((qVar2.a() & iA) != 0) {
                    java.lang.String str2 = java.lang.String.valueOf(strSubstring) + qVar2.b();
                    java.io.File file = new java.io.File(this.e, str2);
                    U50.C0408p0 c0408p0 = mapA0.get(str2);
                    if (c0408p0 == null || c0408p0.A().e(file)) {
                        arrayList.add(new U50.C0408p0(file, iA));
                        z = true;
                    } else {
                        mapA0.remove(str2);
                        arrayList.add(c0408p0);
                    }
                }
            }
            i = 0;
        }
        if (!z && mapA0.isEmpty() && gN.a(cVar.a)) {
            cVar.a.q(gN);
            return cVar;
        }
        java.util.Iterator<U50.C0408p0> it = mapA0.values().iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        if (arrayList.isEmpty()) {
            return new U50.C0388f0.c(gN, p.b);
        }
        U50.C0408p0[] c0408p0Arr = (U50.C0408p0[]) arrayList.toArray(new U50.C0408p0[i]);
        java.util.Arrays.sort(c0408p0Arr, U50.C0408p0.w);
        return new U50.C0388f0.c(gN, c0408p0Arr);
    }

    @Override // e60.L
    public boolean d(e60.AbstractC0782b abstractC0782b) {
        return this.j.c(abstractC0782b) || J(abstractC0782b, null) || I(abstractC0782b, null);
    }

    public boolean d0(U50.C0388f0.c cVar) {
        return (!this.b.p(e60.C0802s.a, e60.C0802s.F0, true) || cVar.a.e(this.e)) && cVar != b0(cVar);
    }

    @Override // e60.L
    public e60.L e() {
        return Q();
    }

    public final void e0(W50.v vVar, W50.p pVar, U50.X0 x0, java.util.Set<U50.C0388f0.a.C0068a> set) throws java.io.IOException {
        int i;
        U50.C0388f0.c cVarB0 = this.n.get();
        loop0: while (true) {
            for (U50.C0408p0 c0408p0 : cVarB0.b) {
                try {
                    U50.C0380b0 c0380b0Z = c0408p0.Z(x0, pVar);
                    c0408p0.a0();
                    if (c0380b0Z != null) {
                        vVar.B2(pVar, c0380b0Z);
                    }
                } catch (H50.E unused) {
                    cVarB0 = b0(cVarB0);
                } catch (java.io.IOException e) {
                    H(e, c0408p0);
                }
            }
            break loop0;
        }
        java.util.Set<U50.C0388f0.a.C0068a> setX = x(set);
        for (U50.C0388f0.a aVar : P()) {
            if (!setX.contains(aVar.b())) {
                aVar.a.e0(vVar, pVar, x0, setX);
            }
        }
    }

    public final U50.AbstractC0395j.a f0(java.io.File file, java.io.File file2, e60.M m) throws java.io.IOException {
        java.nio.file.Files.move(v60.C1758t.M(file), v60.C1758t.M(file2), java.nio.file.StandardCopyOption.ATOMIC_MOVE);
        file2.setReadOnly();
        this.j.a(m);
        return U50.AbstractC0395j.a.INSERTED;
    }

    @Override // U50.AbstractC0395j, e60.L
    public /* bridge */ /* synthetic */ e60.V g() {
        return super.g();
    }

    @Override // U50.AbstractC0395j
    public java.io.File j(e60.AbstractC0782b abstractC0782b) {
        java.lang.String strQ = abstractC0782b.Q();
        java.lang.String strSubstring = strQ.substring(0, 2);
        return new java.io.File(new java.io.File(l(), strSubstring), strQ.substring(2));
    }

    @Override // U50.AbstractC0395j
    public e60.r k() {
        return this.b;
    }

    @Override // U50.AbstractC0395j
    public final java.io.File l() {
        return this.c;
    }

    @Override // U50.AbstractC0395j
    public v60.AbstractC1745f m() {
        return this.h;
    }

    @Override // U50.AbstractC0395j
    public long n(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        if (this.j.c(abstractC0782b)) {
            long jB = B(x0, abstractC0782b);
            if (0 <= jB) {
                return jB;
            }
        }
        long jF = F(x0, abstractC0782b, null);
        return 0 <= jF ? jF : C(x0, abstractC0782b, null);
    }

    @Override // U50.AbstractC0395j
    public java.util.Collection<U50.C0408p0> o() {
        U50.C0388f0.c cVarB0 = this.n.get();
        if (cVarB0 == p) {
            cVarB0 = b0(cVarB0);
        }
        return java.util.Collections.unmodifiableCollection(java.util.Arrays.asList(cVarB0.b));
    }

    @Override // U50.AbstractC0395j
    public java.util.Set<e60.M> p() throws java.io.IOException {
        java.io.File file = this.k;
        if (file == null || !file.isFile()) {
            return java.util.Collections.emptySet();
        }
        U50.G g = this.l;
        if (g == null || g.e(this.k)) {
            this.m = new java.util.HashSet();
            java.lang.IllegalArgumentException e = null;
            try {
                java.io.BufferedReader bufferedReaderS = S(this.k);
                while (true) {
                    try {
                        java.lang.String line = bufferedReaderS.readLine();
                        if (line == null) {
                            break;
                        }
                        try {
                            this.m.add(e60.M.J0(line));
                        } catch (java.lang.IllegalArgumentException e2) {
                            e = e2;
                            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().I, line), e);
                        }
                    } catch (java.lang.Throwable th) {
                        if (bufferedReaderS != null) {
                            bufferedReaderS.close();
                        }
                        throw th;
                    }
                }
                bufferedReaderS.close();
                this.l = U50.G.n(this.k);
            } catch (java.lang.Throwable th2) {
                if (e == null) {
                    throw th2;
                }
                if (e == th2) {
                    throw e;
                }
                e.addSuppressed(th2);
                throw e;
            }
        }
        return this.m;
    }

    @Override // U50.AbstractC0395j
    public U50.AbstractC0395j.a q(java.io.File file, e60.M m, boolean z) throws java.io.IOException {
        if (this.j.c(m)) {
            v60.C1758t.h(file, 2);
            return U50.AbstractC0395j.a.EXISTS_LOOSE;
        }
        if (!z && d(m)) {
            v60.C1758t.h(file, 2);
            return U50.AbstractC0395j.a.EXISTS_PACKED;
        }
        java.io.File fileJ = j(m);
        if (fileJ.exists()) {
            v60.C1758t.h(file, 2);
            return U50.AbstractC0395j.a.EXISTS_LOOSE;
        }
        try {
            return f0(file, fileJ, m);
        } catch (java.nio.file.NoSuchFileException unused) {
            v60.C1758t.x(fileJ.getParentFile(), true);
            try {
                return f0(file, fileJ, m);
            } catch (java.io.IOException e) {
                o.b(e.getMessage(), e);
                v60.C1758t.h(file, 2);
                return U50.AbstractC0395j.a.FAILURE;
            }
        } catch (java.io.IOException e2) {
            o.b(e2.getMessage(), e2);
            v60.C1758t.h(file, 2);
            return U50.AbstractC0395j.a.FAILURE;
        }
    }

    @Override // U50.AbstractC0395j, e60.L
    /* renamed from: r */
    public U50.C0390g0 f() {
        return new U50.C0390g0(this, this.b);
    }

    @Override // U50.AbstractC0395j
    public e60.U s(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        java.lang.Throwable th;
        java.io.File fileJ = j(abstractC0782b);
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(fileJ);
            try {
                this.j.a(abstractC0782b);
                e60.U uG = U50.P0.g(fileInputStream, fileJ, abstractC0782b, x0);
                fileInputStream.close();
                return uG;
            } catch (java.lang.Throwable th2) {
                try {
                    fileInputStream.close();
                    throw th2;
                } catch (java.lang.Throwable th3) {
                    th = th2;
                    th = th3;
                    if (th == null) {
                        throw th;
                    }
                    if (th != th) {
                        try {
                            th.addSuppressed(th);
                        } catch (java.io.FileNotFoundException e) {
                            if (fileJ.exists()) {
                                throw e;
                            }
                            this.j.d(abstractC0782b);
                            return null;
                        }
                    }
                    throw th;
                }
            }
        } catch (java.lang.Throwable th4) {
            th = th4;
            th = null;
        }
    }

    @Override // U50.AbstractC0395j
    public e60.U t(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        e60.U uS;
        if (this.j.c(abstractC0782b) && (uS = s(x0, abstractC0782b)) != null) {
            return uS;
        }
        e60.U uW = W(x0, abstractC0782b, null);
        return uW != null ? uW : V(x0, abstractC0782b, null);
    }

    public java.lang.String toString() {
        return "ObjectDirectory[" + l() + "]";
    }

    @Override // U50.AbstractC0395j
    public U50.C0408p0 u(java.io.File file) throws java.io.IOException {
        java.lang.String name = file.getName();
        if (name.length() != 50 || !name.startsWith("pack-") || !name.endsWith(".pack")) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().e8, file));
        }
        int iA = W50.q.d.a() | W50.q.e.a();
        java.lang.String strSubstring = name.substring(0, name.length() - 4);
        for (W50.q qVar : W50.q.e()) {
            if ((qVar.a() & iA) == 0) {
                if (new java.io.File(file.getParentFile(), java.lang.String.valueOf(strSubstring) + qVar.b()).exists()) {
                    iA |= qVar.a();
                }
            }
        }
        U50.C0408p0 c0408p0 = new U50.C0408p0(file, iA);
        M(c0408p0);
        return c0408p0;
    }

    @Override // U50.AbstractC0395j
    public void v(java.util.Set<e60.M> set, e60.C0780a c0780a) throws java.io.IOException {
        Z(set, c0780a, null);
    }

    @Override // U50.AbstractC0395j
    public void w(W50.v vVar, W50.p pVar, U50.X0 x0) throws java.io.IOException {
        e0(vVar, pVar, x0, null);
    }

    public java.util.Set<U50.C0388f0.a.C0068a> x(java.util.Set<U50.C0388f0.a.C0068a> set) {
        if (set == null) {
            set = new java.util.HashSet<>();
        }
        set.add(this.a.b());
        return set;
    }

    public void y(java.io.File file) {
        if (file.exists()) {
            for (U50.C0408p0 c0408p0 : o()) {
                if (file.getPath().equals(c0408p0.H().getPath())) {
                    c0408p0.close();
                    return;
                }
            }
        }
    }

    public final boolean z(int i) {
        return (i & (i + (-1))) == 0;
    }
}
