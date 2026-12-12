package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class t extends R50.g {
    public final org.eclipse.jgit.transport.G1 u;
    public final org.eclipse.jgit.transport.W0 v;

    public static class a extends org.eclipse.jgit.transport.X0 {
        public static volatile /* synthetic */ int[] m;
        public final org.eclipse.jgit.transport.M0 l;

        public a(org.eclipse.jgit.transport.M0 m0) throws java.io.IOException {
            super(null, null, m0.i(), m0.o(), true, null, m0.k());
            this.l = m0;
        }

        public static /* synthetic */ int[] r() {
            int[] iArr = m;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[org.eclipse.jgit.transport.X0.a.valuesCustom().length];
            try {
                iArr2[org.eclipse.jgit.transport.X0.a.AWAITING_REPORT.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.X0.a.NON_EXISTING.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.X0.a.NOT_ATTEMPTED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.X0.a.OK.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.X0.a.REJECTED_NODELETE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.X0.a.REJECTED_NONFASTFORWARD.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.X0.a.REJECTED_OTHER_REASON.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.X0.a.REJECTED_REMOTE_CHANGED.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.X0.a.UP_TO_DATE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            m = iArr2;
            return iArr2;
        }

        public void s() {
            if (this.l.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                int i = r()[f().ordinal()];
                if (i != 2) {
                    if (i == 3) {
                        this.l.D(org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD);
                        return;
                    }
                    if (i == 4) {
                        this.l.D(org.eclipse.jgit.transport.M0.a.REJECTED_NODELETE);
                        return;
                    } else if (i == 6) {
                        this.l.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, b());
                        return;
                    } else if (i != 7 && i != 9) {
                        this.l.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, f().name());
                        return;
                    }
                }
                this.l.D(org.eclipse.jgit.transport.M0.a.OK);
            }
        }
    }

    public t(R50.d dVar, java.lang.String str, org.eclipse.jgit.transport.G1 g1, R50.u uVar, @A50.b org.eclipse.jgit.transport.W0 w0) {
        super(dVar, str, uVar);
        this.u = g1;
        this.v = w0;
    }

    public static void K(java.util.List<R50.t.a> list) {
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        java.util.Iterator<R50.t.a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().l);
        }
        org.eclipse.jgit.transport.M0.c(arrayList);
    }

    public static java.util.List<R50.t.a> L(java.util.Collection<org.eclipse.jgit.transport.M0> collection) {
        try {
            java.util.ArrayList arrayList = new java.util.ArrayList(collection.size());
            java.util.Iterator<org.eclipse.jgit.transport.M0> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(new R50.t.a(it.next()));
            }
            return arrayList;
        } catch (java.io.IOException e) {
            throw new java.lang.IllegalStateException(e);
        }
    }

    public static java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> M(java.util.List<R50.t.a> list) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (R50.t.a aVar : list) {
            linkedHashMap.put(aVar.d(), aVar);
        }
        return linkedHashMap;
    }

    public static boolean Q(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map, org.eclipse.jgit.transport.X0 x0) {
        if (e60.AbstractC0782b.C(R50.g.m(map.get(x0.d())), x0.a())) {
            return true;
        }
        ((R50.t.a) x0).l.D(org.eclipse.jgit.transport.M0.a.LOCK_FAILURE);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016 A[Catch: all -> 0x001a, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x001a, blocks: (B:3:0x0001, B:9:0x0016), top: B:34:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void R(R50.w wVar) throws java.lang.Throwable {
        java.lang.Throwable th;
        try {
            e60.n0 n0VarP = n().p();
            try {
                U(n0VarP, wVar);
                wVar.b(n0VarP);
            } finally {
                try {
                    if (n0VarP == null) {
                    }
                } catch (java.lang.Throwable th2) {
                    if (n0VarP != null) {
                        try {
                        } catch (java.lang.Throwable th3) {
                            if (th == null) {
                                throw th;
                            }
                            if (th != th) {
                                try {
                                    th.addSuppressed(th);
                                } catch (java.io.IOException e) {
                                    wVar.f(null, e);
                                    return;
                                }
                            }
                            throw th;
                        }
                    }
                }
            }
            if (n0VarP == null) {
                n0VarP.close();
            }
        } catch (java.lang.Throwable th4) {
            th = th4;
            th = null;
        }
    }

    @Override // R50.g
    public void G(final R50.w wVar) {
        q().e().execute(new java.lang.Runnable() { // from class: R50.s
            @Override // java.lang.Runnable
            public final void run() throws java.lang.Throwable {
                this.a.R(wVar);
            }
        });
    }

    public final void N(org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1, R50.v vVar) throws H50.T, H50.B {
        try {
            org.eclipse.jgit.transport.B bB1 = abstractC1365r1.B1();
            try {
                java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapO = bB1.O();
                vVar.d(mapO);
                java.util.ArrayList arrayList = new java.util.ArrayList();
                java.util.Iterator<java.lang.String> it = vVar.c().iterator();
                while (it.hasNext()) {
                    e60.InterfaceC0783b0 interfaceC0783b0 = mapO.get(it.next());
                    if (interfaceC0783b0 != null && interfaceC0783b0.a() != null) {
                        arrayList.add(interfaceC0783b0);
                    }
                }
                for (e60.M m : vVar.b()) {
                    arrayList.add(new e60.O.c(e60.InterfaceC0783b0.a.NETWORK, m.Q(), m));
                }
                bB1.r1(e60.J.b, arrayList, java.util.Collections.emptySet());
                bB1.close();
            } finally {
            }
        } finally {
        }
    }

    @A50.b
    public org.eclipse.jgit.transport.W0 O() {
        return this.v;
    }

    public org.eclipse.jgit.transport.G1 P() {
        return this.u;
    }

    public final void S(e60.n0 n0Var, java.util.List<R50.t.a> list, java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> map, java.util.Map<java.lang.String, e60.InterfaceC0783b0> map2, e60.M m) throws java.io.IOException {
        java.util.Iterator<org.eclipse.jgit.transport.M0> it = u(n0Var, map2, m).iterator();
        while (it.hasNext()) {
            R50.t.a aVar = new R50.t.a(it.next());
            list.add(aVar);
            map.put(aVar.d(), aVar);
        }
    }

    public final java.util.Map<java.lang.String, e60.InterfaceC0783b0> T(e60.n0 n0Var, org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1, java.util.List<R50.t.a> list) throws java.io.IOException {
        java.util.Map<java.lang.String, org.eclipse.jgit.transport.X0> mapM = M(list);
        try {
            org.eclipse.jgit.transport.J0 j0E1 = abstractC1365r1.E1();
            try {
                java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapO = j0E1.O();
                org.eclipse.jgit.transport.X0 x0 = mapM.get(q().h());
                if (x0 != null && !Q(mapO, x0)) {
                    K(list);
                    j0E1.close();
                    return mapO;
                }
                org.eclipse.jgit.transport.X0 x02 = mapM.get(q().i());
                if (x02 != null && !Q(mapO, x02)) {
                    K(list);
                    j0E1.close();
                    return mapO;
                }
                if (x02 != null && k() == R50.g.a.ALL_REFS) {
                    S(n0Var, list, mapM, mapO, x02.c());
                }
                j0E1.j2(e60.J.b, mapM);
                j0E1.close();
                return mapO;
            } finally {
            }
        } finally {
        }
    }

    public final void U(e60.n0 n0Var, R50.w wVar) throws java.io.IOException {
        java.util.List<R50.t.a> listL = L(wVar.c());
        try {
            org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1C1 = org.eclipse.jgit.transport.AbstractC1365r1.c1(n0Var, this.u);
            try {
                org.eclipse.jgit.transport.W0 w0O = O();
                if (w0O != null) {
                    abstractC1365r1C1.b(w0O);
                }
                abstractC1365r1C1.A2(true);
                java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapT = T(n0Var, abstractC1365r1C1, listL);
                abstractC1365r1C1.close();
                java.util.Iterator<R50.t.a> it = listL.iterator();
                while (it.hasNext()) {
                    it.next().s();
                }
                wVar.g(mapT);
            } finally {
            }
        } finally {
        }
    }

    @Override // R50.g
    public void c(e60.n0 n0Var, R50.v vVar) throws H50.T, H50.B {
        try {
            org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1C1 = org.eclipse.jgit.transport.AbstractC1365r1.c1(n0Var, this.u);
            try {
                org.eclipse.jgit.transport.W0 w0O = O();
                if (w0O != null) {
                    abstractC1365r1C1.b(w0O);
                }
                N(abstractC1365r1C1, vVar);
                if (abstractC1365r1C1 != null) {
                    abstractC1365r1C1.close();
                }
            } finally {
            }
        } finally {
        }
    }

    @Override // R50.g
    public java.lang.String h() {
        return java.lang.String.format("%s @ %s", o(), P());
    }
}
