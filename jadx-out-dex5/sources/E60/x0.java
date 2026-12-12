package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class x0 {
    public e60.M a;
    public int b = -1;
    public java.lang.String c;
    public e60.X d;
    public java.lang.String e;

    public byte[] a() {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.lang.Throwable th = null;
        try {
            java.io.OutputStreamWriter outputStreamWriter = new java.io.OutputStreamWriter(byteArrayOutputStream, java.nio.charset.StandardCharsets.UTF_8);
            try {
                outputStreamWriter.write("object ");
                c().q(outputStreamWriter);
                outputStreamWriter.write(10);
                outputStreamWriter.write("type ");
                outputStreamWriter.write(e60.C0805v.g(d()));
                outputStreamWriter.write(b60.C0535b.h);
                outputStreamWriter.write("tag ");
                outputStreamWriter.write(e());
                outputStreamWriter.write(b60.C0535b.h);
                if (f() != null) {
                    outputStreamWriter.write("tagger ");
                    outputStreamWriter.write(f().h());
                    outputStreamWriter.write(10);
                }
                outputStreamWriter.write(10);
                if (b() != null) {
                    outputStreamWriter.write(b());
                }
                outputStreamWriter.close();
                return byteArrayOutputStream.toByteArray();
            } catch (java.lang.Throwable th2) {
                outputStreamWriter.close();
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th.addSuppressed(th3);
                } catch (java.io.IOException e) {
                    throw new java.lang.RuntimeException(e);
                }
            }
            throw null;
        }
    }

    public java.lang.String b() {
        return this.e;
    }

    public e60.M c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public java.lang.String e() {
        return this.c;
    }

    public e60.X f() {
        return this.d;
    }

    public void g(java.lang.String str) {
        this.e = str;
    }

    public void h(e60.AbstractC0782b abstractC0782b, int i) {
        this.a = abstractC0782b.e();
        this.b = i;
    }

    public void i(m60.J j) {
        h(j, j.V0());
    }

    public void j(java.lang.String str) {
        this.c = str;
    }

    public void k(e60.X x) {
        this.d = x;
    }

    public byte[] l() {
        return a();
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Tag");
        sb.append("={\n");
        sb.append("object ");
        e60.M m = this.a;
        sb.append(m != null ? m.Q() : "NOT_SET");
        sb.append(b60.C0535b.h);
        sb.append("type ");
        sb.append(this.a != null ? e60.C0805v.g(this.b) : "NOT_SET");
        sb.append(b60.C0535b.h);
        sb.append("tag ");
        java.lang.String str = this.c;
        sb.append(str != null ? str : "NOT_SET");
        sb.append(b60.C0535b.h);
        if (this.d != null) {
            sb.append("tagger ");
            sb.append(this.d);
            sb.append(b60.C0535b.h);
        }
        sb.append(b60.C0535b.h);
        java.lang.String str2 = this.e;
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }
}
