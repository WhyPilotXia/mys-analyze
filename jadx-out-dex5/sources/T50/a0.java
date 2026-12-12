package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a0 {
    public final java.lang.String a;

    public a0() {
        this(null);
    }

    public java.lang.String a() {
        return this.a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof T50.a0)) {
            return false;
        }
        java.lang.String strA = a();
        return strA != null ? strA.equals(((T50.a0) obj).a()) : this == obj;
    }

    public int hashCode() {
        return a() != null ? a().hashCode() : java.lang.System.identityHashCode(this);
    }

    public java.lang.String toString() {
        return "DfsRepositoryDescription[" + a() + "]";
    }

    public a0(java.lang.String str) {
        this.a = str;
    }
}
