package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class T {
    public static final java.lang.String m = "2.weeks.ago";
    public static final java.lang.String n = "1.hour.ago";
    public static final int t = 50;
    public static final int u = 6700;
    public static volatile java.util.concurrent.ExecutorService v;
    public final U50.F a;
    public java.util.Date d;
    public java.util.Date f;
    public p60.C1432a g;
    public java.util.Collection<e60.InterfaceC0783b0> h;
    public long i;
    public boolean j;
    public boolean k;
    public static final R60.c l = R60.e.l(U50.T.class);
    public static final java.util.regex.Pattern o = java.util.regex.Pattern.compile("[0-9a-fA-F]{38}");
    public static final java.lang.String p = "." + W50.q.d.b();
    public static final java.lang.String q = "." + W50.q.g.b();
    public static final java.lang.String r = "." + W50.q.e.b();
    public static final java.lang.String s = "." + W50.q.f.b();
    public long c = -1;
    public long e = -1;
    public e60.Y b = e60.J.b;

    public static class a {
        public long a;
        public long b;
        public long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;

        public java.lang.String toString() {
            return "numberOfPackedObjects=" + this.a + ", numberOfPackFiles=" + this.b + ", numberOfLooseObjects=" + this.c + ", numberOfLooseRefs=" + this.f + ", numberOfPackedRefs=" + this.g + ", sizeOfLooseObjects=" + this.d + ", sizeOfPackedObjects=" + this.e + ", numberOfBitmaps=" + this.h;
        }
    }

    public T(U50.F f) {
        this.a = f;
        this.g = new p60.C1432a(f);
    }

    public static boolean F(e60.InterfaceC0783b0 interfaceC0783b0) {
        return interfaceC0783b0.getName().startsWith(e60.C0805v.B);
    }

    public static boolean G(e60.InterfaceC0783b0 interfaceC0783b0) {
        return interfaceC0783b0.getName().startsWith(e60.C0805v.D);
    }

    public static /* synthetic */ boolean I(java.nio.file.Path path) throws java.io.IOException {
        java.nio.file.Path fileName = path.getFileName();
        return path.toFile().isFile() && fileName != null && o.matcher(fileName.toString()).matches();
    }

    public static /* synthetic */ boolean J(java.nio.file.Path path) {
        return java.nio.file.Files.isDirectory(path, new java.nio.file.LinkOption[0]);
    }

    public static /* synthetic */ java.lang.String L(java.nio.file.Path path) {
        return path.getFileName().toString();
    }

    public static /* synthetic */ boolean M(java.lang.String str) {
        return str.endsWith(p) || str.endsWith(q) || str.endsWith(r) || str.endsWith(s);
    }

    public static /* synthetic */ void N(java.time.Instant instant, java.nio.file.Path path) throws java.io.IOException {
        try {
            if (java.nio.file.Files.getLastModifiedTime(path, new java.nio.file.LinkOption[0]).toInstant().isBefore(instant)) {
                java.nio.file.Files.deleteIfExists(path);
            }
        } catch (java.io.IOException e) {
            l.b(e.getMessage(), e);
        }
    }

    public static /* synthetic */ int O(W50.q qVar, W50.q qVar2) {
        if (qVar == qVar2) {
            return 0;
        }
        W50.q qVar3 = W50.q.e;
        if (qVar == qVar3) {
            return 1;
        }
        if (qVar2 == qVar3) {
            return -1;
        }
        return java.lang.Integer.signum(qVar.hashCode() - qVar2.hashCode());
    }

    public static void e0(java.util.concurrent.ExecutorService executorService) {
        v = executorService;
    }

    public static boolean v(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        if (interfaceC0783b0 != null && interfaceC0783b02 != null) {
            if (interfaceC0783b0.i()) {
                return interfaceC0783b02.i() && interfaceC0783b0.getTarget().getName().equals(interfaceC0783b02.getTarget().getName());
            }
            if (!interfaceC0783b02.i() && java.util.Objects.equals(interfaceC0783b0.a(), interfaceC0783b02.a())) {
                return true;
            }
        }
        return false;
    }

    public final int A() {
        return this.a.z().s(e60.C0802s.l, e60.C0802s.B, u);
    }

    public final long B() throws java.text.ParseException {
        if (this.f == null && this.e == -1) {
            java.lang.String strG = this.a.z().G(e60.C0802s.l, null, e60.C0802s.w0);
            if (strG == null) {
                strG = n;
            }
            this.f = v60.C1761w.d(strG, null, v60.g0.i().k());
            this.e = -1L;
        }
        java.util.Date date = this.f;
        return this.e != -1 ? java.lang.System.currentTimeMillis() - this.e : date != null ? date.getTime() : Long.MAX_VALUE;
    }

    public final java.lang.String C() {
        return this.a.z().G(e60.C0802s.l, null, e60.C0802s.v0);
    }

    public U50.T.a D() throws java.io.IOException {
        java.io.File[] fileArrListFiles;
        U50.T.a aVar = new U50.T.a();
        for (U50.C0408p0 c0408p0 : this.a.l0().o()) {
            aVar.a += c0408p0.B().h();
            aVar.b++;
            aVar.e += c0408p0.H().length();
            if (c0408p0.y() != null) {
                aVar.h += c0408p0.y().g();
            }
        }
        java.io.File fileG3 = this.a.g3();
        java.lang.String[] list = fileG3.list();
        if (list != null && list.length > 0) {
            for (java.lang.String str : list) {
                if (str.length() == 2 && (fileArrListFiles = new java.io.File(fileG3, str).listFiles()) != null) {
                    for (java.io.File file : fileArrListFiles) {
                        if (file.getName().length() == 38) {
                            aVar.c++;
                            aVar.d += file.length();
                        }
                    }
                }
            }
        }
        java.util.Iterator<e60.InterfaceC0783b0> it = this.a.m0().n().iterator();
        while (it.hasNext()) {
            e60.InterfaceC0783b0.a aVarC = it.next().c();
            if (aVarC == e60.InterfaceC0783b0.a.LOOSE || aVarC == e60.InterfaceC0783b0.a.LOOSE_PACKED) {
                aVar.f++;
            }
            if (aVarC == e60.InterfaceC0783b0.a.PACKED || aVarC == e60.InterfaceC0783b0.a.LOOSE_PACKED) {
                aVar.g++;
            }
        }
        return aVar;
    }

    public final boolean E(java.nio.file.Path path) {
        return path.toFile().isDirectory();
    }

    public final /* synthetic */ java.util.Collection H(U50.U u2) throws java.lang.Exception {
        try {
            try {
                java.util.Collection<U50.C0408p0> collectionU = u();
                if (this.j && l0()) {
                    u2.f(P50.a.d().U4);
                    u2.b();
                }
                return collectionU;
            } finally {
                u2.e();
            }
        } catch (java.io.IOException | java.text.ParseException e) {
            try {
                u2.f(e.getMessage());
                java.io.StringWriter stringWriter = new java.io.StringWriter();
                e.printStackTrace(new java.io.PrintWriter(stringWriter));
                u2.f(stringWriter.toString());
                u2.b();
            } catch (java.io.IOException e2) {
                e2.addSuppressed(e);
                l.b(e2.getMessage(), e2);
            }
            u2.e();
            return java.util.Collections.emptyList();
        }
    }

    public final java.util.Set<e60.M> P() throws java.io.IOException {
        if (this.a.W0()) {
            return java.util.Collections.emptySet();
        }
        java.lang.Throwable th = null;
        try {
            t60.C1601g c1601g = new t60.C1601g(this.a);
            try {
                c1601g.b(new G50.k(this.a.f2()));
                e60.M mA2 = this.a.A2("HEAD");
                if (mA2 != null) {
                    try {
                        m60.O o2 = new m60.O(this.a);
                        try {
                            c1601g.a(o2.H2(mA2));
                            o2.close();
                        } catch (java.lang.Throwable th2) {
                            o2.close();
                            throw th2;
                        }
                    } catch (java.lang.Throwable th3) {
                        if (0 == 0) {
                            throw th3;
                        }
                        if (null == th3) {
                            throw null;
                        }
                        th.addSuppressed(th3);
                        throw null;
                    }
                }
                c1601g.Q1(u60.l.b);
                c1601g.f2(true);
                java.util.HashSet hashSet = new java.util.HashSet();
                while (c1601g.k1()) {
                    n();
                    e60.M mV = c1601g.V(0);
                    int iO0 = c1601g.o0(0) & 61440;
                    if (iO0 != 0) {
                        if (iO0 == 16384 || iO0 == 32768 || iO0 == 40960) {
                            hashSet.add(mV);
                        } else if (iO0 != 57344) {
                            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().U1, java.lang.String.format("%o", java.lang.Integer.valueOf(c1601g.o0(0))), mV == null ? "null" : mV.Q(), c1601g.m0(), this.a.a0()));
                        }
                    }
                }
                c1601g.close();
                return hashSet;
            } catch (java.lang.Throwable th4) {
                c1601g.close();
                throw th4;
            }
        } catch (java.lang.Throwable th5) {
            if (0 == 0) {
                throw th5;
            }
            if (null == th5) {
                throw null;
            }
            th.addSuppressed(th5);
            throw null;
        }
    }

    public final java.util.Set<e60.M> Q(e60.InterfaceC0783b0 interfaceC0783b0, long j) throws java.io.IOException {
        e60.l0 l0VarO0 = this.a.o0(interfaceC0783b0.getName());
        if (l0VarO0 == null) {
            return java.util.Collections.emptySet();
        }
        java.util.List<e60.k0> listD = l0VarO0.d();
        if (listD == null || listD.isEmpty()) {
            return java.util.Collections.emptySet();
        }
        java.util.HashSet hashSet = new java.util.HashSet();
        for (e60.k0 k0Var : listD) {
            if (k0Var.f().g().getTime() < j) {
                break;
            }
            e60.M mD = k0Var.d();
            if (mD != null && !e60.M.P0().w(mD)) {
                hashSet.add(mD);
            }
            e60.M mE = k0Var.e();
            if (mE != null && !e60.M.P0().w(mE)) {
                hashSet.add(mE);
            }
        }
        return hashSet;
    }

    public final void R(U50.C0390g0 c0390g0, e60.V v2, U50.C0408p0 c0408p0, java.util.HashSet<e60.M> hashSet) throws java.io.IOException {
        java.util.Iterator<U50.AbstractC0411r0.b> it = c0408p0.iterator();
        while (it.hasNext()) {
            e60.M mE = it.next().e();
            if (!hashSet.contains(mE)) {
                hashSet.add(mE);
                e60.U uV = v2.V(mE);
                c0390g0.Q(uV.h(), uV.g(), uV.j(), true);
            }
        }
    }

    public final java.io.File S(java.lang.String str, java.lang.String str2) {
        return new java.io.File(this.a.l0().D(), "pack-" + str + str2);
    }

    public final boolean T() {
        if (!m0()) {
            return l0();
        }
        l();
        return true;
    }

    public void U() throws java.io.IOException {
        e60.g0 g0VarM0 = this.a.m0();
        if (g0VarM0 instanceof U50.C0405o) {
            this.b.b(P50.a.d().P8, 1);
            try {
                ((U50.C0405o) g0VarM0).P();
                return;
            } finally {
            }
        }
        java.util.List<e60.InterfaceC0783b0> listP = g0VarM0.p(e60.C0805v.G);
        java.util.ArrayList arrayList = new java.util.ArrayList(listP.size());
        this.b.b(P50.a.d().P8, listP.size());
        try {
            for (e60.InterfaceC0783b0 interfaceC0783b0 : listP) {
                n();
                if (!interfaceC0783b0.i() && interfaceC0783b0.c().isLoose()) {
                    arrayList.add(interfaceC0783b0.getName());
                }
                this.b.update(1);
            }
            ((U50.H0) this.a.m0()).m0(arrayList);
        } finally {
        }
    }

    /* JADX WARN: Finally extract failed */
    public void V(java.util.Set<e60.M> set) throws java.io.IOException, java.text.ParseException {
        java.util.Collection<e60.InterfaceC0783b0> collectionY;
        m60.y yVar;
        java.io.File file;
        long jZ = z();
        java.util.HashMap map = new java.util.HashMap();
        java.io.File fileG3 = this.a.g3();
        java.lang.String[] list = fileG3.list();
        if (list == null || list.length == 0) {
            return;
        }
        this.b.b(P50.a.d().i9, list.length);
        try {
            int length = list.length;
            java.util.Set<e60.M> setP = null;
            int i = 0;
            while (i < length) {
                java.lang.String str = list[i];
                n();
                this.b.update(1);
                if (str.length() == 2) {
                    java.io.File file2 = new java.io.File(fileG3, str);
                    java.io.File[] fileArrListFiles = file2.listFiles();
                    if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                        file = fileG3;
                        v60.C1758t.h(file2, 8);
                        i++;
                        fileG3 = file;
                    } else {
                        int length2 = fileArrListFiles.length;
                        int i2 = 0;
                        while (i2 < length2) {
                            java.io.File file3 = fileArrListFiles[i2];
                            n();
                            java.lang.String name = file3.getName();
                            java.io.File file4 = fileG3;
                            if (name.length() == 38 && this.a.P().E(file3).toEpochMilli() < jZ) {
                                try {
                                    e60.M mJ0 = e60.M.J0(str + name);
                                    try {
                                        if (!set.contains(mJ0)) {
                                            if (setP == null) {
                                                setP = P();
                                            }
                                            if (!setP.contains(mJ0)) {
                                                map.put(mJ0, file3);
                                            }
                                        }
                                    } catch (java.lang.IllegalArgumentException unused) {
                                    }
                                } catch (java.lang.IllegalArgumentException unused2) {
                                }
                            }
                            i2++;
                            fileG3 = file4;
                        }
                    }
                }
                file = fileG3;
                i++;
                fileG3 = file;
            }
            this.b.c();
            if (map.isEmpty()) {
                return;
            }
            n();
            java.util.Collection<e60.InterfaceC0783b0> collection = this.h;
            if (collection == null || collection.isEmpty()) {
                collectionY = y();
            } else {
                java.util.HashMap map2 = new java.util.HashMap();
                for (e60.InterfaceC0783b0 interfaceC0783b0 : this.h) {
                    map2.put(interfaceC0783b0.getName(), interfaceC0783b0);
                }
                collectionY = new java.util.ArrayList<>();
                for (e60.InterfaceC0783b0 interfaceC0783b02 : y()) {
                    if (!v(interfaceC0783b02, (e60.InterfaceC0783b0) map2.get(interfaceC0783b02.getName()))) {
                        collectionY.add(interfaceC0783b02);
                    }
                }
            }
            if (!collectionY.isEmpty()) {
                yVar = new m60.y(this.a);
                try {
                    for (e60.InterfaceC0783b0 interfaceC0783b03 : collectionY) {
                        n();
                        yVar.i3(yVar.B2(interfaceC0783b03.a()));
                    }
                    java.util.Collection<e60.InterfaceC0783b0> collection2 = this.h;
                    if (collection2 != null) {
                        java.util.Iterator<e60.InterfaceC0783b0> it = collection2.iterator();
                        while (it.hasNext()) {
                            yVar.k3(yVar.B2(it.next().a()));
                        }
                    }
                    a0(map, yVar);
                    yVar.dispose();
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            if (map.isEmpty()) {
                return;
            }
            yVar = new m60.y(this.a);
            try {
                java.util.Iterator<e60.InterfaceC0783b0> it2 = y().iterator();
                while (it2.hasNext()) {
                    for (e60.M m2 : Q(it2.next(), this.i)) {
                        n();
                        yVar.i3(yVar.B2(m2));
                    }
                }
                java.util.Collection<e60.InterfaceC0783b0> collection3 = this.h;
                if (collection3 != null) {
                    for (e60.InterfaceC0783b0 interfaceC0783b04 : collection3) {
                        n();
                        yVar.k3(yVar.B2(interfaceC0783b04.a()));
                    }
                }
                a0(map, yVar);
                yVar.dispose();
                if (map.isEmpty()) {
                    return;
                }
                n();
                java.util.HashSet hashSet = new java.util.HashSet();
                for (java.io.File file5 : map.values()) {
                    if (file5.lastModified() < jZ) {
                        file5.delete();
                        hashSet.add(file5.getParentFile());
                    }
                }
                java.util.Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    v60.C1758t.h((java.io.File) it3.next(), 24);
                }
                this.a.l0().a();
            } finally {
                yVar.dispose();
            }
        } finally {
            this.b.c();
        }
    }

    public final void W(java.lang.String str) {
        W50.q[] qVarArrE = W50.q.e();
        try {
            int length = qVarArrE.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                W50.q qVar = qVarArrE[i];
                if (W50.q.d.equals(qVar)) {
                    Z(S(str, "." + qVar.b()), str, qVar, 6);
                    break;
                }
                i++;
            }
            for (W50.q qVar2 : qVarArrE) {
                if (!W50.q.d.equals(qVar2)) {
                    Z(S(str, "." + qVar2.b()), str, qVar2, 14);
                }
            }
        } catch (java.io.IOException unused) {
        }
    }

    public void X() throws java.io.IOException {
        java.lang.String[] list;
        U50.C0388f0 c0388f0L0 = this.a.l0();
        java.util.Collection<U50.C0408p0> collectionO = c0388f0L0.o();
        java.io.File fileG3 = this.a.g3();
        java.lang.String[] list2 = fileG3.list();
        if (list2 == null || list2.length <= 0) {
            return;
        }
        this.b.b(P50.a.d().h9, list2.length);
        try {
            for (java.lang.String str : list2) {
                n();
                this.b.update(1);
                if (str.length() == 2 && (list = new java.io.File(fileG3, str).list()) != null) {
                    for (java.lang.String str2 : list) {
                        n();
                        if (str2.length() == 38) {
                            try {
                                e60.M mJ0 = e60.M.J0(str + str2);
                                java.util.Iterator<U50.C0408p0> it = collectionO.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    U50.C0408p0 next = it.next();
                                    n();
                                    if (next.L(mJ0)) {
                                        v60.C1758t.h(c0388f0L0.j(mJ0), 14);
                                        break;
                                    }
                                }
                            } catch (java.lang.IllegalArgumentException unused) {
                            }
                        }
                    }
                }
            }
        } finally {
            this.b.c();
        }
    }

    public final void Y() {
        if (this.g.z()) {
            try {
                v60.C1758t.h(this.a.l0().G(), 7);
            } catch (java.io.IOException unused) {
            }
        }
    }

    public final void Z(java.io.File file, java.lang.String str, W50.q qVar, int i) throws java.io.IOException {
        if (!this.g.y()) {
            v60.C1758t.h(file, i);
            return;
        }
        java.io.File fileG = this.a.l0().G();
        v60.C1758t.x(fileG, true);
        v60.C1758t.H(file, new java.io.File(fileG, "pack-" + str + ".old-" + qVar.b()));
    }

    public final void a0(java.util.Map<e60.M, java.io.File> map, m60.y yVar) throws java.io.IOException {
        m60.F fY2 = yVar.y2();
        while (fY2 != null) {
            n();
            if (map.remove(fY2.U0()) != null && map.isEmpty()) {
                return;
            } else {
                fY2 = yVar.y2();
            }
        }
        m60.J jL3 = yVar.l3();
        while (jL3 != null) {
            n();
            if (map.remove(jL3.U0()) != null && map.isEmpty()) {
                return;
            } else {
                jL3 = yVar.l3();
            }
        }
    }

    public java.util.Collection<U50.C0408p0> b0() throws java.lang.Throwable {
        long j;
        java.util.ArrayList arrayList;
        java.util.Set<? extends e60.M> set;
        U50.C0408p0 c0408p0N0;
        U50.C0408p0 c0408p0N02;
        java.util.Collection<U50.C0408p0> collectionO = this.a.l0().o();
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        java.util.Collection<e60.InterfaceC0783b0> collectionY = y();
        java.util.Set<? extends e60.M> hashSet = new java.util.HashSet<>();
        java.util.HashSet hashSet2 = new java.util.HashSet();
        java.util.HashSet hashSet3 = new java.util.HashSet();
        java.util.HashSet hashSet4 = new java.util.HashSet();
        java.util.Set<? extends e60.M> hashSet5 = new java.util.HashSet<>();
        java.util.Set<e60.M> hashSet6 = new java.util.HashSet<>();
        java.util.Set<e60.M> setP = P();
        e60.g0 g0VarM0 = this.a.m0();
        for (e60.InterfaceC0783b0 interfaceC0783b0 : collectionY) {
            n();
            long j2 = jCurrentTimeMillis;
            hashSet4.addAll(Q(interfaceC0783b0, 0L));
            if (!interfaceC0783b0.i() && interfaceC0783b0.a() != null) {
                if (F(interfaceC0783b0)) {
                    hashSet2.add(interfaceC0783b0.a());
                } else if (G(interfaceC0783b0)) {
                    hashSet3.add(interfaceC0783b0.a());
                } else if (Y50.f.a(g0VarM0, interfaceC0783b0.getName())) {
                    hashSet5.add(interfaceC0783b0.a());
                } else {
                    hashSet4.add(interfaceC0783b0.a());
                }
                if (interfaceC0783b0.d() != null) {
                    hashSet6.add(interfaceC0783b0.d());
                }
            }
            jCurrentTimeMillis = j2;
        }
        java.util.List<e60.Q> linkedList = new java.util.LinkedList<>();
        for (U50.C0408p0 c0408p0 : this.a.l0().o()) {
            n();
            if (c0408p0.e0()) {
                linkedList.add(c0408p0.B());
            }
        }
        hashSet3.removeAll(hashSet2);
        hashSet.addAll(hashSet2);
        hashSet.addAll(hashSet3);
        hashSet6.addAll(hashSet);
        hashSet4.addAll(setP);
        if (this.g.t()) {
            hashSet.addAll(hashSet4);
            hashSet4.clear();
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList(2);
        if (hashSet.isEmpty()) {
            j = jCurrentTimeMillis;
            arrayList = arrayList2;
        } else {
            j = jCurrentTimeMillis;
            arrayList = arrayList2;
            U50.C0408p0 c0408p0N03 = n0(hashSet, W50.v.N, hashSet3, hashSet6, linkedList);
            if (c0408p0N03 != null) {
                arrayList.add(c0408p0N03);
                linkedList.add(0, c0408p0N03.B());
            }
        }
        if (!hashSet4.isEmpty() && (c0408p0N02 = n0(hashSet4, hashSet, W50.v.N, hashSet6, linkedList)) != null) {
            arrayList.add(c0408p0N02);
        }
        if (!hashSet5.isEmpty() && (c0408p0N0 = n0(hashSet5, set, (set = W50.v.N), null, linkedList)) != null) {
            arrayList.add(c0408p0N0);
        }
        try {
            r(collectionO, arrayList);
            X();
            if (this.a.m0() instanceof U50.H0) {
                q();
            }
            s();
            t();
            this.h = collectionY;
            this.i = j;
            return arrayList;
        } catch (java.text.ParseException e) {
            throw new java.io.IOException(e);
        }
    }

    public void c0(boolean z) {
        this.j = z;
    }

    public void d0(boolean z) {
        this.k = z;
    }

    public void f0(java.util.Date date) {
        this.d = date;
        this.c = -1L;
    }

    public void g0(long j) {
        this.c = j;
        this.d = null;
    }

    public void h0(@A50.a p60.C1432a c1432a) {
        this.g = c1432a;
    }

    public void i0(java.util.Date date) {
        this.f = date;
        this.e = -1L;
    }

    public void j0(long j) {
        this.e = j;
        this.d = null;
    }

    public U50.T k0(e60.Y y) {
        if (y == null) {
            y = e60.J.b;
        }
        this.b = y;
        return this;
    }

    public final void l() {
    }

    public boolean l0() {
        int iA = A();
        if (iA <= 0) {
            return false;
        }
        int i = (iA + 255) / 256;
        java.nio.file.Path pathResolve = this.a.g3().toPath().resolve("17");
        if (!pathResolve.toFile().exists()) {
            return false;
        }
        java.lang.Throwable th = null;
        try {
            java.nio.file.DirectoryStream<java.nio.file.Path> directoryStreamNewDirectoryStream = java.nio.file.Files.newDirectoryStream(pathResolve, (java.nio.file.DirectoryStream.Filter<? super java.nio.file.Path>) new java.nio.file.DirectoryStream.Filter() { // from class: U50.N
                @Override // java.nio.file.DirectoryStream.Filter
                public final boolean accept(java.lang.Object obj) {
                    return U50.T.I((java.nio.file.Path) obj);
                }
            });
            try {
                java.util.Iterator<java.nio.file.Path> it = directoryStreamNewDirectoryStream.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    i2++;
                    if (i2 > i) {
                        directoryStreamNewDirectoryStream.close();
                        return true;
                    }
                    it.next();
                }
                directoryStreamNewDirectoryStream.close();
                return false;
            } finally {
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (java.io.IOException e) {
                    l.b(e.getMessage(), e);
                }
            }
            throw null;
        }
    }

    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final boolean K(java.nio.file.Path path, java.time.Instant instant) {
        try {
            return java.nio.file.Files.getLastModifiedTime(path, new java.nio.file.LinkOption[0]).toInstant().isBefore(instant);
        } catch (java.io.IOException e) {
            l.s(java.text.MessageFormat.format(P50.a.d().W, path), e);
            return false;
        }
    }

    public boolean m0() {
        int iS = this.a.z().s(e60.C0802s.l, e60.C0802s.D, 50);
        return iS > 0 && this.a.l0().o().size() > iS + 1;
    }

    public final void n() throws H50.C0242c {
        if (this.b.isCancelled() || java.lang.Thread.currentThread().isInterrupted()) {
            throw new H50.C0242c(P50.a.d().x8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x035e  */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.File, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final U50.C0408p0 n0(@A50.a java.util.Set<? extends e60.M> set, @A50.a java.util.Set<? extends e60.M> set2, @A50.a java.util.Set<e60.M> set3, java.util.Set<e60.M> set4, java.util.List<e60.Q> list) throws java.io.IOException {
        boolean z = false;
        n();
        java.util.TreeMap treeMap = new java.util.TreeMap(new java.util.Comparator() { // from class: U50.J
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return U50.T.O((W50.q) obj, (W50.q) obj2);
            }
        });
        ?? r5 = 0;
        th = null;
        java.lang.Throwable th = null;
        th = null;
        java.lang.Throwable th2 = null;
        th = null;
        java.lang.Throwable th3 = null;
        th = null;
        java.lang.Throwable th4 = null;
        th = null;
        java.lang.Throwable th5 = null;
        r5 = 0;
        try {
            try {
                W50.v vVar = new W50.v(this.g, this.a.m1());
                try {
                    vVar.D2(true);
                    vVar.J2(false);
                    if (set4 != null) {
                        vVar.M2(set4);
                    }
                    if (list != null) {
                        java.util.Iterator<e60.Q> it = list.iterator();
                        while (it.hasNext()) {
                            vVar.V(it.next());
                        }
                    }
                    vVar.Y1(this.b, set, set2, W50.v.N, set3);
                    if (vVar.v0() == 0) {
                        vVar.close();
                        for (java.io.File file : treeMap.values()) {
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                        return null;
                    }
                    n();
                    java.lang.String name = vVar.w().getName();
                    java.io.File fileD = this.a.l0().D();
                    fileD.mkdirs();
                    java.io.File fileCreateTempFile = java.io.File.createTempFile("gc_", ".pack_tmp", fileD);
                    try {
                        java.lang.String strSubstring = fileCreateTempFile.getName().substring(0, fileCreateTempFile.getName().lastIndexOf(46));
                        java.io.File file2 = new java.io.File(fileD, java.lang.String.valueOf(strSubstring) + ".idx_tmp");
                        treeMap.put(W50.q.e, file2);
                        if (!file2.createNewFile()) {
                            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().m0, file2.getPath()));
                        }
                        try {
                            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileCreateTempFile);
                            try {
                                java.nio.channels.FileChannel channel = fileOutputStream.getChannel();
                                try {
                                    java.io.OutputStream outputStreamNewOutputStream = java.nio.channels.Channels.newOutputStream(channel);
                                    try {
                                        e60.Y y = this.b;
                                        vVar.c3(y, y, outputStreamNewOutputStream);
                                        channel.force(true);
                                        if (outputStreamNewOutputStream != null) {
                                            outputStreamNewOutputStream.close();
                                        }
                                        channel.close();
                                        fileOutputStream.close();
                                        try {
                                            java.io.FileOutputStream fileOutputStream2 = new java.io.FileOutputStream(file2);
                                            try {
                                                java.nio.channels.FileChannel channel2 = fileOutputStream2.getChannel();
                                                try {
                                                    java.io.OutputStream outputStreamNewOutputStream2 = java.nio.channels.Channels.newOutputStream(channel2);
                                                    try {
                                                        vVar.X2(outputStreamNewOutputStream2);
                                                        channel2.force(true);
                                                        if (outputStreamNewOutputStream2 != null) {
                                                            outputStreamNewOutputStream2.close();
                                                        }
                                                        channel2.close();
                                                        fileOutputStream2.close();
                                                        if (vVar.H1(this.b)) {
                                                            java.io.File file3 = new java.io.File(fileD, java.lang.String.valueOf(strSubstring) + ".bitmap_tmp");
                                                            treeMap.put(W50.q.g, file3);
                                                            if (!file3.createNewFile()) {
                                                                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().m0, file3.getPath()));
                                                            }
                                                            try {
                                                                java.io.FileOutputStream fileOutputStream3 = new java.io.FileOutputStream(file3);
                                                                try {
                                                                    java.nio.channels.FileChannel channel3 = fileOutputStream3.getChannel();
                                                                    try {
                                                                        java.io.OutputStream outputStreamNewOutputStream3 = java.nio.channels.Channels.newOutputStream(channel3);
                                                                        try {
                                                                            vVar.U2(outputStreamNewOutputStream3);
                                                                            channel3.force(true);
                                                                            if (outputStreamNewOutputStream3 != null) {
                                                                                outputStreamNewOutputStream3.close();
                                                                            }
                                                                            channel3.close();
                                                                            fileOutputStream3.close();
                                                                        } finally {
                                                                        }
                                                                    } finally {
                                                                    }
                                                                } finally {
                                                                }
                                                            } catch (java.lang.Throwable th6) {
                                                                if (0 == 0) {
                                                                    throw th6;
                                                                }
                                                                if (null == th6) {
                                                                    throw null;
                                                                }
                                                                r5.addSuppressed(th6);
                                                                throw null;
                                                            }
                                                        }
                                                        java.io.File fileS = S(name, ".pack");
                                                        this.a.l0().y(fileS);
                                                        fileCreateTempFile.setReadOnly();
                                                        v60.C1758t.I(fileCreateTempFile, fileS, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                                                        for (java.util.Map.Entry entry : treeMap.entrySet()) {
                                                            java.io.File file4 = (java.io.File) entry.getValue();
                                                            file4.setReadOnly();
                                                            java.io.File fileS2 = S(name, "." + ((W50.q) entry.getKey()).b());
                                                            try {
                                                                v60.C1758t.I(file4, fileS2, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                                                            } catch (java.io.IOException e) {
                                                                e = e;
                                                                java.io.File file5 = new java.io.File(fileS2.getParentFile(), java.lang.String.valueOf(fileS2.getName()) + ".new");
                                                                try {
                                                                    v60.C1758t.I(file4, file5, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                                                                    file4 = file5;
                                                                } catch (java.io.IOException e2) {
                                                                    e = e2;
                                                                }
                                                                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().U8, file4, fileS2), e);
                                                            }
                                                        }
                                                        try {
                                                            U50.G gN = U50.G.n(fileS);
                                                            if (this.g.a(gN.r())) {
                                                                gN.s();
                                                            }
                                                        } catch (java.lang.InterruptedException unused) {
                                                            z = true;
                                                        }
                                                        try {
                                                            U50.C0408p0 c0408p0U = this.a.l0().u(fileS);
                                                            vVar.close();
                                                            if (fileCreateTempFile.exists()) {
                                                                fileCreateTempFile.delete();
                                                            }
                                                            for (java.io.File file6 : treeMap.values()) {
                                                                if (file6.exists()) {
                                                                    file6.delete();
                                                                }
                                                            }
                                                            return c0408p0U;
                                                        } finally {
                                                            if (z) {
                                                                java.lang.Thread.currentThread().interrupt();
                                                            }
                                                        }
                                                    } finally {
                                                    }
                                                } finally {
                                                }
                                            } finally {
                                            }
                                        } catch (java.lang.Throwable th7) {
                                            if (0 == 0) {
                                                throw th7;
                                            }
                                            if (null == th7) {
                                                throw null;
                                            }
                                            r5.addSuppressed(th7);
                                            throw null;
                                        }
                                    } finally {
                                        if (outputStreamNewOutputStream != null) {
                                            outputStreamNewOutputStream.close();
                                        }
                                        throw th;
                                    }
                                } finally {
                                    if (0 == 0) {
                                        th5 = th;
                                    } else if (null != th) {
                                        r5.addSuppressed(th);
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    throw th5;
                                }
                            } finally {
                                if (0 == 0) {
                                    r5 = th;
                                } else if (null != th) {
                                    r5.addSuppressed(th);
                                }
                                fileOutputStream.close();
                            }
                        } catch (java.lang.Throwable th8) {
                            if (0 == 0) {
                                throw th8;
                            }
                            if (null == th8) {
                                throw null;
                            }
                            r5.addSuppressed(th8);
                            throw null;
                        }
                    } catch (java.lang.Throwable th9) {
                        th = th9;
                        java.lang.Throwable th10 = th;
                        vVar.close();
                        throw th10;
                    }
                } catch (java.lang.Throwable th11) {
                    th = th11;
                }
            } catch (java.lang.Throwable th12) {
                th = th12;
                if (0 != 0) {
                    throw th;
                }
                if (null == th) {
                    throw null;
                }
                try {
                    r5.addSuppressed(th);
                    throw null;
                } finally {
                    if (0 != 0 && r5.exists()) {
                        r5.delete();
                    }
                    for (java.io.File file7 : treeMap.values()) {
                        if (file7.exists()) {
                            file7.delete();
                        }
                    }
                }
                if (0 != 0) {
                    r5.delete();
                }
                while (r2.hasNext()) {
                }
            }
        } catch (java.lang.Throwable th13) {
            th = th13;
            if (0 != 0) {
            }
            if (0 != 0) {
            }
            while (r2.hasNext()) {
            }
        }
    }

    public final void o(java.nio.file.Path path) throws java.io.IOException {
        try {
            java.nio.file.Files.delete(path);
        } catch (java.nio.file.DirectoryNotEmptyException unused) {
        } catch (java.io.IOException e) {
            l.b(java.text.MessageFormat.format(P50.a.d().p0, path), e);
        }
    }

    public final void p(java.nio.file.Path path) {
        java.lang.Throwable th = null;
        try {
            java.util.stream.Stream<java.nio.file.Path> streamWalk = java.nio.file.Files.walk(path, new java.nio.file.FileVisitOption[0]);
            try {
                streamWalk.filter(new java.util.function.Predicate() { // from class: U50.K
                    @Override // java.util.function.Predicate
                    public final boolean test(java.lang.Object obj) {
                        return this.a.E((java.nio.file.Path) obj);
                    }
                }).sorted(java.util.Comparator.reverseOrder()).forEach(new java.util.function.Consumer() { // from class: U50.L
                    @Override // java.util.function.Consumer
                    public final void accept(java.lang.Object obj) throws java.io.IOException {
                        this.a.o((java.nio.file.Path) obj);
                    }
                });
                streamWalk.close();
            } finally {
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (java.io.IOException e) {
                    l.b(e.getMessage(), e);
                    return;
                }
            }
            throw null;
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void q() throws java.lang.Throwable {
        java.nio.file.Path pathResolve = this.a.B().toPath().resolve(e60.C0805v.G);
        final java.time.Instant instantMinus = java.time.Instant.now().minus(30L, (java.time.temporal.TemporalUnit) java.time.temporal.ChronoUnit.SECONDS);
        java.lang.Throwable th = null;
        try {
            java.util.stream.Stream<java.nio.file.Path> streamFilter = java.nio.file.Files.list(pathResolve).filter(new java.util.function.Predicate() { // from class: U50.Q
                @Override // java.util.function.Predicate
                public final boolean test(java.lang.Object obj) {
                    return U50.T.J((java.nio.file.Path) obj);
                }
            });
            try {
                java.util.Iterator<java.nio.file.Path> it = streamFilter.iterator();
                while (it.hasNext()) {
                    try {
                        java.util.stream.Stream<java.nio.file.Path> list = java.nio.file.Files.list(it.next());
                        try {
                            list.filter(new java.util.function.Predicate() { // from class: U50.S
                                @Override // java.util.function.Predicate
                                public final boolean test(java.lang.Object obj) {
                                    return this.a.K(instantMinus, (java.nio.file.Path) obj);
                                }
                            }).forEach(new java.util.function.Consumer() { // from class: U50.I
                                @Override // java.util.function.Consumer
                                public final void accept(java.lang.Object obj) {
                                    this.a.p((java.nio.file.Path) obj);
                                }
                            });
                            list.close();
                        } catch (java.lang.Throwable th2) {
                            th = th2;
                            if (list == null) {
                                throw th;
                            }
                            list.close();
                            throw th;
                        }
                    } catch (java.lang.Throwable th3) {
                        if (th == null) {
                            throw th3;
                        }
                        if (th != th3) {
                            th.addSuppressed(th3);
                        }
                        throw th;
                    }
                }
                streamFilter.close();
            } finally {
            }
        } catch (java.lang.Throwable th4) {
            if (th == null) {
                throw th4;
            }
            if (th != th4) {
                th.addSuppressed(th4);
            }
            throw th;
        }
    }

    public final void r(java.util.Collection<U50.C0408p0> collection, java.util.Collection<U50.C0408p0> collection2) throws java.io.IOException, java.text.ParseException {
        java.util.HashSet<e60.M> hashSet = new java.util.HashSet<>();
        java.util.Iterator<U50.C0408p0> it = collection2.iterator();
        while (it.hasNext()) {
            java.util.Iterator<U50.AbstractC0411r0.b> it2 = it.next().iterator();
            while (it2.hasNext()) {
                hashSet.add(it2.next().e());
            }
        }
        e60.V vM1 = this.a.m1();
        U50.C0390g0 c0390g0F = this.a.l0().f();
        boolean z = !"now".equals(C()) && z() < Long.MAX_VALUE;
        Y();
        long jB = B();
        for (U50.C0408p0 c0408p0 : collection) {
            n();
            java.lang.String strI = c0408p0.I();
            java.util.Iterator<U50.C0408p0> it3 = collection2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (strI.equals(it3.next().I())) {
                        break;
                    }
                } else if (!c0408p0.e0() && this.a.P().E(c0408p0.H()).toEpochMilli() < jB) {
                    c0408p0.close();
                    if (z) {
                        R(c0390g0F, vM1, c0408p0, hashSet);
                    }
                    W(strI);
                }
            }
        }
        this.a.l0().a();
    }

    public final void s() {
        java.nio.file.Path path = this.a.l0().D().toPath();
        java.lang.Throwable th = null;
        java.lang.String strSubstring = null;
        try {
            java.util.stream.Stream<java.nio.file.Path> list = java.nio.file.Files.list(path);
            try {
                java.util.List<java.lang.String> list2 = (java.util.List) list.map(new java.util.function.Function() { // from class: U50.O
                    @Override // java.util.function.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return U50.T.L((java.nio.file.Path) obj);
                    }
                }).filter(new java.util.function.Predicate() { // from class: U50.P
                    @Override // java.util.function.Predicate
                    public final boolean test(java.lang.Object obj) {
                        return U50.T.M((java.lang.String) obj);
                    }
                }).sorted(java.util.Collections.reverseOrder()).collect(java.util.stream.Collectors.toList());
                list.close();
                if (list2 == null) {
                    return;
                }
                for (java.lang.String str : list2) {
                    if (str.endsWith(p) || str.endsWith(s)) {
                        strSubstring = str.substring(0, str.lastIndexOf(46));
                    } else if (strSubstring == null || !str.startsWith(strSubstring)) {
                        try {
                            java.nio.file.Path pathResolve = path.resolve(str);
                            v60.C1758t.h(pathResolve.toFile(), 6);
                            l.D(P50.a.d().g3, pathResolve);
                        } catch (java.io.IOException e) {
                            l.b(e.getMessage(), e);
                        }
                    }
                }
            } finally {
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (java.io.IOException e2) {
                    l.b(e2.getMessage(), e2);
                    return;
                }
            }
            throw null;
        }
    }

    public final void t() {
        java.nio.file.Path path = this.a.l0().D().toPath();
        final java.time.Instant instantMinus = java.time.Instant.now().minus(1L, (java.time.temporal.TemporalUnit) java.time.temporal.ChronoUnit.DAYS);
        if (!java.nio.file.Files.exists(path, new java.nio.file.LinkOption[0])) {
            return;
        }
        java.lang.Throwable th = null;
        try {
            java.nio.file.DirectoryStream<java.nio.file.Path> directoryStreamNewDirectoryStream = java.nio.file.Files.newDirectoryStream(path, "gc_*_tmp");
            try {
                directoryStreamNewDirectoryStream.forEach(new java.util.function.Consumer() { // from class: U50.H
                    @Override // java.util.function.Consumer
                    public final void accept(java.lang.Object obj) throws java.io.IOException {
                        U50.T.N(instantMinus, (java.nio.file.Path) obj);
                    }
                });
                directoryStreamNewDirectoryStream.close();
            } finally {
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (java.io.IOException e) {
                    l.b(e.getMessage(), e);
                    return;
                }
            }
            throw null;
        }
    }

    public final java.util.Collection<U50.C0408p0> u() throws java.lang.Throwable {
        if (this.j && !T()) {
            return java.util.Collections.emptyList();
        }
        this.b.a(6);
        U();
        java.util.Collection<U50.C0408p0> collectionB0 = b0();
        V(java.util.Collections.emptySet());
        return collectionB0;
    }

    public final java.util.concurrent.ExecutorService w() {
        return v != null ? v : f60.C0938a.b();
    }

    public java.util.Collection<U50.C0408p0> x() throws java.io.IOException, java.text.ParseException {
        if (!this.k) {
            return u();
        }
        final U50.U u2 = new U50.U(this.a);
        if (!u2.d()) {
            return java.util.Collections.emptyList();
        }
        w().submit(new java.util.concurrent.Callable() { // from class: U50.M
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return this.a.H(u2);
            }
        });
        return java.util.Collections.emptyList();
    }

    public final java.util.Collection<e60.InterfaceC0783b0> y() throws java.io.IOException {
        e60.g0 g0VarM0 = this.a.m0();
        java.util.List<e60.InterfaceC0783b0> listN = g0VarM0.n();
        java.util.List<e60.InterfaceC0783b0> listK = g0VarM0.k();
        if (listK.isEmpty()) {
            return listN;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(listN.size() + listK.size());
        arrayList.addAll(listN);
        for (e60.InterfaceC0783b0 interfaceC0783b0 : listK) {
            n();
            if (interfaceC0783b0.getName().startsWith(e60.C0805v.G)) {
                arrayList.add(interfaceC0783b0);
            }
        }
        return arrayList;
    }

    public final long z() throws java.text.ParseException {
        if (this.d == null && this.c == -1) {
            java.lang.String strC = C();
            if (strC == null) {
                strC = m;
            }
            this.d = v60.C1761w.d(strC, null, v60.g0.i().k());
            this.c = -1L;
        }
        java.util.Date date = this.d;
        return this.c != -1 ? java.lang.System.currentTimeMillis() - this.c : date != null ? date.getTime() : Long.MAX_VALUE;
    }
}
