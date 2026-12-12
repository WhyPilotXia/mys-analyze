package m60;

/* renamed from: m60.p, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1157p extends m60.AbstractC1150i {
    public m60.AbstractC1150i.a j;
    public m60.AbstractC1150i.a k;

    public C1157p() {
        super(false);
    }

    @Override // m60.AbstractC1142a, m60.AbstractC1161u
    public m60.F a() {
        m60.AbstractC1150i.a aVar = this.j;
        if (aVar == null) {
            return null;
        }
        m60.F fG = aVar.g();
        if (aVar.d()) {
            m60.AbstractC1150i.a aVar2 = aVar.a;
            this.j = aVar2;
            if (aVar2 == null) {
                this.k = null;
            }
            this.i.b(aVar);
        }
        return fG;
    }

    @Override // m60.AbstractC1150i, m60.AbstractC1161u
    public /* bridge */ /* synthetic */ void c(m60.AbstractC1150i abstractC1150i) {
        super.c(abstractC1150i);
    }

    @Override // m60.AbstractC1142a
    public void d(m60.F f) {
        m60.AbstractC1150i.a aVarC = this.k;
        if (aVarC == null) {
            m60.AbstractC1150i.a aVarC2 = this.i.c();
            aVarC2.a(f);
            this.j = aVarC2;
            this.k = aVarC2;
            return;
        }
        if (aVarC.e()) {
            aVarC = this.i.c();
            this.k.a = aVarC;
            this.k = aVarC;
        }
        aVarC.a(f);
    }

    @Override // m60.AbstractC1142a
    public boolean g(int i) {
        for (m60.AbstractC1150i.a aVar = this.j; aVar != null; aVar = aVar.a) {
            for (int i2 = aVar.c; i2 < aVar.d; i2++) {
                if ((aVar.b[i2].l & i) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // m60.AbstractC1142a
    public void h() {
        this.j = null;
        this.k = null;
        this.i.a();
    }

    @Override // m60.AbstractC1142a
    public boolean j(int i) {
        for (m60.AbstractC1150i.a aVar = this.j; aVar != null; aVar = aVar.a) {
            for (int i2 = aVar.c; i2 < aVar.d; i2++) {
                if ((aVar.b[i2].l & i) == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public void k(int i) {
        int i2 = ~i;
        for (m60.AbstractC1150i.a aVar = this.j; aVar != null; aVar = aVar.a) {
            for (int i3 = aVar.c; i3 < aVar.d; i3++) {
                aVar.b[i3].l &= i2;
            }
        }
    }

    public void l(m60.F f) {
        m60.AbstractC1150i.a aVar = this.j;
        if (aVar == null) {
            m60.AbstractC1150i.a aVarC = this.i.c();
            aVarC.i();
            aVarC.a(f);
            this.j = aVarC;
            this.k = aVarC;
            return;
        }
        if (aVar.b()) {
            aVar.j(f);
            return;
        }
        m60.AbstractC1150i.a aVarC2 = this.i.c();
        aVarC2.h();
        aVarC2.j(f);
        aVarC2.a = this.j;
        this.j = aVarC2;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (m60.AbstractC1150i.a aVar = this.j; aVar != null; aVar = aVar.a) {
            for (int i = aVar.c; i < aVar.d; i++) {
                m60.AbstractC1142a.i(sb, aVar.b[i]);
            }
        }
        return sb.toString();
    }

    public C1157p(boolean z) {
        super(z);
    }

    public C1157p(m60.AbstractC1161u abstractC1161u) throws java.io.IOException {
        super(abstractC1161u);
    }
}
