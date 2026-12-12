package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class h {

    public static class a extends z30.h.b {
        public final c30.C0544c e;

        public a(long j, int i, c30.C0544c c0544c) {
            super(j, i, Z20.m.a);
            this.e = c0544c;
        }

        @Override // z30.h.b, z30.e
        public java.lang.String b() {
            return "Tiff image data: " + e() + " bytes";
        }

        @Override // z30.e.a
        public byte[] d() {
            try {
                return this.e.c(this.a, this.b);
            } catch (java.io.IOException unused) {
                return Z20.m.a;
            }
        }
    }

    public static class b extends z30.e.a {
        public b(long j, int i, byte[] bArr) {
            super(j, i, bArr);
        }

        @Override // z30.e
        public java.lang.String b() {
            return "Tiff image data: " + e() + " bytes";
        }
    }

    public static class c extends z30.h {
        public final z30.e.a[] a;
        public final int b;

        public c(z30.e.a[] aVarArr, int i) {
            this.a = aVarArr;
            this.b = i;
        }

        @Override // z30.h
        public B30.d c(z30.C1926c c1926c, D30.a aVar, int i, int[] iArr, int i2, int i3, int i4, int i5, int i6, A30.u uVar, java.nio.ByteOrder byteOrder) throws Z20.h, java.io.IOException {
            return new B30.b(c1926c, aVar, i, iArr, i2, i3, z30.h.b(c1926c), i4, i5, i6, uVar, byteOrder, this.b, this);
        }

        @Override // z30.h
        public z30.e.a[] d() {
            return this.a;
        }

        @Override // z30.h
        public boolean e() {
            return true;
        }

        public z30.e.a f(int i) {
            return this.a[i];
        }

        public int g() {
            return this.a.length;
        }
    }

    public static class d extends z30.h {
        public final z30.e.a[] a;
        public final int b;
        public final int c;

        public d(z30.e.a[] aVarArr, int i, int i2) {
            this.a = aVarArr;
            this.b = i;
            this.c = i2;
        }

        @Override // z30.h
        public B30.d c(z30.C1926c c1926c, D30.a aVar, int i, int[] iArr, int i2, int i3, int i4, int i5, int i6, A30.u uVar, java.nio.ByteOrder byteOrder) throws Z20.h, java.io.IOException {
            return new B30.c(c1926c, aVar, this.b, this.c, i, iArr, i2, i3, z30.h.b(c1926c), i4, i5, i6, uVar, byteOrder, this);
        }

        @Override // z30.h
        public z30.e.a[] d() {
            return this.a;
        }

        @Override // z30.h
        public boolean e() {
            return false;
        }

        public int f() {
            return this.c;
        }

        public int g() {
            return this.b;
        }
    }

    public static int b(z30.C1926c c1926c) throws Z20.h {
        short[] sArrI = c1926c.I(A30.v.L1, false);
        if (sArrI == null || sArrI.length <= 0) {
            return 0;
        }
        return sArrI[0];
    }

    public abstract B30.d c(z30.C1926c c1926c, D30.a aVar, int i, int[] iArr, int i2, int i3, int i4, int i5, int i6, A30.u uVar, java.nio.ByteOrder byteOrder) throws Z20.h, java.io.IOException;

    public abstract z30.e.a[] d();

    public abstract boolean e();
}
