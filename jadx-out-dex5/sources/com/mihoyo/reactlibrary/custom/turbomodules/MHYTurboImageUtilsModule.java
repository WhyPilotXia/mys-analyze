package com.mihoyo.reactlibrary.custom.turbomodules;

@com.facebook.react.module.annotations.ReactModule(name = "MHYTurboImageUtils")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYTurboImageUtilsModule extends com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboImageUtilsSpec {

    @D60.l
    private final W00.T coroutineScope;

    @D60.l
    private final com.facebook.react.bridge.ReactApplicationContext reactContext;

    @Zy.f(c = "com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule$getDominantColor$1", f = "MHYTurboImageUtilsModule.kt", i = {}, l = {h30.i.i}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ com.facebook.react.bridge.Promise b;
        public final /* synthetic */ com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule c;
        public final /* synthetic */ java.lang.String d;

        @Zy.f(c = "com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule$getDominantColor$1$1", f = "MHYTurboImageUtilsModule.kt", i = {}, l = {h30.i.n}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule$a$a, reason: collision with other inner class name */
        public static final class C0115a extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
            public int a;
            public final /* synthetic */ com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule b;
            public final /* synthetic */ java.lang.String c;
            public final /* synthetic */ com.facebook.react.bridge.Promise d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0115a(com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule mHYTurboImageUtilsModule, java.lang.String str, com.facebook.react.bridge.Promise promise, Wy.f<? super com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule.a.C0115a> fVar) {
                super(2, fVar);
                this.b = mHYTurboImageUtilsModule;
                this.c = str;
                this.d = promise;
            }

            public static final Ky.N0 c(java.lang.String str, com.facebook.react.bridge.Promise promise, java.util.HashMap map) {
                at.d.a.f(str, map);
                at.f.a.a("MHYImageUtilsModules", "Cache not hit for URL: " + str + " result: " + map);
                at.h.a.m(promise, map);
                return Ky.N0.a;
            }

            public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
                return new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule.a.C0115a(this.b, this.c, this.d, fVar);
            }

            public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
                return create(t, fVar).invokeSuspend(Ky.N0.a);
            }

            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object objL = Yy.d.l();
                int i = this.a;
                if (i == 0) {
                    Ky.f0.n(obj);
                    at.d dVar = at.d.a;
                    android.content.Context applicationContext = this.b.reactContext.getApplicationContext();
                    kotlin.jvm.internal.K.o(applicationContext, "getApplicationContext(...)");
                    android.graphics.Bitmap bitmapE = dVar.e(applicationContext, this.c);
                    if (bitmapE == null) {
                        at.h.a.j(this.d, "Failed to load image from URL: " + this.c, 1004);
                        return Ky.N0.a;
                    }
                    final java.lang.String str = this.c;
                    final com.facebook.react.bridge.Promise promise = this.d;
                    int width = bitmapE.getWidth();
                    int height = bitmapE.getHeight();
                    kotlin.jvm.functions.Function1<? super java.util.HashMap<java.lang.String, java.lang.Object>, Ky.N0> function1 = new kotlin.jvm.functions.Function1() { // from class: Zs.d
                        public final java.lang.Object invoke(java.lang.Object obj2) {
                            return com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule.a.C0115a.c(str, promise, (java.util.HashMap) obj2);
                        }
                    };
                    this.a = 1;
                    if (dVar.c(bitmapE, 0, 0, width, height, function1, this) == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
                return Ky.N0.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.facebook.react.bridge.Promise promise, com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule mHYTurboImageUtilsModule, java.lang.String str, Wy.f<? super com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule.a> fVar) {
            super(2, fVar);
            this.b = promise;
            this.c = mHYTurboImageUtilsModule;
            this.d = str;
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule.a(this.b, this.c, this.d, fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object objL = Yy.d.l();
            int i = this.a;
            try {
                if (i == 0) {
                    Ky.f0.n(obj);
                    W00.N nC = W00.m0.c();
                    com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule.a.C0115a c0115a = new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule.a.C0115a(this.c, this.d, this.b, null);
                    this.a = 1;
                    if (W00.i.h(nC, c0115a, this) == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
            } catch (java.lang.Exception e) {
                at.h.a.k(this.b, e);
            }
            return Ky.N0.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MHYTurboImageUtilsModule(@D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.coroutineScope = W00.U.a(W00.r1.c((W00.Q0) null, 1, (java.lang.Object) null).E1(W00.m0.e()));
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboImageUtilsSpec
    public void getDominantColor(@D60.m com.facebook.react.bridge.ReadableMap readableMap, @D60.l com.facebook.react.bridge.Promise promise) {
        kotlin.jvm.internal.K.p(promise, "promise");
        java.lang.String strO = readableMap != null ? at.e.a.o(readableMap, "url", "") : null;
        if (strO == null || strO.length() == 0) {
            at.h.a.j(promise, "URL is required", 1002);
            return;
        }
        java.util.HashMap<java.lang.String, java.lang.Object> mapB = at.d.a.b(strO);
        if (mapB == null) {
            W00.i.e(this.coroutineScope, (Wy.j) null, (W00.V) null, new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboImageUtilsModule.a(promise, this, strO, null), 3, (java.lang.Object) null);
            return;
        }
        at.f.a.a("MHYImageUtilsModules", "Cache hit for URL: " + strO + " cache: " + mapB);
        at.h.a.m(promise, mapB);
    }
}
