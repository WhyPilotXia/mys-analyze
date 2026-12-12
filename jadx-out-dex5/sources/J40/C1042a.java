package j40;

/* renamed from: j40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1042a {
    public final java.lang.String a;
    public final j40.C1043b b;
    public final k40.InterfaceC1081c c;

    public C1042a(java.lang.String str, k40.InterfaceC1081c interfaceC1081c) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        if (interfaceC1081c == null) {
            throw new java.lang.IllegalArgumentException("Body may not be null");
        }
        this.a = str;
        this.c = interfaceC1081c;
        this.b = new j40.C1043b();
        b(interfaceC1081c);
        c(interfaceC1081c);
        d(interfaceC1081c);
    }

    public void a(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Field name may not be null");
        }
        this.b.c(new j40.C1047f(str, str2));
    }

    public void b(k40.InterfaceC1081c interfaceC1081c) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("form-data; name=\"");
        sb.append(g());
        sb.append(q20.g.g);
        if (interfaceC1081c.a() != null) {
            sb.append("; filename=\"");
            sb.append(interfaceC1081c.a());
            sb.append(q20.g.g);
        }
        a(j40.C1046e.c, sb.toString());
    }

    public void c(k40.InterfaceC1081c interfaceC1081c) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(interfaceC1081c.d());
        if (interfaceC1081c.c() != null) {
            sb.append(y40.C1889e.E);
            sb.append(interfaceC1081c.c());
        }
        a("Content-Type", sb.toString());
    }

    public void d(k40.InterfaceC1081c interfaceC1081c) {
        a(j40.C1046e.b, interfaceC1081c.e());
    }

    public k40.InterfaceC1081c e() {
        return this.c;
    }

    public j40.C1043b f() {
        return this.b;
    }

    public java.lang.String g() {
        return this.a;
    }
}
