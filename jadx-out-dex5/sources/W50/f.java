package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public final long a;
    public final int b;
    public final java.lang.ref.ReferenceQueue<byte[]> c = new java.lang.ref.ReferenceQueue<>();
    public long d;

    public static class a extends java.lang.ref.SoftReference<byte[]> {
        public final int a;

        public a(byte[] bArr, java.lang.ref.ReferenceQueue<byte[]> referenceQueue) {
            super(bArr, referenceQueue);
            this.a = bArr.length;
        }
    }

    public f(p60.C1432a c1432a) {
        this.a = c1432a.m();
        this.b = c1432a.l();
    }

    public W50.f.a a(byte[] bArr, int i, int i2) {
        byte[] bArrE = e(bArr, i);
        if (i2 != bArrE.length) {
            this.d = (this.d - i2) + bArrE.length;
        }
        return new W50.f.a(bArrE, this.c);
    }

    public boolean b(int i, W50.p pVar, W50.p pVar2) {
        long j = this.a;
        if (0 < j) {
            long j2 = i;
            if (j < this.d + j2) {
                c();
                long j3 = this.a;
                if (0 < j3 && j3 < this.d + j2) {
                    return false;
                }
            }
        }
        if (i < this.b) {
            this.d += i;
            return true;
        }
        if ((i >> 10) >= (pVar.m1() >> 20) + (pVar2.m1() >> 21)) {
            return false;
        }
        this.d += i;
        return true;
    }

    public final void c() {
        while (true) {
            if (((W50.f.a) this.c.poll()) == null) {
                return;
            } else {
                this.d -= r0.a;
            }
        }
    }

    public void d(int i) {
        this.d -= i;
    }

    public byte[] e(byte[] bArr, int i) {
        if (bArr.length == i) {
            return bArr;
        }
        byte[] bArr2 = new byte[i];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }
}
