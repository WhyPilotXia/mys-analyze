package o40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w {
    public final N30.a a;

    public w(N30.a aVar) {
        this.a = aVar;
    }

    public boolean a() {
        return this.a.f();
    }

    public void b(int i) throws java.io.IOException {
        e(new byte[]{(byte) i});
    }

    public void c(java.io.InputStream inputStream) throws java.io.IOException {
        if (inputStream == null) {
            throw new java.lang.IllegalArgumentException("Input may not be null");
        }
        l("<< ", inputStream);
    }

    @java.lang.Deprecated
    public void d(java.lang.String str) throws java.io.IOException {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Input may not be null");
        }
        e(str.getBytes());
    }

    public void e(byte[] bArr) throws java.io.IOException {
        if (bArr == null) {
            throw new java.lang.IllegalArgumentException("Input may not be null");
        }
        l("<< ", new java.io.ByteArrayInputStream(bArr));
    }

    public void f(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (bArr == null) {
            throw new java.lang.IllegalArgumentException("Input may not be null");
        }
        l("<< ", new java.io.ByteArrayInputStream(bArr, i, i2));
    }

    public void g(int i) throws java.io.IOException {
        j(new byte[]{(byte) i});
    }

    public void h(java.io.InputStream inputStream) throws java.io.IOException {
        if (inputStream == null) {
            throw new java.lang.IllegalArgumentException("Output may not be null");
        }
        l(">> ", inputStream);
    }

    @java.lang.Deprecated
    public void i(java.lang.String str) throws java.io.IOException {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Output may not be null");
        }
        j(str.getBytes());
    }

    public void j(byte[] bArr) throws java.io.IOException {
        if (bArr == null) {
            throw new java.lang.IllegalArgumentException("Output may not be null");
        }
        l(">> ", new java.io.ByteArrayInputStream(bArr));
    }

    public void k(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (bArr == null) {
            throw new java.lang.IllegalArgumentException("Output may not be null");
        }
        l(">> ", new java.io.ByteArrayInputStream(bArr, i, i2));
    }

    public final void l(java.lang.String str, java.io.InputStream inputStream) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            int i = inputStream.read();
            if (i == -1) {
                break;
            }
            if (i == 13) {
                sb.append("[\\r]");
            } else if (i == 10) {
                sb.append("[\\n]\"");
                sb.insert(0, q20.g.g);
                sb.insert(0, str);
                this.a.o(sb.toString());
                sb.setLength(0);
            } else if (i < 32 || i > 127) {
                sb.append("[0x");
                sb.append(java.lang.Integer.toHexString(i));
                sb.append("]");
            } else {
                sb.append((char) i);
            }
        }
        if (sb.length() > 0) {
            sb.append('\"');
            sb.insert(0, '\"');
            sb.insert(0, str);
            this.a.o(sb.toString());
        }
    }
}
