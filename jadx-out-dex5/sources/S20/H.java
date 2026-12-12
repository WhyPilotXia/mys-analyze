package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H extends S20.E implements W20.a.c {
    public final S20.I B = new S20.I();

    @Override // W20.a.c
    public void d(java.util.jar.JarFile jarFile, java.io.OutputStream outputStream) throws java.io.IOException {
        if (jarFile == null || outputStream == null) {
            throw new java.lang.IllegalArgumentException("Must specify both input and output streams");
        }
        h(0.0d);
        try {
            new S20.C0318a(jarFile, outputStream, this.B).e();
            h(1.0d);
        } catch (S20.G e) {
            throw new java.io.IOException("Failed to pack Jar:" + java.lang.String.valueOf(e));
        }
    }

    @Override // W20.a.c
    public void e(java.util.jar.JarInputStream jarInputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        if (jarInputStream == null || outputStream == null) {
            throw new java.lang.IllegalArgumentException("Must specify both input and output streams");
        }
        h(0.0d);
        try {
            new S20.C0318a(jarInputStream, outputStream, new S20.I()).e();
            h(1.0d);
            jarInputStream.close();
        } catch (S20.G e) {
            throw new java.io.IOException("Failed to pack Jar:" + java.lang.String.valueOf(e));
        }
    }

    @Override // S20.E
    public void i(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        super.i(str, obj, obj2);
        if (obj2 == null || obj2.equals(obj)) {
            return;
        }
        if (str.startsWith(W20.a.c.a)) {
            this.B.a(str.substring(21), (java.lang.String) obj2);
            return;
        }
        if (str.startsWith(W20.a.c.b)) {
            this.B.b(str.substring(20), (java.lang.String) obj2);
            return;
        }
        if (str.equals(W20.a.c.c)) {
            this.B.y((java.lang.String) obj2);
            return;
        }
        if (str.equals(W20.a.c.d)) {
            this.B.z(java.lang.Integer.parseInt((java.lang.String) obj2));
            return;
        }
        if (str.startsWith(W20.a.c.g)) {
            this.B.c(str.substring(21), (java.lang.String) obj2);
            return;
        }
        if (str.equals(W20.a.c.i)) {
            this.B.B(java.lang.Boolean.parseBoolean((java.lang.String) obj2));
            return;
        }
        if (str.startsWith(W20.a.c.k)) {
            this.B.d(str.substring(22), (java.lang.String) obj2);
            return;
        }
        if (str.equals(W20.a.c.l)) {
            this.B.D((java.lang.String) obj2);
            return;
        }
        if (str.startsWith(W20.a.c.n)) {
            if (obj != null && !obj.equals("")) {
                this.B.x((java.lang.String) obj);
            }
            this.B.f((java.lang.String) obj2);
            return;
        }
        if (str.equals(W20.a.c.p)) {
            this.B.F(java.lang.Long.parseLong((java.lang.String) obj2));
        } else if (str.equals(W20.a.c.s)) {
            this.B.H((java.lang.String) obj2);
        }
    }
}
