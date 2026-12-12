package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class s {
    public final java.util.concurrent.locks.ReentrantLock a = new java.util.concurrent.locks.ReentrantLock(true);
    public X50.j b;

    public static org.eclipse.jgit.transport.M0 l(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        e60.M m = m(interfaceC0783b0);
        e60.M m2 = m(interfaceC0783b02);
        java.lang.String name = interfaceC0783b0 != null ? interfaceC0783b0.getName() : interfaceC0783b02.getName();
        return (interfaceC0783b0 == null || !interfaceC0783b0.i()) ? (interfaceC0783b02 == null || !interfaceC0783b02.i()) ? new org.eclipse.jgit.transport.M0(m, m2, name) : interfaceC0783b0 != null ? interfaceC0783b0.i() ? org.eclipse.jgit.transport.M0.x(interfaceC0783b0.getTarget().getName(), interfaceC0783b02.getTarget().getName(), name) : org.eclipse.jgit.transport.M0.w(m, interfaceC0783b02.getTarget().getName(), name) : org.eclipse.jgit.transport.M0.w(e60.M.P0(), interfaceC0783b02.getTarget().getName(), name) : interfaceC0783b02 != null ? interfaceC0783b02.i() ? org.eclipse.jgit.transport.M0.x(interfaceC0783b0.getTarget().getName(), interfaceC0783b02.getTarget().getName(), name) : org.eclipse.jgit.transport.M0.H(interfaceC0783b0.getTarget().getName(), m2, name) : org.eclipse.jgit.transport.M0.H(interfaceC0783b0.getTarget().getName(), e60.M.P0(), name);
    }

    public static e60.M m(e60.InterfaceC0783b0 interfaceC0783b0) {
        e60.M mA;
        return (interfaceC0783b0 == null || (mA = interfaceC0783b0.a()) == null) ? e60.M.P0() : mA;
    }

    public void a() {
        this.a.lock();
        try {
            this.b = null;
        } finally {
            this.a.unlock();
        }
    }

    @A50.b
    public e60.InterfaceC0783b0 b(java.lang.String str) throws java.io.IOException {
        this.a.lock();
        try {
            X50.j jVarK = k();
            e60.InterfaceC0783b0 interfaceC0783b0D = jVarK.d(str);
            if (interfaceC0783b0D != null && interfaceC0783b0D.i()) {
                interfaceC0783b0D = jVarK.w(interfaceC0783b0D);
            }
            return interfaceC0783b0D;
        } finally {
            this.a.unlock();
        }
    }

    public java.util.concurrent.locks.ReentrantLock c() {
        return this.a;
    }

    public e60.l0 d(java.lang.String str) throws java.io.IOException {
        this.a.lock();
        try {
            return new X50.v(this.a, k(), str);
        } finally {
            this.a.unlock();
        }
    }

    public java.util.List<e60.InterfaceC0783b0> e(java.lang.String str) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.a.lock();
        try {
            X50.j jVarK = k();
            try {
                X50.i iVarB = "".equals(str) ? jVarK.b() : jVarK.Q(str);
                while (iVarB.b()) {
                    try {
                        e60.InterfaceC0783b0 interfaceC0783b0W = jVarK.w(iVarB.a());
                        if (interfaceC0783b0W != null && interfaceC0783b0W.a() != null) {
                            arrayList.add(interfaceC0783b0W);
                        }
                    } finally {
                    }
                }
                iVarB.close();
                this.a.unlock();
                return java.util.Collections.unmodifiableList(arrayList);
            } finally {
            }
        } catch (java.lang.Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    public java.util.Set<e60.InterfaceC0783b0> f(e60.M m) throws java.io.IOException {
        this.a.lock();
        try {
            X50.i iVarC = k().c(m);
            java.util.HashSet hashSet = new java.util.HashSet();
            while (iVarC.b()) {
                hashSet.add(iVarC.a());
            }
            return hashSet;
        } finally {
            this.a.unlock();
        }
    }

    public boolean g() throws java.io.IOException {
        this.a.lock();
        try {
            return k().g();
        } finally {
            this.a.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (r7 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        if (r7.startsWith(r2) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r9.contains(r0.a().getName()) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        r2 = r7 + '/';
        r0 = r0.Q(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r0.b() != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        r7 = r8.ceiling(r7 + '/');
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean h(java.lang.String str, java.util.TreeSet<java.lang.String> treeSet, java.util.Set<java.lang.String> set) throws java.io.IOException {
        this.a.lock();
        try {
            X50.j jVarK = k();
            int iLastIndexOf = str.lastIndexOf(47);
            while (true) {
                if (iLastIndexOf > 0) {
                    java.lang.String strSubstring = str.substring(0, iLastIndexOf);
                    if (!set.contains(strSubstring) && (jVarK.j(strSubstring) || treeSet.contains(strSubstring))) {
                        break;
                    }
                    iLastIndexOf = str.lastIndexOf(47, iLastIndexOf - 1);
                } else {
                    break;
                }
            }
            return true;
        } finally {
            this.a.unlock();
        }
    }

    public long i() throws java.io.IOException {
        this.a.lock();
        try {
            return k().r() + 1;
        } finally {
            this.a.unlock();
        }
    }

    public abstract X50.f j() throws java.io.IOException;

    public final X50.j k() throws java.io.IOException {
        if (!this.a.isLocked()) {
            throw new java.lang.IllegalStateException("must hold lock to access merged table");
        }
        if (this.b == null) {
            this.b = j();
        }
        return this.b;
    }
}
