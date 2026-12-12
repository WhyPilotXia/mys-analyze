package j40;

/* renamed from: j40.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1048g implements P30.InterfaceC0313m {
    public static final char[] e = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    public final j40.C1044c a;
    public final P30.InterfaceC0306f b;
    public long c;
    public volatile boolean d;

    public C1048g(j40.EnumC1045d enumC1045d, java.lang.String str, java.nio.charset.Charset charset) {
        str = str == null ? f() : str;
        this.a = new j40.C1044c("form-data", charset, str, enumC1045d == null ? j40.EnumC1045d.STRICT : enumC1045d);
        this.b = new v40.C1653b("Content-Type", h(str, charset));
        this.d = true;
    }

    @Override // P30.InterfaceC0313m
    public P30.InterfaceC0306f a() {
        return this.b;
    }

    @Override // P30.InterfaceC0313m
    public long b() {
        if (this.d) {
            this.c = this.a.i();
            this.d = false;
        }
        return this.c;
    }

    public void c(j40.C1042a c1042a) {
        this.a.a(c1042a);
        this.d = true;
    }

    public void d(java.lang.String str, k40.InterfaceC1081c interfaceC1081c) {
        c(new j40.C1042a(str, interfaceC1081c));
    }

    @Override // P30.InterfaceC0313m
    public boolean e() {
        return !l();
    }

    public java.lang.String f() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Random random = new java.util.Random();
        int iNextInt = random.nextInt(11) + 30;
        for (int i = 0; i < iNextInt; i++) {
            char[] cArr = e;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        return sb.toString();
    }

    @Override // P30.InterfaceC0313m
    public void g() throws java.lang.UnsupportedOperationException, java.io.IOException {
        if (e()) {
            throw new java.lang.UnsupportedOperationException("Streaming entity does not implement #consumeContent()");
        }
    }

    @Override // P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.lang.UnsupportedOperationException, java.io.IOException {
        throw new java.lang.UnsupportedOperationException("Multipart form entity does not implement #getContent()");
    }

    public java.lang.String h(java.lang.String str, java.nio.charset.Charset charset) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("multipart/form-data; boundary=");
        sb.append(str);
        if (charset != null) {
            sb.append(y40.C1889e.E);
            sb.append(charset.name());
        }
        return sb.toString();
    }

    @Override // P30.InterfaceC0313m
    public P30.InterfaceC0306f i() {
        return null;
    }

    @Override // P30.InterfaceC0313m
    public boolean k() {
        return !l();
    }

    @Override // P30.InterfaceC0313m
    public boolean l() {
        java.util.Iterator<j40.C1042a> it = this.a.d().iterator();
        while (it.hasNext()) {
            if (it.next().e().b() < 0) {
                return false;
            }
        }
        return true;
    }

    @Override // P30.InterfaceC0313m
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        this.a.o(outputStream);
    }

    public C1048g(j40.EnumC1045d enumC1045d) {
        this(enumC1045d, null, null);
    }

    public C1048g() {
        this(j40.EnumC1045d.STRICT, null, null);
    }
}
