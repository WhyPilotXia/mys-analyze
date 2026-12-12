package u20;

/* renamed from: u20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1609a implements t20.InterfaceC1576a {
    public static final java.lang.String g = "!<arch>\n";
    public static final java.lang.String h = "`\n";
    public static final int i = 33188;
    public final java.lang.String a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;

    public C1609a(java.lang.String str, long j) {
        this(str, j, 0, 0, 33188, java.lang.System.currentTimeMillis() / 1000);
    }

    public int a() {
        return this.c;
    }

    @Override // t20.InterfaceC1576a
    public java.util.Date b() {
        return new java.util.Date(c() * 1000);
    }

    public long c() {
        return this.e;
    }

    public long d() {
        return this.f;
    }

    public int e() {
        return this.d;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u20.C1609a c1609a = (u20.C1609a) obj;
        java.lang.String str = this.a;
        return str == null ? c1609a.a == null : str.equals(c1609a.a);
    }

    public int f() {
        return this.b;
    }

    @Override // t20.InterfaceC1576a
    public java.lang.String getName() {
        return this.a;
    }

    @Override // t20.InterfaceC1576a
    public long getSize() {
        return d();
    }

    public int hashCode() {
        return java.util.Objects.hash(this.a);
    }

    @Override // t20.InterfaceC1576a
    public boolean isDirectory() {
        return false;
    }

    public C1609a(java.lang.String str, long j, int i2, int i3, int i4, long j2) {
        this.a = str;
        if (j >= 0) {
            this.f = j;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = j2;
            return;
        }
        throw new java.lang.IllegalArgumentException("length must not be negative");
    }

    public C1609a(java.io.File file, java.lang.String str) {
        this(str, file.isFile() ? file.length() : 0L, 0, 0, 33188, file.lastModified() / 1000);
    }

    public C1609a(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        this(str, java.nio.file.Files.isRegularFile(path, linkOptionArr) ? java.nio.file.Files.size(path) : 0L, 0, 0, 33188, java.nio.file.Files.getLastModifiedTime(path, linkOptionArr).toMillis() / 1000);
    }
}
