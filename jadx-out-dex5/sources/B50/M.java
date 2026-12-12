package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class M {
    public e60.M[] a;
    public e60.M b;
    public e60.M c;
    public java.util.Map<java.lang.String, int[][]> d;
    public B50.M.a e;
    public java.lang.String f;
    public h60.AbstractC0997i g;
    public java.util.Map<java.lang.String, h60.C1000l.a> h;
    public java.util.List<java.lang.String> i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class a {
        public static final B50.M.a ABORTED;
        public static final B50.M.a ALREADY_UP_TO_DATE;
        public static final B50.M.a CHECKOUT_CONFLICT;
        public static final B50.M.a CONFLICTING;
        private static final /* synthetic */ B50.M.a[] ENUM$VALUES;
        public static final B50.M.a FAILED;
        public static final B50.M.a FAST_FORWARD;
        public static final B50.M.a FAST_FORWARD_SQUASHED;
        public static final B50.M.a MERGED;
        public static final B50.M.a MERGED_NOT_COMMITTED;
        public static final B50.M.a MERGED_SQUASHED;
        public static final B50.M.a MERGED_SQUASHED_NOT_COMMITTED;
        public static final B50.M.a NOT_SUPPORTED;

        /* renamed from: B50.M$a$a, reason: collision with other inner class name */
        public enum C0005a extends B50.M.a {
            public C0005a(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return true;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Merged-not-committed";
            }
        }

        public enum b extends B50.M.a {
            public b(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return false;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Not-yet-supported";
            }
        }

        public enum c extends B50.M.a {
            public c(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return false;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Checkout Conflict";
            }
        }

        public enum d extends B50.M.a {
            public d(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return true;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Fast-forward";
            }
        }

        public enum e extends B50.M.a {
            public e(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return true;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Fast-forward-squashed";
            }
        }

        public enum f extends B50.M.a {
            public f(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return true;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Already-up-to-date";
            }
        }

        public enum g extends B50.M.a {
            public g(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return false;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Failed";
            }
        }

        public enum h extends B50.M.a {
            public h(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return true;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Merged";
            }
        }

        public enum i extends B50.M.a {
            public i(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return true;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Merged-squashed";
            }
        }

        public enum j extends B50.M.a {
            public j(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return true;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Merged-squashed-not-committed";
            }
        }

        public enum k extends B50.M.a {
            public k(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return false;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Conflicting";
            }
        }

        public enum l extends B50.M.a {
            public l(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // B50.M.a
            public boolean isSuccessful() {
                return false;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Aborted";
            }
        }

        static {
            B50.M.a.d dVar = new B50.M.a.d("FAST_FORWARD", 0);
            FAST_FORWARD = dVar;
            B50.M.a.e eVar = new B50.M.a.e("FAST_FORWARD_SQUASHED", 1);
            FAST_FORWARD_SQUASHED = eVar;
            B50.M.a.f fVar = new B50.M.a.f("ALREADY_UP_TO_DATE", 2);
            ALREADY_UP_TO_DATE = fVar;
            B50.M.a.g gVar = new B50.M.a.g("FAILED", 3);
            FAILED = gVar;
            B50.M.a.h hVar = new B50.M.a.h("MERGED", 4);
            MERGED = hVar;
            B50.M.a.i iVar = new B50.M.a.i("MERGED_SQUASHED", 5);
            MERGED_SQUASHED = iVar;
            B50.M.a.j jVar = new B50.M.a.j("MERGED_SQUASHED_NOT_COMMITTED", 6);
            MERGED_SQUASHED_NOT_COMMITTED = jVar;
            B50.M.a.k kVar = new B50.M.a.k("CONFLICTING", 7);
            CONFLICTING = kVar;
            B50.M.a.l lVar = new B50.M.a.l("ABORTED", 8);
            ABORTED = lVar;
            B50.M.a.C0005a c0005a = new B50.M.a.C0005a("MERGED_NOT_COMMITTED", 9);
            MERGED_NOT_COMMITTED = c0005a;
            B50.M.a.b bVar = new B50.M.a.b("NOT_SUPPORTED", 10);
            NOT_SUPPORTED = bVar;
            B50.M.a.c cVar = new B50.M.a.c("CHECKOUT_CONFLICT", 11);
            CHECKOUT_CONFLICT = cVar;
            ENUM$VALUES = new B50.M.a[]{dVar, eVar, fVar, gVar, hVar, iVar, jVar, kVar, lVar, c0005a, bVar, cVar};
        }

        private a(java.lang.String str, int i2) {
        }

        public static B50.M.a valueOf(java.lang.String str) {
            return (B50.M.a) java.lang.Enum.valueOf(B50.M.a.class, str);
        }

        public static B50.M.a[] values() {
            B50.M.a[] aVarArr = ENUM$VALUES;
            int length = aVarArr.length;
            B50.M.a[] aVarArr2 = new B50.M.a[length];
            java.lang.System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            return aVarArr2;
        }

        public abstract boolean isSuccessful();

        public /* synthetic */ a(java.lang.String str, int i2, B50.M.a aVar) {
            this(str, i2);
        }
    }

    public M(e60.M m, e60.M m2, e60.M[] mArr, B50.M.a aVar, h60.AbstractC0997i abstractC0997i, java.util.Map<java.lang.String, h60.C0996h<?>> map) {
        this(m, m2, mArr, aVar, abstractC0997i, map, null);
    }

    public void a(java.lang.String str, h60.C0996h<?> c0996h) {
        int iC;
        if (c0996h.d()) {
            if (this.d == null) {
                this.d = new java.util.HashMap();
            }
            java.util.Iterator<h60.C0991c> it = c0996h.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next().b().equals(h60.C0991c.a.FIRST_CONFLICTING_RANGE)) {
                    i++;
                }
            }
            int[][] iArr = (int[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) java.lang.Integer.TYPE, i, this.a.length + 1);
            java.util.Iterator<h60.C0991c> it2 = c0996h.iterator();
            int i2 = -1;
            while (it2.hasNext()) {
                h60.C0991c next = it2.next();
                if (next.b().equals(h60.C0991c.a.FIRST_CONFLICTING_RANGE)) {
                    if (i2 > -1) {
                        iArr[i2][this.a.length] = 0;
                    }
                    i2++;
                    iC = next.c();
                    iArr[i2][next.d()] = next.a();
                } else {
                    iC = 0;
                }
                if (next.b().equals(h60.C0991c.a.NEXT_CONFLICTING_RANGE)) {
                    if (next.c() > iC) {
                        next.c();
                    }
                    iArr[i2][next.d()] = next.a();
                }
            }
            this.d.put(str, iArr);
        }
    }

    public void b(java.lang.String str, int[][] iArr) {
        if (this.d == null) {
            this.d = new java.util.HashMap();
        }
        this.d.put(str, iArr);
    }

    public e60.M c() {
        return this.b;
    }

    public java.util.List<java.lang.String> d() {
        return this.i;
    }

    public java.util.Map<java.lang.String, int[][]> e() {
        return this.d;
    }

    public java.util.Map<java.lang.String, h60.C1000l.a> f() {
        return this.h;
    }

    public B50.M.a g() {
        return this.e;
    }

    public e60.M[] h() {
        return this.a;
    }

    public e60.M i() {
        return this.c;
    }

    public void j(java.util.Map<java.lang.String, int[][]> map) {
        this.d = map;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        boolean z = true;
        for (e60.M m : this.a) {
            if (z) {
                z = false;
            } else {
                sb.append(org.slf4j.helpers.c.f);
            }
            sb.append(e60.M.N0(m));
        }
        return java.text.MessageFormat.format(P50.a.d().g7, sb, e60.M.N0(this.b), this.g.c(), this.e, this.f == null ? "" : org.slf4j.helpers.c.f + this.f);
    }

    public M(e60.M m, e60.M m2, e60.M[] mArr, B50.M.a aVar, h60.AbstractC0997i abstractC0997i, java.util.Map<java.lang.String, h60.C0996h<?>> map, java.lang.String str) {
        this(m, m2, mArr, aVar, abstractC0997i, map, null, str);
    }

    public M(e60.M m, e60.M m2, e60.M[] mArr, B50.M.a aVar, h60.AbstractC0997i abstractC0997i, java.util.Map<java.lang.String, h60.C0996h<?>> map, java.util.Map<java.lang.String, h60.C1000l.a> map2, java.lang.String str) {
        this.c = m;
        this.a = mArr;
        this.b = m2;
        this.e = aVar;
        this.g = abstractC0997i;
        this.f = str;
        this.h = map2;
        if (map != null) {
            for (java.util.Map.Entry<java.lang.String, h60.C0996h<?>> entry : map.entrySet()) {
                a(entry.getKey(), entry.getValue());
            }
        }
    }

    public M(java.util.List<java.lang.String> list) {
        this.i = list;
        this.e = B50.M.a.CHECKOUT_CONFLICT;
    }
}
