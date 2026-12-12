package com.mihoyo.reactlibrary.custom.turbomodules;

@kotlin.jvm.internal.r0({"SMAP\nMHYFabricImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYFabricImageView.kt\ncom/mihoyo/reactlibrary/custom/turbomodules/MHYFabricImageView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,459:1\n1#2:460\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYFabricImageView extends androidx.appcompat.widget.AppCompatImageView {

    @D60.l
    public static final com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.a e = new com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.a(null);

    @D60.l
    public static final java.lang.String f = "MHYFabricImageView";

    @D60.l
    public static final java.lang.String g = "rncache-split";

    @D60.m
    public android.graphics.drawable.Animatable a;

    @D60.m
    public sc.k b;

    @D60.m
    public androidx.vectordrawable.graphics.drawable.b.a c;
    public boolean d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b extends com.facebook.react.uimanager.events.Event<com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.b> {

        @D60.l
        public final java.lang.String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2, @D60.l java.lang.String str) {
            super(i, i2);
            kotlin.jvm.internal.K.p(str, "message");
            this.a = str;
        }

        @D60.l
        public com.facebook.react.bridge.WritableMap getEventData() {
            com.facebook.react.bridge.WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
            kotlin.jvm.internal.K.o(writableMapCreateMap, "createMap(...)");
            writableMapCreateMap.putString("message", this.a);
            return writableMapCreateMap;
        }

        @D60.l
        public java.lang.String getEventName() {
            return "onError";
        }
    }

    public static final class c extends com.facebook.react.uimanager.events.Event<com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.c> {

        @D60.l
        public final java.lang.String a;

        @D60.l
        public final java.lang.String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
            super(i, i2);
            kotlin.jvm.internal.K.p(str, "cacheType");
            kotlin.jvm.internal.K.p(str2, "message");
            this.a = str;
            this.b = str2;
        }

        @D60.l
        public com.facebook.react.bridge.WritableMap getEventData() {
            com.facebook.react.bridge.WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
            kotlin.jvm.internal.K.o(writableMapCreateMap, "createMap(...)");
            writableMapCreateMap.putString("cacheType", this.a);
            writableMapCreateMap.putString("message", this.b);
            return writableMapCreateMap;
        }

        @D60.l
        public java.lang.String getEventName() {
            return "onLoad";
        }
    }

    public static final class d extends com.facebook.react.uimanager.events.Event<com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.d> {

        @D60.l
        public final java.lang.String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, int i2, @D60.l java.lang.String str) {
            super(i, i2);
            kotlin.jvm.internal.K.p(str, "message");
            this.a = str;
        }

        @D60.l
        public com.facebook.react.bridge.WritableMap getEventData() {
            com.facebook.react.bridge.WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
            kotlin.jvm.internal.K.o(writableMapCreateMap, "createMap(...)");
            writableMapCreateMap.putString("message", this.a);
            return writableMapCreateMap;
        }

        @D60.l
        public java.lang.String getEventName() {
            return "onLoadStart";
        }
    }

    public /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[android.widget.ImageView.ScaleType.values().length];
            try {
                iArr[android.widget.ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[android.widget.ImageView.ScaleType.FIT_XY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[android.widget.ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[android.widget.ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static final class f implements Mc.h<android.graphics.drawable.Drawable> {
        public final /* synthetic */ java.lang.String a;
        public final /* synthetic */ java.lang.String b;
        public final /* synthetic */ com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView c;
        public final /* synthetic */ java.lang.Integer d;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[tc.a.values().length];
                try {
                    iArr[tc.a.LOCAL.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[tc.a.RESOURCE_DISK_CACHE.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr[tc.a.DATA_DISK_CACHE.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                try {
                    iArr[tc.a.MEMORY_CACHE.ordinal()] = 4;
                } catch (java.lang.NoSuchFieldError unused4) {
                }
                try {
                    iArr[tc.a.REMOTE.ordinal()] = 5;
                } catch (java.lang.NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        public f(java.lang.String str, java.lang.String str2, com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView mHYFabricImageView, java.lang.Integer num) {
            this.a = str;
            this.b = str2;
            this.c = mHYFabricImageView;
            this.d = num;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean onResourceReady(android.graphics.drawable.Drawable drawable, java.lang.Object obj, com.bumptech.glide.request.target.p<android.graphics.drawable.Drawable> pVar, tc.a aVar, boolean z) {
            kotlin.jvm.internal.K.p(drawable, "resource");
            kotlin.jvm.internal.K.p(obj, "model");
            kotlin.jvm.internal.K.p(aVar, "dataSource");
            int i = com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.f.a.a[aVar.ordinal()];
            java.lang.String str = (i == 1 || i == 2 || i == 3) ? ds.C0726n0.d : i != 4 ? i != 5 ? "unknown" : "none" : "memory";
            at.f fVar = at.f.a;
            boolean z2 = drawable instanceof android.graphics.drawable.Animatable;
            fVar.a("MHYFabricImageView", "onResourceReady url=" + this.a + ", resourceType=" + drawable.getClass().getName() + ", isAnimatable=" + z2 + ", isWebpDrawable=" + (drawable instanceof sc.k) + ", dataSource=" + aVar);
            Xs.c.a.e().invoke(this.b, drawable, obj, pVar, aVar, java.lang.Boolean.valueOf(z));
            this.c.u(str, "图片加载成功");
            if (z2) {
                this.c.r((android.graphics.drawable.Animatable) drawable, this.a, this.d);
                this.c.w(this.a);
                return false;
            }
            this.c.a = null;
            fVar.a("MHYFabricImageView", "Resource is NOT Animatable for url=" + this.a + ", type=" + drawable.getClass().getName());
            return false;
        }

        public boolean onLoadFailed(vc.q qVar, java.lang.Object obj, com.bumptech.glide.request.target.p<android.graphics.drawable.Drawable> pVar, boolean z) {
            kotlin.jvm.internal.K.p(pVar, "target");
            at.f.a.b("MHYFabricImageView", "onLoadFailed url=" + this.a + ", error=" + (qVar != null ? qVar.getMessage() : null));
            if (qVar != null) {
                qVar.h("MHYFabricImageView");
            }
            Xs.c.a.d().invoke(this.b, qVar, obj, pVar, java.lang.Boolean.valueOf(z));
            this.c.t("图片加载失败: " + (qVar != null ? qVar.getMessage() : null));
            return false;
        }
    }

    public static final class g extends androidx.vectordrawable.graphics.drawable.b.a {
        public final /* synthetic */ java.lang.String b;

        public g(java.lang.String str) {
            this.b = str;
        }

        public void onAnimationEnd(android.graphics.drawable.Drawable drawable) {
            com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.this.d = true;
            at.f.a.a("MHYFabricImageView", "WebP animation ended for url=" + this.b);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public MHYFabricImageView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final java.util.Map<java.lang.String, java.lang.Object> getAppInfo() {
        try {
            com.facebook.react.bridge.ReactContext context = getContext();
            com.facebook.react.bridge.ReactContext reactContext = context instanceof com.facebook.react.bridge.ReactContext ? context : null;
            if (reactContext == null) {
                return null;
            }
            android.content.ComponentCallbacks2 currentActivity = reactContext.getCurrentActivity();
            Ys.a aVar = currentActivity instanceof Ys.a ? (Ys.a) currentActivity : null;
            if (aVar != null) {
                return Ys.a.C0081a.a(aVar, null, 1, null);
            }
            return null;
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", "getAppInfo exception: " + e2.getMessage());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j() {
        android.graphics.drawable.Animatable animatable = this.a;
        if (animatable != null) {
            animatable.stop();
        }
        this.a = null;
        k();
        this.d = false;
        try {
            com.bumptech.glide.c.F(this).q(this);
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", "清理 Glide 资源时出错: " + e2.getMessage());
        }
        setImageDrawable((android.graphics.drawable.Drawable) null);
    }

    public final void k() {
        try {
            try {
                androidx.vectordrawable.graphics.drawable.b.a aVar = this.c;
                sc.k kVar = this.b;
                if (aVar != null && kVar != null) {
                    kVar.unregisterAnimationCallback(aVar);
                }
            } catch (java.lang.Exception e2) {
                at.f.a.b("MHYFabricImageView", "clear WebP animation callback failed: " + e2.getMessage());
            }
        } finally {
            this.c = null;
            this.b = null;
        }
    }

    public final java.lang.String l(android.content.Context context, java.lang.String str) {
        return "file:///android_asset/rncache-split/" + str + "/res";
    }

    public final java.lang.String n(android.content.Context context, java.lang.String str) {
        return "file://" + context.getFilesDir() + "/rncache-split/" + str + "/res";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        try {
            if (this.d) {
                at.f.a.a("MHYFabricImageView", "Animatable already completed, skip onAttachedToWindow start");
                return;
            }
            android.graphics.drawable.Animatable animatable = this.a;
            if (animatable != null) {
                animatable.start();
                return;
            }
            java.lang.Object drawable = getDrawable();
            android.graphics.drawable.Animatable animatable2 = drawable instanceof android.graphics.drawable.Animatable ? (android.graphics.drawable.Animatable) drawable : null;
            if (animatable2 != null) {
                animatable2.start();
            }
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", "onAttachedToWindow error: " + e2.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        try {
            android.graphics.drawable.Animatable animatable = this.a;
            if (animatable != null) {
                animatable.stop();
            } else {
                java.lang.Object drawable = getDrawable();
                android.graphics.drawable.Animatable animatable2 = drawable instanceof android.graphics.drawable.Animatable ? (android.graphics.drawable.Animatable) drawable : null;
                if (animatable2 != null) {
                    animatable2.stop();
                }
            }
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", "onDetachedFromWindow error: " + e2.getMessage());
        }
        super/*android.view.View*/.onDetachedFromWindow();
    }

    public final java.lang.Integer p(com.facebook.react.bridge.ReadableMap readableMap) {
        java.lang.String string;
        try {
            java.lang.String strO = at.e.a.o(readableMap, "webp_loop_count", null);
            if (strO != null && (string = JA.P.b6(strO).toString()) != null) {
                java.lang.Integer numP1 = JA.J.p1(string);
                if (numP1 != null && numP1.intValue() > 0) {
                    return numP1;
                }
                at.f.a.b("MHYFabricImageView", "Invalid webp_loop_count=" + string + ", fallback to default");
            }
            return null;
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", "getWebpLoopCount exception: " + e2.getMessage());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(com.facebook.react.bridge.ReadableMap readableMap) {
        java.lang.Object objInvoke;
        j();
        java.lang.String strP = readableMap != null ? at.e.p(at.e.a, readableMap, "localPath", null, 2, null) : null;
        java.lang.String str = !(strP == null || strP.length() == 0) ? strP : null;
        java.lang.String strP2 = str == null ? readableMap != null ? at.e.p(at.e.a, readableMap, "uri", null, 2, null) : null : str;
        at.f fVar = at.f.a;
        fVar.a("MHYFabricImageView", "loadImage called, url=" + strP2 + ", localPath=" + str);
        if (strP2 == null || strP2.length() == 0) {
            t("Invalid source: URL is empty");
            return;
        }
        v("开始加载图片");
        at.e eVar = at.e.a;
        kotlin.jvm.internal.K.m(readableMap);
        boolean zC = eVar.c(readableMap, "load_origin_image", false);
        java.lang.Integer numP = p(readableMap);
        try {
            java.lang.String strP3 = at.e.p(eVar, readableMap, "metric_uuid", null, 2, null);
            java.lang.String str2 = strP3 == null ? "" : strP3;
            java.lang.String strP4 = at.e.p(eVar, readableMap, "metric_page", null, 2, null);
            java.lang.String str3 = strP4 == null ? "" : strP4;
            java.lang.String strP5 = at.e.p(eVar, readableMap, "metric_tag", null, 2, null);
            if (strP5 == null) {
                strP5 = "";
            }
            if (str != null) {
                objInvoke = s(str);
            } else {
                objInvoke = Xs.c.a.c().invoke(strP2, str3, strP5, str2);
                if (objInvoke == null) {
                    objInvoke = strP2;
                }
            }
            fVar.a("MHYFabricImageView", "loadImage url=" + strP2 + ", urlData=" + (objInvoke != null ? objInvoke.getClass().getName() : null) + ": " + objInvoke);
            android.widget.ImageView.ScaleType scaleType = getScaleType();
            int i = scaleType == null ? -1 : com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.e.a[scaleType.ordinal()];
            Dc.l uVar = i != 1 ? (i == 2 || i == 3) ? new Dc.u() : i != 4 ? new Dc.l() : new Dc.m() : new Dc.l();
            Mc.i iVarR = new Mc.i().t0(uVar).s0(sc.k.class, new sc.n(uVar)).r(vc.j.c);
            kotlin.jvm.internal.K.o(iVarR, "diskCacheStrategy(...)");
            Mc.i iVar = iVarR;
            com.bumptech.glide.m mVarC1 = com.bumptech.glide.c.E(getContext()).D(objInvoke).T0(iVar).c1(com.bumptech.glide.c.E(getContext()).E(strP2).T0(iVar));
            kotlin.jvm.internal.K.o(mVarC1, "error(...)");
            if (zC) {
                mVarC1.u0(Integer.MIN_VALUE);
            }
            kotlin.jvm.internal.K.m(mVarC1.S0(new com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.f(strP2, str2, this, numP)).l1(this));
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", "loadImage exception: " + e2.getMessage());
            t("加载图片时发生异常: " + e2.getMessage());
        }
    }

    public final void r(android.graphics.drawable.Animatable animatable, java.lang.String str, java.lang.Integer num) {
        k();
        this.a = animatable;
        int iIntValue = 0;
        this.d = false;
        if (animatable instanceof sc.k) {
            if (num != null) {
                try {
                    iIntValue = num.intValue();
                } catch (java.lang.Exception e2) {
                    at.f.a.b("MHYFabricImageView", "set WebP loopCount failed, url=" + str + ", error=" + e2.getMessage());
                    return;
                }
            }
            ((sc.k) animatable).s(iIntValue);
            this.b = (sc.k) animatable;
            com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.g gVar = new com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.g(str);
            this.c = gVar;
            kotlin.jvm.internal.K.m(gVar);
            ((sc.k) animatable).registerAnimationCallback(gVar);
            at.f.a.a("MHYFabricImageView", "WebP loopCount set for url=" + str + ", requestedLoopCount=" + num + ", targetLoopCount=" + iIntValue + ", intrinsicLoopCount=" + ((sc.k) animatable).i());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final java.lang.String s(java.lang.String str) {
        java.lang.String strL;
        java.lang.Object obj;
        try {
            if (JA.K.J2(str, "asset:/", false, 2, (java.lang.Object) null)) {
                return JA.K.D2(str, "asset:/", "file:///android_asset/", false, 4, (java.lang.Object) null);
            }
            if (JA.K.J2(str, "file://", false, 2, (java.lang.Object) null)) {
                return str;
            }
            java.lang.String str2 = JA.K.J2(str, K50.c.r, false, 2, (java.lang.Object) null) ? str : null;
            if (str2 == null) {
                return str;
            }
            java.util.Map<java.lang.String, java.lang.Object> appInfo = getAppInfo();
            java.lang.String string = (appInfo == null || (obj = appInfo.get("bundleName")) == null) ? null : obj.toString();
            if (string != null && string.length() != 0) {
                boolean zX = x(appInfo != null ? appInfo.get("isFromFile") : null);
                if (zX) {
                    android.content.Context context = getContext();
                    kotlin.jvm.internal.K.o(context, "getContext(...)");
                    strL = n(context, string);
                } else {
                    android.content.Context context2 = getContext();
                    kotlin.jvm.internal.K.o(context2, "getContext(...)");
                    strL = l(context2, string);
                }
                java.lang.String str3 = strL + str2;
                at.f.a.a("MHYFabricImageView", "resolveLocalPath path=" + str + ", bundleName=" + string + ", isFromFile=" + zX + ", resolvedPath=" + str3);
                return str3;
            }
            at.f.a.b("MHYFabricImageView", "resolveLocalPath missing bundleName, path=" + str);
            return str;
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", "resolveLocalPath exception, path=" + str + ", error=" + e2.getMessage());
            return str;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setImageResizeMode(@D60.m java.lang.String str) {
        android.widget.ImageView.ScaleType scaleType;
        if (str != null) {
            switch (str.hashCode()) {
                case -1881872635:
                    if (!str.equals("stretch")) {
                        scaleType = android.widget.ImageView.ScaleType.CENTER_CROP;
                        break;
                    } else {
                        scaleType = android.widget.ImageView.ScaleType.FIT_XY;
                        break;
                    }
                case -1364013995:
                    if (str.equals("center")) {
                        scaleType = android.widget.ImageView.ScaleType.CENTER_INSIDE;
                        break;
                    }
                    break;
                case 94852023:
                    if (str.equals("cover")) {
                        scaleType = android.widget.ImageView.ScaleType.CENTER_CROP;
                        break;
                    }
                    break;
                case 951526612:
                    if (str.equals("contain")) {
                        scaleType = android.widget.ImageView.ScaleType.FIT_CENTER;
                        break;
                    }
                    break;
            }
        }
        setScaleType(scaleType);
    }

    public final void setImageSource(@D60.m com.facebook.react.bridge.ReadableMap readableMap) {
        q(readableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(java.lang.String str) {
        com.facebook.react.bridge.ReactContext context = getContext();
        com.facebook.react.bridge.ReactContext reactContext = context instanceof com.facebook.react.bridge.ReactContext ? context : null;
        if (reactContext == null) {
            return;
        }
        try {
            com.facebook.react.uimanager.events.EventDispatcher eventDispatcherForReactTag = com.facebook.react.uimanager.UIManagerHelper.getEventDispatcherForReactTag(reactContext, getId());
            int surfaceId = com.facebook.react.uimanager.UIManagerHelper.getSurfaceId(reactContext);
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.b(surfaceId, getId(), str));
            }
            at.f.a.a("MHYFabricImageView", "Fabric 事件发送成功: onError");
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", " 发送 onError 事件失败: " + e2.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(java.lang.String str, java.lang.String str2) {
        com.facebook.react.bridge.ReactContext context = getContext();
        com.facebook.react.bridge.ReactContext reactContext = context instanceof com.facebook.react.bridge.ReactContext ? context : null;
        if (reactContext == null) {
            return;
        }
        try {
            com.facebook.react.uimanager.events.EventDispatcher eventDispatcherForReactTag = com.facebook.react.uimanager.UIManagerHelper.getEventDispatcherForReactTag(reactContext, getId());
            int surfaceId = com.facebook.react.uimanager.UIManagerHelper.getSurfaceId(reactContext);
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.c(surfaceId, getId(), str, str2));
            }
            at.f.a.a("MHYFabricImageView", "Fabric 事件发送成功: onLoad (cacheType: " + str + ")");
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", "onLoad 事件失败: " + e2.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(java.lang.String str) {
        com.facebook.react.bridge.ReactContext context = getContext();
        com.facebook.react.bridge.ReactContext reactContext = context instanceof com.facebook.react.bridge.ReactContext ? context : null;
        if (reactContext == null) {
            return;
        }
        try {
            com.facebook.react.uimanager.events.EventDispatcher eventDispatcherForReactTag = com.facebook.react.uimanager.UIManagerHelper.getEventDispatcherForReactTag(reactContext, getId());
            int surfaceId = com.facebook.react.uimanager.UIManagerHelper.getSurfaceId(reactContext);
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView.d(surfaceId, getId(), str));
            }
            at.f.a.a("MHYFabricImageView", "事件发送成功: onLoadStart");
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", "onLoadStart 事件失败: " + e2.getMessage());
        }
    }

    public final void w(java.lang.String str) {
        if (this.d) {
            at.f.a.a("MHYFabricImageView", "Animatable already completed, skip start for url=" + str);
            return;
        }
        try {
            android.graphics.drawable.Animatable animatable = this.a;
            if (animatable != null) {
                animatable.start();
            }
            at.f.a.a("MHYFabricImageView", "Animatable STARTED for url=" + str);
        } catch (java.lang.Exception e2) {
            at.f.a.b("MHYFabricImageView", "start animatable failed, url=" + str + ", error=" + e2.getMessage());
        }
    }

    public final boolean x(java.lang.Object obj) {
        return obj instanceof java.lang.Boolean ? ((java.lang.Boolean) obj).booleanValue() : obj instanceof java.lang.String ? JA.K.c2((java.lang.String) obj, "true", true) : (obj instanceof java.lang.Number) && ((java.lang.Number) obj).intValue() != 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public MHYFabricImageView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ MHYFabricImageView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public MHYFabricImageView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        setScaleType(android.widget.ImageView.ScaleType.CENTER_CROP);
    }
}
