package v60;

/* renamed from: v60.v, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1760v {
    public static volatile /* synthetic */ int[] d;
    public java.text.DateFormat a;
    public java.text.DateFormat b;
    public final v60.C1760v.a c;

    /* renamed from: v60.v$a */
    public enum a {
        DEFAULT,
        RELATIVE,
        LOCAL,
        ISO,
        RFC,
        SHORT,
        RAW,
        LOCALE,
        LOCALELOCAL;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static v60.C1760v.a[] valuesCustom() {
            v60.C1760v.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            v60.C1760v.a[] aVarArr = new v60.C1760v.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C1760v(v60.C1760v.a aVar) {
        this.c = aVar;
        int i = a()[aVar.ordinal()];
        if (i == 1) {
            this.a = new java.text.SimpleDateFormat("EEE MMM dd HH:mm:ss yyyy Z", java.util.Locale.US);
            return;
        }
        if (i == 3) {
            this.a = new java.text.SimpleDateFormat("EEE MMM dd HH:mm:ss yyyy", java.util.Locale.US);
            return;
        }
        if (i == 4) {
            this.a = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", java.util.Locale.US);
            return;
        }
        if (i == 5) {
            this.a = new java.text.SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss Z", java.util.Locale.US);
            return;
        }
        if (i == 6) {
            this.a = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US);
        } else if (i == 8 || i == 9) {
            v60.g0 g0VarI = v60.g0.i();
            this.a = g0VarI.g(2, 2);
            this.b = g0VarI.n("Z");
        }
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = d;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[v60.C1760v.a.valuesCustom().length];
        try {
            iArr2[v60.C1760v.a.DEFAULT.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[v60.C1760v.a.ISO.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[v60.C1760v.a.LOCAL.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[v60.C1760v.a.LOCALE.ordinal()] = 8;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[v60.C1760v.a.LOCALELOCAL.ordinal()] = 9;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[v60.C1760v.a.RAW.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[v60.C1760v.a.RELATIVE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        try {
            iArr2[v60.C1760v.a.RFC.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused8) {
        }
        try {
            iArr2[v60.C1760v.a.SHORT.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused9) {
        }
        d = iArr2;
        return iArr2;
    }

    public java.lang.String b(e60.X x) {
        int i = a()[this.c.ordinal()];
        if (i == 2) {
            return v60.Z.a(x.g());
        }
        if (i != 3) {
            if (i == 7) {
                int iF = x.f();
                java.lang.String str = iF < 0 ? "-" : R60.h.Y1;
                if (iF < 0) {
                    iF = -iF;
                }
                return java.lang.String.format("%d %s%02d%02d", java.lang.Long.valueOf(x.g().getTime() / 1000), str, java.lang.Integer.valueOf(iF / 60), java.lang.Integer.valueOf(iF % 60));
            }
            if (i == 8) {
                java.util.TimeZone timeZoneD = x.d();
                if (timeZoneD == null) {
                    timeZoneD = v60.g0.i().q();
                }
                this.a.setTimeZone(timeZoneD);
                this.b.setTimeZone(timeZoneD);
                return java.lang.String.valueOf(this.a.format(x.g())) + org.eclipse.jgit.transport.M.c + this.b.format(x.g());
            }
            if (i != 9) {
                if (x.d() == null) {
                    v60.g0.i().q();
                }
                this.a.setTimeZone(x.d());
                return this.a.format(x.g());
            }
        }
        this.a.setTimeZone(v60.g0.i().q());
        return this.a.format(x.g());
    }
}
