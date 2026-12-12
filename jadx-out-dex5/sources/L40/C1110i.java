package l40;

@Q30.c
/* renamed from: l40.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1110i implements P30.InterfaceC0312l {
    public static final java.lang.String f = "http.request-count";
    public static final java.lang.String g = "http.response-count";
    public static final java.lang.String h = "http.sent-bytes-count";
    public static final java.lang.String i = "http.received-bytes-count";
    public final u40.e a;
    public final u40.e b;
    public long c = 0;
    public long d = 0;
    public java.util.Map<java.lang.String, java.lang.Object> e;

    public C1110i(u40.e eVar, u40.e eVar2) {
        this.a = eVar;
        this.b = eVar2;
    }

    @Override // P30.InterfaceC0312l
    public long a() {
        return this.c;
    }

    @Override // P30.InterfaceC0312l
    public java.lang.Object b(java.lang.String str) {
        java.util.Map<java.lang.String, java.lang.Object> map = this.e;
        java.lang.Object obj = map != null ? map.get(str) : null;
        if (obj != null) {
            return obj;
        }
        if (f.equals(str)) {
            return new java.lang.Long(this.c);
        }
        if (g.equals(str)) {
            return new java.lang.Long(this.d);
        }
        if (i.equals(str)) {
            u40.e eVar = this.a;
            if (eVar != null) {
                return new java.lang.Long(eVar.a());
            }
            return null;
        }
        if (!h.equals(str)) {
            return obj;
        }
        u40.e eVar2 = this.b;
        if (eVar2 != null) {
            return new java.lang.Long(eVar2.a());
        }
        return null;
    }

    @Override // P30.InterfaceC0312l
    public long c() {
        u40.e eVar = this.a;
        if (eVar != null) {
            return eVar.a();
        }
        return -1L;
    }

    @Override // P30.InterfaceC0312l
    public long d() {
        u40.e eVar = this.b;
        if (eVar != null) {
            return eVar.a();
        }
        return -1L;
    }

    @Override // P30.InterfaceC0312l
    public long e() {
        return this.d;
    }

    public void f() {
        this.c++;
    }

    public void g() {
        this.d++;
    }

    public void h(java.lang.String str, java.lang.Object obj) {
        if (this.e == null) {
            this.e = new java.util.HashMap();
        }
        this.e.put(str, obj);
    }

    @Override // P30.InterfaceC0312l
    public void reset() {
        u40.e eVar = this.b;
        if (eVar != null) {
            eVar.reset();
        }
        u40.e eVar2 = this.a;
        if (eVar2 != null) {
            eVar2.reset();
        }
        this.c = 0L;
        this.d = 0L;
        this.e = null;
    }
}
