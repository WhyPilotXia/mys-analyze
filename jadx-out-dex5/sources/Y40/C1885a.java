package y40;

@Q30.c
/* renamed from: y40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1885a implements y40.InterfaceC1890f {
    public final y40.InterfaceC1890f a;
    public java.util.Map<java.lang.String, java.lang.Object> b;

    public C1885a() {
        this(null);
    }

    @Override // y40.InterfaceC1890f
    public void a(java.lang.String str, java.lang.Object obj) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Id may not be null");
        }
        if (this.b == null) {
            this.b = new java.util.HashMap();
        }
        this.b.put(str, obj);
    }

    @Override // y40.InterfaceC1890f
    public java.lang.Object b(java.lang.String str) {
        y40.InterfaceC1890f interfaceC1890f;
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Id may not be null");
        }
        java.util.Map<java.lang.String, java.lang.Object> map = this.b;
        java.lang.Object obj = map != null ? map.get(str) : null;
        return (obj != null || (interfaceC1890f = this.a) == null) ? obj : interfaceC1890f.b(str);
    }

    @Override // y40.InterfaceC1890f
    public java.lang.Object c(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Id may not be null");
        }
        java.util.Map<java.lang.String, java.lang.Object> map = this.b;
        if (map != null) {
            return map.remove(str);
        }
        return null;
    }

    public void d() {
        java.util.Map<java.lang.String, java.lang.Object> map = this.b;
        if (map != null) {
            map.clear();
        }
    }

    public java.lang.String toString() {
        java.util.Map<java.lang.String, java.lang.Object> map = this.b;
        return map != null ? map.toString() : org.slf4j.helpers.i.c;
    }

    public C1885a(y40.InterfaceC1890f interfaceC1890f) {
        this.b = null;
        this.a = interfaceC1890f;
    }
}
