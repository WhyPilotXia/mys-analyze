package m60;

/* renamed from: m60.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1154m extends m60.AbstractC1161u {
    public final m60.C1157p g;
    public final int h;
    public final int i;
    public final m60.O j;
    public final m60.H k;
    public final m60.H l;
    public final m60.H m;

    /* JADX WARN: Multi-variable type inference failed */
    public C1154m(m60.InterfaceC1155n interfaceC1155n, m60.AbstractC1161u abstractC1161u) throws java.io.IOException {
        super(abstractC1161u.a);
        m60.C1157p c1157p = new m60.C1157p(this.a);
        this.g = c1157p;
        this.j = (m60.O) interfaceC1155n;
        this.h = interfaceC1155n.getDepth();
        this.i = interfaceC1155n.g();
        this.k = interfaceC1155n.d();
        this.l = interfaceC1155n.r();
        this.m = interfaceC1155n.w();
        abstractC1161u.c(c1157p);
        m60.C1157p c1157p2 = new m60.C1157p();
        while (true) {
            m60.F fA = abstractC1161u.a();
            if (fA == null) {
                break;
            }
            if (fA.W0(this.k)) {
                c1157p2.d(fA);
            } else if (((m60.InterfaceC1155n.a) fA).H1() == 0) {
                this.g.d(fA);
            }
        }
        while (true) {
            m60.F fA2 = c1157p2.a();
            if (fA2 == null) {
                break;
            } else {
                this.g.l(fA2);
            }
        }
        java.util.Iterator<e60.M> it = interfaceC1155n.c().iterator();
        while (it.hasNext()) {
            try {
                m60.F fD2 = this.j.D2(it.next());
                m60.C1157p c1157p3 = new m60.C1157p();
                c1157p3.d(fD2);
                while (true) {
                    m60.F fA3 = c1157p3.a();
                    if (fA3 == null) {
                        break;
                    }
                    if (!fA3.W0(this.m)) {
                        this.j.E2(fA3);
                        fA3.Q0(this.m);
                        for (m60.F f : fA3.v1()) {
                            c1157p3.d(f);
                        }
                    }
                }
            } catch (H50.C0253n unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    @Override // m60.AbstractC1161u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m60.F a() throws java.io.IOException {
        boolean z;
        while (true) {
            m60.InterfaceC1155n.a aVar = (m60.InterfaceC1155n.a) this.g.a();
            if (aVar == null) {
                return null;
            }
            boolean z2 = true;
            if ((aVar.l & 1) == 0) {
                aVar.a1(this.j);
            }
            if (aVar.l1() >= this.i && !aVar.W0(this.m)) {
                int i = aVar.u + 1;
                int i2 = 0;
                while (true) {
                    m60.F[] fArr = aVar.o;
                    if (i2 >= fArr.length || (this.a && i2 > 0)) {
                        break;
                    }
                    m60.F f = fArr[i2];
                    m60.InterfaceC1155n.a aVar2 = (m60.InterfaceC1155n.a) f;
                    if (aVar2.u == -1) {
                        if (this.i == 0) {
                            z = false;
                            aVar2.u = i;
                            if (i <= this.h || z || f.W0(this.m)) {
                                aVar2.w = true;
                            } else {
                                this.g.d(f);
                            }
                        } else {
                            if ((f.l & 1) == 0) {
                                f.a1(this.j);
                            }
                            if (f.l1() < this.i) {
                                z = true;
                            }
                            aVar2.u = i;
                            if (i <= this.h) {
                                aVar2.w = true;
                            }
                        }
                    }
                    if (aVar2.w) {
                        aVar.v = true;
                    }
                    if (aVar.W0(this.k) || aVar.W0(this.l)) {
                        f.Q0(this.l);
                        f.l &= -5;
                    }
                    i2++;
                }
                if ((aVar.l & 4) != 0 && !aVar.W0(this.k)) {
                    z2 = false;
                }
                if (aVar.l1() >= this.i ? z2 : false) {
                    return aVar;
                }
            }
        }
    }

    @Override // m60.AbstractC1161u
    public int b() {
        return this.g.b() | 16;
    }

    @Override // m60.AbstractC1161u
    public void c(m60.AbstractC1150i abstractC1150i) {
        this.g.c(abstractC1150i);
    }
}
