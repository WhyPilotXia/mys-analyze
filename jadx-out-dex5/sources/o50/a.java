package O50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a implements N50.b {
    public final boolean b;
    public final java.lang.String c;

    public a(java.lang.String str, boolean z) {
        this.c = str;
        this.b = z;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O50.a)) {
            return false;
        }
        O50.a aVar = (O50.a) obj;
        return this.b == aVar.b && this.c.equals(aVar.c);
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public java.lang.String toString() {
        return this.c;
    }
}
