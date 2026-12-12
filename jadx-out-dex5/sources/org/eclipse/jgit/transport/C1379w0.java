package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.w0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1379w0 implements org.eclipse.jgit.transport.InterfaceC1373u0 {
    public final java.util.List<? extends org.eclipse.jgit.transport.InterfaceC1373u0> b;

    public C1379w0(java.util.List<? extends org.eclipse.jgit.transport.InterfaceC1373u0> list) {
        this.b = java.util.Collections.unmodifiableList(list);
    }

    public static /* synthetic */ boolean e(org.eclipse.jgit.transport.InterfaceC1373u0 interfaceC1373u0) {
        return !interfaceC1373u0.equals(org.eclipse.jgit.transport.InterfaceC1373u0.a);
    }

    public static org.eclipse.jgit.transport.InterfaceC1373u0 f(java.util.List<? extends org.eclipse.jgit.transport.InterfaceC1373u0> list) {
        java.util.List list2 = (java.util.List) list.stream().filter(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.v0
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return org.eclipse.jgit.transport.C1379w0.e((org.eclipse.jgit.transport.InterfaceC1373u0) obj);
            }
        }).collect(java.util.stream.Collectors.toList());
        return list2.isEmpty() ? org.eclipse.jgit.transport.InterfaceC1373u0.a : list2.size() == 1 ? (org.eclipse.jgit.transport.InterfaceC1373u0) list2.get(0) : new org.eclipse.jgit.transport.C1379w0(list2);
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1373u0
    public void a(org.eclipse.jgit.transport.H h) throws org.eclipse.jgit.transport.C1315a1 {
        java.util.Iterator<? extends org.eclipse.jgit.transport.InterfaceC1373u0> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(h);
        }
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1373u0
    public void b(org.eclipse.jgit.transport.U u) throws org.eclipse.jgit.transport.C1315a1 {
        java.util.Iterator<? extends org.eclipse.jgit.transport.InterfaceC1373u0> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().b(u);
        }
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1373u0
    public void c(org.eclipse.jgit.transport.C1355o c1355o) throws org.eclipse.jgit.transport.C1315a1 {
        java.util.Iterator<? extends org.eclipse.jgit.transport.InterfaceC1373u0> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().c(c1355o);
        }
    }
}
