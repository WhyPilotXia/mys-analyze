package R30;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {
    public final java.util.concurrent.ConcurrentHashMap<java.lang.String, R30.e> a = new java.util.concurrent.ConcurrentHashMap<>();

    public R30.d a(java.lang.String str, w40.i iVar) throws java.lang.IllegalStateException {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        R30.e eVar = this.a.get(str.toLowerCase(java.util.Locale.ENGLISH));
        if (eVar != null) {
            return eVar.a(iVar);
        }
        throw new java.lang.IllegalStateException("Unsupported authentication scheme: " + str);
    }

    public java.util.List<java.lang.String> b() {
        return new java.util.ArrayList(this.a.keySet());
    }

    public void c(java.lang.String str, R30.e eVar) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        if (eVar == null) {
            throw new java.lang.IllegalArgumentException("Authentication scheme factory may not be null");
        }
        this.a.put(str.toLowerCase(java.util.Locale.ENGLISH), eVar);
    }

    public void d(java.util.Map<java.lang.String, R30.e> map) {
        if (map == null) {
            return;
        }
        this.a.clear();
        this.a.putAll(map);
    }

    public void e(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        this.a.remove(str.toLowerCase(java.util.Locale.ENGLISH));
    }
}
