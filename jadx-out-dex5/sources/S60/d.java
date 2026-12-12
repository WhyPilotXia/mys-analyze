package S60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public final java.lang.String a;
    public final java.lang.Object b;

    public d(java.lang.String str, java.lang.Object obj) {
        this.a = str;
        this.b = obj;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        S60.d dVar = (S60.d) obj;
        return java.util.Objects.equals(this.a, dVar.a) && java.util.Objects.equals(this.b, dVar.b);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.a, this.b);
    }

    public java.lang.String toString() {
        return java.lang.String.valueOf(this.a) + "=\"" + java.lang.String.valueOf(this.b) + q20.g.g;
    }
}
