package j40;

/* renamed from: j40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1043b implements java.lang.Iterable<j40.C1047f> {
    public final java.util.List<j40.C1047f> a = new java.util.LinkedList();
    public final java.util.Map<java.lang.String, java.util.List<j40.C1047f>> b = new java.util.HashMap();

    public void c(j40.C1047f c1047f) {
        if (c1047f == null) {
            return;
        }
        java.lang.String lowerCase = c1047f.b().toLowerCase(java.util.Locale.US);
        java.util.List<j40.C1047f> linkedList = this.b.get(lowerCase);
        if (linkedList == null) {
            linkedList = new java.util.LinkedList<>();
            this.b.put(lowerCase, linkedList);
        }
        linkedList.add(c1047f);
        this.a.add(c1047f);
    }

    public j40.C1047f d(java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.util.List<j40.C1047f> list = this.b.get(str.toLowerCase(java.util.Locale.US));
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public java.util.List<j40.C1047f> g() {
        return new java.util.ArrayList(this.a);
    }

    public java.util.List<j40.C1047f> h(java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.util.List<j40.C1047f> list = this.b.get(str.toLowerCase(java.util.Locale.US));
        return (list == null || list.isEmpty()) ? java.util.Collections.emptyList() : new java.util.ArrayList(list);
    }

    public int i(java.lang.String str) {
        if (str == null) {
            return 0;
        }
        java.util.List<j40.C1047f> listRemove = this.b.remove(str.toLowerCase(java.util.Locale.US));
        if (listRemove == null || listRemove.isEmpty()) {
            return 0;
        }
        this.a.removeAll(listRemove);
        return listRemove.size();
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<j40.C1047f> iterator() {
        return java.util.Collections.unmodifiableList(this.a).iterator();
    }

    public void k(j40.C1047f c1047f) {
        if (c1047f == null) {
            return;
        }
        java.util.List<j40.C1047f> list = this.b.get(c1047f.b().toLowerCase(java.util.Locale.US));
        if (list == null || list.isEmpty()) {
            c(c1047f);
            return;
        }
        list.clear();
        list.add(c1047f);
        java.util.Iterator<j40.C1047f> it = this.a.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            if (it.next().b().equalsIgnoreCase(c1047f.b())) {
                it.remove();
                if (i2 == -1) {
                    i2 = i;
                }
            }
            i++;
        }
        this.a.add(i2, c1047f);
    }

    public java.lang.String toString() {
        return this.a.toString();
    }
}
