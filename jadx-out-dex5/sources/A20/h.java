package A20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h {
    public final long a;
    public final long b;

    public h(long j, long j2) {
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("offset must not be negative");
        }
        if (j2 < 0) {
            throw new java.lang.IllegalArgumentException("numbytes must not be negative");
        }
        this.a = j;
        this.b = j2;
    }

    public long a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || A20.h.class != obj.getClass()) {
            return false;
        }
        A20.h hVar = (A20.h) obj;
        return this.a == hVar.a && this.b == hVar.b;
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Long.valueOf(this.a), java.lang.Long.valueOf(this.b));
    }

    public java.lang.String toString() {
        return "TarArchiveStructSparse{offset=" + this.a + ", numbytes=" + this.b + org.slf4j.helpers.i.b;
    }
}
