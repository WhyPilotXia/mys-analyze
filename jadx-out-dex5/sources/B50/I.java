package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I extends B50.C<java.util.List<e60.InterfaceC0783b0>> {
    public I(e60.n0 n0Var) {
        super(n0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int g(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        return interfaceC0783b0.getName().compareTo(interfaceC0783b02.getName());
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public java.util.List<e60.InterfaceC0783b0> call() throws C50.AbstractC0228i {
        a();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.a);
            try {
                java.util.Iterator<e60.InterfaceC0783b0> it = this.a.m0().p(e60.C0805v.D).iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                java.util.Collections.sort(arrayList, new java.util.Comparator() { // from class: B50.H
                    @Override // java.util.Comparator
                    public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                        return B50.I.g((e60.InterfaceC0783b0) obj, (e60.InterfaceC0783b0) obj2);
                    }
                });
                c(false);
                return arrayList;
            } finally {
                o.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (java.io.IOException e) {
                    throw new C50.p(e.getMessage(), e);
                }
            }
            throw null;
        }
    }
}
