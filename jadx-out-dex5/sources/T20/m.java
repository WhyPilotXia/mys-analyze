package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m {
    public static final int u = 65536;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public java.lang.String e;
    public int f;
    public java.lang.String g;
    public java.lang.String h;
    public boolean i;
    public boolean j;
    public java.lang.String k;
    public java.lang.String l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p = true;
    public int q = -1;
    public int r = -1;
    public boolean s;
    public int t;

    public m(java.lang.String str, int i, java.lang.String str2, java.lang.String str3, int i2, int i3, int i4, int i5) {
        this.e = str;
        this.f = i;
        this.g = str2;
        this.h = str3;
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        if (str3 == null) {
            this.i = true;
        }
        if (str2 == null) {
            this.j = true;
        }
        h();
    }

    public final boolean a() {
        java.lang.String[] strArrI = i(this.k);
        if (strArrI.length == 0) {
            throw new java.lang.Error("Should have an outer before checking if it's anonymous");
        }
        for (java.lang.String str : strArrI) {
            if (j(str)) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        this.s = true;
        this.t = 17;
        java.lang.String str = this.e;
        if (str != null) {
            this.t = str.hashCode();
        }
        java.lang.String str2 = this.g;
        if (str2 != null) {
            this.t = str2.hashCode();
        }
        java.lang.String str3 = this.h;
        if (str3 != null) {
            this.t = str3.hashCode();
        }
    }

    public java.lang.String c() {
        return this.e;
    }

    public java.lang.String d() {
        return this.g;
    }

    public int e() {
        return this.f;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        T20.m mVar = (T20.m) obj;
        return n(this.e, mVar.e) && n(this.g, mVar.g) && n(this.h, mVar.h);
    }

    public java.lang.String f() {
        return this.h;
    }

    public int g() {
        return this.d;
    }

    public final void h() {
        if (this.m) {
            return;
        }
        this.m = true;
        if (!this.i) {
            this.l = this.h;
        }
        if (!this.j) {
            this.k = this.g;
        }
        java.lang.String[] strArrI = i(this.e);
        int length = strArrI.length;
        if (strArrI.length < 2) {
            return;
        }
        int length2 = strArrI.length - 1;
        this.l = strArrI[length2];
        this.k = "";
        int i = 0;
        while (i < length2) {
            this.k += strArrI[i];
            if (j(strArrI[i])) {
                this.p = false;
            }
            i++;
            if (i != length2) {
                this.k += '$';
            }
        }
        if (!this.i) {
            this.l = this.h;
            this.r = this.c;
        }
        if (!this.j) {
            this.k = this.g;
            this.q = this.b;
        }
        if (j(this.l)) {
            this.n = true;
            this.p = false;
            if (m()) {
                this.p = true;
            }
        }
        this.o = a();
    }

    public int hashCode() {
        if (!this.s) {
            b();
        }
        return this.t;
    }

    public java.lang.String[] i(java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            if (str.charAt(i) <= '$') {
                arrayList.add(str.substring(i2, i));
                i2 = i + 1;
            }
            i++;
            if (i >= str.length()) {
                arrayList.add(str.substring(i2));
            }
        }
        java.lang.String[] strArr = new java.lang.String[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            strArr[i3] = (java.lang.String) arrayList.get(i3);
        }
        return strArr;
    }

    public final boolean j(java.lang.String str) {
        if (str == null) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!java.lang.Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean k() {
        return this.n;
    }

    public boolean l() {
        return this.p;
    }

    public boolean m() {
        return (this.f & 65536) == 65536;
    }

    public boolean n(java.lang.String str, java.lang.String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    public int o() {
        return this.q;
    }

    public java.lang.String p() {
        return this.k;
    }

    public boolean q() {
        return this.o;
    }

    public boolean r() {
        return this.j || this.i;
    }

    public java.lang.String s() {
        return this.l;
    }

    public int t() {
        return this.r;
    }

    public java.lang.String toString() {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("IcTuple ");
        stringBuffer.append('(');
        stringBuffer.append(s());
        stringBuffer.append(" in ");
        stringBuffer.append(p());
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public int u() {
        if (r()) {
            return this.a;
        }
        return -1;
    }

    public java.lang.String v() {
        if (r()) {
            return this.e;
        }
        return this.g + "$" + this.h;
    }
}
