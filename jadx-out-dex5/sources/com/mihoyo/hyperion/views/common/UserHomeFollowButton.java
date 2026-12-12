package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nUserHomeFollowButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserHomeFollowButton.kt\ncom/mihoyo/hyperion/views/common/UserHomeFollowButton\n+ 2 UserHomeViewFollowButton.kt\nkotlinx/android/synthetic/main/user_home_view_follow_button/view/UserHomeViewFollowButtonKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 RxBus.kt\ncom/mihoyo/commlib/rx/bus/RxBus\n*L\n1#1,317:1\n11#2:318\n8#2:322\n8#2:323\n11#2:324\n8#2:325\n11#2:326\n8#2:327\n11#2:328\n8#2:329\n8#2:330\n256#3,2:319\n24#4:321\n*S KotlinDebug\n*F\n+ 1 UserHomeFollowButton.kt\ncom/mihoyo/hyperion/views/common/UserHomeFollowButton\n*L\n89#1:318\n228#1:322\n232#1:323\n234#1:324\n238#1:325\n240#1:326\n247#1:327\n249#1:328\n251#1:329\n258#1:330\n89#1:319,2\n116#1:321\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UserHomeFollowButton extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int q = 8;
    public boolean a;
    public boolean b;
    public boolean c;

    @D60.l
    public com.mihoyo.hyperion.model.event.FollowType d;

    @D60.l
    public java.lang.String e;

    @D60.l
    public com.mihoyo.hyperion.kit.ui.views.FollowButton.a f;

    @D60.l
    public java.lang.String g;

    @D60.l
    public java.lang.String h;
    public int i;

    @D60.l
    public java.lang.String j;

    @D60.m
    public java.lang.String k;

    @D60.m
    public kotlin.jvm.functions.Function0<java.lang.Integer> l;

    @D60.l
    public java.lang.String m;
    public boolean n;

    @D60.l
    public kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.model.event.FollowChangeEvent, Ky.N0> o;

    @D60.m
    public kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.views.common.UserHomeFollowButton, Ky.N0> p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public UserHomeFollowButton(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void R() {
        final Wx.B bD;
        boolean z;
        com.mihoyo.hyperion.model.event.FollowType followType = this.d;
        com.mihoyo.hyperion.model.event.FollowType followType2 = com.mihoyo.hyperion.model.event.FollowType.TOPIC;
        if (followType == followType2) {
            bD = this.a ? new iq.a().f(this.e) : new iq.a().a(this.e);
        } else if (followType == com.mihoyo.hyperion.model.event.FollowType.COLLECTION) {
            yn.a aVar = new yn.a();
            if (this.a) {
                java.lang.Long lR1 = JA.J.r1(this.e);
                bD = aVar.i(lR1 != null ? lR1.longValue() : 0L);
            } else {
                java.lang.Long lR12 = JA.J.r1(this.e);
                bD = aVar.d(lR12 != null ? lR12.longValue() : 0L);
            }
        } else {
            if (this.a) {
                bD = com.mihoyo.hyperion.post.detail.x1.u0(new com.mihoyo.hyperion.post.detail.x1(), this.e, (java.lang.String) null, (java.lang.String) null, 6, (java.lang.Object) null);
                z = true;
                if (!this.c) {
                    final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: es.w0
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return com.mihoyo.hyperion.views.common.UserHomeFollowButton.V((com.mihoyo.hyperion.net.model.bean.EmptyResponseBean) obj);
                        }
                    };
                    bD.F5(new fy.g() { // from class: es.x0
                        public final void accept(java.lang.Object obj) {
                            com.mihoyo.hyperion.views.common.UserHomeFollowButton.W(function1, obj);
                        }
                    }, new kn.h(new kotlin.jvm.functions.Function2() { // from class: es.y0
                        public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                            return java.lang.Boolean.valueOf(com.mihoyo.hyperion.views.common.UserHomeFollowButton.X(((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
                        }
                    }));
                    return;
                }
                com.mihoyo.hyperion.model.event.FollowType followType3 = this.d;
                if (followType3 == followType2 || ((followType3 == com.mihoyo.hyperion.model.event.FollowType.USER && com.mihoyo.hyperion.biz.login.account.AccountManager.checkUserRealName$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, (android.content.Context) null, false, 1, (java.lang.Object) null)) || this.d == com.mihoyo.hyperion.model.event.FollowType.COLLECTION)) {
                    Wx.B bM3 = Wx.B.m3(java.lang.Boolean.valueOf(z));
                    final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: es.k0
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return com.mihoyo.hyperion.views.common.UserHomeFollowButton.Y(this.a, bD, (java.lang.Boolean) obj);
                        }
                    };
                    fy.g gVar = new fy.g() { // from class: es.l0
                        public final void accept(java.lang.Object obj) {
                            com.mihoyo.hyperion.views.common.UserHomeFollowButton.S(function12, obj);
                        }
                    };
                    final kotlin.jvm.functions.Function1 function13 = new kotlin.jvm.functions.Function1() { // from class: es.m0
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return com.mihoyo.hyperion.views.common.UserHomeFollowButton.T((java.lang.Throwable) obj);
                        }
                    };
                    bM3.F5(gVar, new fy.g() { // from class: es.n0
                        public final void accept(java.lang.Object obj) {
                            com.mihoyo.hyperion.views.common.UserHomeFollowButton.U(function13, obj);
                        }
                    });
                    return;
                }
                return;
            }
            bD = com.mihoyo.hyperion.post.detail.x1.D(new com.mihoyo.hyperion.post.detail.x1(), this.e, (java.lang.String) null, (java.lang.String) null, 6, (java.lang.Object) null);
        }
        z = false;
        if (!this.c) {
        }
    }

    public static final void S(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 T(java.lang.Throwable th) {
        return Ky.N0.a;
    }

    public static final void U(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 V(com.mihoyo.hyperion.net.model.bean.EmptyResponseBean emptyResponseBean) {
        com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast(emptyResponseBean.getMessage());
        return Ky.N0.a;
    }

    public static final void W(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final boolean X(int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast(str);
        return false;
    }

    public static final Ky.N0 Y(com.mihoyo.hyperion.views.common.UserHomeFollowButton userHomeFollowButton, Wx.B b, java.lang.Boolean bool) {
        if (bool.booleanValue()) {
            userHomeFollowButton.p0(b);
        } else {
            userHomeFollowButton.Z(b, true);
        }
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Z(Wx.B<com.mihoyo.hyperion.net.model.bean.EmptyResponseBean> b, final boolean z) {
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: es.o0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.UserHomeFollowButton.a0(this.a, z, (com.mihoyo.hyperion.net.model.bean.EmptyResponseBean) obj);
            }
        };
        cy.c cVarF5 = b.F5(new fy.g() { // from class: es.p0
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.views.common.UserHomeFollowButton.b0(function1, obj);
            }
        }, new kn.h((kotlin.jvm.functions.Function2) null, 1, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        androidx.appcompat.app.AppCompatActivity context = getContext();
        kotlin.jvm.internal.K.n(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Fs.k.f(cVarF5, context);
    }

    public static final Ky.N0 a0(com.mihoyo.hyperion.views.common.UserHomeFollowButton userHomeFollowButton, boolean z, com.mihoyo.hyperion.net.model.bean.EmptyResponseBean emptyResponseBean) {
        userHomeFollowButton.setFollowing(!userHomeFollowButton.a);
        userHomeFollowButton.o.invoke(new com.mihoyo.hyperion.model.event.FollowChangeEvent(userHomeFollowButton.a, z));
        if (userHomeFollowButton.n) {
            com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new com.mihoyo.hyperion.model.event.FollowStateChange(userHomeFollowButton.a, userHomeFollowButton.d, userHomeFollowButton.e, userHomeFollowButton.hashCode()));
        }
        return Ky.N0.a;
    }

    public static final void b0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static /* synthetic */ void e0(com.mihoyo.hyperion.views.common.UserHomeFollowButton userHomeFollowButton, java.lang.String str, boolean z, boolean z2, com.mihoyo.hyperion.model.event.FollowType followType, boolean z3, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            followType = com.mihoyo.hyperion.model.event.FollowType.USER;
        }
        com.mihoyo.hyperion.model.event.FollowType followType2 = followType;
        if ((i & 16) != 0) {
            z3 = true;
        }
        userHomeFollowButton.d0(str, z, z4, followType2, z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f0() {
        Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: es.q0
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.UserHomeFollowButton.g0(this.a);
            }
        });
        Wx.B observable = com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.toObservable(com.mihoyo.hyperion.model.event.FollowStateChange.class);
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: es.r0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.UserHomeFollowButton.i0(this.a, (com.mihoyo.hyperion.model.event.FollowStateChange) obj);
            }
        };
        cy.c cVarE5 = observable.E5(new fy.g() { // from class: es.s0
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.views.common.UserHomeFollowButton.j0(function1, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarE5, "subscribe(...)");
        Fs.k.i(cVarE5, getContext());
    }

    public static final Ky.N0 g0(final com.mihoyo.hyperion.views.common.UserHomeFollowButton userHomeFollowButton) {
        java.lang.String str = userHomeFollowButton.a ? "Unfollow" : "Follow";
        java.lang.String str2 = userHomeFollowButton.g;
        java.lang.String str3 = userHomeFollowButton.h;
        java.lang.String str4 = userHomeFollowButton.k;
        if (str4 == null) {
            str4 = userHomeFollowButton.e;
        }
        java.lang.String str5 = str4;
        java.lang.String str6 = userHomeFollowButton.e;
        kotlin.jvm.functions.Function0<java.lang.Integer> function0 = userHomeFollowButton.l;
        nq.g0 g0Var = new nq.g0(str, str5, str3, java.lang.Integer.valueOf(function0 != null ? ((java.lang.Number) function0.invoke()).intValue() : userHomeFollowButton.i), (java.lang.String) null, (java.util.HashMap) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("game_id", userHomeFollowButton.j)}), (qq.a.a) null, str6, str2, (java.lang.String) null, (java.lang.String) null, 3248, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        if (userHomeFollowButton.m.length() > 0) {
            g0Var.f().put("databox", userHomeFollowButton.m);
        }
        nq.r.F(g0Var, (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
        kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.views.common.UserHomeFollowButton, Ky.N0> function1 = userHomeFollowButton.p;
        if (function1 != null) {
            function1.invoke(userHomeFollowButton);
        }
        com.mihoyo.hyperion.biz.login.account.AccountManager.doOperationNeedLogin$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, false, new kotlin.jvm.functions.Function0() { // from class: es.v0
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.UserHomeFollowButton.h0(this.a);
            }
        }, 1, (java.lang.Object) null);
        return Ky.N0.a;
    }

    public static final Ky.N0 h0(com.mihoyo.hyperion.views.common.UserHomeFollowButton userHomeFollowButton) {
        userHomeFollowButton.R();
        return Ky.N0.a;
    }

    public static final Ky.N0 i0(com.mihoyo.hyperion.views.common.UserHomeFollowButton userHomeFollowButton, com.mihoyo.hyperion.model.event.FollowStateChange followStateChange) {
        if (followStateChange.getFromHash() != userHomeFollowButton.hashCode() && followStateChange.getType() == userHomeFollowButton.d && kotlin.jvm.internal.K.g(followStateChange.getId(), userHomeFollowButton.e)) {
            userHomeFollowButton.setFollowing(followStateChange.isFollow());
            userHomeFollowButton.o.invoke(new com.mihoyo.hyperion.model.event.FollowChangeEvent(userHomeFollowButton.a, false));
        }
        return Ky.N0.a;
    }

    public static final void j0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 n0(com.mihoyo.hyperion.model.event.FollowChangeEvent followChangeEvent) {
        kotlin.jvm.internal.K.p(followChangeEvent, "it");
        return Ky.N0.a;
    }

    public static final Ky.N0 o0(kotlin.jvm.functions.Function1 function1, com.mihoyo.hyperion.model.event.FollowChangeEvent followChangeEvent) {
        kotlin.jvm.internal.K.p(followChangeEvent, "event");
        function1.invoke(java.lang.Boolean.valueOf(followChangeEvent.isFollow()));
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p0(final Wx.B<com.mihoyo.hyperion.net.model.bean.EmptyResponseBean> b) {
        if (!(getContext() instanceof androidx.appcompat.app.AppCompatActivity)) {
            Z(b, true);
            return;
        }
        androidx.appcompat.app.AppCompatActivity context = getContext();
        kotlin.jvm.internal.K.n(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        com.mihoyo.hyperion.utils.FollowHelper.INSTANCE.createDoubleCheckDialog(context, "确认要取消关注吗？", new kotlin.jvm.functions.Function0() { // from class: es.u0
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.UserHomeFollowButton.q0(this.a, b);
            }
        }).show();
    }

    public static final Ky.N0 q0(com.mihoyo.hyperion.views.common.UserHomeFollowButton userHomeFollowButton, Wx.B b) {
        userHomeFollowButton.Z(b, true);
        return Ky.N0.a;
    }

    private final void r0() {
        if (this.f != com.mihoyo.hyperion.kit.ui.views.FollowButton.a.USER_CENTER) {
            if (this.a && this.b) {
                setPadding(Re.P.Z(3), Re.P.Z(4), Re.P.Z(3), Re.P.Z(4));
            } else {
                setPadding(Re.P.Z(7), Re.P.Z(4), Re.P.Z(7), Re.P.Z(4));
            }
            setMinWidth(Re.P.Z(56));
            setMinHeight(Re.P.Z(22));
            return;
        }
        if (this.c) {
            setMinWidth(Re.P.Z(java.lang.Integer.valueOf(I20.e.y)));
            setPadding(Re.P.Z(30), Re.P.Z(4), Re.P.Z(30), Re.P.Z(4));
        } else if (this.a) {
            setMinWidth(Re.P.Z(36));
            setPadding(Re.P.Z(10), Re.P.Z(4), Re.P.Z(10), Re.P.Z(4));
        } else {
            setMinWidth(Re.P.Z(java.lang.Integer.valueOf(I20.e.y)));
            setPadding(Re.P.Z(37), Re.P.Z(4), Re.P.Z(37), Re.P.Z(4));
        }
        setMinHeight(Re.P.Z(28));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void s0() {
        r0();
        t0();
        boolean z = this.a;
        if (!z && !this.c) {
            com.mihoyo.hyperion.kit.ui.views.FollowButton.a aVar = this.f;
            if (aVar == com.mihoyo.hyperion.kit.ui.views.FollowButton.a.USER_CENTER) {
                ((android.widget.TextView) cu.l.a(this, al.f1.j.in, android.widget.TextView.class)).setTextColor(getResources().getColor(al.f1.f.ol));
                setBackground(Re.U0.g(this, al.f1.h.D0));
                cu.l.a(this, al.f1.j.CC, com.mihoyo.hyperion.user.home.view.ExpandMoreButton.class).setImageResourceIcon(al.f1.h.gL);
                return;
            } else {
                if (aVar == com.mihoyo.hyperion.kit.ui.views.FollowButton.a.USER_CENTER_HEAD) {
                    ((android.widget.TextView) cu.l.a(this, al.f1.j.in, android.widget.TextView.class)).setTextColor(getResources().getColor(al.f1.f.ol));
                    setBackground(Re.U0.g(this, al.f1.h.D0));
                    return;
                }
                return;
            }
        }
        com.mihoyo.hyperion.kit.ui.views.FollowButton.a aVar2 = this.f;
        if (aVar2 == com.mihoyo.hyperion.kit.ui.views.FollowButton.a.USER_CENTER_HEAD) {
            ((android.widget.TextView) cu.l.a(this, al.f1.j.in, android.widget.TextView.class)).setTextColor(getResources().getColor(al.f1.f.ol));
            setBackground(Re.U0.g(this, al.f1.h.X8));
            return;
        }
        if (aVar2 == com.mihoyo.hyperion.kit.ui.views.FollowButton.a.USER_CENTER) {
            if (this.c) {
                ((android.widget.TextView) cu.l.a(this, al.f1.j.in, android.widget.TextView.class)).setTextColor(getResources().getColor(al.f1.f.ol));
                setBackground(Re.U0.g(this, al.f1.h.D0));
                cu.l.a(this, al.f1.j.CC, com.mihoyo.hyperion.user.home.view.ExpandMoreButton.class).setImageResourceIcon(al.f1.h.gL);
            } else if (this.b || z) {
                ((android.widget.TextView) cu.l.a(this, al.f1.j.in, android.widget.TextView.class)).setTextColor(getResources().getColor(al.f1.f.Ik));
                setBackground(Re.U0.g(this, al.f1.h.E0));
                cu.l.a(this, al.f1.j.CC, com.mihoyo.hyperion.user.home.view.ExpandMoreButton.class).setImageResourceIcon(al.f1.h.fL);
            }
        }
    }

    private final void setFollowing(boolean z) {
        this.a = z;
        s0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void t0() {
        java.lang.String str;
        android.widget.TextView textView = (android.widget.TextView) cu.l.a(this, al.f1.j.in, android.widget.TextView.class);
        java.lang.String str2 = "关注";
        if (!this.c) {
            if (this.a) {
                if (this.b) {
                    str = "互相关注";
                } else {
                    com.mihoyo.hyperion.kit.ui.views.FollowButton.a aVar = this.f;
                    if (aVar != com.mihoyo.hyperion.kit.ui.views.FollowButton.a.USER_CENTER && aVar == com.mihoyo.hyperion.kit.ui.views.FollowButton.a.COLLECTION) {
                        str = "已收藏";
                    } else {
                        str2 = "已关注";
                    }
                }
                str2 = str;
            } else if (this.f == com.mihoyo.hyperion.kit.ui.views.FollowButton.a.COLLECTION) {
                str2 = "收藏";
            } else if (this.b) {
                str2 = "回关";
            }
        }
        textView.setText(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c0() {
        com.mihoyo.hyperion.user.home.view.ExpandMoreButton expandMoreButtonA = cu.l.a(this, al.f1.j.CC, com.mihoyo.hyperion.user.home.view.ExpandMoreButton.class);
        kotlin.jvm.internal.K.o(expandMoreButtonA, "<get-mBtnExpandRecommend>(...)");
        expandMoreButtonA.setVisibility(8);
        getLayoutParams().height = Re.P.Z(26);
        getLayoutParams().width = Re.P.Z(60);
    }

    public final void d0(@D60.l java.lang.String str, boolean z, boolean z2, @D60.l com.mihoyo.hyperion.model.event.FollowType followType, boolean z3) {
        kotlin.jvm.internal.K.p(str, "id");
        kotlin.jvm.internal.K.p(followType, "followType");
        this.b = z2;
        this.e = str;
        this.d = followType;
        setFollowing(z);
        this.n = z3;
    }

    public final boolean getEnableFollowChangeNotification() {
        return this.n;
    }

    @D60.l
    public final com.mihoyo.hyperion.kit.ui.views.FollowButton.a getStyle() {
        return this.f;
    }

    @D60.m
    public final kotlin.jvm.functions.Function0<java.lang.Integer> getTrackBtnIndexProvider() {
        return this.l;
    }

    @D60.l
    public final java.lang.String getTrackDataBox() {
        return this.m;
    }

    @D60.l
    public final java.lang.String getTrackGameId() {
        return this.j;
    }

    public final int getTrackIndex() {
        return this.i;
    }

    @D60.m
    public final java.lang.String getTrackModuleId() {
        return this.k;
    }

    @D60.l
    public final java.lang.String getTrackModuleName() {
        return this.h;
    }

    @D60.l
    public final java.lang.String getTrackPageName() {
        return this.g;
    }

    public final boolean k0() {
        return this.c;
    }

    public final boolean l0() {
        return this.b;
    }

    public final boolean m0() {
        return this.a;
    }

    public final void setBlocked(boolean z) {
        this.c = z;
        s0();
    }

    public final void setEnableFollowChangeNotification(boolean z) {
        this.n = z;
    }

    public final void setOnButtonClickListener(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.views.common.UserHomeFollowButton, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "listener");
        this.p = function1;
    }

    public final void setOnFollowStatusChangedListener(@D60.l final kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "onChanged");
        this.o = new kotlin.jvm.functions.Function1() { // from class: es.j0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.UserHomeFollowButton.o0(function1, (com.mihoyo.hyperion.model.event.FollowChangeEvent) obj);
            }
        };
    }

    public final void setOnFollowStatusChangedListener2(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.model.event.FollowChangeEvent, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "onChanged");
        this.o = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPadding(int i, int i2, int i3, int i4) {
        super/*android.view.View*/.setPadding(0, 0, 0, 0);
    }

    public final void setStyle(@D60.l com.mihoyo.hyperion.kit.ui.views.FollowButton.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "value");
        this.f = aVar;
        s0();
    }

    public final void setTrackBtnIndexProvider(@D60.m kotlin.jvm.functions.Function0<java.lang.Integer> function0) {
        this.l = function0;
    }

    public final void setTrackDataBox(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.m = str;
    }

    public final void setTrackGameId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.j = str;
    }

    public final void setTrackIndex(int i) {
        this.i = i;
    }

    public final void setTrackModuleId(@D60.m java.lang.String str) {
        this.k = str;
    }

    public final void setTrackModuleName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.h = str;
    }

    public final void setTrackPageName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.g = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public UserHomeFollowButton(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ UserHomeFollowButton(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public UserHomeFollowButton(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        android.view.LayoutInflater.from(context).inflate(al.f1.m.Kg, (android.view.ViewGroup) this);
        f0();
        this.d = com.mihoyo.hyperion.model.event.FollowType.TOPIC;
        this.e = "";
        this.f = com.mihoyo.hyperion.kit.ui.views.FollowButton.a.BLUE;
        this.g = "";
        this.h = "PostCard";
        this.j = "0";
        this.m = "";
        this.n = true;
        this.o = new kotlin.jvm.functions.Function1() { // from class: es.t0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.views.common.UserHomeFollowButton.n0((com.mihoyo.hyperion.model.event.FollowChangeEvent) obj);
            }
        };
    }
}
