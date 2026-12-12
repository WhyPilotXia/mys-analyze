package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.r0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1364r0 implements org.eclipse.jgit.transport.InterfaceC1359p0 {
    public final java.util.List<org.eclipse.jgit.transport.InterfaceC1359p0> b;

    public C1364r0(java.util.List<org.eclipse.jgit.transport.InterfaceC1359p0> list) {
        this.b = java.util.Collections.unmodifiableList(list);
    }

    public static /* synthetic */ boolean e(org.eclipse.jgit.transport.InterfaceC1359p0 interfaceC1359p0) {
        return !interfaceC1359p0.equals(org.eclipse.jgit.transport.InterfaceC1359p0.a);
    }

    public static org.eclipse.jgit.transport.InterfaceC1359p0 f(java.util.List<org.eclipse.jgit.transport.InterfaceC1359p0> list) {
        java.util.List list2 = (java.util.List) list.stream().filter(new java.util.function.Predicate() { // from class: org.eclipse.jgit.transport.q0
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return org.eclipse.jgit.transport.C1364r0.e((org.eclipse.jgit.transport.InterfaceC1359p0) obj);
            }
        }).collect(java.util.stream.Collectors.toList());
        return list2.isEmpty() ? org.eclipse.jgit.transport.InterfaceC1359p0.a : list2.size() == 1 ? (org.eclipse.jgit.transport.InterfaceC1359p0) list2.get(0) : new org.eclipse.jgit.transport.C1364r0(list2);
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1359p0
    public void a(org.eclipse.jgit.transport.f2 f2Var, java.util.Collection<? extends e60.M> collection, int i) throws org.eclipse.jgit.transport.C1315a1 {
        java.util.Iterator<org.eclipse.jgit.transport.InterfaceC1359p0> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(f2Var, collection, i);
        }
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1359p0
    public void b(org.eclipse.jgit.transport.f2 f2Var, java.util.Collection<? extends e60.M> collection, int i, int i2, boolean z) throws org.eclipse.jgit.transport.C1315a1 {
        java.util.Iterator<org.eclipse.jgit.transport.InterfaceC1359p0> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().b(f2Var, collection, i, i2, z);
        }
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1359p0
    public void c(org.eclipse.jgit.transport.f2 f2Var, java.util.Collection<? extends e60.M> collection, java.util.Collection<? extends e60.M> collection2) throws org.eclipse.jgit.transport.C1315a1 {
        java.util.Iterator<org.eclipse.jgit.transport.InterfaceC1359p0> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().c(f2Var, collection, collection2);
        }
    }
}
