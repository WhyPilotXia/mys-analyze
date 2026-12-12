package Zs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g extends com.facebook.react.BaseReactPackage {

    @D60.l
    public static final Zs.g.a a = new Zs.g.a(null);

    @D60.l
    public static final java.lang.String b = "MHYTurboModulesPackage";

    @D60.l
    public static final java.lang.String c = "MHYTurboMmkv";

    @D60.l
    public static final java.lang.String d = "MHYTurboEventEmitter";

    @D60.l
    public static final java.lang.String e = "MHYTurboReactLoad";

    @D60.l
    public static final java.lang.String f = "MHYTurboAppInfo";

    @D60.l
    public static final java.lang.String g = "MHYTurboImageUtils";

    @D60.l
    public static final java.lang.String h = "MHYTurboCommonUi";

    @D60.l
    public static final java.lang.String i = "MHYTurboCookies";

    @D60.l
    public static final java.lang.String j = "MHYTurboVolumeManager";

    @D60.l
    public static final java.lang.String k = "MHYFabricImageView";

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public g() {
        at.f.a.a(b, "=== MHYTurboModulesPackage 初始化 ===");
    }

    public static final java.lang.CharSequence c(com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageViewManager mHYFabricImageViewManager) {
        kotlin.jvm.internal.K.p(mHYFabricImageViewManager, "it");
        java.lang.String simpleName = mHYFabricImageViewManager.getClass().getSimpleName();
        kotlin.jvm.internal.K.o(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.Map d() {
        java.lang.String name = com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboMmkvModule.class.getName();
        kotlin.jvm.internal.K.o(name, "getName(...)");
        Ky.V vA = Ky.r0.a("MHYTurboMmkv", new com.facebook.react.module.model.ReactModuleInfo("MHYTurboMmkv", name, false, false, false, true));
        java.lang.String name2 = com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageViewManager.class.getName();
        kotlin.jvm.internal.K.o(name2, "getName(...)");
        Ky.V vA2 = Ky.r0.a("MHYFabricImageView", new com.facebook.react.module.model.ReactModuleInfo("MHYFabricImageView", name2, false, false, false, true));
        java.lang.String name3 = com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule.class.getName();
        kotlin.jvm.internal.K.o(name3, "getName(...)");
        Ky.V vA3 = Ky.r0.a("MHYTurboEventEmitter", new com.facebook.react.module.model.ReactModuleInfo("MHYTurboEventEmitter", name3, false, false, false, true));
        java.lang.String name4 = com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboReactLoadModule.class.getName();
        kotlin.jvm.internal.K.o(name4, "getName(...)");
        Ky.V vA4 = Ky.r0.a("MHYTurboReactLoad", new com.facebook.react.module.model.ReactModuleInfo("MHYTurboReactLoad", name4, false, false, false, true));
        java.lang.String name5 = com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboAppInfoModule.class.getName();
        kotlin.jvm.internal.K.o(name5, "getName(...)");
        Ky.V vA5 = Ky.r0.a("MHYTurboAppInfo", new com.facebook.react.module.model.ReactModuleInfo("MHYTurboAppInfo", name5, false, false, false, true));
        java.lang.String name6 = com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule.class.getName();
        kotlin.jvm.internal.K.o(name6, "getName(...)");
        Ky.V vA6 = Ky.r0.a("MHYTurboImageUtils", new com.facebook.react.module.model.ReactModuleInfo("MHYTurboImageUtils", name6, false, false, false, true));
        java.lang.String name7 = com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboCommonUIModule.class.getName();
        kotlin.jvm.internal.K.o(name7, "getName(...)");
        Ky.V vA7 = Ky.r0.a("MHYTurboCommonUi", new com.facebook.react.module.model.ReactModuleInfo("MHYTurboCommonUi", name7, false, false, false, true));
        java.lang.String name8 = com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboCookieModule.class.getName();
        kotlin.jvm.internal.K.o(name8, "getName(...)");
        Ky.V vA8 = Ky.r0.a("MHYTurboCookies", new com.facebook.react.module.model.ReactModuleInfo("MHYTurboCookies", name8, false, false, false, true));
        java.lang.String name9 = com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboVolumeModule.class.getName();
        kotlin.jvm.internal.K.o(name9, "getName(...)");
        java.util.Map mapW = Ny.o0.W(new Ky.V[]{vA, vA2, vA3, vA4, vA5, vA6, vA7, vA8, Ky.r0.a("MHYTurboVolumeManager", new com.facebook.react.module.model.ReactModuleInfo("MHYTurboVolumeManager", name9, false, false, false, true))});
        at.f.a.a(b, "注册模块数量: " + mapW.size() + Ny.S.p3(mapW.keySet(), org.slf4j.helpers.c.f, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null));
        return mapW;
    }

    @D60.l
    public java.util.List<com.facebook.react.uimanager.ViewManager<?, ?>> createViewManagers(@D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        java.util.List<com.facebook.react.uimanager.ViewManager<?, ?>> listK = Ny.G.k(new com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageViewManager());
        at.f.a.a(b, "创建 ViewManagers 共 " + listK.size() + " 个:" + Ny.S.p3(listK, org.slf4j.helpers.c.f, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: Zs.e
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Zs.g.c((com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageViewManager) obj);
            }
        }, 30, (java.lang.Object) null));
        return listK;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @D60.m
    public com.facebook.react.bridge.NativeModule getModule(@D60.l java.lang.String str, @D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        kotlin.jvm.internal.K.p(str, "name");
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        at.f fVar = at.f.a;
        fVar.a(b, "请求模块: " + str);
        switch (str.hashCode()) {
            case -1660700603:
                if (str.equals("MHYTurboReactLoad")) {
                    fVar.a(b, "创建 MHYTurboReactLoadModule");
                    return new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboReactLoadModule(reactApplicationContext);
                }
                break;
            case -914144554:
                if (str.equals("MHYTurboImageUtils")) {
                    fVar.a(b, "创建 MHYTurboImageUtilsModule");
                    return new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule(reactApplicationContext);
                }
                break;
            case -718854225:
                if (str.equals("MHYTurboAppInfo")) {
                    fVar.a(b, "创建 MHYTurboAppInfoModule");
                    return new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboAppInfoModule(reactApplicationContext);
                }
                break;
            case -352744067:
                if (str.equals("MHYFabricImageView")) {
                    fVar.a(b, "创建 MHYFabricImageViewManager 模块实例");
                    return new com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageViewManager();
                }
                break;
            case 770054708:
                if (str.equals("MHYTurboEventEmitter")) {
                    fVar.a(b, "创建 MHYTurboEventEmitterModule");
                    return new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboEventEmitterModule(reactApplicationContext, at.g.a.a());
                }
                break;
            case 863194227:
                if (str.equals("MHYTurboVolumeManager")) {
                    fVar.a(b, "创建 MHYTurboVolumeManagerModule");
                    return new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboVolumeModule(reactApplicationContext);
                }
                break;
            case 1027608527:
                if (str.equals("MHYTurboCookies")) {
                    fVar.a(b, "创建 MHYTurboCookiesModule");
                    return new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboCookieModule(reactApplicationContext);
                }
                break;
            case 1735868575:
                if (str.equals("MHYTurboCommonUi")) {
                    fVar.a(b, "创建 MHYTurboCommonUiModule");
                    return new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboCommonUIModule(reactApplicationContext);
                }
                break;
            case 2057924043:
                if (str.equals("MHYTurboMmkv")) {
                    fVar.a(b, "创建 MHYTurboMmkvModule");
                    return new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboMmkvModule(reactApplicationContext);
                }
                break;
        }
        fVar.a(b, "未知模块: " + str);
        return null;
    }

    @D60.l
    public com.facebook.react.module.model.ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new com.facebook.react.module.model.ReactModuleInfoProvider() { // from class: Zs.f
            public final java.util.Map getReactModuleInfos() {
                return Zs.g.d();
            }
        };
    }
}
