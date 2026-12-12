package s20;

/* renamed from: s20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1542a extends java.io.IOException {
    public static final long c = 1;
    public final long a;
    public final int b;

    public C1542a(long j, int i) {
        super(a(j, i));
        this.a = j;
        this.b = i;
    }

    public static java.lang.String a(long j, int i) {
        return j + " kb of memory would be needed; limit was " + i + " kb. If the file is not corrupt, consider increasing the memory limit.";
    }

    public int b() {
        return this.b;
    }

    public long c() {
        return this.a;
    }

    public C1542a(long j, int i, java.lang.Exception exc) {
        super(a(j, i), exc);
        this.a = j;
        this.b = i;
    }
}
