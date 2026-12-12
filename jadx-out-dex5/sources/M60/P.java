package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class P {
    public static int a(m60.O o, m60.F f, m60.F f2) throws java.io.IOException {
        return b(o, f, f2).size();
    }

    public static java.util.List<m60.F> b(m60.O o, m60.F f, m60.F f2) throws java.io.IOException {
        o.J2();
        o.v2(f);
        if (f2 != null) {
            o.w2(f2);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<m60.F> it = o.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static java.util.List<e60.InterfaceC0783b0> c(m60.F f, m60.O o, java.util.Collection<e60.InterfaceC0783b0> collection) throws java.io.IOException {
        return d(f, o, collection, e60.J.b);
    }

    public static java.util.List<e60.InterfaceC0783b0> d(m60.F f, m60.O o, java.util.Collection<e60.InterfaceC0783b0> collection, e60.Y y) throws java.io.IOException {
        m60.F fD2 = o.D2(f.U0());
        o.J2();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        y.b(P50.a.d().Fa, collection.size());
        for (e60.InterfaceC0783b0 interfaceC0783b0 : collection) {
            if (y.isCancelled()) {
                return arrayList;
            }
            y.update(1);
            m60.J jB2 = o.B2(interfaceC0783b0.a());
            if (jB2 instanceof m60.F) {
                m60.F f2 = (m60.F) jB2;
                if (f2.l1() + 86400 >= fD2.l1() && o.F1(fD2, f2)) {
                    arrayList.add(interfaceC0783b0);
                }
            }
        }
        y.c();
        return arrayList;
    }
}
