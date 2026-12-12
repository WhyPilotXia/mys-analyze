package ws;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nOnEventTrackMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnEventTrackMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/OnEventTrackMethodImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,291:1\n1#2:292\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class V extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.r};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ ws.V.a[] $VALUES;
        private final int id;

        @D60.l
        private final qq.a.a trackActionType;
        public static final ws.V.a UNKNOWN = new ws.V.a("UNKNOWN", 0, -1, qq.a.a.UNRECOGNIZED);
        public static final ws.V.a CLICK = new ws.V.a("CLICK", 1, 0, qq.a.a.click);
        public static final ws.V.a IMPRESSION = new ws.V.a("IMPRESSION", 2, 1, qq.a.a.impression);
        public static final ws.V.a PAGE_VIEW = new ws.V.a("PAGE_VIEW", 3, 2, qq.a.a.pageview);
        public static final ws.V.a PAGE_HIDE = new ws.V.a("PAGE_HIDE", 4, 3, qq.a.a.pagehide);
        public static final ws.V.a REFRESH = new ws.V.a("REFRESH", 5, 4, qq.a.a.refresh);
        public static final ws.V.a LOAD_MORE = new ws.V.a("LOAD_MORE", 6, 5, qq.a.a.loadmore);
        public static final ws.V.a FOREGROUND = new ws.V.a("FOREGROUND", 7, 6, qq.a.a.foreground);
        public static final ws.V.a BACKGROUND = new ws.V.a("BACKGROUND", 8, 7, qq.a.a.background);

        private static final /* synthetic */ ws.V.a[] $values() {
            return new ws.V.a[]{UNKNOWN, CLICK, IMPRESSION, PAGE_VIEW, PAGE_HIDE, REFRESH, LOAD_MORE, FOREGROUND, BACKGROUND};
        }

        static {
            ws.V.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
        }

        private a(java.lang.String str, int i, int i2, qq.a.a aVar) {
            this.id = i2;
            this.trackActionType = aVar;
        }

        @D60.l
        public static kotlin.enums.EnumEntries<ws.V.a> getEntries() {
            return $ENTRIES;
        }

        public static ws.V.a valueOf(java.lang.String str) {
            return (ws.V.a) java.lang.Enum.valueOf(ws.V.a.class, str);
        }

        public static ws.V.a[] values() {
            return (ws.V.a[]) $VALUES.clone();
        }

        public final int getId() {
            return this.id;
        }

        @D60.l
        public final qq.a.a getTrackActionType() {
            return this.trackActionType;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ws.V.a.values().length];
            try {
                iArr[ws.V.a.CLICK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[ws.V.a.PAGE_VIEW.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[ws.V.a.PAGE_HIDE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final Ky.N0 H(com.mihoyo.hyperion.web2.bean.PageInfo pageInfo, qq.a.f.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "$this$setPageInfo");
        bVar.f2(pageInfo.getPage_name());
        bVar.h2(pageInfo.getPage_path());
        bVar.s2(pageInfo.getSub_page_name());
        bVar.u2(pageInfo.getSub_page_path());
        bVar.o2(pageInfo.getSource_name());
        bVar.q2(pageInfo.getSource_path());
        bVar.d2(pageInfo.getPage_id());
        bVar.j2(pageInfo.getPage_type());
        bVar.m2(pageInfo.getSource_id());
        return Ky.N0.a;
    }

    public static final Ky.N0 I(ws.V v, com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, ws.V.a aVar, qq.a.d.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "$this$setEventInfo");
        bVar.o2(v.E(eventInfo.getTime()));
        bVar.a2(aVar.getTrackActionType());
        bVar.e2(eventInfo.getBtn_name());
        bVar.c2(eventInfo.getBtn_id());
        bVar.j2(eventInfo.getModule_id());
        bVar.l2(eventInfo.getModule_name());
        bVar.h2(eventInfo.getIndex());
        bVar.X1(Ny.o0.M(new Ky.V[]{Ky.r0.a("sessionID", nq.V.a.y())}));
        return Ky.N0.a;
    }

    public static final Ky.N0 J(com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo, qq.a.b.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "$this$setCommonInfo");
        bVar.X1(nq.k0.a.a());
        bVar.X1(commonInfo.getExtraInfo());
        return Ky.N0.a;
    }

    public static final Ky.N0 P(ws.V v, com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, final qq.a.d.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "$this$trackPageShowWithWeb");
        v.M(eventInfo.getBtn_name(), new kotlin.jvm.functions.Function1() { // from class: ws.O
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.V.R(bVar, (java.lang.String) obj);
            }
        });
        v.M(eventInfo.getBtn_id(), new kotlin.jvm.functions.Function1() { // from class: ws.P
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.V.S(bVar, (java.lang.String) obj);
            }
        });
        v.M(eventInfo.getIndex(), new kotlin.jvm.functions.Function1() { // from class: ws.Q
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.V.T(bVar, (java.lang.String) obj);
            }
        });
        v.M(eventInfo.getModule_id(), new kotlin.jvm.functions.Function1() { // from class: ws.S
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.V.U(bVar, (java.lang.String) obj);
            }
        });
        v.M(eventInfo.getModule_name(), new kotlin.jvm.functions.Function1() { // from class: ws.T
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.V.V(bVar, (java.lang.String) obj);
            }
        });
        v.M(eventInfo.getTime(), new kotlin.jvm.functions.Function1() { // from class: ws.U
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.V.Q(bVar, (java.lang.String) obj);
            }
        });
        return Ky.N0.a;
    }

    public static final Ky.N0 Q(qq.a.d.b bVar, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        bVar.o2(str);
        return Ky.N0.a;
    }

    public static final Ky.N0 R(qq.a.d.b bVar, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        bVar.e2(str);
        return Ky.N0.a;
    }

    public static final Ky.N0 S(qq.a.d.b bVar, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        bVar.c2(str);
        return Ky.N0.a;
    }

    public static final Ky.N0 T(qq.a.d.b bVar, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        bVar.h2(str);
        return Ky.N0.a;
    }

    public static final Ky.N0 U(qq.a.d.b bVar, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        bVar.j2(str);
        return Ky.N0.a;
    }

    public static final Ky.N0 V(qq.a.d.b bVar, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        bVar.l2(str);
        return Ky.N0.a;
    }

    public final java.util.HashMap<java.lang.String, java.lang.String> D() {
        return Ny.o0.M(new Ky.V[]{Ky.r0.a("sessionID", nq.V.a.y())});
    }

    public final java.lang.String E(java.lang.String str) {
        return Re.P.Z0(str, 0L, 1, (java.lang.Object) null) == 0 ? java.lang.String.valueOf(java.lang.System.currentTimeMillis()) : str;
    }

    public final void F(com.mihoyo.hyperion.web2.bean.PageInfo pageInfo, com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo) {
        java.lang.String btn_name = eventInfo.getBtn_name();
        java.lang.String module_id = eventInfo.getModule_id();
        java.lang.String module_name = eventInfo.getModule_name();
        java.lang.String index = eventInfo.getIndex();
        java.util.HashMap map = new java.util.HashMap();
        map.putAll(commonInfo.getExtraInfo());
        Ky.N0 n0 = Ky.N0.a;
        nq.g0 g0Var = new nq.g0(btn_name, module_id, module_name, (java.lang.Integer) null, index, (java.util.HashMap) null, map, (qq.a.a) null, eventInfo.getBtn_id(), pageInfo.getPage_name(), pageInfo.getPage_id(), pageInfo.getPage_type(), 168, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        g0Var.f().putAll(eventInfo.getExtra_info());
        nq.r.F(g0Var, (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
    }

    public final void G(final com.mihoyo.hyperion.web2.bean.PageInfo pageInfo, final com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, final com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo) {
        final ws.V.a aVarK = K(eventInfo.getAction_id(), eventInfo.getAction_id());
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("JS_BRIDGE_ON_EVENT_TRACK pageInfo:" + pageInfo + " eventInfo:" + eventInfo + " actionIds:" + aVarK);
        mq.o.d dVarC = mq.o.a.f().c(new kotlin.jvm.functions.Function1() { // from class: ws.L
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.V.H(pageInfo, (qq.a.f.b) obj);
            }
        });
        if (aVarK != ws.V.a.UNKNOWN) {
            dVarC.b(new kotlin.jvm.functions.Function1() { // from class: ws.M
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.V.I(this.a, eventInfo, aVarK, (qq.a.d.b) obj);
                }
            });
        }
        dVarC.a(new kotlin.jvm.functions.Function1() { // from class: ws.N
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.V.J(commonInfo, (qq.a.b.b) obj);
            }
        });
        mq.o.d.e(dVarC, false, 1, (java.lang.Object) null);
    }

    public final ws.V.a K(int i, int i2) {
        ws.V.a aVar;
        ws.V.a aVar2;
        ws.V.a[] aVarArrValues = ws.V.a.values();
        int length = aVarArrValues.length;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            aVar = null;
            if (i4 >= length) {
                aVar2 = null;
                break;
            }
            aVar2 = aVarArrValues[i4];
            if (aVar2.getId() == i) {
                break;
            }
            i4++;
        }
        if (aVar2 == null) {
            aVar2 = ws.V.a.UNKNOWN;
        }
        if (aVar2 != ws.V.a.UNKNOWN) {
            return aVar2;
        }
        ws.V.a[] aVarArrValues2 = ws.V.a.values();
        int length2 = aVarArrValues2.length;
        while (true) {
            if (i3 >= length2) {
                break;
            }
            ws.V.a aVar3 = aVarArrValues2[i3];
            if (aVar3.getId() == i2) {
                aVar = aVar3;
                break;
            }
            i3++;
        }
        return aVar == null ? ws.V.a.UNKNOWN : aVar;
    }

    public final As.c L(yu.h hVar) {
        try {
            As.c cVarHostWebView = hVar.hostWebView();
            if (cVarHostWebView instanceof As.c) {
                return cVarHostWebView;
            }
            if (hVar instanceof As.c) {
                return (As.c) hVar;
            }
            android.content.ComponentCallbacks2 componentCallbacks2HostActivity = hVar.hostActivity();
            if (componentCallbacks2HostActivity instanceof As.c) {
                return (As.c) componentCallbacks2HostActivity;
            }
            As.c cVarHostLifecycleOwner = hVar.hostLifecycleOwner();
            if (cVarHostLifecycleOwner instanceof As.c) {
                return cVarHostLifecycleOwner;
            }
            return null;
        } catch (java.lang.Exception e) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("OnEventTrackMethodImpl", "getTrackCallback exception: " + e.getMessage());
            return null;
        }
    }

    public final void M(java.lang.String str, kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1) {
        if (str.length() > 0) {
            function1.invoke(str);
        }
    }

    public final void N(java.lang.Object obj) {
        nq.V.Q(nq.V.a, obj, (java.lang.String) null, false, 6, (java.lang.Object) null);
    }

    public final void O(java.lang.Object obj, com.mihoyo.hyperion.web2.bean.PageInfo pageInfo, final com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo) {
        nq.V v = nq.V.a;
        java.lang.String page_name = pageInfo.getPage_name();
        java.lang.String page_id = pageInfo.getPage_id();
        java.lang.String page_type = pageInfo.getPage_type();
        java.util.HashMap<java.lang.String, java.lang.String> mapD = D();
        java.util.HashMap map = new java.util.HashMap();
        map.putAll(commonInfo.getExtraInfo());
        Ky.N0 n0 = Ky.N0.a;
        java.util.HashMap map2 = new java.util.HashMap();
        map2.putAll(pageInfo.getExtraInfo());
        nq.V.f0(v, obj, new nq.l0(page_name, page_id, page_type, mapD, map, map2, pageInfo.getSource_name(), pageInfo.getSource_id(), 0L, pageInfo.getSub_page_name(), pageInfo.getSub_page_path(), 256, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.String) null, false, new kotlin.jvm.functions.Function1() { // from class: ws.K
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return ws.V.P(this.a, eventInfo, (qq.a.d.b) obj2);
            }
        }, (kotlin.jvm.functions.Function1) null, 44, (java.lang.Object) null);
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public boolean o() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        com.mihoyo.hyperion.web2.bean.PageInfo pageInfo = jSParams.getOptPayload().getPageInfo();
        com.mihoyo.hyperion.web2.bean.EventInfo eventInfo = jSParams.getOptPayload().getEventInfo();
        com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo = jSParams.getOptPayload().getCommonInfo();
        try {
            As.c cVarL = L(hVar);
            if (cVarL != null) {
                cVarL.u(As.c.a.Companion.a(jSParams.getOptPayload().getActionId(), eventInfo.getAction_id()), pageInfo, eventInfo, commonInfo);
            }
            int i = ws.V.b.a[K(jSParams.getOptPayload().getActionId(), eventInfo.getAction_id()).ordinal()];
            if (i == 1) {
                F(pageInfo, eventInfo, commonInfo);
                return;
            }
            if (i == 2) {
                yu.f fVarHostActivity = hVar.hostActivity();
                if (fVarHostActivity == null) {
                    fVarHostActivity = hVar.hostWebView();
                }
                O(fVarHostActivity, pageInfo, eventInfo, commonInfo);
                return;
            }
            if (i != 3) {
                G(pageInfo, eventInfo, commonInfo);
                return;
            }
            yu.f fVarHostActivity2 = hVar.hostActivity();
            if (fVarHostActivity2 == null) {
                fVarHostActivity2 = hVar.hostWebView();
            }
            N(fVarHostActivity2);
        } catch (java.lang.Exception e) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("OnEventTrackMethodImpl", "getTrackCallback failed: " + e.getMessage());
        }
    }
}
