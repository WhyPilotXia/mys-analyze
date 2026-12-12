package G30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class k {
    public static final long b = -1;
    public long a = -1;

    public static class a extends G30.k {
        public final byte[] c;
        public final java.lang.String d;

        public a(java.lang.String str, byte[] bArr) {
            this.d = str;
            this.c = bArr;
        }

        @Override // G30.k
        public java.lang.String a() {
            return this.d;
        }

        @Override // G30.k
        public int b() {
            return this.c.length;
        }

        @Override // G30.k
        public void e(b30.e eVar) throws Z20.i, java.io.IOException {
            eVar.write(this.c);
        }

        public void f(byte[] bArr) throws Z20.i {
            byte[] bArr2 = this.c;
            if (bArr2.length == bArr.length) {
                java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                return;
            }
            throw new Z20.i("Updated data size mismatch: " + this.c.length + " vs. " + bArr.length);
        }
    }

    public abstract java.lang.String a();

    public abstract int b();

    public long c() {
        return this.a;
    }

    public void d(long j) {
        this.a = j;
    }

    public abstract void e(b30.e eVar) throws Z20.i, java.io.IOException;
}
