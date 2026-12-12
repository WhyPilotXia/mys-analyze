package Bt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c {

    @D60.l
    public static final Bt.c.a c = new Bt.c.a(null);

    @D60.l
    public static final java.lang.String d = "__FLAG_MISS__";

    @D60.l
    public final java.lang.Object a = new java.lang.Object();

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.String> b = new java.util.HashMap<>();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @D60.m
    public final java.lang.String a(@D60.l java.lang.String str) {
        java.lang.String str2;
        kotlin.jvm.internal.K.p(str, "key");
        synchronized (this.a) {
            str2 = this.b.get(str);
        }
        return str2;
    }

    @D60.l
    public final java.util.Map<java.lang.String, java.lang.String> b() {
        java.util.Map<java.lang.String, java.lang.String> mapF0;
        synchronized (this.a) {
            mapF0 = Ny.o0.F0(this.b);
        }
        return mapF0;
    }

    @D60.l
    public final java.lang.String c(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        java.lang.String str3;
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "value");
        synchronized (this.a) {
            try {
                if (!this.b.containsKey(str)) {
                    this.b.put(str, str2);
                }
                java.lang.String str4 = this.b.get(str);
                kotlin.jvm.internal.K.m(str4);
                str3 = str4;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return str3;
    }

    @D60.m
    public final java.lang.String d(@D60.l java.lang.String str) {
        java.lang.String strRemove;
        kotlin.jvm.internal.K.p(str, "key");
        synchronized (this.a) {
            strRemove = this.b.remove(str);
        }
        return strRemove;
    }

    public final void e() {
        synchronized (this.a) {
            this.b.clear();
            Ky.N0 n0 = Ky.N0.a;
        }
    }
}
