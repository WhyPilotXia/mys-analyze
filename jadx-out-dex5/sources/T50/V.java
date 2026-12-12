package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class V extends X50.o {
    public static final int t = 36;
    public final T50.W r;
    public final T50.AbstractC0348p s;

    public V(T50.W w, T50.AbstractC0348p abstractC0348p) {
        super(w, w.f, w.U(), w.L());
        this.r = w;
        this.s = abstractC0348p;
    }

    @Override // X50.o
    public void O(java.util.List<e60.InterfaceC0783b0> list, java.util.List<org.eclipse.jgit.transport.M0> list2) throws java.io.IOException {
        X50.y.d dVarY;
        java.util.Set<T50.B> setEmptySet = java.util.Collections.emptySet();
        T50.B bY = this.s.y(T50.AbstractC0348p.d.INSERT);
        try {
            T50.AbstractC0348p abstractC0348p = this.s;
            W50.q qVar = W50.q.h;
            T50.AbstractC0351t abstractC0351tJ = abstractC0348p.J(bY, qVar);
            try {
                X50.q qVarI = T50.C0354w.i(this.r.V(), abstractC0351tJ);
                if (this.r.T() && list.size() * 36 <= qVarI.d() && d0(qVarI)) {
                    java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                    X50.y yVar = new X50.y(qVarI, byteArrayOutputStream);
                    b0(yVar, list, list2);
                    yVar.u();
                    dVarY = e0(abstractC0351tJ, qVarI, byteArrayOutputStream.toByteArray());
                    setEmptySet = g0();
                } else {
                    X50.y yVar2 = new X50.y(qVarI, abstractC0351tJ);
                    b0(yVar2, list, list2);
                    yVar2.u();
                    dVarY = yVar2.y();
                }
                bY.e(qVar);
                bY.P(dVarY);
                if (abstractC0351tJ != null) {
                    abstractC0351tJ.close();
                }
                this.s.m(java.util.Collections.singleton(bY), setEmptySet);
                this.s.k(bY, setEmptySet);
                this.r.G();
            } finally {
            }
        } finally {
        }
    }

    public final boolean d0(X50.q qVar) throws java.io.IOException {
        this.r.U().lock();
        try {
            T50.X xW = this.r.W();
            java.util.List<X50.u> listC = xW.c();
            boolean z = false;
            if (!listC.isEmpty()) {
                int size = listC.size() - 1;
                T50.B bK = xW.a().get(size).k();
                if (bK.q() == T50.AbstractC0348p.d.INSERT && f0(bK)) {
                    if (listC.get(size).size() <= qVar.d() * 3) {
                        z = true;
                    }
                }
            }
            return z;
        } finally {
            this.r.U().unlock();
        }
    }

    public final X50.y.d e0(java.io.OutputStream outputStream, X50.q qVar, byte[] bArr) throws java.io.IOException {
        this.r.U().lock();
        try {
            java.util.List<X50.u> listC = this.r.W().c();
            X50.u uVar = listC.get(listC.size() - 1);
            java.util.ArrayList arrayList = new java.util.ArrayList(2);
            arrayList.add(uVar);
            arrayList.add(new X50.u(V50.a.d(bArr)));
            X50.p pVar = new X50.p(outputStream);
            pVar.f(qVar);
            pVar.g(true);
            pVar.a(arrayList);
            pVar.b();
            return pVar.c();
        } finally {
            this.r.U().unlock();
        }
    }

    public final boolean f0(T50.B b) {
        for (W50.q qVar : W50.q.e()) {
            if (qVar != W50.q.h && b.v(qVar)) {
                return false;
            }
        }
        return true;
    }

    public final java.util.Set<T50.B> g0() throws java.io.IOException {
        this.r.U().lock();
        try {
            return java.util.Collections.singleton(this.r.W().a().get(r0.size() - 1).k());
        } finally {
            this.r.U().unlock();
        }
    }
}
