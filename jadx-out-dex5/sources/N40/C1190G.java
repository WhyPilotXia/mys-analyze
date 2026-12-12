package n40;

@Q30.c
/* renamed from: n40.G, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1190G {
    public final java.util.Set<java.net.URI> a = new java.util.HashSet();
    public final java.util.List<java.net.URI> b = new java.util.ArrayList();

    public void a(java.net.URI uri) {
        this.a.add(uri);
        this.b.add(uri);
    }

    public boolean b(java.net.URI uri) {
        return this.a.contains(uri);
    }

    public java.util.List<java.net.URI> c() {
        return new java.util.ArrayList(this.b);
    }

    public boolean d(java.net.URI uri) {
        boolean zRemove = this.a.remove(uri);
        if (zRemove) {
            java.util.Iterator<java.net.URI> it = this.b.iterator();
            while (it.hasNext()) {
                if (it.next().equals(uri)) {
                    it.remove();
                }
            }
        }
        return zRemove;
    }
}
