package ds;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCommentMoreBottomDialogDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentMoreBottomDialogDelegate.kt\ncom/mihoyo/hyperion/views/CommentMoreBottomDialogDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,519:1\n1#2:520\n1563#3:521\n1634#3,3:522\n1563#3:525\n1634#3,3:526\n*S KotlinDebug\n*F\n+ 1 CommentMoreBottomDialogDelegate.kt\ncom/mihoyo/hyperion/views/CommentMoreBottomDialogDelegate\n*L\n394#1:521\n394#1:522,3\n410#1:525\n410#1:526,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class I implements com.mihoyo.hyperion.post.detail.g {
    public static final int p = 8;

    @D60.l
    public final androidx.appcompat.app.AppCompatActivity a;

    @D60.m
    public com.mihoyo.hyperion.kit.villa.ui.dialog.ModalBottomSheetDialog b;
    public boolean c;

    @D60.m
    public java.lang.String d;

    @D60.m
    public com.mihoyo.hyperion.post.comment.entities.CommentInfo e;
    public int f;

    @D60.m
    public ds.I.c g;

    @D60.m
    public ds.I.c h;

    @D60.m
    public java.lang.String i;

    @D60.l
    public ds.I.b j;

    @D60.m
    public ds.I.d k;

    @D60.m
    public ds.I.e l;

    @D60.m
    public ds.I.a m;
    public Mg.a n;

    @D60.l
    public final kotlin.Lazy o;

    @x0.v(parameters = 1)
    public static final class a {
        public static final int c = 0;
        public final boolean a;

        @D60.l
        public final kotlin.jvm.functions.Function0<Ky.N0> b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a() {
            kotlin.jvm.functions.Function0 function0 = null;
            this(false, function0, 3, function0);
        }

        public static final Ky.N0 b() {
            return Ky.N0.a;
        }

        @D60.l
        public final kotlin.jvm.functions.Function0<Ky.N0> c() {
            return this.b;
        }

        public final boolean d() {
            return this.a;
        }

        public a(boolean z, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
            kotlin.jvm.internal.K.p(function0, "onClick");
            this.a = z;
            this.b = function0;
        }

        public /* synthetic */ a(boolean z, kotlin.jvm.functions.Function0 function0, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? new kotlin.jvm.functions.Function0() { // from class: ds.H
                public final java.lang.Object invoke() {
                    return ds.I.a.b();
                }
            } : function0);
        }
    }

    @x0.v(parameters = 1)
    public static final class c {
        public static final int e = 0;
        public final boolean a;
        public final boolean b;

        @D60.l
        public final java.lang.String c;

        @D60.l
        public final kotlin.jvm.functions.Function1<java.lang.Boolean, Ky.N0> d;

        public c() {
            this(false, false, null, null, 15, null);
        }

        public static final Ky.N0 b(boolean z) {
            return Ky.N0.a;
        }

        @D60.l
        public final kotlin.jvm.functions.Function1<java.lang.Boolean, Ky.N0> c() {
            return this.d;
        }

        @D60.l
        public final java.lang.String d() {
            return this.c;
        }

        public final boolean e() {
            return this.a;
        }

        public final boolean f() {
            return this.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(boolean z, boolean z2, @D60.l java.lang.String str, @D60.l kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> function1) {
            kotlin.jvm.internal.K.p(str, "postCurrentTopUpCommentId");
            kotlin.jvm.internal.K.p(function1, "onClick");
            this.a = z;
            this.b = z2;
            this.c = str;
            this.d = function1;
        }

        public /* synthetic */ c(boolean z, boolean z2, java.lang.String str, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? new kotlin.jvm.functions.Function1() { // from class: ds.J
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ds.I.c.b(((java.lang.Boolean) obj).booleanValue());
                }
            } : function1);
        }
    }

    @x0.v(parameters = 1)
    public static final class d {
        public static final int b = 0;

        @D60.l
        public final kotlin.jvm.functions.Function0<Ky.N0> a;

        public d(@D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
            kotlin.jvm.internal.K.p(function0, "onClick");
            this.a = function0;
        }

        @D60.l
        public final kotlin.jvm.functions.Function0<Ky.N0> a() {
            return this.a;
        }
    }

    @x0.v(parameters = 1)
    public static final class e {
        public static final int c = 0;
        public final boolean a;

        @D60.l
        public final kotlin.jvm.functions.Function0<Ky.N0> b;

        public e(boolean z, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
            kotlin.jvm.internal.K.p(function0, "onClick");
            this.a = z;
            this.b = function0;
        }

        @D60.l
        public final kotlin.jvm.functions.Function0<Ky.N0> a() {
            return this.b;
        }

        public final boolean b() {
            return this.a;
        }
    }

    public /* synthetic */ class f {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.values().length];
            try {
                iArr[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.REPORT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.DELETE_REPLY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.TOP_UP_COMMENT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.UN_TOP_UP_COMMENT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.OWNER_TOP_UP_COMMENT.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.OWNER_UN_TOP_UP_COMMENT.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.HOT_COMMENT_BLOCK.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.COPY.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.REPLY.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                iArr[com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.ADD_CUSTOM_EMOTICON.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            a = iArr;
        }
    }

    public static final class g implements androidx.lifecycle.Z, kotlin.jvm.internal.C {
        public final /* synthetic */ kotlin.jvm.functions.Function1 a;

        public g(kotlin.jvm.functions.Function1 function1) {
            kotlin.jvm.internal.K.p(function1, "function");
            this.a = function1;
        }

        public final boolean equals(@D60.m java.lang.Object obj) {
            if ((obj instanceof androidx.lifecycle.Z) && (obj instanceof kotlin.jvm.internal.C)) {
                return kotlin.jvm.internal.K.g(getFunctionDelegate(), ((kotlin.jvm.internal.C) obj).getFunctionDelegate());
            }
            return false;
        }

        @D60.l
        public final Ky.x<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(java.lang.Object obj) {
            this.a.invoke(obj);
        }
    }

    public static final class h implements rj.c.d {
        public h() {
        }

        public void onClick(android.app.Dialog dialog) {
            kotlin.jvm.internal.K.p(dialog, "dialog");
            dialog.dismiss();
        }

        public void onMainClick(android.app.Dialog dialog) {
            kotlin.jvm.internal.K.p(dialog, "dialog");
            dialog.dismiss();
            ds.I.this.G().dispatch(new com.mihoyo.hyperion.post.detail.g.d(ds.I.this.F(), ds.I.this.e));
        }
    }

    public I(@D60.l androidx.appcompat.app.AppCompatActivity appCompatActivity) {
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        this.a = appCompatActivity;
        this.j = new ds.I.b("", null, null, 6, null);
        this.o = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ds.m
            public final java.lang.Object invoke() {
                return ds.I.X(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.mihoyo.hyperion.post.detail.PostPermissionPresenter G() {
        return (com.mihoyo.hyperion.post.detail.PostPermissionPresenter) this.o.getValue();
    }

    public static final Ky.N0 I(ds.I i, kotlin.jvm.functions.Function0 function0) {
        i.E();
        ds.I.c cVar = i.h;
        if (cVar != null) {
            i.l0(cVar);
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 J(ds.I i, kotlin.jvm.functions.Function0 function0) {
        i.E();
        ds.I.c cVar = i.h;
        if (cVar != null) {
            i.l0(cVar);
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 K(final ds.I i, kotlin.jvm.functions.Function0 function0) {
        if (i.F().y()) {
            new Ve.w(i.a, (java.lang.String) null, "确定要屏蔽这条评论?", (kotlin.jvm.functions.Function0) null, new kotlin.jvm.functions.Function0() { // from class: ds.k
                public final java.lang.Object invoke() {
                    return ds.I.L(this.a);
                }
            }, (java.lang.String) null, (java.lang.String) null, 106, (kotlin.jvm.internal.DefaultConstructorMarker) null).show();
            i.E();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 L(ds.I i) {
        i.G().dispatch(new com.mihoyo.hyperion.post.detail.g.g(i.F().p(), i.F().t()));
        return Ky.N0.a;
    }

    public static final Ky.N0 M(ds.I i, kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.functions.Function0<Ky.N0> function0A;
        ds.I.d dVar = i.k;
        if (dVar != null && (function0A = dVar.a()) != null) {
            function0A.invoke();
            i.E();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 N(ds.I i, kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.functions.Function0<Ky.N0> function0A;
        ds.I.e eVar = i.l;
        if (eVar != null && (function0A = eVar.a()) != null) {
            nq.r.z(new nq.g0("Comment", i.F().t(), "BottomPopup", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4088, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
            function0A.invoke();
            i.E();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 O(ds.I i, kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.functions.Function0<Ky.N0> function0C;
        ds.I.a aVar = i.m;
        if (aVar != null && (function0C = aVar.c()) != null) {
            nq.r.z(new nq.g0("AddEmoticon", i.F().t(), "BottomPopup", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4088, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
            function0C.invoke();
            i.E();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 P(final ds.I i, kotlin.jvm.functions.Function0 function0) {
        nq.r.z(new nq.g0("Report", i.F().t(), "BottomPopup", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4088, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
        com.mihoyo.hyperion.biz.login.account.AccountManager.doOperationNeedLogin$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, false, new kotlin.jvm.functions.Function0() { // from class: ds.y
            public final java.lang.Object invoke() {
                return ds.I.Q(this.a);
            }
        }, 1, (java.lang.Object) null);
        return Ky.N0.a;
    }

    public static final Ky.N0 Q(ds.I i) {
        if (com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE.checkUserRealName(i.a, false)) {
            i.e0();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 R(final ds.I i, kotlin.jvm.functions.Function0 function0) {
        com.mihoyo.hyperion.biz.login.account.AccountManager.doOperationNeedLogin$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, false, new kotlin.jvm.functions.Function0() { // from class: ds.w
            public final java.lang.Object invoke() {
                return ds.I.S(this.a);
            }
        }, 1, (java.lang.Object) null);
        return Ky.N0.a;
    }

    public static final Ky.N0 S(ds.I i) {
        if (com.mihoyo.hyperion.biz.login.account.AccountManager.checkUserRealName$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, i.a, false, 2, (java.lang.Object) null)) {
            i.a0();
            i.E();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 T(ds.I i, kotlin.jvm.functions.Function0 function0) {
        if (i.F().y()) {
            i.G().dispatch(new com.mihoyo.hyperion.post.detail.g.m(i.F().p(), i.F().t(), true));
            i.E();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 U(ds.I i, kotlin.jvm.functions.Function0 function0) {
        if (i.F().y()) {
            i.G().dispatch(new com.mihoyo.hyperion.post.detail.g.m(i.F().p(), i.F().t(), false));
            i.E();
        }
        return Ky.N0.a;
    }

    private final void V() {
        this.b = com.mihoyo.hyperion.kit.villa.ui.dialog.ModalBottomSheetDialog.Companion.a(this.a, new kotlin.jvm.functions.Function1() { // from class: ds.j
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ds.I.W(this.a, (fk.m) obj);
            }
        });
    }

    public static final Ky.N0 W(ds.I i, fk.m mVar) {
        kotlin.jvm.internal.K.p(mVar, "$this$build");
        i.c0(mVar);
        return Ky.N0.a;
    }

    public static final com.mihoyo.hyperion.post.detail.PostPermissionPresenter X(ds.I i) {
        return new com.mihoyo.hyperion.post.detail.PostPermissionPresenter(i);
    }

    public static final Ky.N0 b0(ds.I i, pj.g gVar) {
        kotlin.jvm.internal.K.p(gVar, "$this$show");
        qj.I.a(gVar, "删除此评论？");
        qj.B.a(gVar, new rj.c(new rj.c.b.b(com.mihoyo.platform.account.miyosummer.constant.Tips.DELETE, "取消", true, i.new h()), rj.c.a.DEFAULT, rj.g.OFF));
        return Ky.N0.a;
    }

    public static final java.lang.CharSequence d0(ds.I i, android.widget.TextView textView) {
        kotlin.jvm.internal.K.p(textView, "$this$ModalRichTextHintItem");
        com.mihoyo.hyperion.utils.RichTextHelper richTextHelperAddInfo = com.mihoyo.hyperion.utils.RichTextHelper.Companion.create(textView).addInfo(i.j.c() + "：");
        java.lang.String strA = i.j.a();
        if (strA.length() == 0) {
            strA = "";
        }
        return com.mihoyo.hyperion.utils.RichTextHelper.addRichInfo$default(richTextHelperAddInfo.addInfo(strA), i.j.b(), true, com.mihoyo.hyperion.utils.RichTextHelper.RichOption.Companion.getTEXT_ALL(), false, (ki.N0.c) null, (kotlin.jvm.functions.Function1) null, 56, (java.lang.Object) null).build();
    }

    @android.annotation.SuppressLint({"CheckResult"})
    private final void e0() {
        final Sn.U1 u1 = new Sn.U1(this.a, F());
        if (!F().w()) {
            new com.mihoyo.hyperion.utils.CommonReasonListViewModel().getReasonList(com.mihoyo.hyperion.utils.CommonReason.EntityType.REPLY_TIP, F().t()).k(this.a, new ds.I.g(new kotlin.jvm.functions.Function1() { // from class: ds.v
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ds.I.k0(u1, this, (java.util.List) obj);
                }
            }));
            return;
        }
        Wx.B bQ1 = new aj.h().p().Q1(new fy.a() { // from class: ds.p
            public final void run() {
                ds.I.f0(u1, this);
            }
        });
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: ds.q
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ds.I.g0(u1, (com.mihoyo.hyperion.model.bean.CommonResponseListBean) obj);
            }
        };
        fy.g gVar = new fy.g() { // from class: ds.r
            public final void accept(java.lang.Object obj) {
                ds.I.h0(function1, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: ds.s
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ds.I.i0((java.lang.Throwable) obj);
            }
        };
        bQ1.F5(gVar, new fy.g() { // from class: ds.u
            public final void accept(java.lang.Object obj) {
                ds.I.j0(function12, obj);
            }
        });
    }

    public static final void f0(Sn.U1 u1, ds.I i) {
        u1.show();
        i.E();
    }

    public static final Ky.N0 g0(Sn.U1 u1, com.mihoyo.hyperion.model.bean.CommonResponseListBean commonResponseListBean) {
        java.util.List list = commonResponseListBean.getData().getList();
        if (list == null || list.isEmpty()) {
            return Ky.N0.a;
        }
        java.util.List<com.mihoyo.hyperion.instant.entities.ReasonInfo> list2 = commonResponseListBean.getData().getList();
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(list2, 10));
        for (com.mihoyo.hyperion.instant.entities.ReasonInfo reasonInfo : list2) {
            arrayList.add(new Qj.j.d(java.lang.String.valueOf(reasonInfo.getId()), reasonInfo.getValue(), false, 4, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        }
        u1.x(arrayList);
        return Ky.N0.a;
    }

    public static final void h0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 i0(java.lang.Throwable th) {
        return Ky.N0.a;
    }

    public static final void j0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 k0(Sn.U1 u1, ds.I i, java.util.List list) {
        kotlin.jvm.internal.K.m(list);
        if (list.isEmpty()) {
            com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast("暂无举报理由");
        } else {
            java.util.List<com.mihoyo.hyperion.utils.CommonReason.Item> list2 = list;
            java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(list2, 10));
            for (com.mihoyo.hyperion.utils.CommonReason.Item item : list2) {
                arrayList.add(new Qj.j.d(item.getKey(), item.getReason(), item.isSelectable()));
            }
            u1.x(arrayList);
            u1.show();
            i.E();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 m0(ds.I i, Ve.q qVar, ds.I.c cVar) {
        kotlin.jvm.functions.Function1<java.lang.Boolean, Ky.N0> function1C;
        ds.I.c cVar2 = i.h;
        if (cVar2 != null && (function1C = cVar2.c()) != null) {
            function1C.invoke(java.lang.Boolean.valueOf(cVar.f()));
        }
        qVar.dismiss();
        return Ky.N0.a;
    }

    public static final Ky.N0 n0() {
        return Ky.N0.a;
    }

    public final void E() {
        com.mihoyo.hyperion.kit.villa.ui.dialog.ModalBottomSheetDialog modalBottomSheetDialog = this.b;
        if (modalBottomSheetDialog != null) {
            modalBottomSheetDialog.dismiss();
        }
    }

    @D60.l
    public final Mg.a F() {
        Mg.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.K.S("mConfig");
        return null;
    }

    public final fk.c H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType viewType) {
        switch (ds.I.f.a[viewType.ordinal()]) {
            case 1:
                return new fk.v("举报", (java.lang.String) null, 0, 0, 0, 0, new kotlin.jvm.functions.Function1() { // from class: ds.i
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ds.I.P(this.a, (kotlin.jvm.functions.Function0) obj);
                    }
                }, false, (java.lang.Object) null, 434, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            case 2:
                return new fk.v(com.mihoyo.platform.account.miyosummer.constant.Tips.DELETE, (java.lang.String) null, 0, 0, 0, 0, new kotlin.jvm.functions.Function1() { // from class: ds.t
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ds.I.R(this.a, (kotlin.jvm.functions.Function0) obj);
                    }
                }, false, (java.lang.Object) null, 434, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            case 3:
                return new fk.v("热评置顶", (java.lang.String) null, 0, 0, 0, 0, new kotlin.jvm.functions.Function1() { // from class: ds.z
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ds.I.T(this.a, (kotlin.jvm.functions.Function0) obj);
                    }
                }, false, (java.lang.Object) null, 434, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            case 4:
                return new fk.v("热评撤顶", (java.lang.String) null, 0, 0, 0, 0, new kotlin.jvm.functions.Function1() { // from class: ds.A
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ds.I.U(this.a, (kotlin.jvm.functions.Function0) obj);
                    }
                }, false, (java.lang.Object) null, 434, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            case 5:
                return new fk.v("置顶评论", (java.lang.String) null, 0, 0, 0, 0, new kotlin.jvm.functions.Function1() { // from class: ds.B
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ds.I.I(this.a, (kotlin.jvm.functions.Function0) obj);
                    }
                }, false, (java.lang.Object) null, 434, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            case 6:
                return new fk.v("取消置顶", (java.lang.String) null, 0, 0, 0, 0, new kotlin.jvm.functions.Function1() { // from class: ds.C
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ds.I.J(this.a, (kotlin.jvm.functions.Function0) obj);
                    }
                }, false, (java.lang.Object) null, 434, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            case 7:
                return new fk.v("热评屏蔽", (java.lang.String) null, 0, 0, 0, 0, new kotlin.jvm.functions.Function1() { // from class: ds.D
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ds.I.K(this.a, (kotlin.jvm.functions.Function0) obj);
                    }
                }, false, (java.lang.Object) null, 434, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            case 8:
                return new fk.v("复制", (java.lang.String) null, 0, 0, 0, 0, new kotlin.jvm.functions.Function1() { // from class: ds.E
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ds.I.M(this.a, (kotlin.jvm.functions.Function0) obj);
                    }
                }, false, (java.lang.Object) null, 434, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            case 9:
                return new fk.v("回复", (java.lang.String) null, 0, 0, 0, 0, new kotlin.jvm.functions.Function1() { // from class: ds.F
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ds.I.N(this.a, (kotlin.jvm.functions.Function0) obj);
                    }
                }, false, (java.lang.Object) null, 434, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            case 10:
                return new fk.v("添加表情包", (java.lang.String) null, 0, 0, 0, 0, new kotlin.jvm.functions.Function1() { // from class: ds.G
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ds.I.O(this.a, (kotlin.jvm.functions.Function0) obj);
                    }
                }, false, (java.lang.Object) null, 434, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            default:
                return new fk.z(0);
        }
    }

    public final void Y(@D60.l Mg.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "<set-?>");
        this.n = aVar;
    }

    public final void Z() {
        com.mihoyo.hyperion.kit.villa.ui.dialog.ModalBottomSheetDialog modalBottomSheetDialog = this.b;
        if (modalBottomSheetDialog != null) {
            androidx.fragment.app.FragmentManager supportFragmentManager = this.a.getSupportFragmentManager();
            kotlin.jvm.internal.K.o(supportFragmentManager, "getSupportFragmentManager(...)");
            modalBottomSheetDialog.show(supportFragmentManager, "ModalBottomSheetDialog");
        }
    }

    public void a(@D60.l com.mihoyo.hyperion.model.bean.CommonResponseList<com.mihoyo.hyperion.post.detail.entities.PostDetailDelInfo> commonResponseList) {
        com.mihoyo.hyperion.post.detail.g.b.a(this, commonResponseList);
    }

    public final void a0() {
        com.mihoyo.hyperion.kit.base.ui.widget.dsl.mhydialog.c.b.d(com.mihoyo.hyperion.kit.base.ui.widget.dsl.mhydialog.c.f, this.a, false, new kotlin.jvm.functions.Function1() { // from class: ds.l
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ds.I.b0(this.a, (pj.g) obj);
            }
        }, 2, (java.lang.Object) null);
    }

    public void c(@D60.m com.mihoyo.hyperion.post.comment.entities.CommentInfo commentInfo) {
        com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast("删除评论成功");
        com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new com.mihoyo.hyperion.model.event.DeleteReplyEvent(this.f, commentInfo));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(fk.m mVar) {
        mVar.a(new fk.x(new kotlin.jvm.functions.Function1() { // from class: ds.x
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ds.I.d0(this.a, (android.widget.TextView) obj);
            }
        }));
        ds.I.e eVar = this.l;
        if (eVar != null && eVar.b()) {
            mVar.a(H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.REPLY));
        }
        if (this.k != null) {
            mVar.a(H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.COPY));
        }
        ds.I.a aVar = this.m;
        if (aVar != null && aVar.d()) {
            mVar.a(H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.ADD_CUSTOM_EMOTICON));
        }
        ds.I.c cVar = this.g;
        if (cVar != null && cVar.e()) {
            ds.I.c cVar2 = this.g;
            if (cVar2 == null || !cVar2.f()) {
                mVar.a(H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.TOP_UP_COMMENT));
            } else {
                mVar.a(H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.UN_TOP_UP_COMMENT));
            }
            mVar.a(H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.HOT_COMMENT_BLOCK));
        }
        ds.I.c cVar3 = this.h;
        if (cVar3 != null && cVar3.e()) {
            ds.I.c cVar4 = this.h;
            if (cVar4 == null || !cVar4.f()) {
                mVar.a(H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.OWNER_TOP_UP_COMMENT));
            } else {
                mVar.a(H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.OWNER_UN_TOP_UP_COMMENT));
            }
        }
        mVar.a(new fk.z(12));
        if (!com.mihoyo.hyperion.manager.UserPermissionManager.INSTANCE.hasPermission(com.mihoyo.hyperion.manager.UserPermissionManager.PermissionType.DELETE_REPLY)) {
            java.lang.String str = this.d;
            Qq.e eVar2 = Qq.e.a;
            if (kotlin.jvm.internal.K.g(str, eVar2.B()) || kotlin.jvm.internal.K.g(this.i, eVar2.B())) {
                mVar.a(H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.DELETE_REPLY));
            }
        }
        if (!kotlin.jvm.internal.K.g(this.d, Qq.e.a.B())) {
            mVar.a(H(com.mihoyo.hyperion.manager.UserPermissionManager.ViewType.REPORT));
        }
        mVar.a(new fk.z(16));
    }

    public void d(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        com.mihoyo.hyperion.post.detail.g.b.b(this, str, str2);
    }

    public final void l0(final ds.I.c cVar) {
        java.lang.String str = cVar.f() ? "确认取消置顶这条评论吗？" : (JA.P.O3(cVar.d()) || kotlin.jvm.internal.K.g(cVar.d(), "0") || kotlin.jvm.internal.K.g(cVar.d(), F().t())) ? "确认置顶这条评论吗？" : "确认置顶这条评论？确认后将替换当前已置顶评论";
        final Ve.q qVar = new Ve.q(this.a);
        qVar.i0("提示");
        qVar.t0(str);
        qVar.W("确认");
        qVar.Q("取消");
        qVar.e0(new kotlin.jvm.functions.Function0() { // from class: ds.n
            public final java.lang.Object invoke() {
                return ds.I.m0(this.a, qVar, cVar);
            }
        });
        qVar.a0(new kotlin.jvm.functions.Function0() { // from class: ds.o
            public final java.lang.Object invoke() {
                return ds.I.n0();
            }
        });
        qVar.show();
    }

    @x0.v(parameters = 1)
    public static final class b {
        public static final int d = 0;

        @D60.l
        public final java.lang.String a;

        @D60.l
        public final java.lang.String b;

        @D60.l
        public final java.lang.String c;

        public b(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3) {
            kotlin.jvm.internal.K.p(str, "commentUserName");
            kotlin.jvm.internal.K.p(str2, "commentContent");
            kotlin.jvm.internal.K.p(str3, "commentRichTextContent");
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @D60.l
        public final java.lang.String a() {
            return this.b;
        }

        @D60.l
        public final java.lang.String b() {
            return this.c;
        }

        @D60.l
        public final java.lang.String c() {
            return this.a;
        }

        public /* synthetic */ b(java.lang.String str, java.lang.String str2, java.lang.String str3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
        }
    }

    public /* synthetic */ I(androidx.appcompat.app.AppCompatActivity appCompatActivity, java.lang.String str, Mg.a aVar, com.mihoyo.hyperion.post.comment.entities.CommentInfo commentInfo, int i, java.lang.String str2, ds.I.c cVar, ds.I.c cVar2, ds.I.d dVar, ds.I.e eVar, ds.I.a aVar2, ds.I.b bVar, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(appCompatActivity, str, aVar, commentInfo, (i2 & 16) != 0 ? 0 : i, str2, (i2 & 64) != 0 ? null : cVar, (i2 & 128) != 0 ? null : cVar2, (i2 & 256) != 0 ? null : dVar, (i2 & 512) != 0 ? null : eVar, (i2 & 1024) != 0 ? null : aVar2, (i2 & 2048) != 0 ? new ds.I.b("", null, null, 6, null) : bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public I(@D60.l androidx.appcompat.app.AppCompatActivity appCompatActivity, @D60.m java.lang.String str, @D60.l Mg.a aVar, @D60.m com.mihoyo.hyperion.post.comment.entities.CommentInfo commentInfo, int i, @D60.m java.lang.String str2, @D60.m ds.I.c cVar, @D60.m ds.I.c cVar2, @D60.m ds.I.d dVar, @D60.m ds.I.e eVar, @D60.m ds.I.a aVar2, @D60.l ds.I.b bVar) {
        this(appCompatActivity);
        kotlin.jvm.internal.K.p(appCompatActivity, "activity");
        kotlin.jvm.internal.K.p(aVar, "commentConfig");
        kotlin.jvm.internal.K.p(bVar, "hintInfo");
        Y(aVar);
        this.e = commentInfo;
        this.d = str;
        this.f = i;
        this.g = cVar;
        this.h = cVar2;
        this.i = str2;
        this.k = dVar;
        this.j = bVar;
        this.l = eVar;
        this.m = aVar2;
        V();
    }
}
