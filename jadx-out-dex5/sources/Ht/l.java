package ht;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l {

    @D60.l
    public static final ht.l a = new ht.l();

    @D60.l
    public static final android.os.Handler b = new android.os.Handler(android.os.Looper.getMainLooper());

    @D60.l
    public static final kotlin.Lazy c = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ht.h
        public final java.lang.Object invoke() {
            return ht.l.e();
        }
    });

    public static final java.lang.Thread e() {
        return new java.lang.Thread("MHYReactCustomThread");
    }

    public static /* synthetic */ void i(ht.l lVar, long j, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        lVar.h(j, function0);
    }

    public static final void j(kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(function0, "$tmp0");
        function0.invoke();
    }

    public static final boolean l(kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(function0, "$action");
        function0.invoke();
        return false;
    }

    public static final void n(kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(function0, "$tmp0");
        function0.invoke();
    }

    public final java.lang.Thread f() {
        return (java.lang.Thread) c.getValue();
    }

    public final void g(@D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, "action");
        f();
        function0.invoke();
    }

    public final void h(long j, @D60.l final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, "action");
        b.postDelayed(new java.lang.Runnable() { // from class: ht.j
            @Override // java.lang.Runnable
            public final void run() {
                ht.l.j(function0);
            }
        }, j);
    }

    public final void k(@D60.l final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, "action");
        android.os.Looper.getMainLooper().getQueue().addIdleHandler(new android.os.MessageQueue.IdleHandler() { // from class: ht.k
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return ht.l.l(function0);
            }
        });
    }

    public final void m(@D60.l final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, "action");
        if (kotlin.jvm.internal.K.g(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            function0.invoke();
        } else {
            b.post(new java.lang.Runnable() { // from class: ht.i
                @Override // java.lang.Runnable
                public final void run() {
                    ht.l.n(function0);
                }
            });
        }
    }
}
