package j40;

/* renamed from: j40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1044c {
    public static final z40.C1927a f;
    public static final z40.C1927a g;
    public static final z40.C1927a h;
    public final java.lang.String a;
    public final java.nio.charset.Charset b;
    public final java.lang.String c;
    public final java.util.List<j40.C1042a> d;
    public final j40.EnumC1045d e;

    /* renamed from: j40.c$a */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[j40.EnumC1045d.values().length];
            a = iArr;
            try {
                iArr[j40.EnumC1045d.STRICT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[j40.EnumC1045d.BROWSER_COMPATIBLE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
        }
    }

    static {
        java.nio.charset.Charset charset = j40.C1046e.f;
        f = c(charset, ": ");
        g = c(charset, L30.a.b);
        h = c(charset, "--");
    }

    public C1044c(java.lang.String str, java.nio.charset.Charset charset, java.lang.String str2, j40.EnumC1045d enumC1045d) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Multipart subtype may not be null");
        }
        if (str2 == null) {
            throw new java.lang.IllegalArgumentException("Multipart boundary may not be null");
        }
        this.a = str;
        this.b = charset == null ? j40.C1046e.f : charset;
        this.c = str2;
        this.d = new java.util.ArrayList();
        this.e = enumC1045d;
    }

    public static z40.C1927a c(java.nio.charset.Charset charset, java.lang.String str) {
        java.nio.ByteBuffer byteBufferEncode = charset.encode(java.nio.CharBuffer.wrap(str));
        z40.C1927a c1927a = new z40.C1927a(byteBufferEncode.remaining());
        c1927a.c(byteBufferEncode.array(), byteBufferEncode.position(), byteBufferEncode.remaining());
        return c1927a;
    }

    public static void j(java.lang.String str, java.io.OutputStream outputStream) throws java.io.IOException {
        l(c(j40.C1046e.f, str), outputStream);
    }

    public static void k(java.lang.String str, java.nio.charset.Charset charset, java.io.OutputStream outputStream) throws java.io.IOException {
        l(c(charset, str), outputStream);
    }

    public static void l(z40.C1927a c1927a, java.io.OutputStream outputStream) throws java.io.IOException {
        outputStream.write(c1927a.e(), 0, c1927a.o());
    }

    public static void m(j40.C1047f c1047f, java.io.OutputStream outputStream) throws java.io.IOException {
        j(c1047f.b(), outputStream);
        l(f, outputStream);
        j(c1047f.a(), outputStream);
        l(g, outputStream);
    }

    public static void n(j40.C1047f c1047f, java.nio.charset.Charset charset, java.io.OutputStream outputStream) throws java.io.IOException {
        k(c1047f.b(), charset, outputStream);
        l(f, outputStream);
        k(c1047f.a(), charset, outputStream);
        l(g, outputStream);
    }

    public void a(j40.C1042a c1042a) {
        if (c1042a == null) {
            return;
        }
        this.d.add(c1042a);
    }

    public final void b(j40.EnumC1045d enumC1045d, java.io.OutputStream outputStream, boolean z) throws java.io.IOException {
        z40.C1927a c1927aC = c(this.b, e());
        for (j40.C1042a c1042a : this.d) {
            l(h, outputStream);
            l(c1927aC, outputStream);
            l(g, outputStream);
            j40.C1043b c1043bF = c1042a.f();
            int i = j40.C1044c.a.a[enumC1045d.ordinal()];
            if (i == 1) {
                java.util.Iterator<j40.C1047f> it = c1043bF.iterator();
                while (it.hasNext()) {
                    m(it.next(), outputStream);
                }
            } else if (i == 2) {
                n(c1042a.f().d(j40.C1046e.c), this.b, outputStream);
                if (c1042a.e().a() != null) {
                    n(c1042a.f().d("Content-Type"), this.b, outputStream);
                }
            }
            z40.C1927a c1927a = g;
            l(c1927a, outputStream);
            if (z) {
                c1042a.e().writeTo(outputStream);
            }
            l(c1927a, outputStream);
        }
        z40.C1927a c1927a2 = h;
        l(c1927a2, outputStream);
        l(c1927aC, outputStream);
        l(c1927a2, outputStream);
        l(g, outputStream);
    }

    public java.util.List<j40.C1042a> d() {
        return this.d;
    }

    public java.lang.String e() {
        return this.c;
    }

    public java.nio.charset.Charset f() {
        return this.b;
    }

    public j40.EnumC1045d g() {
        return this.e;
    }

    public java.lang.String h() {
        return this.a;
    }

    public long i() {
        java.util.Iterator<j40.C1042a> it = this.d.iterator();
        long j = 0;
        while (it.hasNext()) {
            long jB = it.next().e().b();
            if (jB < 0) {
                return -1L;
            }
            j += jB;
        }
        try {
            b(this.e, new java.io.ByteArrayOutputStream(), false);
            return j + r0.toByteArray().length;
        } catch (java.io.IOException unused) {
            return -1L;
        }
    }

    public void o(java.io.OutputStream outputStream) throws java.io.IOException {
        b(this.e, outputStream, true);
    }

    public C1044c(java.lang.String str, java.nio.charset.Charset charset, java.lang.String str2) {
        this(str, charset, str2, j40.EnumC1045d.STRICT);
    }

    public C1044c(java.lang.String str, java.lang.String str2) {
        this(str, null, str2);
    }
}
