package ws;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class w1 extends xs.AbstractC1873a {
    public static final int g = 8;

    @D60.l
    public final kotlin.Lazy e = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ws.v1
        public final java.lang.Object invoke() {
            return ws.w1.B();
        }
    });

    @D60.l
    public final java.lang.String[] f = {rs.C1539a.U};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ ws.w1.a[] $VALUES;

        @D60.l
        public static final ws.w1.a.C0182a Companion;
        private final int amplitude;
        private final long duration;
        public static final ws.w1.a WEAK = new ws.w1.a("WEAK", 0, 50, 70);
        public static final ws.w1.a MEDIUM = new ws.w1.a("MEDIUM", 1, 60, 128);
        public static final ws.w1.a STRONG = new ws.w1.a("STRONG", 2, 70, 200);

        @kotlin.jvm.internal.r0({"SMAP\nVibrateMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VibrateMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/VibrateMethodImpl$Strength$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
        /* renamed from: ws.w1$a$a, reason: collision with other inner class name */
        public static final class C0182a {
            public /* synthetic */ C0182a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @D60.l
            public final ws.w1.a a(@D60.l java.lang.String str) {
                ws.w1.a aVar;
                kotlin.jvm.internal.K.p(str, "string");
                ws.w1.a[] aVarArrValues = ws.w1.a.values();
                int length = aVarArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrValues[i];
                    java.lang.String lowerCase = aVar.name().toLowerCase(java.util.Locale.ROOT);
                    kotlin.jvm.internal.K.o(lowerCase, "toLowerCase(...)");
                    if (kotlin.jvm.internal.K.g(lowerCase, str)) {
                        break;
                    }
                    i++;
                }
                return aVar == null ? ws.w1.a.MEDIUM : aVar;
            }

            public C0182a() {
            }
        }

        private static final /* synthetic */ ws.w1.a[] $values() {
            return new ws.w1.a[]{WEAK, MEDIUM, STRONG};
        }

        static {
            ws.w1.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
            Companion = new ws.w1.a.C0182a(null);
        }

        private a(java.lang.String str, int i, long j, int i2) {
            this.duration = j;
            this.amplitude = i2;
        }

        @D60.l
        public static kotlin.enums.EnumEntries<ws.w1.a> getEntries() {
            return $ENTRIES;
        }

        public static ws.w1.a valueOf(java.lang.String str) {
            return (ws.w1.a) java.lang.Enum.valueOf(ws.w1.a.class, str);
        }

        public static ws.w1.a[] values() {
            return (ws.w1.a[]) $VALUES.clone();
        }

        public final int getAmplitude() {
            return this.amplitude;
        }

        public final long getDuration() {
            return this.duration;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 A(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(-1);
        jsCallbackBean.setMessage("fail to get vibrator");
        return Ky.N0.a;
    }

    public static final android.os.Vibrator B() {
        java.lang.Object systemService = Re.p.b().getSystemService("vibrator");
        if (systemService instanceof android.os.Vibrator) {
            return (android.os.Vibrator) systemService;
        }
        return null;
    }

    public static final Ky.N0 x(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.setMessage(Mt.f.b);
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 z(java.lang.Exception exc, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
        jsCallbackBean.setRetcode(-1);
        jsCallbackBean.setMessage(java.lang.String.valueOf(exc.getMessage()));
        return Ky.N0.a;
    }

    @D60.l
    public java.lang.String[] b() {
        return this.f;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        super.r(fVar, hVar, jSParams);
        android.os.Vibrator vibratorW = w();
        if (vibratorW == null) {
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.u1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.w1.A((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
            return;
        }
        ws.w1.a aVarA = ws.w1.a.Companion.a(jSParams.getOptPayload().getStrength());
        try {
            vibratorW.vibrate(android.os.VibrationEffect.createOneShot(aVarA.getDuration(), aVarA.getAmplitude()));
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.s1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.w1.x((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
        } catch (java.lang.Exception e) {
            xs.AbstractC1873a.i(this, fVar, jSParams, null, new kotlin.jvm.functions.Function1() { // from class: ws.t1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.w1.z(e, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
        }
    }

    public final android.os.Vibrator w() {
        return (android.os.Vibrator) this.e.getValue();
    }
}
