package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class G {
    public static final R60.c n = R60.e.l(U50.G.class);
    public static final long o = -1;
    public static final java.time.Instant p;
    public static final java.lang.Object q;
    public static final java.time.format.DateTimeFormatter r;
    public static final U50.G s;
    public static final U50.G t;
    public final java.time.Instant a;
    public volatile java.time.Instant b;
    public boolean c;
    public final long d;
    public v60.AbstractC1745f.d e;
    public final java.lang.Object f;
    public final java.io.File g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;

    public class a extends U50.G {
        public a(java.time.Instant instant, java.time.Instant instant2, long j, java.time.Duration duration, java.lang.Object obj) {
            super(instant, instant2, j, duration, obj, null);
        }

        @Override // U50.G
        public boolean e(java.io.File file) {
            return v60.AbstractC1745f.f.o(file);
        }
    }

    static {
        java.time.Instant instantOfEpochMilli = java.time.Instant.ofEpochMilli(-1L);
        p = instantOfEpochMilli;
        java.lang.Object obj = new java.lang.Object();
        q = obj;
        r = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.nnnnnnnnn").withLocale(java.util.Locale.getDefault()).withZone(java.time.ZoneId.systemDefault());
        java.time.Duration duration = java.time.Duration.ZERO;
        s = new U50.G(instantOfEpochMilli, instantOfEpochMilli, -1L, duration, obj);
        java.time.Instant instant = java.time.Instant.EPOCH;
        t = new U50.G.a(instant, instant, 0L, duration, obj);
    }

    public G(java.io.File file) {
        this(file, true);
    }

    public static java.lang.Object c(java.nio.file.attribute.BasicFileAttributes basicFileAttributes) {
        java.lang.Object objFileKey = basicFileAttributes.fileKey();
        return objFileKey == null ? q : objFileKey;
    }

    @java.lang.Deprecated
    public static U50.G m(long j) {
        return new U50.G(java.time.Instant.now(), java.time.Instant.ofEpochMilli(j), -1L, v60.AbstractC1745f.d.d, q);
    }

    public static U50.G n(java.io.File file) {
        return new U50.G(file);
    }

    public static U50.G o(java.time.Instant instant) {
        return new U50.G(java.time.Instant.now(), instant, -1L, v60.AbstractC1745f.d.d, q);
    }

    public static U50.G p(java.io.File file) {
        return new U50.G(file, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(U50.G g) {
        boolean z;
        long j = this.d;
        if (j != -1) {
            long j2 = g.d;
            z = j2 == -1 || j == j2;
        }
        return this.a.equals(g.a) && z && java.util.Objects.equals(this.f, g.f);
    }

    public final long b() {
        long jMax = java.lang.Math.max(this.e.m().toNanos(), this.e.n().toNanos());
        return (jMax * 5) / (jMax < 100000000 ? 2L : 4L);
    }

    public final boolean d(java.lang.Object obj) {
        boolean z = (obj == q || obj.equals(this.f)) ? false : true;
        if (z) {
            n.debug("file={}, FileKey changed from {} to {}", this.g, this.f, obj);
        }
        return z;
    }

    public boolean e(java.io.File file) {
        java.time.Instant instantOfEpochMilli;
        long length;
        java.lang.Object objC;
        try {
            java.nio.file.attribute.BasicFileAttributes basicFileAttributesP = v60.AbstractC1745f.f.p(file);
            instantOfEpochMilli = basicFileAttributesP.lastModifiedTime().toInstant();
            length = basicFileAttributesP.size();
            objC = c(basicFileAttributesP);
        } catch (java.io.IOException unused) {
            instantOfEpochMilli = java.time.Instant.ofEpochMilli(file.lastModified());
            length = file.length();
            objC = q;
        }
        boolean zH = h(length);
        this.h = zH;
        if (zH) {
            return true;
        }
        boolean zD = d(objC);
        this.i = zD;
        if (zD) {
            return true;
        }
        boolean zF = f(instantOfEpochMilli);
        this.j = zF;
        return zF;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof U50.G)) {
            return a((U50.G) obj);
        }
        return false;
    }

    public final boolean f(java.time.Instant instant) {
        boolean zEquals = this.a.equals(instant);
        this.j = !zEquals;
        if (!zEquals) {
            R60.c cVar = n;
            if (cVar.f()) {
                java.io.File file = this.g;
                java.time.format.DateTimeFormatter dateTimeFormatter = r;
                cVar.debug("file={}, lastModified changed from {} to {}", file, dateTimeFormatter.format(this.a), dateTimeFormatter.format(instant));
            }
            return true;
        }
        if (this.c) {
            n.G("file={}, cannot be racily clean", this.g);
            return false;
        }
        if (g(this.b)) {
            n.G("file={}, is racily clean", this.g);
            return true;
        }
        n.G("file={}, is unmodified", this.g);
        return false;
    }

    public final boolean g(java.time.Instant instant) {
        this.m = b();
        long nanos = java.time.Duration.between(this.a, instant).toNanos();
        this.l = nanos;
        this.k = nanos <= this.m;
        R60.c cVar = n;
        if (cVar.f()) {
            java.io.File file = this.g;
            java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(this.k);
            java.time.format.DateTimeFormatter dateTimeFormatter = r;
            cVar.debug("file={}, isRacyClean={}, read={}, lastModified={}, delta={} ns, racy<={} ns", file, boolValueOf, dateTimeFormatter.format(instant), dateTimeFormatter.format(this.a), java.lang.Long.valueOf(this.l), java.lang.Long.valueOf(this.m));
        }
        return this.k;
    }

    public final boolean h(long j) {
        boolean z = (j == -1 || j == this.d) ? false : true;
        if (z) {
            n.debug("file={}, size changed from {} to {} bytes", this.g, java.lang.Long.valueOf(this.d), java.lang.Long.valueOf(j));
        }
        return z;
    }

    public int hashCode() {
        return java.util.Objects.hash(this.a, java.lang.Long.valueOf(this.d), this.f);
    }

    public long i() {
        return this.l;
    }

    @java.lang.Deprecated
    public long j() {
        return this.a.toEpochMilli();
    }

    public java.time.Instant k() {
        return this.a;
    }

    public long l() {
        return this.m;
    }

    public void q(U50.G g) {
        java.time.Instant instant = g.b;
        if (!g(instant)) {
            this.c = true;
        }
        this.b = instant;
    }

    public long r() {
        return this.d;
    }

    public void s() throws java.lang.InterruptedException {
        long nanos = this.e.m().toNanos();
        while (g(java.time.Instant.now())) {
            java.util.concurrent.TimeUnit.NANOSECONDS.sleep(nanos);
        }
    }

    public boolean t() {
        return this.i;
    }

    public java.lang.String toString() {
        if (this == s) {
            return "DIRTY";
        }
        if (this == t) {
            return "MISSING_FILE";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder("FileSnapshot[modified: ");
        java.time.format.DateTimeFormatter dateTimeFormatter = r;
        sb.append(dateTimeFormatter.format(this.a));
        sb.append(", read: ");
        sb.append(dateTimeFormatter.format(this.b));
        sb.append(", size:");
        sb.append(this.d);
        sb.append(", fileKey: ");
        sb.append(this.f);
        sb.append("]");
        return sb.toString();
    }

    public boolean u() {
        return this.j;
    }

    public boolean v() {
        return this.k;
    }

    public boolean w() {
        return this.h;
    }

    public G(java.io.File file, boolean z) {
        this.g = file;
        this.b = java.time.Instant.now();
        this.e = z ? v60.AbstractC1745f.s(file.toPath().getParent()) : v60.AbstractC1745f.d.e;
        try {
            java.nio.file.attribute.BasicFileAttributes basicFileAttributesP = v60.AbstractC1745f.f.p(file);
            java.time.Instant instant = basicFileAttributesP.lastModifiedTime().toInstant();
            this.a = instant;
            long size = basicFileAttributesP.size();
            this.d = size;
            java.lang.Object objC = c(basicFileAttributesP);
            this.f = objC;
            R60.c cVar = n;
            if (cVar.f()) {
                java.time.format.DateTimeFormatter dateTimeFormatter = r;
                cVar.debug("file={}, create new FileSnapshot: lastRead={}, lastModified={}, size={}, fileKey={}", file, dateTimeFormatter.format(this.b), dateTimeFormatter.format(instant), java.lang.Long.valueOf(size), objC.toString());
            }
        } catch (java.io.IOException unused) {
            this.a = java.time.Instant.ofEpochMilli(file.lastModified());
            this.d = file.length();
            this.f = q;
        }
    }

    public G(java.time.Instant instant, java.time.Instant instant2, long j, @A50.a java.time.Duration duration, @A50.a java.lang.Object obj) {
        this.g = null;
        this.b = instant;
        this.a = instant2;
        this.e = new v60.AbstractC1745f.d(duration);
        this.d = j;
        this.f = obj;
    }

    public /* synthetic */ G(java.time.Instant instant, java.time.Instant instant2, long j, java.time.Duration duration, java.lang.Object obj, U50.G g) {
        this(instant, instant2, j, duration, obj);
    }
}
