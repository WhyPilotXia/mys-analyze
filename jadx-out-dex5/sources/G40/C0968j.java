package g40;

@Q30.d
/* renamed from: g40.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0968j {
    public final java.util.concurrent.ConcurrentHashMap<java.lang.String, g40.InterfaceC0967i> a = new java.util.concurrent.ConcurrentHashMap<>();

    public g40.InterfaceC0966h a(java.lang.String str) throws java.lang.IllegalStateException {
        return b(str, null);
    }

    public g40.InterfaceC0966h b(java.lang.String str, w40.i iVar) throws java.lang.IllegalStateException {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        g40.InterfaceC0967i interfaceC0967i = this.a.get(str.toLowerCase(java.util.Locale.ENGLISH));
        if (interfaceC0967i != null) {
            return interfaceC0967i.a(iVar);
        }
        throw new java.lang.IllegalStateException("Unsupported cookie spec: " + str);
    }

    public java.util.List<java.lang.String> c() {
        return new java.util.ArrayList(this.a.keySet());
    }

    public void d(java.lang.String str, g40.InterfaceC0967i interfaceC0967i) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        if (interfaceC0967i == null) {
            throw new java.lang.IllegalArgumentException("Cookie spec factory may not be null");
        }
        this.a.put(str.toLowerCase(java.util.Locale.ENGLISH), interfaceC0967i);
    }

    public void e(java.util.Map<java.lang.String, g40.InterfaceC0967i> map) {
        if (map == null) {
            return;
        }
        this.a.clear();
        this.a.putAll(map);
    }

    public void f(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Id may not be null");
        }
        this.a.remove(str.toLowerCase(java.util.Locale.ENGLISH));
    }
}
