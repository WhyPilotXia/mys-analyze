package g50;

@Lw.m
@Lw.b("Lifetime assertions aren't used when DCHECK is off.")
/* renamed from: g50.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0971c {
    public static g50.C0971c.InterfaceC0132c c;
    public static final /* synthetic */ boolean d = false;

    @i.n0
    public final g50.C0971c.d a;
    public final java.lang.Object b;

    /* renamed from: g50.c$a */
    public static class a extends java.lang.RuntimeException {
        public a() {
            super("vvv This is where object was created. vvv");
        }
    }

    /* renamed from: g50.c$b */
    public static class b extends java.lang.RuntimeException {
        public b(java.lang.String msg, java.lang.Throwable causedBy) {
            super(msg, causedBy);
        }
    }

    /* renamed from: g50.c$c, reason: collision with other inner class name */
    public interface InterfaceC0132c {
        void a(g50.C0971c.d ref, java.lang.String msg);
    }

    @i.n0
    /* renamed from: g50.c$d */
    public static class d extends java.lang.ref.PhantomReference<java.lang.Object> {
        public static final java.lang.ref.ReferenceQueue<java.lang.Object> d = new java.lang.ref.ReferenceQueue<>();
        public static final java.util.Set<g50.C0971c.d> e = java.util.Collections.synchronizedSet(new java.util.HashSet());
        public boolean a;
        public final java.lang.Class<?> b;
        public final g50.C0971c.a c;

        /* renamed from: g50.c$d$a */
        public class a extends java.lang.Thread {
            public a(java.lang.String name) {
                super(name);
                setDaemon(true);
                start();
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        g50.C0971c.d dVar = (g50.C0971c.d) g50.C0971c.d.d.remove();
                        if (g50.C0971c.d.e.remove(dVar)) {
                            if (dVar.a) {
                                g50.C0971c.InterfaceC0132c interfaceC0132c = g50.C0971c.c;
                                if (interfaceC0132c != null) {
                                    interfaceC0132c.a(dVar, null);
                                }
                            } else {
                                java.lang.String str = java.lang.String.format("Object of type %s was GC'ed without cleanup. Refer to \"Caused by\" for where object was created.", dVar.b.getName());
                                g50.C0971c.InterfaceC0132c interfaceC0132c2 = g50.C0971c.c;
                                if (interfaceC0132c2 == null) {
                                    throw new g50.C0971c.b(str, dVar.c);
                                }
                                interfaceC0132c2.a(dVar, str);
                            }
                        }
                    } catch (java.lang.InterruptedException e) {
                        throw new java.lang.RuntimeException(e);
                    }
                }
            }
        }

        static {
            new g50.C0971c.d.a("GcStateAssertQueue");
        }

        public d(java.lang.Object target, g50.C0971c.a creationException, boolean safeToGc) {
            super(target, d);
            this.c = (g50.C0971c.a) org.chromium.base.task.PostTask.x(creationException);
            this.a = safeToGc;
            this.b = target.getClass();
            e.add(this);
        }
    }

    public C0971c(g50.C0971c.d wrapper, java.lang.Object target) {
        this.a = wrapper;
        this.b = target;
    }

    public static void a() {
        if (Kw.a.a) {
            synchronized (g50.C0971c.d.e) {
                try {
                    try {
                        for (g50.C0971c.d dVar : g50.C0971c.d.e) {
                            if (!dVar.a) {
                                throw new g50.C0971c.b(java.lang.String.format("Object of type %s was not destroyed after test completed. Refer to \"Caused by\" for where object was created.", dVar.b.getName()), dVar.c);
                            }
                        }
                    } finally {
                        g50.C0971c.d.e.clear();
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void b(g50.C0971c asserter) {
        boolean z = Kw.a.a;
    }

    public static g50.C0971c c(java.lang.Object target) {
        if (Kw.a.a) {
            return new g50.C0971c(new g50.C0971c.d(target, new g50.C0971c.a(), false), target);
        }
        return null;
    }

    public static g50.C0971c d(java.lang.Object target, boolean safeToGc) {
        if (Kw.a.a) {
            return new g50.C0971c(new g50.C0971c.d(target, new g50.C0971c.a(), safeToGc), target);
        }
        return null;
    }

    public static void e(g50.C0971c asserter) {
        b(asserter);
        g(asserter, true);
    }

    public static void f() {
        if (Kw.a.a) {
            g50.C0971c.d.e.clear();
        }
    }

    public static void g(g50.C0971c asserter, boolean value) {
        if (Kw.a.a) {
            synchronized (asserter.b) {
                asserter.a.a = value;
            }
        }
    }
}
