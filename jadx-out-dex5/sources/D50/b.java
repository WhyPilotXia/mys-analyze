package D50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {
    public final java.util.Map<java.lang.String, D50.a> a = new java.util.LinkedHashMap();

    public b(D50.a... aVarArr) {
        if (aVarArr != null) {
            for (D50.a aVar : aVarArr) {
                l(aVar);
            }
        }
    }

    public boolean a() {
        if (j("merge")) {
            return false;
        }
        return (g("merge") && f("merge").equals("binary")) ? false : true;
    }

    public boolean b(java.lang.String str) {
        return this.a.containsKey(str);
    }

    public D50.a c(java.lang.String str) {
        return this.a.get(str);
    }

    public java.util.Collection<D50.a> d() {
        return new java.util.ArrayList(this.a.values());
    }

    public D50.a.EnumC0012a e(java.lang.String str) {
        D50.a aVar = this.a.get(str);
        return aVar != null ? aVar.c() : D50.a.EnumC0012a.UNSPECIFIED;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D50.b) {
            return this.a.equals(((D50.b) obj).a);
        }
        return false;
    }

    public java.lang.String f(java.lang.String str) {
        D50.a aVar = this.a.get(str);
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public boolean g(java.lang.String str) {
        return e(str) == D50.a.EnumC0012a.CUSTOM;
    }

    public boolean h() {
        return this.a.isEmpty();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean i(java.lang.String str) {
        return e(str) == D50.a.EnumC0012a.SET;
    }

    public boolean j(java.lang.String str) {
        return e(str) == D50.a.EnumC0012a.UNSET;
    }

    public boolean k(java.lang.String str) {
        return e(str) == D50.a.EnumC0012a.UNSPECIFIED;
    }

    public void l(D50.a aVar) {
        this.a.put(aVar.b(), aVar);
    }

    public void m(java.lang.String str) {
        this.a.remove(str);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(D50.b.class.getSimpleName());
        sb.append("[");
        sb.append(org.eclipse.jgit.transport.M.c);
        java.util.Iterator<D50.a> it = this.a.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append(org.eclipse.jgit.transport.M.c);
        }
        sb.append("]");
        return sb.toString();
    }
}
