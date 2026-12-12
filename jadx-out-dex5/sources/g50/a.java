package G50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a {
    public G50.d a;
    public G50.j[] b;
    public int c;

    public a(G50.d dVar, int i) {
        this.a = dVar;
        this.b = new G50.j[i];
    }

    public static int g(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            if (bArr[length] == 47) {
                return length;
            }
        }
        return -1;
    }

    public static int h(byte[] bArr, int i) {
        int length = bArr.length;
        while (i < length) {
            if (bArr[i] == 47) {
                return i;
            }
            i++;
        }
        return length;
    }

    public static boolean j(byte[] bArr, byte[] bArr2, int i) {
        if (bArr2.length < i) {
            return false;
        }
        do {
            i--;
            if (i < 0) {
                return true;
            }
        } while (bArr[i] == bArr2[i]);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0051, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0051, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i = this.c - 1;
        for (int i2 = 0; i2 < i; i2++) {
            G50.j jVar = this.b[i2];
            if (jVar.s() == 0) {
                byte[] bArr = jVar.c;
                int iG = g(bArr) + 1;
                for (int i3 = i2 + 1; i3 < this.c; i3++) {
                    G50.j jVar2 = this.b[i3];
                    if (jVar2.s() == 0) {
                        byte[] bArr2 = jVar2.c;
                        if (j(bArr, bArr2, iG)) {
                            int iH = h(bArr2, iG);
                            int iB = v60.J.b(bArr, iG, bArr.length, bArr2, iG, iH, iH < bArr2.length ? 16384 : jVar2.q());
                            if (iB < 0) {
                                break;
                            } else if (iB == 0) {
                                throw new H50.C0250k(jVar.p(), jVar2.p());
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean b() throws java.lang.Throwable {
        e();
        this.a.Q();
        return this.a.h();
    }

    public void c(G50.j jVar) {
        G50.j[] jVarArr = this.b;
        int length = jVarArr.length;
        int i = this.c;
        if (length == i) {
            G50.j[] jVarArr2 = new G50.j[((i + 16) * 3) / 2];
            java.lang.System.arraycopy(jVarArr, 0, jVarArr2, 0, i);
            this.b = jVarArr2;
        }
        G50.j[] jVarArr3 = this.b;
        int i2 = this.c;
        this.c = i2 + 1;
        jVarArr3[i2] = jVar;
    }

    public void d(int i, int i2) {
        int i3 = this.c;
        if (i3 + i2 > this.b.length) {
            G50.j[] jVarArr = new G50.j[java.lang.Math.max(((i3 + 16) * 3) / 2, i3 + i2)];
            java.lang.System.arraycopy(this.b, 0, jVarArr, 0, this.c);
            this.b = jVarArr;
        }
        this.a.N(i, this.b, this.c, i2);
        this.c += i2;
    }

    public abstract void e();

    public G50.d f() {
        return this.a;
    }

    public void i() {
        a();
        int i = this.c;
        G50.j[] jVarArr = this.b;
        if (i < jVarArr.length / 2) {
            G50.j[] jVarArr2 = new G50.j[i];
            java.lang.System.arraycopy(jVarArr, 0, jVarArr2, 0, i);
            this.b = jVarArr2;
        }
        this.a.K(this.b, this.c);
    }
}
