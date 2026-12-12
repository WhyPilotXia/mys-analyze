package y40;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class q implements y40.InterfaceC1893i {
    public final P30.v[] a;
    public final P30.y[] b;

    public q(P30.v[] vVarArr, P30.y[] yVarArr) {
        if (vVarArr != null) {
            int length = vVarArr.length;
            this.a = new P30.v[length];
            for (int i = 0; i < length; i++) {
                this.a[i] = vVarArr[i];
            }
        } else {
            this.a = new P30.v[0];
        }
        if (yVarArr == null) {
            this.b = new P30.y[0];
            return;
        }
        int length2 = yVarArr.length;
        this.b = new P30.y[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            this.b[i2] = yVarArr[i2];
        }
    }

    @Override // P30.y
    public void g(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        int i = 0;
        while (true) {
            P30.y[] yVarArr = this.b;
            if (i >= yVarArr.length) {
                return;
            }
            yVarArr[i].g(wVar, interfaceC1890f);
            i++;
        }
    }

    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        int i = 0;
        while (true) {
            P30.v[] vVarArr = this.a;
            if (i >= vVarArr.length) {
                return;
            }
            vVarArr[i].process(tVar, interfaceC1890f);
            i++;
        }
    }

    public q(y40.n nVar, y40.o oVar) {
        if (nVar != null) {
            int iC = nVar.c();
            this.a = new P30.v[iC];
            for (int i = 0; i < iC; i++) {
                this.a[i] = nVar.m(i);
            }
        } else {
            this.a = new P30.v[0];
        }
        if (oVar != null) {
            int iD = oVar.d();
            this.b = new P30.y[iD];
            for (int i2 = 0; i2 < iD; i2++) {
                this.b[i2] = oVar.k(i2);
            }
            return;
        }
        this.b = new P30.y[0];
    }

    public q(P30.v[] vVarArr) {
        this(vVarArr, (P30.y[]) null);
    }

    public q(P30.y[] yVarArr) {
        this((P30.v[]) null, yVarArr);
    }
}
