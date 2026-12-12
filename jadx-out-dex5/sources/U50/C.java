package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C implements java.lang.AutoCloseable {
    public static long i = 91;
    public X50.f a;
    public java.util.List<U50.C.d> b = new java.util.ArrayList();
    public long c = 0;
    public final java.io.File d;
    public final java.io.File e;
    public final java.lang.Runnable f;
    public final java.util.function.Supplier<e60.r> g;
    public final U50.C.a h;

    public static class a {
        public long a = 0;
        public long b = 0;
        public int c = 0;
        public int d = 0;
        public long f = 0;
        public long e = 0;
    }

    public static class b extends java.lang.RuntimeException {
        public static final long d = 1;
        public java.lang.String a;
        public long b;
        public long c;

        public b(java.lang.String str, long j, long j2) {
            this.a = str;
            this.b = j;
            this.c = j2;
        }

        @Override // java.lang.Throwable
        public java.lang.String toString() {
            return java.lang.String.format("ReftableNumbersNotIncreasingException %s: min %d, lastMax %d", this.a, java.lang.Long.valueOf(this.c), java.lang.Long.valueOf(this.b));
        }
    }

    public static class d {
        public java.lang.String a;
        public X50.u b;

        public d() {
        }

        public /* synthetic */ d(U50.C.d dVar) {
            this();
        }
    }

    public interface e {
        void a(X50.y yVar) throws java.io.IOException;
    }

    public C(java.io.File file, java.io.File file2, @A50.b java.lang.Runnable runnable, java.util.function.Supplier<e60.r> supplier) throws java.lang.InterruptedException, java.io.IOException {
        this.d = file;
        this.e = file2;
        this.g = supplier;
        this.f = runnable;
        F0();
        this.h = new U50.C.a();
    }

    public static java.util.List<U50.C.c> M0(long[] jArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        U50.C.c cVar = new U50.C.c();
        int i2 = 0;
        while (i2 < jArr.length) {
            int iO0 = o0(jArr[i2]);
            if (iO0 != cVar.a && cVar.b > 0) {
                arrayList.add(cVar);
                cVar = new U50.C.c();
                cVar.c = i2;
                cVar.a = iO0;
            }
            cVar.a = iO0;
            int i3 = i2 + 1;
            cVar.d = i3;
            cVar.b += jArr[i2];
            i2 = i3;
        }
        arrayList.add(cVar);
        return arrayList;
    }

    public static /* synthetic */ void X(X50.u uVar) {
        try {
            uVar.close();
        } catch (java.io.IOException e2) {
            throw new java.lang.AssertionError(e2);
        }
    }

    public static /* synthetic */ void a0(X50.u uVar) {
        try {
            uVar.close();
        } catch (java.io.IOException e2) {
            throw new java.lang.AssertionError(e2);
        }
    }

    public static /* synthetic */ boolean l0(U50.C.c cVar) {
        return cVar.a() > 1;
    }

    public static /* synthetic */ java.lang.Integer m0(U50.C.c cVar) {
        return java.lang.Integer.valueOf(cVar.a);
    }

    public static int o0(long j) {
        if (j <= 0) {
            throw new java.lang.IllegalArgumentException("log2 negative");
        }
        int i2 = 0;
        while (j > 0) {
            i2++;
            j /= 2;
        }
        return i2 - 1;
    }

    public static java.util.Optional<U50.C.c> r(long[] jArr) {
        if (jArr.length == 0) {
            return java.util.Optional.empty();
        }
        java.util.List list = (java.util.List) M0(jArr).stream().filter(new java.util.function.Predicate() { // from class: U50.A
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return U50.C.l0((U50.C.c) obj);
            }
        }).collect(java.util.stream.Collectors.toList());
        if (list.isEmpty()) {
            return java.util.Optional.empty();
        }
        U50.C.c cVar = (U50.C.c) list.stream().min(java.util.Comparator.comparing(new java.util.function.Function() { // from class: U50.B
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return U50.C.m0((U50.C.c) obj);
            }
        })).get();
        while (true) {
            int i2 = cVar.c;
            if (i2 <= 0) {
                break;
            }
            int i3 = i2 - 1;
            long j = jArr[i3];
            if (o0(cVar.b) < o0(j)) {
                break;
            }
            cVar.c = i3;
            cVar.b += j;
        }
        return java.util.Optional.of(cVar);
    }

    public X50.f B() {
        return this.a;
    }

    public void F0() throws java.lang.InterruptedException, java.io.IOException {
        java.lang.Runnable runnable;
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis() + 2500;
        int i2 = 0;
        long jF = 0;
        while (true) {
            if (i2 >= 3 && java.lang.System.currentTimeMillis() >= jCurrentTimeMillis) {
                throw new H50.C0258t(this.d);
            }
            java.util.List<java.lang.String> listV0 = v0();
            i2++;
            try {
                I0(listV0);
                this.a = new X50.f((java.util.List) this.b.stream().map(new java.util.function.Function() { // from class: U50.v
                    @Override // java.util.function.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return ((U50.C.d) obj).b;
                    }
                }).collect(java.util.stream.Collectors.toList()));
                long jP0 = p0();
                long j = this.c;
                if (j > 0 && j != jP0 && (runnable = this.f) != null) {
                    runnable.run();
                }
                this.c = jP0;
                return;
            } catch (java.io.FileNotFoundException e2) {
                if (v0().equals(listV0)) {
                    throw e2;
                }
                jF = v60.C1758t.f(jF, 1L, 1000L);
                try {
                    java.lang.Thread.sleep(jF);
                } catch (java.lang.InterruptedException e3) {
                    java.lang.Thread.currentThread().interrupt();
                    throw new java.lang.RuntimeException(e3);
                }
            }
        }
    }

    public final void I0(java.util.List<java.lang.String> list) throws java.io.IOException {
        X50.u uVar;
        java.util.Map map = (java.util.Map) this.b.stream().collect(java.util.stream.Collectors.toMap(new java.util.function.Function() { // from class: U50.w
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return ((U50.C.d) obj).a;
            }
        }, new java.util.function.Function() { // from class: U50.x
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return ((U50.C.d) obj).b;
            }
        }));
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList(this.b.size() + 1);
        try {
            U50.C.d dVar = null;
            X50.u uVar2 = null;
            for (java.lang.String str : list) {
                U50.C.d dVar2 = new U50.C.d(dVar);
                dVar2.a = str;
                if (map.containsKey(str)) {
                    uVar = (X50.u) map.remove(str);
                } else {
                    uVar = new X50.u(V50.a.b(new java.io.FileInputStream(new java.io.File(this.e, str))));
                    arrayList.add(uVar);
                }
                if (uVar2 != null && uVar2.r() >= uVar.s()) {
                    throw new U50.C.b(str, uVar2.r(), uVar.s());
                }
                dVar2.b = uVar;
                arrayList2.add(dVar2);
                uVar2 = uVar;
            }
            this.b = arrayList2;
            arrayList.clear();
            map.values().forEach(new java.util.function.Consumer() { // from class: U50.y
                @Override // java.util.function.Consumer
                public final void accept(java.lang.Object obj) {
                    U50.C.a0((X50.u) obj);
                }
            });
        } finally {
            arrayList.forEach(new java.util.function.Consumer() { // from class: U50.z
                @Override // java.util.function.Consumer
                public final void accept(java.lang.Object obj) {
                    U50.C.X((X50.u) obj);
                }
            });
        }
    }

    public U50.C.a P() {
        return this.h;
    }

    public boolean Q() throws java.io.IOException {
        try {
            java.util.List<java.lang.String> listV0 = v0();
            if (listV0.size() != this.b.size()) {
                return false;
            }
            for (int i2 = 0; i2 < listV0.size(); i2++) {
                if (!listV0.get(i2).equals(this.b.get(i2).a)) {
                    return false;
                }
            }
            return true;
        } catch (java.io.FileNotFoundException unused) {
            return this.b.isEmpty();
        }
    }

    public final long[] R0() throws java.io.IOException {
        long[] jArr = new long[this.b.size()];
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            jArr[i2] = this.b.get(i2).b.size() - i;
        }
        return jArr;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        java.util.Iterator<U50.C.d> it = this.b.iterator();
        while (it.hasNext()) {
            try {
                it.next().b.close();
            } catch (java.lang.Exception e2) {
                throw new java.lang.AssertionError(e2);
            }
        }
    }

    public boolean j(U50.C.e eVar) throws java.io.IOException {
        java.lang.String str = ".ref";
        U50.C0386e0 c0386e0 = new U50.C0386e0(this.d);
        try {
            if (!c0386e0.m()) {
                return false;
            }
            if (!Q()) {
                return false;
            }
            java.lang.String strZ = z(p0(), p0());
            java.io.File fileCreateTempFile = java.io.File.createTempFile(java.lang.String.valueOf(strZ) + "_", ".ref", this.d.getParentFile());
            try {
                java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileCreateTempFile);
                try {
                    X50.y yVar = new X50.y(w0(), fileOutputStream);
                    eVar.a(yVar);
                    yVar.u();
                    X50.y.d dVarY = yVar.y();
                    fileOutputStream.close();
                    if (dVarY.e() < p0()) {
                        return false;
                    }
                    java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(strZ));
                    if (dVarY.n() <= 0) {
                        str = ".log";
                    }
                    sb.append(str);
                    java.lang.String string = sb.toString();
                    java.io.File file = new java.io.File(this.e, string);
                    v60.C1758t.I(fileCreateTempFile, file, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                    c0386e0.w((java.lang.String.valueOf(string) + b60.C0535b.h).getBytes(java.nio.charset.StandardCharsets.UTF_8));
                    if (!c0386e0.c()) {
                        v60.C1758t.g(file);
                        return false;
                    }
                    F0();
                    o();
                    return true;
                } catch (java.lang.Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } finally {
            }
        } finally {
            c0386e0.s();
        }
    }

    public final void o() throws java.io.IOException {
        java.util.Optional<U50.C.c> optionalR = r(R0());
        if (!optionalR.isPresent() || x(optionalR.get().c, optionalR.get().d - 1)) {
            return;
        }
        this.h.d++;
    }

    public final long p0() throws java.io.IOException {
        if (this.b.size() <= 0) {
            return 1L;
        }
        return 1 + this.b.get(r0.size() - 1).b.r();
    }

    public void s() throws java.io.IOException {
        if (x(0, this.b.size() - 1)) {
            return;
        }
        this.h.d++;
    }

    public final java.util.List<java.lang.String> v0() throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList(this.b.size() + 1);
        java.lang.Throwable th = null;
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(this.d), java.nio.charset.StandardCharsets.UTF_8));
            while (true) {
                try {
                    java.lang.String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!line.isEmpty()) {
                        arrayList.add(line);
                    }
                } finally {
                    bufferedReader.close();
                }
            }
            return arrayList;
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            try {
                th.addSuppressed(th2);
                throw null;
            } catch (java.io.FileNotFoundException unused) {
            }
        }
    }

    public final java.io.File w(int i2, int i3) throws java.io.IOException {
        java.io.File fileCreateTempFile = java.io.File.createTempFile(java.lang.String.valueOf(z(i2, i3)) + "_", ".ref", this.d.getParentFile());
        try {
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileCreateTempFile);
            try {
                X50.p pVarG = new X50.p(fileOutputStream).f(w0()).g(i2 > 0);
                java.util.ArrayList arrayList = new java.util.ArrayList();
                long size = 0;
                for (int i4 = i2; i4 <= i3; i4++) {
                    arrayList.add(this.b.get(i4).b);
                    size += this.b.get(i4).b.size();
                }
                pVarG.a(arrayList);
                pVarG.b();
                U50.C.a aVar = this.h;
                aVar.b += size;
                aVar.a += (i2 - i3) + 1;
                aVar.c++;
                aVar.e += pVarG.c().n();
                this.h.f += pVarG.c().c();
                fileOutputStream.close();
                return fileCreateTempFile;
            } catch (java.lang.Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
        }
    }

    public final X50.q w0() {
        return new X50.q(this.g.get());
    }

    public boolean x(int i2, int i3) throws java.lang.Throwable {
        if (i2 >= i3) {
            return true;
        }
        U50.C0386e0 c0386e0 = new U50.C0386e0(this.d);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.io.File file = null;
        try {
            if (!c0386e0.l()) {
                java.util.Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((U50.C0386e0) it.next()).s();
                }
                c0386e0.s();
                return false;
            }
            if (!Q()) {
                java.util.Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((U50.C0386e0) it2.next()).s();
                }
                c0386e0.s();
                return false;
            }
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            for (int i4 = i2; i4 <= i3; i4++) {
                java.io.File file2 = new java.io.File(this.e, this.b.get(i4).a);
                U50.C0386e0 c0386e02 = new U50.C0386e0(file2);
                if (!c0386e02.l()) {
                    java.util.Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        ((U50.C0386e0) it3.next()).s();
                    }
                    c0386e0.s();
                    return false;
                }
                arrayList.add(c0386e02);
                arrayList2.add(file2);
            }
            c0386e0.s();
            try {
                java.io.File fileW = w(i2, i3);
                try {
                    U50.C0386e0 c0386e03 = new U50.C0386e0(this.d);
                    try {
                        if (!c0386e03.l()) {
                            if (fileW != null) {
                                fileW.delete();
                            }
                            java.util.Iterator it4 = arrayList.iterator();
                            while (it4.hasNext()) {
                                ((U50.C0386e0) it4.next()).s();
                            }
                            c0386e03.s();
                            return false;
                        }
                        if (!Q()) {
                            if (fileW != null) {
                                fileW.delete();
                            }
                            java.util.Iterator it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                ((U50.C0386e0) it5.next()).s();
                            }
                            c0386e03.s();
                            return false;
                        }
                        java.lang.String str = java.lang.String.valueOf(z(this.b.get(i2).b.s(), this.b.get(i3).b.r())) + ".ref";
                        java.io.File file3 = new java.io.File(this.e, str);
                        v60.C1758t.I(fileW, file3, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                        try {
                            java.lang.StringBuilder sb = new java.lang.StringBuilder();
                            for (int i5 = 0; i5 < i2; i5++) {
                                sb.append(java.lang.String.valueOf(this.b.get(i5).a) + b60.C0535b.h);
                            }
                            sb.append(java.lang.String.valueOf(str) + b60.C0535b.h);
                            for (int i6 = i3 + 1; i6 < this.b.size(); i6++) {
                                sb.append(java.lang.String.valueOf(this.b.get(i6).a) + b60.C0535b.h);
                            }
                            c0386e03.w(sb.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
                            if (!c0386e03.c()) {
                                file3.delete();
                                java.util.Iterator it6 = arrayList.iterator();
                                while (it6.hasNext()) {
                                    ((U50.C0386e0) it6.next()).s();
                                }
                                c0386e03.s();
                                return false;
                            }
                            java.util.Iterator it7 = arrayList2.iterator();
                            while (it7.hasNext()) {
                                java.nio.file.Files.delete(((java.io.File) it7.next()).toPath());
                            }
                            F0();
                            java.util.Iterator it8 = arrayList.iterator();
                            while (it8.hasNext()) {
                                ((U50.C0386e0) it8.next()).s();
                            }
                            c0386e03.s();
                            return true;
                        } catch (java.lang.Throwable th) {
                            th = th;
                            c0386e0 = c0386e03;
                            if (file != null) {
                                file.delete();
                            }
                            java.util.Iterator it9 = arrayList.iterator();
                            while (it9.hasNext()) {
                                ((U50.C0386e0) it9.next()).s();
                            }
                            if (c0386e0 != null) {
                                c0386e0.s();
                            }
                            throw th;
                        }
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        file = fileW;
                    }
                } catch (java.lang.Throwable th3) {
                    th = th3;
                    file = fileW;
                    c0386e0 = null;
                }
            } catch (java.lang.Throwable th4) {
                th = th4;
                c0386e0 = null;
            }
        } catch (java.lang.Throwable th5) {
            th = th5;
        }
    }

    public final java.lang.String z(long j, long j2) {
        return java.lang.String.format("%012x-%012x", java.lang.Long.valueOf(j), java.lang.Long.valueOf(j2));
    }

    public static class c {
        public int a;
        public long b;
        public int c;
        public int d;

        public c(int i, int i2, int i3, long j) {
            this.a = i3;
            this.c = i;
            this.d = i2;
            this.b = j;
        }

        public int a() {
            return this.d - this.c;
        }

        public boolean equals(java.lang.Object obj) {
            U50.C.c cVar = (U50.C.c) obj;
            return cVar.b == this.b && cVar.a == this.a && cVar.c == this.c && cVar.d == this.d;
        }

        public int hashCode() {
            return 0;
        }

        public java.lang.String toString() {
            return java.lang.String.format("{ [%d,%d) l=%d sz=%d }", java.lang.Integer.valueOf(this.c), java.lang.Integer.valueOf(this.d), java.lang.Integer.valueOf(this.a), java.lang.Long.valueOf(this.b));
        }

        public c() {
            this(0, 0, 0, 0L);
        }
    }
}
