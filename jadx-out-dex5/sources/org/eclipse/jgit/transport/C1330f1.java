package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.f1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1330f1 {
    public static final e60.r.b<org.eclipse.jgit.transport.C1330f1> d = new e60.r.b() { // from class: org.eclipse.jgit.transport.e1
        @Override // e60.r.b
        public final java.lang.Object a(e60.r rVar) {
            return new org.eclipse.jgit.transport.C1330f1(rVar);
        }
    };
    public java.lang.String a;
    public int b;
    public org.eclipse.jgit.transport.X c;

    public C1330f1() {
    }

    public java.lang.String a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public org.eclipse.jgit.transport.X c() {
        org.eclipse.jgit.transport.X x = this.c;
        if (x != null) {
            return x;
        }
        java.lang.String str = this.a;
        if (str != null) {
            return new org.eclipse.jgit.transport.L(str);
        }
        return null;
    }

    public void d(java.lang.String str) {
        this.a = str;
    }

    public void e(int i) {
        this.b = i;
    }

    public void f(org.eclipse.jgit.transport.X x) {
        this.c = x;
    }

    public C1330f1(e60.r rVar) {
        d(rVar.G(e60.C0802s.f, null, "certnonceseed"));
        this.b = rVar.s(e60.C0802s.f, "certnonceslop", 0);
    }
}
