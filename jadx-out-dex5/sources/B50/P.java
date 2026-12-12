package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class P {
    public final org.eclipse.jgit.transport.F a;
    public final B50.M b;
    public final B50.T c;
    public final java.lang.String d;

    public P(org.eclipse.jgit.transport.F f, java.lang.String str, B50.M m) {
        this.a = f;
        this.d = str;
        this.b = m;
        this.c = null;
    }

    public org.eclipse.jgit.transport.F a() {
        return this.a;
    }

    public java.lang.String b() {
        return this.d;
    }

    public B50.M c() {
        return this.b;
    }

    public B50.T d() {
        return this.c;
    }

    public boolean e() {
        B50.M m = this.b;
        if (m != null) {
            return m.g().isSuccessful();
        }
        B50.T t = this.c;
        if (t != null) {
            return t.f().isSuccessful();
        }
        return true;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        org.eclipse.jgit.transport.F f = this.a;
        if (f != null) {
            sb.append(f.toString());
        } else {
            sb.append("No fetch result");
        }
        sb.append(b60.C0535b.h);
        B50.M m = this.b;
        if (m != null) {
            sb.append(m.toString());
        } else {
            B50.T t = this.c;
            if (t != null) {
                sb.append(t.toString());
            } else {
                sb.append("No update result");
            }
        }
        return sb.toString();
    }

    public P(org.eclipse.jgit.transport.F f, java.lang.String str, B50.T t) {
        this.a = f;
        this.d = str;
        this.b = null;
        this.c = t;
    }
}
