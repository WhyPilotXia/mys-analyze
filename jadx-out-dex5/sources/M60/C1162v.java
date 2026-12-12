package m60;

/* renamed from: m60.v, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1162v extends m60.AbstractC1150i {
    public m60.AbstractC1150i.a j;

    public C1162v() {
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
            this.j = aVar.a;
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
        m60.AbstractC1150i.a aVarC = this.j;
        if (aVarC == null || !aVarC.b()) {
            aVarC = this.i.c();
            aVarC.h();
            aVarC.a = this.j;
            this.j = aVarC;
        }
        aVarC.j(f);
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

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (m60.AbstractC1150i.a aVar = this.j; aVar != null; aVar = aVar.a) {
            for (int i = aVar.c; i < aVar.d; i++) {
                m60.AbstractC1142a.i(sb, aVar.b[i]);
            }
        }
        return sb.toString();
    }

    public C1162v(m60.AbstractC1161u abstractC1161u) throws java.io.IOException {
        super(abstractC1161u);
    }
}
