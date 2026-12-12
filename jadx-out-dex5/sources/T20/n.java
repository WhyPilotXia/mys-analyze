package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n {
    public static U20.v K;
    public static U20.v L;
    public static U20.v M;
    public static U20.v N;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public java.util.Iterator H;
    public int I;
    public int J;
    public final java.lang.String a;
    public final T20.h b;
    public java.util.List c;
    public int[] d;
    public int[] e;
    public U20.v[][] f;
    public int[][] g;
    public U20.v[] h;
    public int[] i;
    public U20.C0370m[] j;
    public U20.C0366i[] k;
    public U20.C0369l[] l;
    public U20.C0372o[] m;
    public U20.v[] n;
    public java.lang.String[] o;
    public java.lang.String[] p;
    public U20.v[] q;
    public int[] r;
    public U20.v[] s;
    public int[] t;
    public U20.v[] u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public n(java.lang.String str, T20.h hVar) {
        this.a = str;
        this.b = hVar;
    }

    public static void f(U20.v vVar) {
        L = vVar;
    }

    public static void g(U20.v vVar) {
        N = vVar;
    }

    public static void h(U20.v vVar) {
        K = vVar;
    }

    public static void i(U20.v vVar) {
        M = vVar;
    }

    public final U20.AbstractC0359b.a a(U20.v vVar, int i, java.util.Iterator it) {
        U20.v[] vVarArr = new U20.v[i];
        U20.AbstractC0359b.C0065b[] c0065bArr = new U20.AbstractC0359b.C0065b[i];
        for (int i2 = 0; i2 < i; i2++) {
            vVarArr[i2] = (U20.v) it.next();
            int[] iArr = this.i;
            int i3 = this.E;
            this.E = i3 + 1;
            int i4 = iArr[i3];
            c0065bArr[i2] = new U20.AbstractC0359b.C0065b(i4, d(i4));
        }
        return new U20.AbstractC0359b.a(i, vVar, vVarArr, c0065bArr);
    }

    public final U20.AbstractC0360c b(int i, U20.v[] vVarArr, int[] iArr, java.util.Iterator it) {
        U20.AbstractC0359b.a[] aVarArr = new U20.AbstractC0359b.a[i];
        for (int i2 = 0; i2 < i; i2++) {
            aVarArr[i2] = a(vVarArr[i2], iArr[i2], it);
        }
        return new U20.P(this.a.equals("RVA") ? K : L, aVarArr);
    }

    public java.util.List c() {
        if (this.c == null) {
            this.c = new java.util.ArrayList();
            U20.v[] vVarArr = this.h;
            int i = 0;
            if (vVarArr != null) {
                java.util.Iterator it = java.util.Arrays.asList(vVarArr).iterator();
                if (!this.a.equals("AD")) {
                    this.E = 0;
                }
                this.v = 0;
                this.w = 0;
                this.x = 0;
                this.y = 0;
                this.z = 0;
                this.A = 0;
                this.B = 0;
                this.C = 0;
                this.D = 0;
                this.F = 0;
                this.G = 0;
                this.H = java.util.Arrays.asList(this.u).iterator();
                if (this.a.equals("RVA") || this.a.equals("RIA")) {
                    while (true) {
                        int[] iArr = this.e;
                        if (i >= iArr.length) {
                            break;
                        }
                        this.c.add(b(iArr[i], this.f[i], this.g[i], it));
                        i++;
                    }
                } else if (this.a.equals("RVPA") || this.a.equals("RIPA")) {
                    this.I = 0;
                    this.J = 0;
                    while (true) {
                        int[] iArr2 = this.d;
                        if (i >= iArr2.length) {
                            break;
                        }
                        this.c.add(e(iArr2[i], it));
                        i++;
                    }
                }
            } else if (this.a.equals("AD")) {
                while (i < this.i.length) {
                    java.util.List list = this.c;
                    int i2 = this.i[i];
                    list.add(new U20.C0358a(new U20.AbstractC0359b.C0065b(i2, d(i2))));
                    i++;
                }
            }
        }
        return this.c;
    }

    public final java.lang.Object d(int i) {
        if (i == 64) {
            U20.v[] vVarArr = this.s;
            int i2 = this.F;
            this.F = i2 + 1;
            U20.v vVar = vVarArr[i2];
            int[] iArr = this.t;
            int i3 = this.G;
            this.G = i3 + 1;
            return a(vVar, iArr[i3], this.H);
        }
        if (i == 70) {
            U20.C0369l[] c0369lArr = this.l;
            int i4 = this.x;
            this.x = i4 + 1;
            return c0369lArr[i4];
        }
        if (i != 83) {
            if (i == 99) {
                U20.v[] vVarArr2 = this.n;
                int i5 = this.z;
                this.z = i5 + 1;
                return vVarArr2[i5];
            }
            if (i == 101) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                java.lang.String[] strArr = this.o;
                int i6 = this.A;
                this.A = i6 + 1;
                sb.append(strArr[i6]);
                sb.append(":");
                java.lang.String[] strArr2 = this.p;
                int i7 = this.B;
                this.B = i7 + 1;
                sb.append(strArr2[i7]);
                return this.b.L(sb.toString());
            }
            if (i == 115) {
                U20.v[] vVarArr3 = this.q;
                int i8 = this.C;
                this.C = i8 + 1;
                return vVarArr3[i8];
            }
            if (i != 73) {
                if (i == 74) {
                    U20.C0372o[] c0372oArr = this.m;
                    int i9 = this.y;
                    this.y = i9 + 1;
                    return c0372oArr[i9];
                }
                if (i != 90) {
                    if (i == 91) {
                        int[] iArr2 = this.r;
                        int i10 = this.D;
                        this.D = i10 + 1;
                        int i11 = iArr2[i10];
                        U20.AbstractC0359b.C0065b[] c0065bArr = new U20.AbstractC0359b.C0065b[i11];
                        for (int i12 = 0; i12 < i11; i12++) {
                            int[] iArr3 = this.i;
                            int i13 = this.E;
                            this.E = i13 + 1;
                            int i14 = iArr3[i13];
                            c0065bArr[i12] = new U20.AbstractC0359b.C0065b(i14, d(i14));
                        }
                        return c0065bArr;
                    }
                    switch (i) {
                        case M60.a.h /* 66 */:
                        case M60.a.i /* 67 */:
                            break;
                        case 68:
                            U20.C0366i[] c0366iArr = this.k;
                            int i15 = this.w;
                            this.w = i15 + 1;
                            return c0366iArr[i15];
                        default:
                            return null;
                    }
                }
            }
        }
        U20.C0370m[] c0370mArr = this.j;
        int i16 = this.v;
        this.v = i16 + 1;
        return c0370mArr[i16];
    }

    public final U20.AbstractC0360c e(int i, java.util.Iterator it) {
        U20.Q.a[] aVarArr = new U20.Q.a[i];
        for (int i2 = 0; i2 < i; i2++) {
            int[] iArr = this.e;
            int i3 = this.I;
            this.I = i3 + 1;
            int i4 = iArr[i3];
            int[][] iArr2 = this.g;
            int i5 = this.J;
            this.J = i5 + 1;
            int[] iArr3 = iArr2[i5];
            U20.AbstractC0359b.a[] aVarArr2 = new U20.AbstractC0359b.a[i4];
            for (int i6 = 0; i6 < i4; i6++) {
                aVarArr2[i6] = a(this.f[this.I - 1][i6], iArr3[i6], it);
            }
            aVarArr[i2] = new U20.Q.a(aVarArr2);
        }
        return new U20.Q(this.a.equals("RVPA") ? M : N, aVarArr);
    }
}
