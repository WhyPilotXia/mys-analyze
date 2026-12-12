package n30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k {
    public final java.util.List<n30.C1179f> a;
    public final java.util.List<n30.C1174a> b;

    public k(java.util.List<n30.C1179f> list, java.util.List<n30.C1174a> list2) {
        this.b = list2 == null ? java.util.Collections.emptyList() : java.util.Collections.unmodifiableList(list2);
        this.a = list == null ? java.util.Collections.emptyList() : java.util.Collections.unmodifiableList(list);
    }

    public java.util.List<n30.C1174a> a() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (n30.C1174a c1174a : this.b) {
            if (!c1174a.d()) {
                arrayList.add(c1174a);
            }
        }
        return arrayList;
    }

    public java.util.List<n30.C1174a> b() {
        return new java.util.ArrayList(this.b);
    }

    public java.util.List<n30.C1179f> c() {
        return new java.util.ArrayList(this.a);
    }
}
