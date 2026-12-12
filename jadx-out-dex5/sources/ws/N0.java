package ws;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nShowAlertDialogMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShowAlertDialogMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/ShowAlertDialogMethodImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,205:1\n13472#2,2:206\n*S KotlinDebug\n*F\n+ 1 ShowAlertDialogMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/ShowAlertDialogMethodImpl\n*L\n117#1:206,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class N0 extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.J};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ ws.N0.a[] $VALUES;

        @D60.l
        private final java.lang.String value;
        public static final ws.N0.a NONE = new ws.N0.a("NONE", 0, "");
        public static final ws.N0.a PRIMARY = new ws.N0.a("PRIMARY", 1, "primary");
        public static final ws.N0.a SECONDARY = new ws.N0.a("SECONDARY", 2, "secondary");
        public static final ws.N0.a CANCEL = new ws.N0.a("CANCEL", 3, Mt.f.d);

        private static final /* synthetic */ ws.N0.a[] $values() {
            return new ws.N0.a[]{NONE, PRIMARY, SECONDARY, CANCEL};
        }

        static {
            ws.N0.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
        }

        private a(java.lang.String str, int i, java.lang.String str2) {
            this.value = str2;
        }

        @D60.l
        public static kotlin.enums.EnumEntries<ws.N0.a> getEntries() {
            return $ENTRIES;
        }

        public static ws.N0.a valueOf(java.lang.String str) {
            return (ws.N0.a) java.lang.Enum.valueOf(ws.N0.a.class, str);
        }

        public static ws.N0.a[] values() {
            return (ws.N0.a[]) $VALUES.clone();
        }

        @D60.l
        public final java.lang.String getValue() {
            return this.value;
        }
    }

    public static final class b extends Ve.q {

        @D60.l
        public ws.N0.a A;

        @D60.l
        public ws.N0.a B;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[ws.N0.a.values().length];
                try {
                    iArr[ws.N0.a.PRIMARY.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[ws.N0.a.SECONDARY.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr[ws.N0.a.CANCEL.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                try {
                    iArr[ws.N0.a.NONE.ordinal()] = 4;
                } catch (java.lang.NoSuchFieldError unused4) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@D60.l androidx.appcompat.app.AppCompatActivity appCompatActivity) {
            super(appCompatActivity);
            kotlin.jvm.internal.K.p(appCompatActivity, "activity");
            this.A = ws.N0.a.CANCEL;
            this.B = ws.N0.a.PRIMARY;
        }

        public final void C0(@D60.l java.lang.String str, @D60.l ws.N0.a aVar) {
            kotlin.jvm.internal.K.p(str, "text");
            kotlin.jvm.internal.K.p(aVar, "style");
            W(str);
            this.B = aVar;
        }

        public void onAttachedToWindow() throws Ky.J {
            android.widget.TextView textViewW0;
            super.onAttachedToWindow();
            x0(v0(), t(), this.A);
            x0(w0(), v(), this.B);
            ws.N0.a aVar = this.A;
            ws.N0.a aVar2 = ws.N0.a.NONE;
            if (aVar != aVar2 && this.B != aVar2) {
                android.widget.TextView textViewV0 = v0();
                if (textViewV0 != null) {
                    textViewV0.setBackgroundResource(zi.b.h.H0);
                }
                android.widget.TextView textViewW02 = w0();
                if (textViewW02 != null) {
                    textViewW02.setBackgroundResource(zi.b.h.J0);
                }
                android.view.View viewU0 = u0();
                if (viewU0 != null) {
                    Re.P.C0(viewU0);
                    return;
                }
                return;
            }
            android.view.View viewU02 = u0();
            if (viewU02 != null) {
                Re.P.h0(viewU02);
            }
            if (this.A != aVar2) {
                android.widget.TextView textViewV02 = v0();
                if (textViewV02 != null) {
                    textViewV02.setBackgroundResource(zi.b.h.F0);
                    return;
                }
                return;
            }
            if (this.B == aVar2 || (textViewW0 = w0()) == null) {
                return;
            }
            textViewW0.setBackgroundResource(zi.b.h.F0);
        }

        public final android.view.View u0() {
            return findViewById(zi.b.j.d4);
        }

        public final android.widget.TextView v0() {
            return (android.widget.TextView) findViewById(zi.b.j.p2);
        }

        public final android.widget.TextView w0() {
            return (android.widget.TextView) findViewById(zi.b.j.m3);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
        /* JADX WARN: Multi-variable type inference failed */
        public final void x0(android.widget.TextView textView, java.lang.String str, ws.N0.a aVar) throws Ky.J {
            if (textView == null) {
                return;
            }
            if (aVar == ws.N0.a.NONE) {
                Re.P.h0(textView);
                return;
            }
            Re.P.C0(textView);
            textView.setText(str);
            int i = ws.N0.b.a.a[aVar.ordinal()];
            if (i == 1) {
                textView.setTextColor(getContext().getColorStateList(zi.b.f.Xi));
            } else if (i == 2 || i == 3) {
                textView.setTextColor(getContext().getColorStateList(zi.b.f.tm));
            } else if (i != 4) {
                throw new Ky.J();
            }
        }

        public final void z0(@D60.l java.lang.String str, @D60.l ws.N0.a aVar) {
            kotlin.jvm.internal.K.p(str, "text");
            kotlin.jvm.internal.K.p(aVar, "style");
            Q(str);
            this.A = aVar;
        }
    }

    public static final Ky.N0 A(kotlin.jvm.internal.k0.f fVar, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().put("buttonIndex", java.lang.Integer.valueOf(fVar.a));
        return Ky.N0.a;
    }

    public static final Ky.N0 B(ws.N0 n0, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, final kotlin.jvm.internal.k0.f fVar2) {
        xs.AbstractC1873a.i(n0, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.I0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.N0.C(fVar2, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
            }
        }, 4, null);
        return Ky.N0.a;
    }

    public static final Ky.N0 C(kotlin.jvm.internal.k0.f fVar, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().put("buttonIndex", java.lang.Integer.valueOf(fVar.a));
        return Ky.N0.a;
    }

    public static final void x(androidx.appcompat.app.AppCompatActivity appCompatActivity, com.mihoyo.hyperion.web2.bean.Payload payload, final ws.N0 n0, final yu.f fVar, final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        ws.N0.b bVar = new ws.N0.b(appCompatActivity);
        bVar.i0(JA.P.O3(payload.getTitle()) ? "提示" : payload.getTitle());
        bVar.t0(payload.getMessage());
        final kotlin.jvm.internal.k0.f fVar2 = new kotlin.jvm.internal.k0.f();
        fVar2.a = -1;
        final kotlin.jvm.internal.k0.f fVar3 = new kotlin.jvm.internal.k0.f();
        fVar3.a = -1;
        if (payload.getButtons().isEmpty()) {
            bVar.z0("", ws.N0.a.NONE);
            bVar.C0(com.mihoyo.platform.account.sdk.constant.Tips.CONFIRM, ws.N0.a.SECONDARY);
            fVar3.a = 0;
        } else if (payload.getButtons().size() == 1) {
            bVar.z0("", ws.N0.a.NONE);
            bVar.C0(payload.getButtons().get(0).getTitle(), n0.D(payload.getButtons().get(0).getStyle()));
            fVar3.a = 0;
        } else if (payload.getButtons().size() > 1) {
            ws.N0.a aVarD = n0.D(payload.getButtons().get(0).getStyle());
            ws.N0.a aVarD2 = n0.D(payload.getButtons().get(1).getStyle());
            java.lang.String title = payload.getButtons().get(0).getTitle();
            java.lang.String title2 = payload.getButtons().get(1).getTitle();
            if (aVarD2 == ws.N0.a.CANCEL) {
                bVar.z0(title2, aVarD2);
                bVar.C0(title, aVarD);
                fVar2.a = 1;
                fVar3.a = 0;
            } else {
                bVar.z0(title, aVarD);
                bVar.C0(title2, aVarD2);
                fVar2.a = 0;
                fVar3.a = 1;
            }
        }
        bVar.a0(new kotlin.jvm.functions.Function0() { // from class: ws.K0
            public final java.lang.Object invoke() {
                return ws.N0.z(this.a, fVar, jSParams, fVar2);
            }
        });
        bVar.e0(new kotlin.jvm.functions.Function0() { // from class: ws.L0
            public final java.lang.Object invoke() {
                return ws.N0.B(this.a, fVar, jSParams, fVar3);
            }
        });
        bVar.show();
    }

    public static final Ky.N0 z(ws.N0 n0, yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams, final kotlin.jvm.internal.k0.f fVar2) {
        xs.AbstractC1873a.i(n0, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.M0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.N0.A(fVar2, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
            }
        }, 4, null);
        return Ky.N0.a;
    }

    public final ws.N0.a D(java.lang.String str) {
        if (str != null) {
            java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.K.o(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                for (ws.N0.a aVar : ws.N0.a.values()) {
                    if (kotlin.jvm.internal.K.g(aVar.getValue(), lowerCase)) {
                        return aVar;
                    }
                }
                return ws.N0.a.SECONDARY;
            }
        }
        return ws.N0.a.SECONDARY;
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l final yu.f fVar, @D60.l yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        androidx.appcompat.app.AppCompatActivity appCompatActivityHostActivity = hVar.hostActivity();
        androidx.appcompat.app.AppCompatActivity appCompatActivity = appCompatActivityHostActivity instanceof androidx.appcompat.app.AppCompatActivity ? appCompatActivityHostActivity : null;
        if (appCompatActivity == null) {
            return;
        }
        final com.mihoyo.hyperion.web2.bean.Payload optPayload = jSParams.getOptPayload();
        final androidx.appcompat.app.AppCompatActivity appCompatActivity2 = appCompatActivity;
        appCompatActivity.runOnUiThread(new java.lang.Runnable() { // from class: ws.J0
            @Override // java.lang.Runnable
            public final void run() {
                ws.N0.x(appCompatActivity2, optPayload, this, fVar, jSParams);
            }
        });
    }
}
