package Js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k {
    public final long a;
    public final long b;

    @D60.m
    public final Js.j c;
    public final boolean d;

    public k(long j, long j2, @D60.m Js.j jVar, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = jVar;
        this.d = z;
    }

    public static /* synthetic */ Js.k f(Js.k kVar, long j, long j2, Js.j jVar, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            j = kVar.a;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = kVar.b;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            jVar = kVar.c;
        }
        Js.j jVar2 = jVar;
        if ((i & 8) != 0) {
            z = kVar.d;
        }
        return kVar.e(j3, j4, jVar2, z);
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    @D60.m
    public final Js.j c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }

    @D60.l
    public final Js.k e(long j, long j2, @D60.m Js.j jVar, boolean z) {
        return new Js.k(j, j2, jVar, z);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Js.k)) {
            return false;
        }
        Js.k kVar = (Js.k) obj;
        return this.a == kVar.a && this.b == kVar.b && this.c == kVar.c && this.d == kVar.d;
    }

    public final long g() {
        return this.b;
    }

    @D60.m
    public final Js.j h() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((java.lang.Long.hashCode(this.a) * 31) + java.lang.Long.hashCode(this.b)) * 31;
        Js.j jVar = this.c;
        int iHashCode2 = (iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        boolean z = this.d;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode2 + i;
    }

    public final long i() {
        return this.a;
    }

    public final boolean j() {
        return this.d;
    }

    @D60.l
    public java.lang.String toString() {
        return "JankRecord(timestamp=" + this.a + ", frameDuration=" + this.b + ", level=" + this.c + ", isScrolling=" + this.d + ')';
    }
}
