package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class u {
    public static final java.util.List<F30.C0229a> a;
    public static final java.util.Map<java.lang.Integer, java.util.List<F30.C0229a>> b;
    public static final java.util.Map<java.lang.Integer, java.lang.Integer> c;

    static {
        java.util.List<F30.C0229a> listG = g();
        a = listG;
        b = h(listG);
        c = b(listG);
    }

    public static java.util.Map<java.lang.Integer, java.lang.Integer> b(java.util.List<F30.C0229a> list) {
        java.util.HashMap map = new java.util.HashMap();
        java.util.Iterator<F30.C0229a> it = list.iterator();
        while (it.hasNext()) {
            map.merge(java.lang.Integer.valueOf(it.next().b), 1, new java.util.function.BiFunction() { // from class: z30.s
                @Override // java.util.function.BiFunction
                public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
                    return java.lang.Integer.valueOf(java.lang.Integer.sum(((java.lang.Integer) obj).intValue(), ((java.lang.Integer) obj2).intValue()));
                }
            });
        }
        return map;
    }

    public static F30.C0229a c(int i, int i2) {
        java.util.List<F30.C0229a> list = b.get(java.lang.Integer.valueOf(i2));
        return list == null ? A30.v.o2 : d(i, list);
    }

    public static F30.C0229a d(int i, java.util.List<F30.C0229a> list) {
        if (list.isEmpty()) {
            return null;
        }
        for (F30.C0229a c0229a : list) {
            A30.s sVar = c0229a.e;
            if (sVar != A30.s.EXIF_DIRECTORY_UNKNOWN && i == sVar.directoryType) {
                return c0229a;
            }
        }
        for (F30.C0229a c0229a2 : list) {
            A30.s sVar2 = c0229a2.e;
            if (sVar2 != A30.s.EXIF_DIRECTORY_UNKNOWN) {
                if (i >= 0 && sVar2.isImageDirectory()) {
                    return c0229a2;
                }
                if (i < 0 && !c0229a2.e.isImageDirectory()) {
                    return c0229a2;
                }
            }
        }
        for (F30.C0229a c0229a3 : list) {
            if (c0229a3.e == A30.s.EXIF_DIRECTORY_UNKNOWN) {
                return c0229a3;
            }
        }
        return A30.v.o2;
    }

    public static java.lang.Integer e(int i) {
        return c.get(java.lang.Integer.valueOf(i));
    }

    public static /* synthetic */ java.util.List f(java.lang.Integer num) {
        return new java.util.ArrayList();
    }

    public static java.util.List<F30.C0229a> g() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.addAll(A30.a.l);
        arrayList.addAll(A30.b.c);
        arrayList.addAll(A30.c.b);
        arrayList.addAll(A30.d.h);
        arrayList.addAll(A30.e.L1);
        arrayList.addAll(A30.f.G3);
        arrayList.addAll(A30.h.h);
        arrayList.addAll(A30.g.c);
        arrayList.addAll(A30.i.i0);
        arrayList.addAll(A30.j.e);
        arrayList.addAll(A30.l.h);
        arrayList.addAll(A30.k.K0);
        arrayList.addAll(A30.m.i);
        arrayList.addAll(A30.n.e);
        arrayList.addAll(A30.o.F);
        arrayList.addAll(A30.p.g);
        arrayList.addAll(A30.t.G);
        arrayList.addAll(A30.v.p2);
        arrayList.addAll(A30.w.b);
        return java.util.Collections.unmodifiableList(arrayList);
    }

    public static java.util.Map<java.lang.Integer, java.util.List<F30.C0229a>> h(java.util.List<F30.C0229a> list) {
        java.util.HashMap map = new java.util.HashMap();
        for (F30.C0229a c0229a : list) {
            ((java.util.List) map.computeIfAbsent(java.lang.Integer.valueOf(c0229a.b), new java.util.function.Function() { // from class: z30.t
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return z30.u.f((java.lang.Integer) obj);
                }
            })).add(c0229a);
        }
        return map;
    }
}
