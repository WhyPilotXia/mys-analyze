package v40;

@Q30.c
/* renamed from: v40.s, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1670s implements java.lang.Cloneable, java.io.Serializable {
    public static final long b = 2608834160639271617L;
    public final java.util.List<P30.InterfaceC0306f> a = new java.util.ArrayList(16);

    public void a(P30.InterfaceC0306f interfaceC0306f) {
        if (interfaceC0306f == null) {
            return;
        }
        this.a.add(interfaceC0306f);
    }

    public void b() {
        this.a.clear();
    }

    public boolean c(java.lang.String str) {
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i).getName().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    public v40.C1670s d() {
        v40.C1670s c1670s = new v40.C1670s();
        c1670s.a.addAll(this.a);
        return c1670s;
    }

    public P30.InterfaceC0306f[] e() {
        java.util.List<P30.InterfaceC0306f> list = this.a;
        return (P30.InterfaceC0306f[]) list.toArray(new P30.InterfaceC0306f[list.size()]);
    }

    public P30.InterfaceC0306f f(java.lang.String str) {
        P30.InterfaceC0306f[] interfaceC0306fArrH = h(str);
        if (interfaceC0306fArrH.length == 0) {
            return null;
        }
        if (interfaceC0306fArrH.length == 1) {
            return interfaceC0306fArrH[0];
        }
        z40.C1928b c1928b = new z40.C1928b(128);
        c1928b.c(interfaceC0306fArrH[0].getValue());
        for (int i = 1; i < interfaceC0306fArrH.length; i++) {
            c1928b.c(org.slf4j.helpers.c.f);
            c1928b.c(interfaceC0306fArrH[i].getValue());
        }
        return new v40.C1653b(str.toLowerCase(java.util.Locale.ENGLISH), c1928b.toString());
    }

    public P30.InterfaceC0306f g(java.lang.String str) {
        for (int i = 0; i < this.a.size(); i++) {
            P30.InterfaceC0306f interfaceC0306f = this.a.get(i);
            if (interfaceC0306f.getName().equalsIgnoreCase(str)) {
                return interfaceC0306f;
            }
        }
        return null;
    }

    public P30.InterfaceC0306f[] h(java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < this.a.size(); i++) {
            P30.InterfaceC0306f interfaceC0306f = this.a.get(i);
            if (interfaceC0306f.getName().equalsIgnoreCase(str)) {
                arrayList.add(interfaceC0306f);
            }
        }
        return (P30.InterfaceC0306f[]) arrayList.toArray(new P30.InterfaceC0306f[arrayList.size()]);
    }

    public P30.InterfaceC0306f i(java.lang.String str) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            P30.InterfaceC0306f interfaceC0306f = this.a.get(size);
            if (interfaceC0306f.getName().equalsIgnoreCase(str)) {
                return interfaceC0306f;
            }
        }
        return null;
    }

    public P30.InterfaceC0309i j() {
        return new v40.C1664m(this.a, null);
    }

    public P30.InterfaceC0309i k(java.lang.String str) {
        return new v40.C1664m(this.a, str);
    }

    public void l(P30.InterfaceC0306f interfaceC0306f) {
        if (interfaceC0306f == null) {
            return;
        }
        this.a.remove(interfaceC0306f);
    }

    public void m(P30.InterfaceC0306f[] interfaceC0306fArr) {
        b();
        if (interfaceC0306fArr == null) {
            return;
        }
        for (P30.InterfaceC0306f interfaceC0306f : interfaceC0306fArr) {
            this.a.add(interfaceC0306f);
        }
    }

    public void n(P30.InterfaceC0306f interfaceC0306f) {
        if (interfaceC0306f == null) {
            return;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i).getName().equalsIgnoreCase(interfaceC0306f.getName())) {
                this.a.set(i, interfaceC0306f);
                return;
            }
        }
        this.a.add(interfaceC0306f);
    }

    public java.lang.String toString() {
        return this.a.toString();
    }
}
