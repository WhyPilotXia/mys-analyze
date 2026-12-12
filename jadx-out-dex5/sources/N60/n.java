package n60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class n extends n60.k {
    public final v60.P f;

    public n(java.lang.String str) {
        this.f = new v60.P(str);
    }

    public static boolean e(java.lang.String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '.' && cCharAt != '?' && cCharAt != '{' && cCharAt != '}') {
                switch (cCharAt) {
                    case '(':
                    case ')':
                    case '*':
                    case '+':
                        break;
                    default:
                        switch (cCharAt) {
                            case '[':
                            case '\\':
                            case A30.f.z1 /* 93 */:
                                break;
                            default:
                        }
                }
            }
            return false;
        }
        return true;
    }

    @Override // n60.k
    /* renamed from: a */
    public n60.k clone() {
        return this;
    }

    @Override // n60.k
    public boolean b(m60.O o, m60.F f) throws java.io.IOException {
        return this.f.b(f(f)) >= 0;
    }

    @Override // n60.k
    public boolean d() {
        return true;
    }

    public abstract v60.M f(m60.F f);

    @Override // n60.k
    public java.lang.String toString() {
        return java.lang.String.valueOf(super.toString()) + "(\"" + this.f.d() + "\")";
    }
}
