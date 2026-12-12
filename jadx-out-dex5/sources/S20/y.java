package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class y extends S20.AbstractC0322e {
    public final S20.q[] f;
    public int[] g;
    public final int[] h;
    public final long[] i;
    public final int[] j;
    public final byte[][] k;
    public final java.util.List l;
    public final S20.I m;
    public final S20.x n;

    public y(S20.x xVar, S20.O o, S20.I i, S20.C0318a.b bVar, int i2) {
        super(i2, o);
        java.util.List listF = bVar.f();
        this.l = listF;
        this.m = i;
        this.n = xVar;
        int size = listF.size();
        this.f = new S20.q[size];
        this.h = new int[size];
        this.i = new long[size];
        this.j = new int[size];
        this.k = new byte[size][];
        int iU = o.u();
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.Iterator it = bVar.e().iterator();
        while (it.hasNext()) {
            hashSet.add(((org.objectweb.asm.ClassReader) it.next()).getClassName());
        }
        S20.q qVarG = xVar.G("");
        boolean zEquals = "keep".equals(i.j());
        int i3 = 0;
        int i4 = Integer.MIN_VALUE;
        int i5 = 0;
        while (i5 < size) {
            S20.C0318a.C0063a c0063a = (S20.C0318a.C0063a) this.l.get(i5);
            java.lang.String strE = c0063a.e();
            if (!strE.endsWith(".class") || i.u(strE)) {
                this.f[i5] = xVar.G(strE);
            } else {
                int[] iArr = this.j;
                iArr[i5] = iArr[i5] | 2;
                if (hashSet.contains(strE.substring(i3, strE.length() - 6))) {
                    this.f[i5] = qVarG;
                } else {
                    this.f[i5] = xVar.G(strE);
                }
            }
            if (i.s() && c0063a.f()) {
                int[] iArr2 = this.j;
                iArr2[i5] = iArr2[i5] | 1;
            }
            this.i[i5] = c0063a.c().length;
            int iD = (int) (((c0063a.d() + java.util.TimeZone.getDefault().getRawOffset()) / 1000) - iU);
            this.h[i5] = iD;
            i4 = i4;
            if (!zEquals && i4 < iD) {
                i4 = iD;
            }
            this.k[i5] = c0063a.c();
            i5++;
            i3 = 0;
        }
        if (zEquals) {
            return;
        }
        for (int i6 = 0; i6 < size; i6++) {
            this.h[i6] = i4;
        }
    }

    @Override // S20.AbstractC0322e
    public void o(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing file bands...");
        int[] iArr = this.g;
        S20.C0320c c0320c = S20.u.j;
        byte[] bArrE = e("file_name", iArr, c0320c);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from file_name[" + this.g.length + "]");
        byte[] bArrF = f("file_size", this.i, c0320c, c0320c, this.a.C());
        outputStream.write(bArrF);
        S20.K.h("Wrote " + bArrF.length + " bytes from file_size[" + this.i.length + "]");
        if (this.a.A()) {
            byte[] bArrE2 = e("file_modtime", this.h, S20.u.f);
            outputStream.write(bArrE2);
            S20.K.h("Wrote " + bArrE2.length + " bytes from file_modtime[" + this.h.length + "]");
        }
        if (this.a.B()) {
            byte[] bArrE3 = e("file_options", this.j, c0320c);
            outputStream.write(bArrE3);
            S20.K.h("Wrote " + bArrE3.length + " bytes from file_options[" + this.j.length + "]");
        }
        byte[] bArrE4 = e("file_bits", s(this.k), S20.u.d);
        outputStream.write(bArrE4);
        S20.K.h("Wrote " + bArrE4.length + " bytes from file_bits[" + this.k.length + "]");
    }

    public void r() {
        this.g = new int[this.f.length];
        for (int i = 0; i < this.g.length; i++) {
            if (this.f[i].equals(this.n.G(""))) {
                java.lang.String strE = ((S20.C0318a.C0063a) this.l.get(i)).e();
                if (this.m.u(strE)) {
                    this.f[i] = this.n.G(strE);
                    int[] iArr = this.j;
                    iArr[i] = iArr[i] & (-3);
                }
            }
            this.g[i] = this.f[i].a();
        }
    }

    public final int[] s(byte[][] bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        int[] iArr = new int[length];
        int i = 0;
        for (byte[] bArr3 : bArr) {
            int i2 = 0;
            while (true) {
                if (i2 < bArr3.length) {
                    iArr[i] = bArr3[i2] & v60.C1740a.b;
                    i2++;
                    i++;
                }
            }
        }
        return iArr;
    }
}
