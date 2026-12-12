package L30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static Z20.g<?> e(final Z20.d dVar) {
        return h(new java.util.function.Predicate() { // from class: L30.b
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return L30.f.i(dVar, (Z20.g) obj);
            }
        }, new java.util.function.Supplier() { // from class: L30.c
            @Override // java.util.function.Supplier
            public final java.lang.Object get() {
                return L30.f.j(dVar);
            }
        });
    }

    public static Z20.g<?> f(c30.AbstractC0542a abstractC0542a) throws java.io.IOException {
        Z20.d dVarQ = Z20.l.Q(abstractC0542a);
        if (!dVarQ.equals(Z20.e.UNKNOWN)) {
            return e(dVarQ);
        }
        java.lang.String strE = abstractC0542a.e();
        if (strE != null) {
            return g(strE);
        }
        throw new java.lang.IllegalArgumentException("Can't parse this format.");
    }

    public static Z20.g<?> g(final java.lang.String str) {
        return h(new java.util.function.Predicate() { // from class: L30.d
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return L30.f.k(str, (Z20.g) obj);
            }
        }, new java.util.function.Supplier() { // from class: L30.e
            @Override // java.util.function.Supplier
            public final java.lang.Object get() {
                return L30.f.l(str);
            }
        });
    }

    public static Z20.g<?> h(java.util.function.Predicate<Z20.g<?>> predicate, java.util.function.Supplier<? extends java.lang.RuntimeException> supplier) {
        return Z20.g.B().stream().filter(predicate).findFirst().orElseThrow(supplier);
    }

    public static /* synthetic */ boolean i(Z20.d dVar, Z20.g gVar) {
        return gVar.q(dVar);
    }

    public static /* synthetic */ java.lang.RuntimeException j(Z20.d dVar) {
        return new java.lang.IllegalArgumentException("Unknown Format: " + dVar);
    }

    public static /* synthetic */ boolean k(java.lang.String str, Z20.g gVar) {
        return gVar.p(str);
    }

    public static /* synthetic */ java.lang.RuntimeException l(java.lang.String str) {
        return new java.lang.IllegalArgumentException("Unknown Extension: " + str);
    }
}
