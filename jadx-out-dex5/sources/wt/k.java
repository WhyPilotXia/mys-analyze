package wt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k implements wt.g {

    @D60.l
    public final java.util.Map<java.lang.String, java.util.Set<tt.e>> a = new java.util.LinkedHashMap();

    @D60.l
    public final java.util.concurrent.locks.ReentrantReadWriteLock b = new java.util.concurrent.locks.ReentrantReadWriteLock();

    public static final yt.o b(wt.k kVar, java.util.List<java.lang.String> list) {
        java.lang.Object next;
        java.util.Iterator<java.util.Map.Entry<java.lang.String, java.util.Set<tt.e>>> it = kVar.a.entrySet().iterator();
        yt.o oVarE = null;
        java.util.HashMap map = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            java.util.Iterator<T> it2 = it.next().getValue().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                java.util.Set<tt.f> setF = ((tt.e) next).f();
                boolean z = false;
                if (!(setF instanceof java.util.Collection) || !setF.isEmpty()) {
                    java.util.Iterator<T> it3 = setF.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Ky.V<java.lang.Boolean, java.util.HashMap<java.lang.String, java.lang.String>> vA = kVar.a(list, (tt.f) it3.next());
                        boolean zBooleanValue = ((java.lang.Boolean) vA.a()).booleanValue();
                        java.util.HashMap map2 = (java.util.HashMap) vA.b();
                        if (zBooleanValue) {
                            map = map2;
                        }
                        if (zBooleanValue) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    break;
                }
            }
            tt.e eVar = (tt.e) next;
            if (eVar != null) {
                oVarE = eVar.e();
                if (map != null) {
                    for (java.util.Map.Entry entry : map.entrySet()) {
                        oVarE.l().put(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        return oVarE;
    }

    public final Ky.V<java.lang.Boolean, java.util.HashMap<java.lang.String, java.lang.String>> a(java.util.List<java.lang.String> list, tt.f fVar) {
        if (list.size() < fVar.c()) {
            return Ky.r0.a(java.lang.Boolean.FALSE, new java.util.HashMap());
        }
        boolean zA = fVar.b().a(list.get(0));
        java.util.HashMap map = new java.util.HashMap();
        int i = 0;
        for (tt.f fVarA = fVar.a(); fVarA != null && zA; fVarA = fVarA.a()) {
            i++;
            java.lang.String str = list.get(i);
            boolean zA2 = fVarA.b().a(str);
            if (zA2 && fVarA.b().b() == tt.g.WILDCARD_MATCH) {
                Ky.V<java.lang.String, java.lang.String> vC = ((tt.h) fVarA.b()).c(str);
                map.put((java.lang.String) vC.a(), (java.lang.String) vC.b());
            }
            zA = zA && zA2;
        }
        return Ky.r0.a(java.lang.Boolean.valueOf(zA), map);
    }

    @Override // wt.g
    public void e(@D60.l java.lang.String str, @D60.l yt.o oVar) {
        kotlin.jvm.internal.K.p(str, "moduleName");
        kotlin.jvm.internal.K.p(oVar, "routeMeta");
        java.util.concurrent.locks.ReentrantReadWriteLock reentrantReadWriteLock = this.b;
        java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (this.a.containsKey(str)) {
                java.util.Set<tt.e> linkedHashSet = this.a.get(str);
                if (linkedHashSet == null) {
                    linkedHashSet = new java.util.LinkedHashSet<>();
                }
                java.util.LinkedHashSet linkedHashSet2 = new java.util.LinkedHashSet();
                java.util.Iterator<T> it = oVar.p().iterator();
                while (it.hasNext()) {
                    linkedHashSet2.add(tt.C1608c.f((java.lang.String) it.next()));
                }
                linkedHashSet.add(new tt.e(linkedHashSet2, oVar));
            } else {
                java.util.Map<java.lang.String, java.util.Set<tt.e>> map = this.a;
                java.util.LinkedHashSet linkedHashSet3 = new java.util.LinkedHashSet();
                java.util.LinkedHashSet linkedHashSet4 = new java.util.LinkedHashSet();
                java.util.Iterator<T> it2 = oVar.p().iterator();
                while (it2.hasNext()) {
                    linkedHashSet4.add(tt.C1608c.f((java.lang.String) it2.next()));
                }
                linkedHashSet3.add(new tt.e(linkedHashSet4, oVar));
                map.put(str, linkedHashSet3);
                Ky.N0 n0 = Ky.N0.a;
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        } catch (java.lang.Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {all -> 0x0023, blocks: (B:3:0x0017, B:5:0x001d, B:8:0x0026, B:10:0x0030, B:11:0x0038, B:13:0x003e, B:15:0x0050, B:29:0x0088, B:31:0x008c, B:34:0x0094, B:35:0x009c, B:37:0x00a2, B:18:0x005a, B:19:0x005e, B:21:0x0064, B:40:0x00bb), top: B:45:0x0017 }] */
    @Override // wt.g
    @D60.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yt.o m(@D60.l java.lang.String str, @D60.l java.lang.String str2) throws java.lang.IllegalArgumentException {
        java.util.Set<tt.e> set;
        yt.o oVarB;
        java.lang.Object next;
        kotlin.jvm.internal.K.p(str, "moduleName");
        kotlin.jvm.internal.K.p(str2, "routePath");
        java.util.List<java.lang.String> listH = tt.C1608c.h(str2);
        java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock lock = this.b.readLock();
        lock.lock();
        try {
            if (str.length() != 0 && (set = this.a.get(str)) != null) {
                java.util.Iterator<T> it = set.iterator();
                java.util.HashMap map = null;
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    java.util.Set<tt.f> setF = ((tt.e) next).f();
                    boolean z = false;
                    if (!(setF instanceof java.util.Collection) || !setF.isEmpty()) {
                        java.util.Iterator<T> it2 = setF.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Ky.V<java.lang.Boolean, java.util.HashMap<java.lang.String, java.lang.String>> vA = a(listH, (tt.f) it2.next());
                            boolean zBooleanValue = ((java.lang.Boolean) vA.a()).booleanValue();
                            java.util.HashMap map2 = (java.util.HashMap) vA.b();
                            if (zBooleanValue) {
                                map = map2;
                            }
                            if (zBooleanValue) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (z) {
                        break;
                    }
                }
                tt.e eVar = (tt.e) next;
                if (eVar == null || (oVarB = eVar.e()) == null) {
                    oVarB = null;
                } else if (map != null) {
                    for (java.util.Map.Entry entry : map.entrySet()) {
                        oVarB.l().put(entry.getKey(), entry.getValue());
                    }
                }
                if (oVarB == null) {
                    oVarB = b(this, listH);
                }
            }
            lock.unlock();
            return oVarB;
        } catch (java.lang.Throwable th) {
            lock.unlock();
            throw th;
        }
    }
}
