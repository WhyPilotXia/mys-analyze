package Zr;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVideoSpUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoSpUtils.kt\ncom/mihoyo/hyperion/video/util/VideoSpUtils\n+ 2 GsonExtensions.kt\ncom/mihoyo/commlib/net/converter/GsonExtensionsKt\n*L\n1#1,140:1\n64#2:141\n*S KotlinDebug\n*F\n+ 1 VideoSpUtils.kt\ncom/mihoyo/hyperion/video/util/VideoSpUtils\n*L\n117#1:141\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i {
    public static final int c = 604800000;

    @D60.l
    public static final java.lang.String d = "video_record_map";

    @D60.l
    public static final java.lang.String e = "auto_play_config";

    @D60.l
    public static final java.lang.String f = "hardware_codec";

    @D60.l
    public static final java.lang.String g = "KEY_CURRENT_RESOLUTION";

    @D60.l
    public static final java.lang.String h = "KEY_NEED_SHOW_GESTURE_GUIDE";

    @D60.l
    public static final Zr.i a = new Zr.i();

    @D60.l
    public static final android.content.SharedPreferences b = com.mihoyo.commlib.utils.SPUtils.INSTANCE.getInstance(com.mihoyo.commlib.utils.SPUtils.a.SP_TABLE_VIDEO);
    public static final int i = 8;

    @x0.v(parameters = 1)
    public static final class a {
        public static final int d = 0;

        @D60.l
        public final java.lang.String a;

        @D60.l
        public final java.lang.String b;
        public final long c;

        public a() {
            this(null, null, 0L, 7, null);
        }

        public static /* synthetic */ Zr.i.a e(Zr.i.a aVar, java.lang.String str, java.lang.String str2, long j, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = aVar.a;
            }
            if ((i & 2) != 0) {
                str2 = aVar.b;
            }
            if ((i & 4) != 0) {
                j = aVar.c;
            }
            return aVar.d(str, str2, j);
        }

        @D60.l
        public final java.lang.String a() {
            return this.a;
        }

        @D60.l
        public final java.lang.String b() {
            return this.b;
        }

        public final long c() {
            return this.c;
        }

        @D60.l
        public final Zr.i.a d(@D60.l java.lang.String str, @D60.l java.lang.String str2, long j) {
            kotlin.jvm.internal.K.p(str, "videoId");
            kotlin.jvm.internal.K.p(str2, "path");
            return new Zr.i.a(str, str2, j);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Zr.i.a)) {
                return false;
            }
            Zr.i.a aVar = (Zr.i.a) obj;
            return kotlin.jvm.internal.K.g(this.a, aVar.a) && kotlin.jvm.internal.K.g(this.b, aVar.b) && this.c == aVar.c;
        }

        @D60.l
        public final java.lang.String f() {
            return this.b;
        }

        public final long g() {
            return this.c;
        }

        @D60.l
        public final java.lang.String h() {
            return this.a;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + java.lang.Long.hashCode(this.c);
        }

        @D60.l
        public java.lang.String toString() {
            return "LocalVideoRecord(videoId=" + this.a + ", path=" + this.b + ", timestamp=" + this.c + ")";
        }

        public a(@D60.l java.lang.String str, @D60.l java.lang.String str2, long j) {
            kotlin.jvm.internal.K.p(str, "videoId");
            kotlin.jvm.internal.K.p(str2, "path");
            this.a = str;
            this.b = str2;
            this.c = j;
        }

        public /* synthetic */ a(java.lang.String str, java.lang.String str2, long j, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? 0L : j);
        }
    }

    public static final class b extends com.google.gson.reflect.TypeToken<java.util.HashMap<java.lang.String, Zr.i.a>> {
    }

    public final void a() {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        java.util.Iterator<java.util.Map.Entry<java.lang.String, Zr.i.a>> it = d().entrySet().iterator();
        while (it.hasNext()) {
            if (jCurrentTimeMillis - it.next().getValue().g() > v60.Z.e) {
                it.remove();
            }
        }
    }

    @D60.l
    public final Zr.d b() {
        int i2 = b.getInt(e, 1);
        return i2 != 0 ? i2 != 2 ? Zr.d.WIFI_ONLY : Zr.d.ALL : Zr.d.NONE;
    }

    public final int c() {
        return b.getInt(e, 1);
    }

    public final java.util.Map<java.lang.String, Zr.i.a> d() {
        java.lang.String string = b.getString(d, "");
        if (string == null || JA.P.O3(string)) {
            return new java.util.LinkedHashMap();
        }
        java.util.HashMap map = (java.util.HashMap) Me.e.b().fromJson(string, new Zr.i.b().getType());
        return map != null ? map : new java.util.LinkedHashMap();
    }

    @D60.l
    public final java.lang.String e() {
        return Re.E0.q(b, g, (java.lang.String) null, 2, (java.lang.Object) null);
    }

    @D60.l
    public final java.lang.String f(@D60.l java.lang.String str) {
        java.lang.String strF;
        kotlin.jvm.internal.K.p(str, "videoId");
        Zr.i.a orDefault = d().getOrDefault(str, null);
        return (orDefault == null || (strF = orDefault.f()) == null) ? "" : strF;
    }

    public final void g() {
        Re.E0.z(b, h, false);
    }

    public final boolean h() {
        return b.getBoolean(h, true);
    }

    public final void i(int i2) {
        Re.E0.u(b, e, i2);
        com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new Zr.e());
    }

    public final void j(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "resolution");
        Re.E0.w(b, g, str);
    }

    public final void k(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "videoId");
        kotlin.jvm.internal.K.p(str2, "path");
        java.util.Map<java.lang.String, Zr.i.a> mapD = d();
        mapD.put(str, new Zr.i.a(str, str2, java.lang.System.currentTimeMillis()));
        android.content.SharedPreferences sharedPreferences = b;
        java.lang.String json = Me.e.b().toJson(mapD);
        kotlin.jvm.internal.K.o(json, "toJson(...)");
        Re.E0.w(sharedPreferences, d, json);
        a();
    }

    public final void l(boolean z) {
        Re.E0.z(b, f, z);
    }

    public final boolean m() {
        return b.getBoolean(f, true);
    }
}
