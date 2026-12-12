package m20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j implements java.util.Comparator {
    public final m20.i a;

    public j() {
        this.a = null;
    }

    @Override // java.util.Comparator
    public int compare(java.lang.Object obj, java.lang.Object obj2) {
        try {
            return ((java.lang.Comparable) this.a.encode(obj)).compareTo((java.lang.Comparable) this.a.encode(obj2));
        } catch (m20.C1123g unused) {
            return 0;
        }
    }

    public j(m20.i iVar) {
        this.a = iVar;
    }
}
