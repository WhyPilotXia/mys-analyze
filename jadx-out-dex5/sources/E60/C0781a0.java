package e60;

/* renamed from: e60.a0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0781a0 {
    public e60.C0781a0.a a;
    public final e60.C0780a b;
    public java.lang.String c;
    public java.lang.String d;

    /* renamed from: e60.a0$a */
    public enum a {
        PICK("pick", "p"),
        REWORD("reword", "r"),
        EDIT("edit", "e"),
        SQUASH("squash", org.chromium.net.AbstractC1305s.a),
        FIXUP("fixup", "f"),
        COMMENT(g40.InterfaceC0959a.b4, "#");

        private final java.lang.String shortToken;
        private final java.lang.String token;

        a(java.lang.String str, java.lang.String str2) {
            this.token = str;
            this.shortToken = str2;
        }

        public static e60.C0781a0.a parse(java.lang.String str) {
            for (e60.C0781a0.a aVar : valuesCustom()) {
                if (aVar.token.equals(str) || aVar.shortToken.equals(str)) {
                    return aVar;
                }
            }
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().Pc, str, valuesCustom()));
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.C0781a0.a[] valuesCustom() {
            e60.C0781a0.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            e60.C0781a0.a[] aVarArr = new e60.C0781a0.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Action[" + this.token + "]";
        }

        public java.lang.String toToken() {
            return this.token;
        }
    }

    public C0781a0(java.lang.String str) {
        this.a = e60.C0781a0.a.COMMENT;
        g(str);
        this.b = null;
        this.c = null;
    }

    public static java.lang.IllegalArgumentException a(java.lang.String str) {
        return new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().r, str));
    }

    public e60.C0781a0.a b() {
        return this.a;
    }

    public java.lang.String c() {
        return this.d;
    }

    public e60.C0780a d() {
        return this.b;
    }

    public java.lang.String e() {
        return this.c;
    }

    public void f(e60.C0781a0.a aVar) throws H50.C0252m {
        e60.C0781a0.a aVar2 = e60.C0781a0.a.COMMENT;
        if (aVar2.equals(this.a) || !aVar2.equals(aVar)) {
            if (aVar2.equals(this.a) && !aVar2.equals(aVar) && this.b == null) {
                throw new H50.C0252m(java.text.MessageFormat.format(P50.a.d().Z, this.a, aVar));
            }
        } else if (this.d == null) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder("# ");
            sb.append(this.a.token);
            sb.append(org.eclipse.jgit.transport.M.c);
            e60.C0780a c0780a = this.b;
            sb.append(c0780a == null ? "null" : c0780a.l());
            sb.append(org.eclipse.jgit.transport.M.c);
            java.lang.String str = this.c;
            sb.append(str != null ? str : "null");
            this.d = sb.toString();
        }
        this.a = aVar;
    }

    public void g(java.lang.String str) {
        if (str == null) {
            this.d = null;
            return;
        }
        if (str.contains(b60.C0535b.h) || str.contains("\r")) {
            throw a(str);
        }
        if (str.trim().length() != 0 && !str.startsWith("#")) {
            throw a(str);
        }
        this.d = str;
    }

    public void h(java.lang.String str) {
        this.c = str;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("Step[");
        sb.append(this.a);
        sb.append(org.slf4j.helpers.c.f);
        java.lang.Object obj = this.b;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(org.slf4j.helpers.c.f);
        java.lang.String str = this.c;
        sb.append(str != null ? str : "null");
        sb.append(org.slf4j.helpers.c.f);
        java.lang.String str2 = this.d;
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("]");
        return sb.toString();
    }

    public C0781a0(e60.C0781a0.a aVar, e60.C0780a c0780a, java.lang.String str) {
        this.a = aVar;
        this.b = c0780a;
        this.c = str;
        this.d = null;
    }
}
