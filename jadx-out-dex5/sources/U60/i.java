package u60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {
    public static u60.l a(java.util.Collection<u60.h> collection) {
        if (collection.isEmpty()) {
            throw new java.lang.IllegalArgumentException(P50.a.d().t);
        }
        u60.h[] hVarArr = new u60.h[collection.size()];
        collection.toArray(hVarArr);
        return b(hVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static u60.l b(u60.h[] hVarArr) {
        return hVarArr.length == 1 ? new u60.i.b(hVarArr[0], null) : new u60.i.a(hVarArr, 0 == true ? 1 : 0);
    }

    public static u60.l c(java.util.Collection<java.lang.String> collection) {
        if (collection.isEmpty()) {
            throw new java.lang.IllegalArgumentException(P50.a.d().t);
        }
        u60.h[] hVarArr = new u60.h[collection.size()];
        java.util.Iterator<java.lang.String> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            hVarArr[i] = u60.h.g(it.next());
            i++;
        }
        return b(hVarArr);
    }

    public static u60.l d(java.lang.String... strArr) {
        if (strArr.length == 0) {
            throw new java.lang.IllegalArgumentException(P50.a.d().t);
        }
        int length = strArr.length;
        u60.h[] hVarArr = new u60.h[length];
        for (int i = 0; i < length; i++) {
            hVarArr[i] = u60.h.g(strArr[i]);
        }
        return b(hVarArr);
    }

    public static class b extends u60.l {
        public final u60.h c;
        public final byte[] d;

        public b(u60.h hVar) {
            this.c = hVar;
            this.d = hVar.d;
        }

        @Override // u60.l
        /* renamed from: a */
        public u60.l clone() {
            return this;
        }

        @Override // u60.l
        public boolean b(t60.C1601g c1601g) {
            byte[] bArr = this.d;
            int iR0 = c1601g.R0(bArr, bArr.length);
            if (iR0 <= 0) {
                return iR0 == 0;
            }
            throw H50.K.b;
        }

        @Override // u60.l
        public boolean e() {
            return this.c.e();
        }

        @Override // u60.l
        public java.lang.String toString() {
            return "FAST_" + this.c.toString();
        }

        public /* synthetic */ b(u60.h hVar, u60.i.b bVar) {
            this(hVar);
        }
    }

    public static class a extends u60.l {
        public u60.C1637b c;
        public u60.C1637b d;
        public byte[] e;

        public a(u60.h[] hVarArr) {
            this.c = new u60.C1637b(hVarArr.length);
            this.d = new u60.C1637b(hVarArr.length / 5);
            int i = 0;
            this.e = hVarArr[0].d;
            u60.C1637b.a aVar = new u60.C1637b.a(null, 0);
            for (u60.h hVar : hVarArr) {
                byte[] bArr = hVar.d;
                aVar.d(bArr, bArr.length);
                while (aVar.b()) {
                    int iF = aVar.f();
                    if (aVar.b()) {
                        this.d.a(hVar.d, aVar.e(), iF);
                    }
                }
                u60.C1637b c1637b = this.c;
                byte[] bArr2 = hVar.d;
                c1637b.a(bArr2, bArr2.length, aVar.a());
                if (f(this.e, hVar.d) < 0) {
                    this.e = hVar.d;
                }
            }
            int length = this.e.length;
            byte[] bArr3 = new byte[length + 1];
            while (true) {
                byte[] bArr4 = this.e;
                if (i >= bArr4.length) {
                    bArr3[length] = 47;
                    this.e = bArr3;
                    return;
                } else {
                    byte b = bArr4[i];
                    if ((b & v60.C1740a.b) < 47) {
                        bArr3[i] = 47;
                    } else {
                        bArr3[i] = b;
                    }
                    i++;
                }
            }
        }

        public static int f(byte[] bArr, byte[] bArr2) {
            for (int i = 0; i < bArr.length && i < bArr2.length; i++) {
                int i2 = (bArr[i] & v60.C1740a.b) - (bArr2[i] & v60.C1740a.b);
                if (i2 != 0) {
                    return i2;
                }
            }
            return bArr.length - bArr2.length;
        }

        @Override // u60.l
        /* renamed from: a */
        public u60.l clone() {
            return this;
        }

        @Override // u60.l
        public boolean b(t60.C1601g c1601g) {
            byte[] bArrP0 = c1601g.p0();
            u60.C1637b.a aVar = new u60.C1637b.a(bArrP0, c1601g.l0());
            while (aVar.b()) {
                int iF = aVar.f();
                if (this.c.c(bArrP0, aVar.e(), iF)) {
                    return true;
                }
                if (!aVar.b() && c1601g.e1() && this.d.c(bArrP0, aVar.e(), iF)) {
                    return true;
                }
            }
            byte[] bArr = this.e;
            if (c1601g.R0(bArr, bArr.length) <= 0) {
                return false;
            }
            throw H50.K.b;
        }

        @Override // u60.l
        public boolean e() {
            return !this.d.j();
        }

        @Override // u60.l
        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("FAST(");
            byte[][] bArrL = this.c.l();
            int length = bArrL.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                byte[] bArr = bArrL[i];
                if (!z) {
                    sb.append(" OR ");
                }
                sb.append(v60.O.h(bArr));
                i++;
                z = false;
            }
            sb.append(")");
            return sb.toString();
        }

        public /* synthetic */ a(u60.h[] hVarArr, u60.i.a aVar) {
            this(hVarArr);
        }
    }
}
