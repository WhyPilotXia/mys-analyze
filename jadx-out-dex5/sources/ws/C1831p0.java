package ws;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPermissionMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/PermissionMethodImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
/* renamed from: ws.p0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1831p0 extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.K};

    /* renamed from: ws.p0$a */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Re.y0.a.values().length];
            try {
                iArr[Re.y0.a.Storage.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[Re.y0.a.Camera.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[Re.y0.a.StorageAndCamera.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nPermissionMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/PermissionMethodImpl$invoke$4$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
    /* renamed from: ws.p0$b */
    public static final class b implements androidx.lifecycle.J {
        public boolean a = true;
        public final /* synthetic */ androidx.appcompat.app.AppCompatActivity b;
        public final /* synthetic */ ws.C1831p0 c;
        public final /* synthetic */ yu.f d;
        public final /* synthetic */ com.mihoyo.hyperion.web2.bean.JSParams e;
        public final /* synthetic */ kotlin.jvm.internal.k0.h<Re.y0.a> f;
        public final /* synthetic */ yu.h g;

        public b(androidx.appcompat.app.AppCompatActivity appCompatActivity, ws.C1831p0 c1831p0, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, kotlin.jvm.internal.k0.h<Re.y0.a> hVar, yu.h hVar2) {
            this.b = appCompatActivity;
            this.c = c1831p0;
            this.d = fVar;
            this.e = jSParams;
            this.f = hVar;
            this.g = hVar2;
        }

        public static final Ky.N0 c(ws.C1831p0 c1831p0, yu.h hVar, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.setRetcode(0);
            jsCallbackBean.getData().put("photoLibrary", new com.mihoyo.hyperion.web2.bean.JsPermissionCallbackBean(c1831p0.z(hVar, "android.permission.WRITE_EXTERNAL_STORAGE")));
            jsCallbackBean.getData().put("camera", new com.mihoyo.hyperion.web2.bean.JsPermissionCallbackBean(c1831p0.z(hVar, "android.permission.CAMERA")));
            return Ky.N0.a;
        }

        public final boolean b() {
            return this.a;
        }

        public final void d(boolean z) {
            this.a = z;
        }

        @androidx.lifecycle.a0(androidx.lifecycle.z.a.ON_RESUME)
        public final void onResume() {
            boolean z = false;
            if (this.a) {
                this.a = false;
                return;
            }
            this.b.getLifecycle().g(this);
            final ws.C1831p0 c1831p0 = this.c;
            yu.f fVar = this.d;
            com.mihoyo.hyperion.web2.bean.JSParams jSParams = this.e;
            final yu.h hVar = this.g;
            xs.AbstractC1873a.i(c1831p0, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.q0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1831p0.b.c(c1831p0, hVar, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
            java.lang.Object obj = this.f.a;
            Re.y0.a aVar = Re.y0.a.Camera;
            boolean z2 = (obj == aVar || this.c.z(this.g, "android.permission.WRITE_EXTERNAL_STORAGE") || this.c.G(this.g, "android.permission.WRITE_EXTERNAL_STORAGE")) ? false : true;
            java.lang.Object obj2 = this.f.a;
            Re.y0.a aVar2 = Re.y0.a.Storage;
            if (obj2 != aVar2 && !this.c.z(this.g, "android.permission.CAMERA") && !this.c.G(this.g, "android.permission.CAMERA")) {
                z = true;
            }
            if (z && z2) {
                aVar = Re.y0.a.StorageAndCamera;
            } else if (!z) {
                aVar = z2 ? aVar2 : null;
            }
            if (aVar != null) {
                Re.y0.J(new Re.y0(this.b, 0L, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null), aVar, (kotlin.jvm.functions.Function0) null, 2, (java.lang.Object) null);
            }
        }
    }

    public static final Ky.N0 A(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().put("photoLibrary", new com.mihoyo.hyperion.web2.bean.JsPermissionCallbackBean(true));
        return Ky.N0.a;
    }

    public static final Ky.N0 B(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().put("camera", new com.mihoyo.hyperion.web2.bean.JsPermissionCallbackBean(true));
        return Ky.N0.a;
    }

    public static final Ky.N0 C(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().put("photoLibrary", new com.mihoyo.hyperion.web2.bean.JsPermissionCallbackBean(true));
        jsCallbackBean.getData().put("camera", new com.mihoyo.hyperion.web2.bean.JsPermissionCallbackBean(true));
        return Ky.N0.a;
    }

    public static final Ky.N0 D(androidx.appcompat.app.AppCompatActivity appCompatActivity, kotlin.jvm.internal.k0.h hVar, ws.C1831p0 c1831p0, yu.h hVar2, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(strArr, "it");
        appCompatActivity.getLifecycle().c(new ws.C1831p0.b(appCompatActivity, c1831p0, fVar, jSParams, hVar, hVar2));
        if (hVar.a == Re.y0.a.Storage) {
            F(c1831p0, hVar2, new java.lang.String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0, 2, null);
        }
        if (hVar.a == Re.y0.a.Camera) {
            F(c1831p0, hVar2, new java.lang.String[]{"android.permission.CAMERA"}, 0, 2, null);
        }
        if (hVar.a == Re.y0.a.StorageAndCamera) {
            F(c1831p0, hVar2, new java.lang.String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0, 2, null);
        }
        return Ky.N0.a;
    }

    public static /* synthetic */ void F(ws.C1831p0 c1831p0, yu.h hVar, java.lang.String[] strArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        c1831p0.E(hVar, strArr, i);
    }

    public final void E(yu.h hVar, java.lang.String[] strArr, int i) {
        android.app.Activity activityHostActivity = hVar.hostActivity();
        if (activityHostActivity != null) {
            Re.A0.e(activityHostActivity, (java.lang.String[]) java.util.Arrays.copyOf(strArr, strArr.length), i);
        }
    }

    public final boolean G(yu.h hVar, java.lang.String str) {
        android.app.Activity activityHostActivity = hVar.hostActivity();
        if (activityHostActivity != null) {
            return activityHostActivity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    @Override // xs.AbstractC1873a
    public void r(@D60.l final yu.f fVar, @D60.l final yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) throws Ky.J {
        java.lang.Object next;
        java.lang.Object next2;
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        java.util.ArrayList<java.lang.String> permissionList = jSParams.getOptPayload().getPermissionList();
        if (permissionList.isEmpty()) {
            return;
        }
        final kotlin.jvm.internal.k0.h hVar2 = new kotlin.jvm.internal.k0.h();
        hVar2.a = Re.y0.a.StorageAndCamera;
        if (permissionList.size() == 1) {
            hVar2.a = kotlin.jvm.internal.K.g(Ny.S.E2(permissionList), "photoLibrary") ? Re.y0.a.Storage : Re.y0.a.Camera;
        } else if (permissionList.size() == 2) {
            java.util.Iterator<T> it = permissionList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.K.g((java.lang.String) next, "photoLibrary")) {
                        break;
                    }
                }
            }
            boolean z = next != null;
            java.util.Iterator<T> it2 = permissionList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it2.next();
                    if (kotlin.jvm.internal.K.g((java.lang.String) next2, "camera")) {
                        break;
                    }
                }
            }
            if (next2 != null) {
                hVar2.a = z ? Re.y0.a.StorageAndCamera : Re.y0.a.Camera;
            } else if (z) {
                hVar2.a = Re.y0.a.Storage;
            }
        }
        boolean z2 = z(hVar, "android.permission.WRITE_EXTERNAL_STORAGE");
        boolean z3 = z(hVar, "android.permission.CAMERA");
        int i = ws.C1831p0.a.a[((Re.y0.a) hVar2.a).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new Ky.J();
                }
                if (z2 && z3) {
                    xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.n0
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return ws.C1831p0.C((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                        }
                    }, 4, null);
                    return;
                }
            } else if (z3) {
                xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.m0
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return ws.C1831p0.B((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                    }
                }, 4, null);
                return;
            }
        } else if (z2) {
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.l0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1831p0.A((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
            return;
        }
        androidx.appcompat.app.AppCompatActivity appCompatActivityHostActivity = hVar.hostActivity();
        final androidx.appcompat.app.AppCompatActivity appCompatActivity = appCompatActivityHostActivity instanceof androidx.appcompat.app.AppCompatActivity ? appCompatActivityHostActivity : null;
        if (appCompatActivity == null) {
            return;
        }
        new Re.y0(appCompatActivity, 0L, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null).M((Re.y0.a) hVar2.a, new kotlin.jvm.functions.Function1() { // from class: ws.o0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.C1831p0.D(appCompatActivity, hVar2, this, hVar, fVar, jSParams, (java.lang.String[]) obj);
            }
        });
    }

    public final boolean z(yu.h hVar, java.lang.String str) {
        android.app.Activity activityHostActivity = hVar.hostActivity();
        if (activityHostActivity != null) {
            return Re.A0.b(activityHostActivity, str);
        }
        return false;
    }
}
