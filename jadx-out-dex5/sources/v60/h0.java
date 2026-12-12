package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class h0 extends java.io.OutputStream {
    public static final int e = 1048576;
    public java.util.ArrayList<v60.h0.b> a;
    public int b;
    public int c;
    public java.io.OutputStream d;

    public class a extends v60.h0.c {
        public final /* synthetic */ v60.h0 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(v60.h0 h0Var, v60.h0 h0Var2) {
            super();
            this.f = h0Var2;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            super.close();
            this.f.b();
        }
    }

    public static class d extends v60.h0 {
        public d(int i) {
            super(i);
        }

        @Override // v60.h0
        public java.io.OutputStream o() throws java.io.IOException {
            throw new java.io.IOException(P50.a.d().r5);
        }

        public d(int i, int i2) {
            super(i, i2);
        }
    }

    public static class e extends v60.h0 {
        public final java.io.File f;
        public java.io.File g;

        public class a extends java.io.FileInputStream {
            public a(java.io.File file) throws java.io.FileNotFoundException {
                super(file);
            }

            @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws java.io.IOException {
                super.close();
                v60.h0.e.this.b();
            }
        }

        public e(java.io.File file) {
            this(file, 1048576);
        }

        @Override // v60.h0
        public void B(java.io.OutputStream outputStream, e60.Y y) throws java.io.IOException {
            if (this.g == null) {
                super.B(outputStream, y);
                return;
            }
            if (y == null) {
                y = e60.J.b;
            }
            try {
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(this.g);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i < 0) {
                            return;
                        }
                        outputStream.write(bArr, 0, i);
                        y.update(i / 1024);
                    }
                } finally {
                    fileInputStream.close();
                }
            } finally {
            }
        }

        @Override // v60.h0
        public void b() {
            super.b();
            java.io.File file = this.g;
            if (file != null) {
                try {
                    if (!file.delete()) {
                        this.g.deleteOnExit();
                    }
                } finally {
                    this.g = null;
                }
            }
        }

        @Override // v60.h0
        public long f() {
            java.io.File file = this.g;
            return file == null ? super.f() : file.length();
        }

        @Override // v60.h0
        public java.io.InputStream g() throws java.io.IOException {
            return this.g == null ? super.g() : new java.io.FileInputStream(this.g);
        }

        @Override // v60.h0
        public java.io.InputStream j() throws java.io.IOException {
            return this.g == null ? super.j() : new v60.h0.e.a(this.g);
        }

        @Override // v60.h0
        public java.io.OutputStream o() throws java.io.IOException {
            this.g = java.io.File.createTempFile("jgit_", ".buf", this.f);
            return new java.io.BufferedOutputStream(new java.io.FileOutputStream(this.g));
        }

        @Override // v60.h0
        public byte[] x() throws java.io.IOException {
            if (this.g == null) {
                return super.x();
            }
            long jF = f();
            if (2147483647L < jF) {
                throw new java.lang.OutOfMemoryError(P50.a.d().L6);
            }
            int i = (int) jF;
            byte[] bArr = new byte[i];
            try {
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(this.g);
                try {
                    v60.A.c(fileInputStream, bArr, 0, i);
                    return bArr;
                } finally {
                    fileInputStream.close();
                }
            } finally {
            }
        }

        public e(java.io.File file, int i) {
            super(i);
            this.f = file;
        }
    }

    public h0(int i) {
        this(i, i);
    }

    public void B(java.io.OutputStream outputStream, e60.Y y) throws java.io.IOException {
        if (y == null) {
            y = e60.J.b;
        }
        java.util.Iterator<v60.h0.b> it = this.a.iterator();
        while (it.hasNext()) {
            v60.h0.b next = it.next();
            outputStream.write(next.a, 0, next.b);
            y.update(next.b / 1024);
        }
    }

    public void a(java.io.InputStream inputStream) throws java.io.IOException {
        if (this.a != null) {
            while (true) {
                v60.h0.b bVarE = e();
                if (bVarE.a()) {
                    if (r()) {
                        break;
                    }
                    bVarE = new v60.h0.b();
                    this.a.add(bVarE);
                }
                byte[] bArr = bVarE.a;
                int i = bVarE.b;
                int i2 = inputStream.read(bArr, i, bArr.length - i);
                if (i2 < 1) {
                    return;
                } else {
                    bVarE.b += i2;
                }
            }
        }
        byte[] bArr2 = new byte[8192];
        while (true) {
            int i3 = inputStream.read(bArr2);
            if (i3 <= 0) {
                return;
            } else {
                this.d.write(bArr2, 0, i3);
            }
        }
    }

    public void b() {
        this.a = null;
        java.io.OutputStream outputStream = this.d;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (java.io.IOException unused) {
            } catch (java.lang.Throwable th) {
                this.d = null;
                throw th;
            }
            this.d = null;
        }
    }

    public void c() throws java.io.IOException {
        if (this.d == null) {
            w();
        }
        this.d.flush();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        java.io.OutputStream outputStream = this.d;
        if (outputStream != null) {
            try {
                outputStream.close();
            } finally {
                this.d = null;
            }
        }
    }

    public final long d() {
        return ((this.a.size() - 1) * 8192) + e().b;
    }

    public final v60.h0.b e() {
        return this.a.get(r0.size() - 1);
    }

    public long f() {
        return d();
    }

    public java.io.InputStream g() throws java.io.IOException {
        return new v60.h0.c();
    }

    public java.io.InputStream j() throws java.io.IOException {
        return new v60.h0.a(this, this);
    }

    public abstract java.io.OutputStream o() throws java.io.IOException;

    public final boolean r() throws java.io.IOException {
        if (d() < this.b) {
            return false;
        }
        w();
        return true;
    }

    public void s() {
        if (this.d != null) {
            b();
        }
        java.util.ArrayList<v60.h0.b> arrayList = this.a;
        if (arrayList != null) {
            arrayList.clear();
        } else {
            this.a = new java.util.ArrayList<>(this.c);
        }
        this.a.add(new v60.h0.b(java.lang.Math.min(this.b, 8192)));
    }

    public final void w() throws java.io.IOException {
        this.d = o();
        v60.h0.b bVarRemove = this.a.remove(r0.size() - 1);
        java.util.Iterator<v60.h0.b> it = this.a.iterator();
        while (it.hasNext()) {
            v60.h0.b next = it.next();
            this.d.write(next.a, 0, next.b);
        }
        this.a = null;
        java.io.BufferedOutputStream bufferedOutputStream = new java.io.BufferedOutputStream(this.d, 8192);
        this.d = bufferedOutputStream;
        bufferedOutputStream.write(bVarRemove.a, 0, bVarRemove.b);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        java.io.OutputStream outputStream = this.d;
        if (outputStream != null) {
            outputStream.write(i);
            return;
        }
        v60.h0.b bVarE = e();
        if (bVarE.a()) {
            if (r()) {
                this.d.write(i);
                return;
            } else {
                bVarE = new v60.h0.b();
                this.a.add(bVarE);
            }
        }
        byte[] bArr = bVarE.a;
        int i2 = bVarE.b;
        bVarE.b = i2 + 1;
        bArr[i2] = (byte) i;
    }

    public byte[] x() throws java.io.IOException {
        long jF = f();
        if (2147483647L < jF) {
            throw new java.lang.OutOfMemoryError(P50.a.d().L6);
        }
        byte[] bArr = new byte[(int) jF];
        java.util.Iterator<v60.h0.b> it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            v60.h0.b next = it.next();
            java.lang.System.arraycopy(next.a, 0, bArr, i, next.b);
            i += next.b;
        }
        return bArr;
    }

    public byte[] z(int i) throws java.io.IOException {
        long jMin = java.lang.Math.min(f(), i);
        if (2147483647L < jMin) {
            throw new java.lang.OutOfMemoryError(P50.a.d().L6);
        }
        byte[] bArr = new byte[(int) jMin];
        java.util.Iterator<v60.h0.b> it = this.a.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            v60.h0.b next = it.next();
            java.lang.System.arraycopy(next.a, 0, bArr, i2, next.b);
            i2 += next.b;
        }
        return bArr;
    }

    public static class b {
        public static final int c = 8192;
        public final byte[] a;
        public int b;

        public b() {
            this.a = new byte[8192];
        }

        public boolean a() {
            return this.b == this.a.length;
        }

        public b(int i) {
            this.a = new byte[i];
        }
    }

    public h0(int i, int i2) {
        if (i > i2) {
            throw new java.lang.IllegalArgumentException();
        }
        this.b = i2;
        this.c = ((i - 1) / 8192) + 1;
        s();
    }

    public class c extends java.io.InputStream {
        public byte[] a;
        public int b;
        public v60.h0.b c;
        public int d;

        public c() {
            this.c = v60.h0.this.a.get(this.b);
        }

        public final boolean a() {
            int i = this.b + 1;
            this.b = i;
            if (i >= v60.h0.this.a.size()) {
                return false;
            }
            this.c = v60.h0.this.a.get(this.b);
            this.d = 0;
            return true;
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            if (this.a == null) {
                this.a = new byte[1];
            }
            if (read(this.a) == 1) {
                return this.a[0] & v60.C1740a.b;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public long skip(long j) throws java.io.IOException {
            long j2 = 0;
            while (0 < j) {
                int iMin = (int) java.lang.Math.min(this.c.b - this.d, j);
                if (iMin <= 0) {
                    if (!a()) {
                        break;
                    }
                } else {
                    this.d += iMin;
                    long j3 = iMin;
                    j2 += j3;
                    j -= j3;
                }
            }
            return j2;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
            int i3 = 0;
            if (i2 == 0) {
                return 0;
            }
            while (i2 > 0) {
                int iMin = java.lang.Math.min(this.c.b - this.d, i2);
                if (iMin > 0) {
                    java.lang.System.arraycopy(this.c.a, this.d, bArr, i, iMin);
                    this.d += iMin;
                    i += iMin;
                    i2 -= iMin;
                    i3 += iMin;
                } else if (!a()) {
                    break;
                }
            }
            if (i3 > 0) {
                return i3;
            }
            return -1;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.d == null) {
            while (i2 > 0) {
                v60.h0.b bVarE = e();
                if (bVarE.a()) {
                    if (r()) {
                        break;
                    }
                    bVarE = new v60.h0.b();
                    this.a.add(bVarE);
                }
                int iMin = java.lang.Math.min(bVarE.a.length - bVarE.b, i2);
                java.lang.System.arraycopy(bArr, i, bVarE.a, bVarE.b, iMin);
                bVarE.b += iMin;
                i2 -= iMin;
                i += iMin;
            }
        }
        if (i2 > 0) {
            this.d.write(bArr, i, i2);
        }
    }
}
