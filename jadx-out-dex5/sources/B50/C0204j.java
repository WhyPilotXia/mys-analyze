package B50;

/* renamed from: B50.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0204j {
    public static final B50.C0204j e = new B50.C0204j(B50.C0204j.a.CONFLICTING);
    public final B50.C0204j.a a;
    public final m60.F b;
    public final java.util.List<e60.InterfaceC0783b0> c;
    public final java.util.Map<java.lang.String, h60.C1000l.a> d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: B50.j$a */
    public static class a {
        public static final B50.C0204j.a CONFLICTING;
        private static final /* synthetic */ B50.C0204j.a[] ENUM$VALUES;
        public static final B50.C0204j.a FAILED;
        public static final B50.C0204j.a OK;

        /* renamed from: B50.j$a$a, reason: collision with other inner class name */
        public enum C0007a extends B50.C0204j.a {
            public C0007a(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Ok";
            }
        }

        /* renamed from: B50.j$a$b */
        public enum b extends B50.C0204j.a {
            public b(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Failed";
            }
        }

        /* renamed from: B50.j$a$c */
        public enum c extends B50.C0204j.a {
            public c(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Conflicting";
            }
        }

        static {
            B50.C0204j.a.C0007a c0007a = new B50.C0204j.a.C0007a("OK", 0);
            OK = c0007a;
            B50.C0204j.a.b bVar = new B50.C0204j.a.b("FAILED", 1);
            FAILED = bVar;
            B50.C0204j.a.c cVar = new B50.C0204j.a.c("CONFLICTING", 2);
            CONFLICTING = cVar;
            ENUM$VALUES = new B50.C0204j.a[]{c0007a, bVar, cVar};
        }

        private a(java.lang.String str, int i) {
        }

        public static B50.C0204j.a valueOf(java.lang.String str) {
            return (B50.C0204j.a) java.lang.Enum.valueOf(B50.C0204j.a.class, str);
        }

        public static B50.C0204j.a[] values() {
            B50.C0204j.a[] aVarArr = ENUM$VALUES;
            int length = aVarArr.length;
            B50.C0204j.a[] aVarArr2 = new B50.C0204j.a[length];
            java.lang.System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            return aVarArr2;
        }

        public /* synthetic */ a(java.lang.String str, int i, B50.C0204j.a aVar) {
            this(str, i);
        }
    }

    public C0204j(m60.F f, java.util.List<e60.InterfaceC0783b0> list) {
        this.a = B50.C0204j.a.OK;
        this.b = f;
        this.c = list;
        this.d = null;
    }

    public java.util.List<e60.InterfaceC0783b0> a() {
        return this.c;
    }

    public java.util.Map<java.lang.String, h60.C1000l.a> b() {
        return this.d;
    }

    public m60.F c() {
        return this.b;
    }

    public B50.C0204j.a d() {
        return this.a;
    }

    public C0204j(java.util.Map<java.lang.String, h60.C1000l.a> map) {
        this.a = B50.C0204j.a.FAILED;
        this.b = null;
        this.c = null;
        this.d = map;
    }

    public C0204j(B50.C0204j.a aVar) {
        this.a = aVar;
        this.b = null;
        this.c = null;
        this.d = null;
    }
}
