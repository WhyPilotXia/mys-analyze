package U50;

/* renamed from: U50.a0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0378a0 extends W50.d {
    public final U50.C0388f0 a;
    public final java.lang.String[] b;
    public U50.C0408p0[] c;

    public C0378a0(U50.C0388f0 c0388f0, java.util.List<java.lang.String> list) {
        this.a = c0388f0;
        this.b = (java.lang.String[]) list.toArray(new java.lang.String[0]);
    }

    @Override // W50.d
    public long b() throws java.io.IOException {
        long jC = 0;
        for (U50.C0408p0 c0408p0 : g()) {
            jC += c0408p0.C();
        }
        return jC;
    }

    @Override // W50.d
    public boolean c(W50.p pVar, W50.y yVar) {
        try {
            U50.C0380b0 c0380b0 = (U50.C0380b0) yVar;
            for (U50.C0408p0 c0408p0 : g()) {
                if (c0380b0.e == c0408p0) {
                    return true;
                }
            }
            return false;
        } catch (java.io.FileNotFoundException unused) {
            return false;
        }
    }

    public void d(W50.r rVar, U50.X0 x0) throws java.io.IOException {
        for (U50.C0408p0 c0408p0 : g()) {
            c0408p0.k(rVar, x0);
        }
    }

    public final U50.C0408p0 e(java.lang.String str) throws java.io.FileNotFoundException {
        for (U50.C0408p0 c0408p0 : this.a.o()) {
            if (str.equals(c0408p0.I())) {
                return c0408p0;
            }
        }
        throw new java.io.FileNotFoundException(f(str));
    }

    public final java.lang.String f(java.lang.String str) {
        return new java.io.File(this.a.D(), "pack-" + str + ".pack").getPath();
    }

    public final U50.C0408p0[] g() throws java.io.FileNotFoundException {
        if (this.c == null) {
            U50.C0408p0[] c0408p0Arr = new U50.C0408p0[this.b.length];
            int i = 0;
            while (true) {
                java.lang.String[] strArr = this.b;
                if (i >= strArr.length) {
                    break;
                }
                c0408p0Arr[i] = e(strArr[i]);
                i++;
            }
            this.c = c0408p0Arr;
        }
        return this.c;
    }

    public C0378a0(java.util.List<U50.C0408p0> list) {
        this.a = null;
        this.b = null;
        this.c = (U50.C0408p0[]) list.toArray(new U50.C0408p0[0]);
    }
}
