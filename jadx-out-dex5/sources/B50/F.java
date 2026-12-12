package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class F extends B50.C<java.util.List<e60.InterfaceC0783b0>> {
    public B50.F.a c;
    public java.lang.String d;

    public enum a {
        ALL,
        REMOTE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static B50.F.a[] valuesCustom() {
            B50.F.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            B50.F.a[] aVarArr = new B50.F.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public F(e60.n0 n0Var) {
        super(n0Var);
    }

    public static /* synthetic */ int h(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        return interfaceC0783b0.getName().compareTo(interfaceC0783b02.getName());
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public java.util.List<e60.InterfaceC0783b0> call() throws C50.AbstractC0228i {
        a();
        try {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g("HEAD");
            if (interfaceC0783b0G != null && interfaceC0783b0G.g().getName().equals("HEAD")) {
                arrayList.add(interfaceC0783b0G);
            }
            B50.F.a aVar = this.c;
            if (aVar == null) {
                arrayList.addAll(this.a.m0().p(e60.C0805v.B));
            } else if (aVar == B50.F.a.REMOTE) {
                arrayList.addAll(this.a.m0().p(e60.C0805v.C));
            } else {
                arrayList.addAll(this.a.m0().q(e60.C0805v.B, e60.C0805v.C));
            }
            java.util.ArrayList arrayList2 = new java.util.ArrayList(g(arrayList));
            java.util.Collections.sort(arrayList2, new java.util.Comparator() { // from class: B50.E
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    return B50.F.h((e60.InterfaceC0783b0) obj, (e60.InterfaceC0783b0) obj2);
                }
            });
            c(false);
            return arrayList2;
        } catch (java.io.IOException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public final java.util.Collection<e60.InterfaceC0783b0> g(java.util.Collection<e60.InterfaceC0783b0> collection) throws C50.z, java.io.IOException {
        if (this.d == null) {
            return collection;
        }
        try {
            m60.O o = new m60.O(this.a);
            try {
                e60.M mA2 = this.a.A2(this.d);
                if (mA2 == null) {
                    throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, this.d));
                }
                java.util.List<e60.InterfaceC0783b0> listC = m60.P.c(o.D2(mA2), o, collection);
                o.close();
                return listC;
            } catch (java.lang.Throwable th) {
                o.close();
                throw th;
            }
        } finally {
        }
    }

    public B50.F i(java.lang.String str) {
        a();
        this.d = str;
        return this;
    }

    public B50.F j(B50.F.a aVar) {
        a();
        this.c = aVar;
        return this;
    }
}
