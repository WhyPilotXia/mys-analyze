package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r {
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 4;
    public static final int h = 5;
    public static final int i = 6;
    public static final int j = 7;
    public static final int k = 8;
    public static final int l = 9;
    public static final int m = 10;
    public static final int n = 11;
    public static final int o = 12;
    public static final java.lang.String p = ".*";
    public static final java.lang.String q = "<init>";
    public static final java.lang.String r = "^<init>.*";
    public final T20.h a;
    public final T20.s b = new T20.s();

    public r(T20.h hVar) {
        this.a = hVar;
    }

    public static boolean h(java.lang.String str, java.lang.String str2) {
        if (p.equals(str)) {
            return true;
        }
        if (r.equals(str)) {
            if (str2.length() < 6) {
                return false;
            }
            return q.equals(str2.substring(0, 6));
        }
        throw new java.lang.Error("regex trying to match a pattern I don't know: " + str);
    }

    public U20.D a(java.lang.String str) {
        int iF = f(this.a.S(), str, 0);
        if (iF == -1) {
            return null;
        }
        try {
            return c(7, iF);
        } catch (S20.G unused) {
            throw new java.lang.Error("Error getting class pool entry");
        }
    }

    public U20.D b(int i2, long j2, java.lang.String str) throws S20.G {
        java.lang.String[] strArrX;
        int i3 = (int) j2;
        if (i2 == 10) {
            strArrX = this.a.W();
        } else if (i2 == 11) {
            strArrX = this.a.a0();
        } else {
            if (i2 != 12) {
                throw new java.lang.Error("Don't know how to handle " + i2);
            }
            strArrX = this.a.X();
        }
        return c(i2, f(strArrX, str, i3));
    }

    public U20.D c(int i2, long j2) throws S20.G {
        int i3 = (int) j2;
        if (i3 == -1) {
            return null;
        }
        if (i3 < 0) {
            throw new S20.G("Cannot have a negative range");
        }
        if (i2 == 1) {
            return this.a.O(i3);
        }
        if (i2 == 2) {
            return this.a.H(i3);
        }
        if (i2 == 3) {
            return this.a.F(i3);
        }
        if (i2 == 4) {
            return this.a.I(i3);
        }
        if (i2 == 5) {
            return this.a.D(i3);
        }
        if (i2 == 6) {
            return this.a.N(i3);
        }
        if (i2 == 7) {
            return this.a.B(i3);
        }
        if (i2 == 8) {
            throw new java.lang.Error("I don't know what to do with signatures yet");
        }
        if (i2 == 9) {
            throw new java.lang.Error("I don't know what to do with descriptors yet");
        }
        if (i2 == 10) {
            return this.a.E(i3);
        }
        if (i2 == 11) {
            return this.a.J(i3);
        }
        if (i2 == 12) {
            return this.a.G(i3);
        }
        throw new java.lang.Error("Get value incomplete");
    }

    public U20.D d(int i2, long j2, java.lang.String str) throws S20.G {
        if (i2 == 11) {
            return c(i2, g(this.a.a0(), this.a.b0(), str, r, (int) j2));
        }
        throw new java.lang.Error("Nothing but CP_METHOD can be an <init>");
    }

    public U20.B e(int i2, long j2) throws S20.G {
        int i3 = (int) j2;
        if (i3 == -1) {
            return null;
        }
        if (i3 < 0) {
            throw new S20.G("Cannot have a negative range");
        }
        if (i2 == 1) {
            return this.a.O(i3);
        }
        if (i2 == 2) {
            return this.a.H(i3);
        }
        if (i2 == 3) {
            return this.a.F(i3);
        }
        if (i2 == 4) {
            return this.a.I(i3);
        }
        if (i2 == 5) {
            return this.a.D(i3);
        }
        if (i2 == 6) {
            return this.a.N(i3);
        }
        if (i2 == 7) {
            return this.a.B(i3);
        }
        if (i2 == 8) {
            return this.a.M(i3);
        }
        if (i2 == 9) {
            return this.a.K(i3);
        }
        throw new java.lang.Error("Tried to get a value I don't know about: " + i2);
    }

    public int f(java.lang.String[] strArr, java.lang.String str, int i2) {
        return g(strArr, strArr, str, p, i2);
    }

    public int g(java.lang.String[] strArr, java.lang.String[] strArr2, java.lang.String str, java.lang.String str2, int i2) {
        java.util.List listC = this.b.c(strArr, str);
        if (listC.isEmpty()) {
            return -1;
        }
        int i3 = -1;
        for (int i4 = 0; i4 < listC.size(); i4++) {
            int iIntValue = ((java.lang.Integer) listC.get(i4)).intValue();
            if (h(str2, strArr2[iIntValue]) && (i3 = i3 + 1) == i2) {
                return iIntValue;
            }
        }
        return -1;
    }
}
