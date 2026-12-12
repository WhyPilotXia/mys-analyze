package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.l0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1347l0 implements org.eclipse.jgit.transport.InterfaceC1341j0 {
    public final java.util.List<org.eclipse.jgit.transport.InterfaceC1341j0> b;

    public C1347l0(java.util.List<org.eclipse.jgit.transport.InterfaceC1341j0> list) {
        this.b = java.util.Collections.unmodifiableList(list);
    }

    public static /* synthetic */ boolean e(org.eclipse.jgit.transport.InterfaceC1341j0 interfaceC1341j0) {
        return !interfaceC1341j0.equals(org.eclipse.jgit.transport.InterfaceC1341j0.a);
    }

    public static org.eclipse.jgit.transport.InterfaceC1341j0 f(java.util.List<org.eclipse.jgit.transport.InterfaceC1341j0> list) {
        java.util.List list2 = (java.util.List) list.stream().filter(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.k0
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return org.eclipse.jgit.transport.C1347l0.e((org.eclipse.jgit.transport.InterfaceC1341j0) obj);
            }
        }).collect(java.util.stream.Collectors.toList());
        return list2.isEmpty() ? org.eclipse.jgit.transport.InterfaceC1341j0.a : list2.size() == 1 ? (org.eclipse.jgit.transport.InterfaceC1341j0) list2.get(0) : new org.eclipse.jgit.transport.C1347l0(list2);
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1341j0
    public void a(p60.b bVar) {
        java.util.Iterator<org.eclipse.jgit.transport.InterfaceC1341j0> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
    }
}
