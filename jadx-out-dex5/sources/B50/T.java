package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class T {
    public static final B50.T f = new B50.T(B50.T.a.OK);
    public static final B50.T g = new B50.T(B50.T.a.ABORTED);
    public static final B50.T h = new B50.T(B50.T.a.UP_TO_DATE);
    public static final B50.T i = new B50.T(B50.T.a.FAST_FORWARD);
    public static final B50.T j = new B50.T(B50.T.a.NOTHING_TO_COMMIT);
    public static final B50.T k = new B50.T(B50.T.a.INTERACTIVE_PREPARED);
    public static final B50.T l = new B50.T(B50.T.a.STASH_APPLY_CONFLICTS);
    public final B50.T.a a;
    public final m60.F b;
    public java.util.Map<java.lang.String, h60.C1000l.a> c;
    public java.util.List<java.lang.String> d;
    public java.util.List<java.lang.String> e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class a {
        public static final B50.T.a ABORTED;
        public static final B50.T.a CONFLICTS;
        public static final B50.T.a EDIT;
        private static final /* synthetic */ B50.T.a[] ENUM$VALUES;
        public static final B50.T.a FAILED;
        public static final B50.T.a FAST_FORWARD;
        public static final B50.T.a INTERACTIVE_PREPARED;
        public static final B50.T.a NOTHING_TO_COMMIT;
        public static final B50.T.a OK;
        public static final B50.T.a STASH_APPLY_CONFLICTS;
        public static final B50.T.a STOPPED;
        public static final B50.T.a UNCOMMITTED_CHANGES;
        public static final B50.T.a UP_TO_DATE;

        /* renamed from: B50.T$a$a, reason: collision with other inner class name */
        public enum C0006a extends B50.T.a {
            public C0006a(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return false;
            }
        }

        public enum b extends B50.T.a {
            public b(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return false;
            }
        }

        public enum c extends B50.T.a {
            public c(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return true;
            }
        }

        public enum d extends B50.T.a {
            public d(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return true;
            }
        }

        public enum e extends B50.T.a {
            public e(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return false;
            }
        }

        public enum f extends B50.T.a {
            public f(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return false;
            }
        }

        public enum g extends B50.T.a {
            public g(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return false;
            }
        }

        public enum h extends B50.T.a {
            public h(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return false;
            }
        }

        public enum i extends B50.T.a {
            public i(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return false;
            }
        }

        public enum j extends B50.T.a {
            public j(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return false;
            }
        }

        public enum k extends B50.T.a {
            public k(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return true;
            }
        }

        public enum l extends B50.T.a {
            public l(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.T.a
            public boolean isSuccessful() {
                return true;
            }
        }

        static {
            B50.T.a.d dVar = new B50.T.a.d("OK", 0);
            OK = dVar;
            B50.T.a.e eVar = new B50.T.a.e("ABORTED", 1);
            ABORTED = eVar;
            B50.T.a.f fVar = new B50.T.a.f("STOPPED", 2);
            STOPPED = fVar;
            B50.T.a.g gVar = new B50.T.a.g("EDIT", 3);
            EDIT = gVar;
            B50.T.a.h hVar = new B50.T.a.h("FAILED", 4);
            FAILED = hVar;
            B50.T.a.i iVar = new B50.T.a.i("UNCOMMITTED_CHANGES", 5);
            UNCOMMITTED_CHANGES = iVar;
            B50.T.a.j jVar = new B50.T.a.j("CONFLICTS", 6);
            CONFLICTS = jVar;
            B50.T.a.k kVar = new B50.T.a.k("UP_TO_DATE", 7);
            UP_TO_DATE = kVar;
            B50.T.a.l lVar = new B50.T.a.l("FAST_FORWARD", 8);
            FAST_FORWARD = lVar;
            B50.T.a.C0006a c0006a = new B50.T.a.C0006a("NOTHING_TO_COMMIT", 9);
            NOTHING_TO_COMMIT = c0006a;
            B50.T.a.b bVar = new B50.T.a.b("INTERACTIVE_PREPARED", 10);
            INTERACTIVE_PREPARED = bVar;
            B50.T.a.c cVar = new B50.T.a.c("STASH_APPLY_CONFLICTS", 11);
            STASH_APPLY_CONFLICTS = cVar;
            ENUM$VALUES = new B50.T.a[]{dVar, eVar, fVar, gVar, hVar, iVar, jVar, kVar, lVar, c0006a, bVar, cVar};
        }

        private a(java.lang.String str, int i2) {
        }

        public static B50.T.a valueOf(java.lang.String str) {
            return (B50.T.a) java.lang.Enum.valueOf(B50.T.a.class, str);
        }

        public static B50.T.a[] values() {
            B50.T.a[] aVarArr = ENUM$VALUES;
            int length = aVarArr.length;
            B50.T.a[] aVarArr2 = new B50.T.a[length];
            java.lang.System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            return aVarArr2;
        }

        public abstract boolean isSuccessful();

        public /* synthetic */ a(java.lang.String str, int i2, B50.T.a aVar) {
            this(str, i2);
        }
    }

    public T(B50.T.a aVar) {
        this.a = aVar;
        this.b = null;
    }

    public static B50.T a(java.util.List<java.lang.String> list) {
        B50.T t = new B50.T(B50.T.a.CONFLICTS);
        t.d = list;
        return t;
    }

    public static B50.T b(java.util.Map<java.lang.String, h60.C1000l.a> map) {
        B50.T t = new B50.T(B50.T.a.FAILED);
        t.c = map;
        return t;
    }

    public static B50.T h(B50.T.a aVar, m60.F f2) {
        return new B50.T(aVar, f2);
    }

    public static B50.T i(java.util.List<java.lang.String> list) {
        B50.T t = new B50.T(B50.T.a.UNCOMMITTED_CHANGES);
        t.e = list;
        return t;
    }

    public java.util.List<java.lang.String> c() {
        return this.d;
    }

    public m60.F d() {
        return this.b;
    }

    public java.util.Map<java.lang.String, h60.C1000l.a> e() {
        return this.c;
    }

    public B50.T.a f() {
        return this.a;
    }

    public java.util.List<java.lang.String> g() {
        return this.e;
    }

    public T(B50.T.a aVar, m60.F f2) {
        this.a = aVar;
        this.b = f2;
    }
}
