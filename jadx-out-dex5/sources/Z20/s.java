package z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s {
    public final z20.r a;
    public final java.lang.Object b;

    public s(z20.r rVar) {
        this(rVar, null);
    }

    public z20.r a() {
        return this.a;
    }

    public java.lang.Object b() {
        return this.b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        z20.s sVar = (z20.s) obj;
        return java.util.Objects.equals(this.a, sVar.a) && java.util.Objects.equals(this.b, sVar.b);
    }

    public int hashCode() {
        z20.r rVar = this.a;
        if (rVar == null) {
            return 0;
        }
        return rVar.hashCode();
    }

    public s(z20.r rVar, java.lang.Object obj) {
        this.a = rVar;
        this.b = obj;
        if (obj == null || z20.C1915h.c(rVar).a(obj)) {
            return;
        }
        throw new java.lang.IllegalArgumentException("The " + rVar + " method doesn't support options of type " + obj.getClass());
    }
}
