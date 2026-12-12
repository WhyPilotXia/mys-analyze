package a60;

/* renamed from: a60.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0514e implements org.eclipse.jgit.transport.r {
    public static final int c = 128;
    public final org.eclipse.jgit.transport.r a;
    public java.util.Set<e60.M> b = java.util.Collections.emptySet();

    public C0514e(org.eclipse.jgit.transport.r rVar) {
        this.a = rVar;
    }

    public static java.util.Set<e60.M> e(java.util.Set<e60.M> set, java.util.Set<e60.M> set2, m60.O o) throws java.io.IOException {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.Iterator<e60.M> it = set.iterator();
        while (it.hasNext()) {
            m60.J jB2 = o.B2(it.next());
            if (jB2 instanceof m60.F) {
                java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque(128);
                arrayDeque.addAll(j(((m60.F) jB2).v1(), o));
                int length = 0;
                while (!arrayDeque.isEmpty()) {
                    m60.F f = (m60.F) arrayDeque.poll();
                    if (set2.contains(f.U0())) {
                        hashSet.add(f.U0());
                    } else if (length < 128) {
                        m60.F[] fArrV1 = f.v1();
                        length += fArrV1.length;
                        arrayDeque.addAll(j(fArrV1, o));
                    }
                }
            }
        }
        return hashSet;
    }

    public static java.util.stream.Stream<e60.M> f(java.util.List<org.eclipse.jgit.transport.M0> list) {
        return list.stream().flatMap(new java.util.function.Function() { // from class: a60.c
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return a60.C0514e.h((org.eclipse.jgit.transport.M0) obj);
            }
        });
    }

    public static /* synthetic */ void g(java.util.Set set, java.util.Set set2, java.util.Set set3, e60.M m) {
        if (set.contains(m)) {
            set2.add(m);
        } else {
            set3.add(m);
        }
    }

    public static /* synthetic */ java.util.stream.Stream h(org.eclipse.jgit.transport.M0 m0) {
        return (m0.q() == org.eclipse.jgit.transport.M0.b.UPDATE || m0.q() == org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD) ? java.util.stream.Stream.of((java.lang.Object[]) new e60.M[]{m0.k(), m0.i()}) : m0.q() == org.eclipse.jgit.transport.M0.b.CREATE ? java.util.stream.Stream.of(m0.i()) : java.util.stream.Stream.of((java.lang.Object[]) new e60.M[0]);
    }

    public static /* synthetic */ m60.F i(m60.O o, m60.F f) {
        try {
            return o.D2(f);
        } catch (java.lang.Exception e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public static java.util.List<m60.F> j(m60.F[] fArr, final m60.O o) {
        return (java.util.List) java.util.Arrays.stream(fArr).map(new java.util.function.Function() { // from class: a60.d
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return a60.C0514e.i(o, (m60.F) obj);
            }
        }).collect(java.util.stream.Collectors.toList());
    }

    @Override // org.eclipse.jgit.transport.r
    public void a(org.eclipse.jgit.transport.r.a aVar, final java.util.Set<e60.M> set, e60.Y y) throws java.io.IOException {
        try {
            final java.util.HashSet hashSet = new java.util.HashSet();
            final java.util.HashSet hashSet2 = new java.util.HashSet();
            f(aVar.a()).forEach(new java.util.function.Consumer() { // from class: a60.b
                @Override // java.util.function.Consumer
                public final void accept(java.lang.Object obj) {
                    a60.C0514e.g(set, hashSet2, hashSet, (e60.M) obj);
                }
            });
            if (!hashSet.isEmpty()) {
                hashSet2.addAll(e(hashSet, set, aVar.d()));
            }
            hashSet2.addAll(this.b);
            if (!hashSet2.isEmpty()) {
                this.a.a(aVar, hashSet2, y);
                return;
            }
        } catch (H50.C0260v unused) {
        }
        this.a.a(aVar, set, y);
    }

    public void k(java.util.Set<e60.M> set) {
        this.b = java.util.Collections.unmodifiableSet(set);
    }
}
