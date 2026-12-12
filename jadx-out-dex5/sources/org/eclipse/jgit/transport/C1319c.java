package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1319c implements org.eclipse.jgit.transport.InterfaceC1316b {
    public final org.eclipse.jgit.transport.InterfaceC1316b[] b;
    public final int c;

    public C1319c(org.eclipse.jgit.transport.InterfaceC1316b[] interfaceC1316bArr, int i) {
        this.b = interfaceC1316bArr;
        this.c = i;
    }

    public static org.eclipse.jgit.transport.InterfaceC1316b c(java.util.List<? extends org.eclipse.jgit.transport.InterfaceC1316b> list) {
        org.eclipse.jgit.transport.InterfaceC1316b[] interfaceC1316bArr = new org.eclipse.jgit.transport.InterfaceC1316b[list.size()];
        int i = 0;
        for (org.eclipse.jgit.transport.InterfaceC1316b interfaceC1316b : list) {
            if (interfaceC1316b != org.eclipse.jgit.transport.InterfaceC1316b.a) {
                interfaceC1316bArr[i] = interfaceC1316b;
                i++;
            }
        }
        return i != 0 ? i != 1 ? new org.eclipse.jgit.transport.C1319c(interfaceC1316bArr, i) : interfaceC1316bArr[0] : org.eclipse.jgit.transport.InterfaceC1316b.a;
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1316b
    public void a(org.eclipse.jgit.transport.f2 f2Var) throws org.eclipse.jgit.transport.C1315a1 {
        for (int i = 0; i < this.c; i++) {
            this.b[i].a(f2Var);
        }
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1316b
    public void b(org.eclipse.jgit.transport.P0 p0) throws org.eclipse.jgit.transport.C1315a1 {
        for (int i = 0; i < this.c; i++) {
            this.b[i].b(p0);
        }
    }
}
