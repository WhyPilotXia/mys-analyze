package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o {
    public final java.util.List<Y50.b> a;
    public e60.X b;
    public java.lang.String c;
    public org.eclipse.jgit.transport.C0 d;
    public java.util.List<y60.c> e;
    public final java.util.List<java.lang.Runnable> f = new java.util.concurrent.CopyOnWriteArrayList();
    public final java.util.concurrent.atomic.AtomicReference<R50.o.a> g = new java.util.concurrent.atomic.AtomicReference<>(R50.o.a.NEW);

    public enum a {
        NEW(false),
        QUEUED(false),
        RUNNING(false),
        EXECUTED(true),
        ABORTED(true);

        private final boolean done;

        a(boolean z) {
            this.done = z;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static R50.o.a[] valuesCustom() {
            R50.o.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            R50.o.a[] aVarArr = new R50.o.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }

        public boolean isDone() {
            return this.done;
        }
    }

    public o(java.util.List<Y50.b> list) {
        this.a = java.util.Collections.unmodifiableList(new java.util.ArrayList(list));
    }

    public static java.util.List<Y50.b> d(m60.O o, java.util.Collection<org.eclipse.jgit.transport.M0> collection) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList(collection.size());
        java.util.Iterator<org.eclipse.jgit.transport.M0> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new Y50.b(o, it.next()));
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    public static void h(java.lang.StringBuilder sb, @A50.b e60.InterfaceC0783b0 interfaceC0783b0, java.lang.String str) {
        if (interfaceC0783b0 == null) {
            sb.append(str);
            return;
        }
        if (interfaceC0783b0.i()) {
            sb.append(interfaceC0783b0.getTarget().getName());
            return;
        }
        e60.M mA = interfaceC0783b0.a();
        if (mA != null) {
            sb.append(mA.a(8).l());
        }
    }

    public void a() {
        Y50.b.a(this.a, null);
        p(R50.o.a.ABORTED);
    }

    public void b(java.lang.Runnable runnable) {
        boolean z;
        synchronized (this.g) {
            if (this.g.get().isDone()) {
                z = true;
            } else {
                this.f.add(runnable);
                z = false;
            }
        }
        if (z) {
            runnable.run();
        }
    }

    public R50.o c(y60.c cVar) {
        if (this.e == null) {
            this.e = new java.util.ArrayList(4);
        }
        this.e.add(cVar);
        return this;
    }

    public void e() throws java.lang.InterruptedException {
        synchronized (this.g) {
            while (!this.g.get().isDone()) {
                try {
                    this.g.wait();
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean f(long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException {
        synchronized (this.g) {
            try {
                if (this.g.get().isDone()) {
                    return true;
                }
                this.g.wait(timeUnit.toMillis(j));
                return this.g.get().isDone();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public boolean g(R50.o.a aVar, long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException {
        synchronized (this.g) {
            try {
                boolean z = true;
                if (this.g.get() != aVar) {
                    return true;
                }
                this.g.wait(timeUnit.toMillis(j));
                if (this.g.get() == aVar) {
                    z = false;
                }
                return z;
            } finally {
            }
        }
    }

    @A50.b
    public e60.X i() {
        return this.b;
    }

    public java.util.Collection<Y50.b> j() {
        return this.a;
    }

    @A50.b
    public java.lang.String k() {
        return this.c;
    }

    public java.util.List<y60.c> l() {
        java.util.List<y60.c> list = this.e;
        return list != null ? list : java.util.Collections.emptyList();
    }

    @A50.b
    public org.eclipse.jgit.transport.C0 m() {
        return this.d;
    }

    public R50.o.a n() {
        return this.g.get();
    }

    public boolean o() {
        return this.g.get().isDone();
    }

    public void p(R50.o.a aVar) {
        synchronized (this.g) {
            this.g.set(aVar);
            this.g.notifyAll();
        }
        if (aVar.isDone()) {
            java.util.Iterator<java.lang.Runnable> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            this.f.clear();
        }
    }

    public R50.o q(@A50.b e60.X x) {
        this.b = x;
        return this;
    }

    public R50.o r(@A50.b java.lang.String str) {
        if (str == null || str.isEmpty()) {
            str = null;
        }
        this.c = str;
        return this;
    }

    public R50.o s(@A50.b org.eclipse.jgit.transport.C0 c0) {
        this.d = c0;
        return this;
    }

    public void t() {
        for (Y50.b bVar : this.a) {
            if (bVar.i() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                bVar.j(org.eclipse.jgit.transport.M0.a.OK);
            }
        }
        p(R50.o.a.EXECUTED);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Ketch Proposal {\n");
        sb.append("  ");
        sb.append(this.g.get());
        sb.append('\n');
        if (this.b != null) {
            sb.append("  author ");
            sb.append(this.b);
            sb.append('\n');
        }
        if (this.c != null) {
            sb.append("  message ");
            sb.append(this.c);
            sb.append('\n');
        }
        for (Y50.b bVar : this.a) {
            sb.append("  ");
            h(sb, bVar.g(), "CREATE");
            sb.append(' ');
            h(sb, bVar.f(), V30.b.h);
            sb.append(' ');
            sb.append(bVar.h());
            if (bVar.i() != org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                sb.append(' ');
                sb.append(bVar.i());
            }
            sb.append('\n');
        }
        sb.append(org.slf4j.helpers.i.b);
        return sb.toString();
    }

    public o(m60.O o, java.util.Collection<org.eclipse.jgit.transport.M0> collection) throws java.io.IOException {
        this.a = d(o, collection);
    }
}
