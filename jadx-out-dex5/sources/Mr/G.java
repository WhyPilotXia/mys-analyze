package Mr;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVideoDb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoDb.kt\ncom/mihoyo/hyperion/video/db/VideoDbHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class G {
    public static final int d = 8;

    @D60.m
    public final androidx.lifecycle.K a;
    public final long b;

    @D60.l
    public final Mr.InterfaceC0293a c;

    /* JADX WARN: Illegal instructions before constructor call */
    public G() {
        androidx.lifecycle.K k = null;
        this(k, 1, k);
    }

    public static final Ky.N0 F(Mr.G g, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        g.c.delete(postCardVideoBean.getId());
        return Ky.N0.a;
    }

    public static final Ky.N0 G(Ky.N0 n0) {
        return Ky.N0.a;
    }

    public static final void H(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 I(java.lang.Throwable th) {
        th.printStackTrace();
        return Ky.N0.a;
    }

    public static final void J(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean L(Mr.G g, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBeanV = g.c.v(postCardVideoBean.getId());
        if (postCardVideoBeanV == null) {
            g.c.y(postCardVideoBean);
            Ky.N0 n0 = Ky.N0.a;
            return postCardVideoBean;
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        if (postCardVideoBeanV.getCurrentState() == com.mihoyo.hyperion.model.bean.common.VideoPlayState.FINISH) {
            postCardVideoBeanV.setCurrentProgress(0);
        }
        long j = g.b;
        long localUpdateTime = jCurrentTimeMillis - postCardVideoBeanV.getLocalUpdateTime();
        if (0 > localUpdateTime || localUpdateTime > j) {
            postCardVideoBeanV.setCurrentState(com.mihoyo.hyperion.model.bean.common.VideoPlayState.DEFAULT);
            postCardVideoBeanV.setCurrentProgress(0);
        }
        return postCardVideoBeanV;
    }

    public static final Ky.N0 M(kotlin.jvm.functions.Function1 function1, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        kotlin.jvm.internal.K.m(postCardVideoBean);
        function1.invoke(postCardVideoBean);
        return Ky.N0.a;
    }

    public static final void N(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 O(kotlin.jvm.functions.Function1 function1, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean, java.lang.Throwable th) {
        function1.invoke(postCardVideoBean);
        return Ky.N0.a;
    }

    public static final void P(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 R(java.lang.Throwable th) {
        th.printStackTrace();
        return Ky.N0.a;
    }

    public static final void S(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 T(com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean, Mr.G g) {
        postCardVideoBean.setLocalUpdateTime(java.lang.System.currentTimeMillis());
        g.c.y(postCardVideoBean);
        return Ky.N0.a;
    }

    public static final Ky.N0 U(Ky.N0 n0) {
        return Ky.N0.a;
    }

    public static final void V(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 X(Mr.G g, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        g.c.x(postCardVideoBean.getId(), postCardVideoBean.getCurrentProgress(), postCardVideoBean.getLocalUpdateTime());
        return Ky.N0.a;
    }

    public static final Ky.N0 Y(Ky.N0 n0) {
        return Ky.N0.a;
    }

    public static final void Z(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 a0(java.lang.Throwable th) {
        return Ky.N0.a;
    }

    public static final void b0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 d0(Mr.G g, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        g.c.w(postCardVideoBean.getId(), postCardVideoBean.getCurrentProgress(), postCardVideoBean.getCurrentState().name(), postCardVideoBean.getLocalUpdateTime());
        return Ky.N0.a;
    }

    public static final Ky.N0 e0(Ky.N0 n0) {
        return Ky.N0.a;
    }

    public static final void f0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 g0(java.lang.Throwable th) {
        th.printStackTrace();
        return Ky.N0.a;
    }

    public static final void h0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 j0(Mr.G g, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        g.c.z(postCardVideoBean.getId(), postCardVideoBean.getCurrentState().name(), postCardVideoBean.getLocalUpdateTime());
        return Ky.N0.a;
    }

    public static final Ky.N0 k0(Ky.N0 n0) {
        return Ky.N0.a;
    }

    public static final void l0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 m0(java.lang.Throwable th) {
        th.printStackTrace();
        return Ky.N0.a;
    }

    public static final void n0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public final void E(@D60.l final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        kotlin.jvm.internal.K.p(postCardVideoBean, "item");
        Wx.B bK2 = Wx.B.K2(new java.util.concurrent.Callable() { // from class: Mr.i
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return Mr.G.F(this.a, postCardVideoBean);
            }
        });
        kotlin.jvm.internal.K.o(bK2, "fromCallable(...)");
        Wx.B bE = Re.P.E(bK2);
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Mr.j
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.G((Ky.N0) obj);
            }
        };
        fy.g gVar = new fy.g() { // from class: Mr.k
            public final void accept(java.lang.Object obj) {
                Mr.G.H(function1, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: Mr.l
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.I((java.lang.Throwable) obj);
            }
        };
        cy.c cVarF5 = bE.F5(gVar, new fy.g() { // from class: Mr.m
            public final void accept(java.lang.Object obj) {
                Mr.G.J(function12, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        Fs.k.f(cVarF5, this.a);
    }

    public final void K(@D60.l final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean, @D60.l final kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.model.bean.common.PostCardVideoBean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(postCardVideoBean, "item");
        kotlin.jvm.internal.K.p(function1, "onNext");
        Wx.B bK2 = Wx.B.K2(new java.util.concurrent.Callable() { // from class: Mr.c
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return Mr.G.L(this.a, postCardVideoBean);
            }
        });
        kotlin.jvm.internal.K.o(bK2, "fromCallable(...)");
        Wx.B bE = Re.P.E(bK2);
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: Mr.n
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.M(function1, (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) obj);
            }
        };
        fy.g gVar = new fy.g() { // from class: Mr.y
            public final void accept(java.lang.Object obj) {
                Mr.G.N(function12, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function13 = new kotlin.jvm.functions.Function1() { // from class: Mr.z
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.O(function1, postCardVideoBean, (java.lang.Throwable) obj);
            }
        };
        cy.c cVarF5 = bE.F5(gVar, new fy.g() { // from class: Mr.A
            public final void accept(java.lang.Object obj) {
                Mr.G.P(function13, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        Fs.k.f(cVarF5, this.a);
    }

    public final void Q(@D60.l final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        kotlin.jvm.internal.K.p(postCardVideoBean, "item");
        Wx.B bK2 = Wx.B.K2(new java.util.concurrent.Callable() { // from class: Mr.d
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return Mr.G.T(postCardVideoBean, this);
            }
        });
        kotlin.jvm.internal.K.o(bK2, "fromCallable(...)");
        Wx.B bE = Re.P.E(bK2);
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Mr.e
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.U((Ky.N0) obj);
            }
        };
        fy.g gVar = new fy.g() { // from class: Mr.f
            public final void accept(java.lang.Object obj) {
                Mr.G.V(function1, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: Mr.g
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.R((java.lang.Throwable) obj);
            }
        };
        cy.c cVarF5 = bE.F5(gVar, new fy.g() { // from class: Mr.h
            public final void accept(java.lang.Object obj) {
                Mr.G.S(function12, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        Fs.k.f(cVarF5, this.a);
    }

    public final void W(@D60.l final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        kotlin.jvm.internal.K.p(postCardVideoBean, "item");
        postCardVideoBean.setLocalUpdateTime(java.lang.System.currentTimeMillis());
        Wx.B bK2 = Wx.B.K2(new java.util.concurrent.Callable() { // from class: Mr.o
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return Mr.G.X(this.a, postCardVideoBean);
            }
        });
        kotlin.jvm.internal.K.o(bK2, "fromCallable(...)");
        Wx.B bE = Re.P.E(bK2);
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Mr.p
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.Y((Ky.N0) obj);
            }
        };
        fy.g gVar = new fy.g() { // from class: Mr.q
            public final void accept(java.lang.Object obj) {
                Mr.G.Z(function1, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: Mr.r
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.a0((java.lang.Throwable) obj);
            }
        };
        cy.c cVarF5 = bE.F5(gVar, new fy.g() { // from class: Mr.s
            public final void accept(java.lang.Object obj) {
                Mr.G.b0(function12, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        Fs.k.f(cVarF5, this.a);
    }

    public final void c0(@D60.l final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        kotlin.jvm.internal.K.p(postCardVideoBean, "item");
        postCardVideoBean.setLocalUpdateTime(java.lang.System.currentTimeMillis());
        Wx.B bK2 = Wx.B.K2(new java.util.concurrent.Callable() { // from class: Mr.B
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return Mr.G.d0(this.a, postCardVideoBean);
            }
        });
        kotlin.jvm.internal.K.o(bK2, "fromCallable(...)");
        Wx.B bE = Re.P.E(bK2);
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Mr.C
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.e0((Ky.N0) obj);
            }
        };
        fy.g gVar = new fy.g() { // from class: Mr.D
            public final void accept(java.lang.Object obj) {
                Mr.G.f0(function1, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: Mr.E
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.g0((java.lang.Throwable) obj);
            }
        };
        cy.c cVarF5 = bE.F5(gVar, new fy.g() { // from class: Mr.F
            public final void accept(java.lang.Object obj) {
                Mr.G.h0(function12, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        Fs.k.f(cVarF5, this.a);
    }

    public final void i0(@D60.l final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        kotlin.jvm.internal.K.p(postCardVideoBean, "item");
        postCardVideoBean.setLocalUpdateTime(java.lang.System.currentTimeMillis());
        Wx.B bK2 = Wx.B.K2(new java.util.concurrent.Callable() { // from class: Mr.t
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return Mr.G.j0(this.a, postCardVideoBean);
            }
        });
        kotlin.jvm.internal.K.o(bK2, "fromCallable(...)");
        Wx.B bE = Re.P.E(bK2);
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Mr.u
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.k0((Ky.N0) obj);
            }
        };
        fy.g gVar = new fy.g() { // from class: Mr.v
            public final void accept(java.lang.Object obj) {
                Mr.G.l0(function1, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: Mr.w
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Mr.G.m0((java.lang.Throwable) obj);
            }
        };
        cy.c cVarF5 = bE.F5(gVar, new fy.g() { // from class: Mr.x
            public final void accept(java.lang.Object obj) {
                Mr.G.n0(function12, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        Fs.k.f(cVarF5, this.a);
    }

    public G(@D60.m androidx.lifecycle.K k) {
        this.a = k;
        this.b = 1209600000L;
        this.c = com.mihoyo.hyperion.video.db.a.c().i();
    }

    public /* synthetic */ G(androidx.lifecycle.K k, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : k);
    }
}
