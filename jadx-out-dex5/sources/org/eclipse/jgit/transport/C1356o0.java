package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.o0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1356o0 implements org.eclipse.jgit.transport.InterfaceC1353n0 {
    public final org.eclipse.jgit.transport.InterfaceC1353n0[] b;
    public final int c;

    public C1356o0(org.eclipse.jgit.transport.InterfaceC1353n0[] interfaceC1353n0Arr, int i) {
        this.b = interfaceC1353n0Arr;
        this.c = i;
    }

    public static org.eclipse.jgit.transport.InterfaceC1353n0 d(java.util.List<? extends org.eclipse.jgit.transport.InterfaceC1353n0> list) {
        org.eclipse.jgit.transport.InterfaceC1353n0[] interfaceC1353n0Arr = new org.eclipse.jgit.transport.InterfaceC1353n0[list.size()];
        int i = 0;
        for (org.eclipse.jgit.transport.InterfaceC1353n0 interfaceC1353n0 : list) {
            if (interfaceC1353n0 != org.eclipse.jgit.transport.InterfaceC1353n0.a) {
                interfaceC1353n0Arr[i] = interfaceC1353n0;
                i++;
            }
        }
        return i != 0 ? i != 1 ? new org.eclipse.jgit.transport.C1356o0(interfaceC1353n0Arr, i) : interfaceC1353n0Arr[0] : org.eclipse.jgit.transport.InterfaceC1353n0.a;
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1353n0
    public void c(org.eclipse.jgit.transport.P0 p0, java.util.Collection<org.eclipse.jgit.transport.M0> collection) {
        for (int i = 0; i < this.c; i++) {
            this.b[i].c(p0, collection);
        }
    }
}
