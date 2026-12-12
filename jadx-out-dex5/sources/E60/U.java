package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class U {

    public static abstract class a extends e60.U {
        @Override // e60.U
        public byte[] e() {
            return k().e();
        }

        @Override // e60.U
        public long g() {
            return k().g();
        }

        @Override // e60.U
        public int h() {
            return k().h();
        }

        @Override // e60.U
        public boolean i() {
            return k().i();
        }

        @Override // e60.U
        public e60.W j() throws java.io.IOException {
            return k().j();
        }

        public abstract e60.U k();
    }

    public static class b extends e60.U {
        public final int a;
        public final byte[] b;

        public b(int i, byte[] bArr) {
            this.a = i;
            this.b = bArr;
        }

        @Override // e60.U
        public byte[] e() {
            return this.b;
        }

        @Override // e60.U
        public long g() {
            return e().length;
        }

        @Override // e60.U
        public int h() {
            return this.a;
        }

        @Override // e60.U
        public boolean i() {
            return false;
        }

        @Override // e60.U
        public e60.W j() {
            return new e60.W.b(this);
        }
    }

    public static byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public void b(java.io.OutputStream outputStream) throws java.io.IOException {
        if (!i()) {
            outputStream.write(e());
            return;
        }
        try {
            e60.W wJ = j();
            try {
                long size = wJ.getSize();
                byte[] bArr = new byte[8192];
                long j = 0;
                while (j < size) {
                    int i = wJ.read(bArr);
                    if (i < 0) {
                        throw new java.io.EOFException();
                    }
                    outputStream.write(bArr, 0, i);
                    j += i;
                }
                if (wJ.read() >= 0) {
                    throw new java.io.EOFException();
                }
                wJ.close();
            } finally {
            }
        } finally {
        }
    }

    public final byte[] c() throws H50.C0257s {
        return a(e());
    }

    public final byte[] d(int i) throws H50.C0257s, java.io.IOException {
        try {
            return a(f(i));
        } catch (java.lang.OutOfMemoryError e) {
            throw new H50.C0257s.c(e);
        }
    }

    public abstract byte[] e() throws H50.C0257s;

    public byte[] f(int i) throws H50.C0257s, java.io.IOException {
        if (!i()) {
            return e();
        }
        try {
            e60.W wJ = j();
            try {
                long size = wJ.getSize();
                long j = i;
                if (j < size) {
                    throw new H50.C0257s.b(j, size);
                }
                if (2147483647L < size) {
                    throw new H50.C0257s.a();
                }
                int i2 = (int) size;
                try {
                    byte[] bArr = new byte[i2];
                    v60.A.c(wJ, bArr, 0, i2);
                    wJ.close();
                    return bArr;
                } catch (java.lang.OutOfMemoryError e) {
                    throw new H50.C0257s.c(e);
                }
            } finally {
            }
        } finally {
        }
    }

    public abstract long g();

    public abstract int h();

    public boolean i() {
        try {
            e();
            return false;
        } catch (H50.C0257s unused) {
            return true;
        }
    }

    public abstract e60.W j() throws java.io.IOException;
}
