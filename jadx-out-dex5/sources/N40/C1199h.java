package n40;

@Q30.d
/* renamed from: n40.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1199h implements T30.h, java.io.Serializable {
    public static final long b = -7581093305228232025L;

    @Q30.a("this")
    public final java.util.TreeSet<g40.InterfaceC0960b> a = new java.util.TreeSet<>(new g40.C0962d());

    @Override // T30.h
    public synchronized boolean a(java.util.Date date) {
        boolean z = false;
        if (date == null) {
            return false;
        }
        java.util.Iterator<g40.InterfaceC0960b> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().k(date)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // T30.h
    public synchronized java.util.List<g40.InterfaceC0960b> b() {
        return new java.util.ArrayList(this.a);
    }

    @Override // T30.h
    public synchronized void c(g40.InterfaceC0960b interfaceC0960b) {
        if (interfaceC0960b != null) {
            this.a.remove(interfaceC0960b);
            if (!interfaceC0960b.k(new java.util.Date())) {
                this.a.add(interfaceC0960b);
            }
        }
    }

    @Override // T30.h
    public synchronized void clear() {
        this.a.clear();
    }

    public synchronized void d(g40.InterfaceC0960b[] interfaceC0960bArr) {
        if (interfaceC0960bArr != null) {
            for (g40.InterfaceC0960b interfaceC0960b : interfaceC0960bArr) {
                c(interfaceC0960b);
            }
        }
    }

    public synchronized java.lang.String toString() {
        return this.a.toString();
    }
}
