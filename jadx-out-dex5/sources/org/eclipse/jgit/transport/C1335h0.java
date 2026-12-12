package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.h0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1335h0 implements org.eclipse.jgit.transport.InterfaceC1332g0 {
    public final org.eclipse.jgit.transport.InterfaceC1332g0[] b;
    public final int c;

    public C1335h0(org.eclipse.jgit.transport.InterfaceC1332g0[] interfaceC1332g0Arr, int i) {
        this.b = interfaceC1332g0Arr;
        this.c = i;
    }

    public static org.eclipse.jgit.transport.InterfaceC1332g0 d(java.util.List<? extends org.eclipse.jgit.transport.InterfaceC1332g0> list) {
        org.eclipse.jgit.transport.InterfaceC1332g0[] interfaceC1332g0Arr = new org.eclipse.jgit.transport.InterfaceC1332g0[list.size()];
        int i = 0;
        for (org.eclipse.jgit.transport.InterfaceC1332g0 interfaceC1332g0 : list) {
            if (interfaceC1332g0 != org.eclipse.jgit.transport.InterfaceC1332g0.a) {
                interfaceC1332g0Arr[i] = interfaceC1332g0;
                i++;
            }
        }
        return i != 0 ? i != 1 ? new org.eclipse.jgit.transport.C1335h0(interfaceC1332g0Arr, i) : interfaceC1332g0Arr[0] : org.eclipse.jgit.transport.InterfaceC1332g0.a;
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1332g0
    public void b(org.eclipse.jgit.transport.P0 p0, java.util.Collection<org.eclipse.jgit.transport.M0> collection) {
        for (int i = 0; i < this.c; i++) {
            this.b[i].b(p0, collection);
        }
    }
}
