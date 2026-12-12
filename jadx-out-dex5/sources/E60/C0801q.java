package e60;

/* renamed from: e60.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0801q {
    public static final e60.M[] h = new e60.M[0];
    public static final byte[] i = e60.C0805v.d(e60.C0805v.h);
    public static final byte[] j = e60.C0805v.d("parent");
    public static final byte[] k = e60.C0805v.d("author");
    public static final byte[] l = e60.C0805v.d("committer");
    public static final byte[] m = e60.C0805v.d("gpgsig");
    public static final byte[] n = e60.C0805v.d("encoding");
    public e60.M a;
    public e60.X c;
    public e60.X d;
    public e60.C0776D e;
    public java.lang.String f;
    public e60.M[] b = h;
    public java.nio.charset.Charset g = java.nio.charset.StandardCharsets.UTF_8;

    public static void v(java.lang.String str, java.io.OutputStream outputStream) throws java.io.IOException, java.lang.IllegalArgumentException {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\n') {
                if (cCharAt == '\r') {
                    int i3 = i2 + 1;
                    if (i3 < length && str.charAt(i3) == '\n') {
                        i2 = i3;
                    }
                    if (i2 + 1 < length) {
                        outputStream.write(10);
                        outputStream.write(32);
                    }
                } else {
                    if (cCharAt > 127) {
                        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().c8, str));
                    }
                    outputStream.write(cCharAt);
                }
            } else if (i2 + 1 < length) {
                outputStream.write(10);
                outputStream.write(32);
            }
            i2++;
        }
    }

    public void a(e60.AbstractC0782b abstractC0782b) {
        e60.M[] mArr = this.b;
        if (mArr.length == 0) {
            p(abstractC0782b);
            return;
        }
        e60.M[] mArr2 = new e60.M[mArr.length + 1];
        java.lang.System.arraycopy(mArr, 0, mArr2, 0, mArr.length);
        mArr2[this.b.length] = abstractC0782b.e();
        this.b = mArr2;
    }

    public byte[] b() throws java.io.IOException, java.lang.IllegalArgumentException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.io.OutputStreamWriter outputStreamWriter = new java.io.OutputStreamWriter(byteArrayOutputStream, e());
        try {
            byteArrayOutputStream.write(i);
            byteArrayOutputStream.write(32);
            i().p(byteArrayOutputStream);
            byteArrayOutputStream.write(10);
            for (e60.M m2 : h()) {
                byteArrayOutputStream.write(j);
                byteArrayOutputStream.write(32);
                m2.p(byteArrayOutputStream);
                byteArrayOutputStream.write(10);
            }
            byteArrayOutputStream.write(k);
            byteArrayOutputStream.write(32);
            outputStreamWriter.write(c().h());
            outputStreamWriter.flush();
            byteArrayOutputStream.write(10);
            byteArrayOutputStream.write(l);
            byteArrayOutputStream.write(32);
            outputStreamWriter.write(d().h());
            outputStreamWriter.flush();
            byteArrayOutputStream.write(10);
            if (f() != null) {
                byteArrayOutputStream.write(m);
                byteArrayOutputStream.write(32);
                v(f().a(), byteArrayOutputStream);
                byteArrayOutputStream.write(10);
            }
            if (!v60.Y.a(e(), java.nio.charset.StandardCharsets.UTF_8)) {
                byteArrayOutputStream.write(n);
                byteArrayOutputStream.write(32);
                byteArrayOutputStream.write(e60.C0805v.d(e().name()));
                byteArrayOutputStream.write(10);
            }
            byteArrayOutputStream.write(10);
            if (g() != null) {
                outputStreamWriter.write(g());
                outputStreamWriter.flush();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public e60.X c() {
        return this.c;
    }

    public e60.X d() {
        return this.d;
    }

    public java.nio.charset.Charset e() {
        return this.g;
    }

    public e60.C0776D f() {
        return this.e;
    }

    public java.lang.String g() {
        return this.f;
    }

    public e60.M[] h() {
        return this.b;
    }

    public e60.M i() {
        return this.a;
    }

    public void j(e60.X x) {
        this.c = x;
    }

    public void k(e60.X x) {
        this.d = x;
    }

    @java.lang.Deprecated
    public void l(java.lang.String str) {
        this.g = java.nio.charset.Charset.forName(str);
    }

    public void m(java.nio.charset.Charset charset) {
        this.g = charset;
    }

    public void n(e60.C0776D c0776d) {
        this.e = c0776d;
    }

    public void o(java.lang.String str) {
        this.f = str;
    }

    public void p(e60.AbstractC0782b abstractC0782b) {
        this.b = new e60.M[]{abstractC0782b.e()};
    }

    public void q(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) {
        this.b = new e60.M[]{abstractC0782b.e(), abstractC0782b2.e()};
    }

    public void r(java.util.List<? extends e60.AbstractC0782b> list) {
        this.b = new e60.M[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.b[i2] = list.get(i2).e();
        }
    }

    public void s(e60.M... mArr) {
        this.b = new e60.M[mArr.length];
        for (int i2 = 0; i2 < mArr.length; i2++) {
            this.b[i2] = mArr[i2].e();
        }
    }

    public void t(e60.AbstractC0782b abstractC0782b) {
        this.a = abstractC0782b.e();
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Commit");
        sb.append("={\n");
        sb.append("tree ");
        e60.M m2 = this.a;
        sb.append(m2 != null ? m2.Q() : "NOT_SET");
        sb.append(b60.C0535b.h);
        for (e60.M m3 : this.b) {
            sb.append("parent ");
            sb.append(m3.Q());
            sb.append(b60.C0535b.h);
        }
        sb.append("author ");
        e60.X x = this.c;
        sb.append(x != null ? x.toString() : "NOT_SET");
        sb.append(b60.C0535b.h);
        sb.append("committer ");
        e60.X x2 = this.d;
        sb.append(x2 != null ? x2.toString() : "NOT_SET");
        sb.append(b60.C0535b.h);
        sb.append("gpgSignature ");
        e60.C0776D c0776d = this.e;
        sb.append(c0776d != null ? c0776d.toString() : "NOT_SET");
        sb.append(b60.C0535b.h);
        java.nio.charset.Charset charset = this.g;
        if (charset != null && !v60.Y.a(charset, java.nio.charset.StandardCharsets.UTF_8)) {
            sb.append("encoding ");
            sb.append(this.g.name());
            sb.append(b60.C0535b.h);
        }
        sb.append(b60.C0535b.h);
        java.lang.String str = this.f;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public byte[] u() throws java.io.UnsupportedEncodingException {
        return b();
    }
}
