package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements T20.j {
    public static final java.lang.String A = "Deprecated";
    public static final java.lang.String B = "EnclosingMethod";
    public static final java.lang.String C = "Exceptions";
    public static final java.lang.String D = "InnerClasses";
    public static final java.lang.String E = "LineNumberTable";
    public static final java.lang.String F = "LocalVariableTable";
    public static final java.lang.String G = "LocalVariableTypeTable";
    public static final java.lang.String H = "RuntimeInvisibleAnnotations";
    public static final java.lang.String I = "RuntimeInvisibleParameterAnnotations";
    public static final java.lang.String J = "RuntimeVisibleAnnotations";
    public static final java.lang.String K = "RuntimeVisibleParameterAnnotations";
    public static final java.lang.String L = "Signature";
    public static final java.lang.String M = "SourceFile";
    public static final int N = 0;
    public static final int O = 3;
    public static final int P = 1;
    public static final int Q = 2;
    public static final java.lang.String h = "ACC_ABSTRACT";
    public static final java.lang.String i = "ACC_ANNOTATION";
    public static final java.lang.String j = "ACC_ENUM";
    public static final java.lang.String k = "ACC_FINAL";
    public static final java.lang.String l = "ACC_INTERFACE";
    public static final java.lang.String m = "ACC_NATIVE";
    public static final java.lang.String n = "ACC_PRIVATE";
    public static final java.lang.String o = "ACC_PROTECTED";
    public static final java.lang.String p = "ACC_PUBLIC";
    public static final java.lang.String q = "ACC_STATIC";
    public static final java.lang.String r = "ACC_STRICT";
    public static final java.lang.String s = "ACC_SYNCHRONIZED";
    public static final java.lang.String t = "ACC_SYNTHETIC";
    public static final java.lang.String u = "ACC_TRANSIENT";
    public static final java.lang.String v = "ACC_VOLATILE";
    public static final java.lang.String w = "AnnotationDefault";
    public static final java.lang.String x = "class-file version";
    public static final java.lang.String z = "ConstantValue";
    public final int a;
    public final int b;
    public final java.lang.String c;
    public long d;
    public final java.lang.String e;
    public final boolean f;
    public int g;
    public static final java.lang.String y = "Code";
    public static final java.lang.String[] R = {"Class", "Field", "Method", y};

    public c(java.lang.String str, int i2, java.lang.String str2, int i3) throws S20.G {
        this(str, i2, str2, i3, true);
    }

    public static U20.B i(java.lang.String str, long j2, T20.r rVar) throws S20.G {
        if (str.startsWith("R")) {
            if (str.indexOf(78) != -1) {
                j2--;
            }
            if (str.startsWith("RU")) {
                return rVar.e(1, j2);
            }
            if (str.startsWith("RS")) {
                return rVar.e(8, j2);
            }
        } else if (str.startsWith("K")) {
            char cCharAt = str.charAt(1);
            if (cCharAt != 'C') {
                if (cCharAt == 'D') {
                    return rVar.e(5, j2);
                }
                if (cCharAt == 'F') {
                    return rVar.e(3, j2);
                }
                if (cCharAt == 'S') {
                    return rVar.e(6, j2);
                }
                if (cCharAt != 'I') {
                    if (cCharAt == 'J') {
                        return rVar.e(4, j2);
                    }
                }
            }
            return rVar.e(2, j2);
        }
        throw new S20.G("Unknown layout encoding: " + str);
    }

    @Override // T20.j
    public boolean a(long j2) {
        return (j2 & this.d) != 0;
    }

    public S20.u b() {
        return this.c.indexOf(79) >= 0 ? S20.u.c : this.c.indexOf(80) >= 0 ? S20.u.b : (this.c.indexOf(83) < 0 || this.c.indexOf("KS") >= 0 || this.c.indexOf("RS") >= 0) ? this.c.indexOf(66) >= 0 ? S20.u.d : S20.u.j : S20.u.h;
    }

    public int c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public java.lang.String e() {
        return this.c;
    }

    public java.lang.String f() {
        return this.e;
    }

    public U20.B g(long j2, T20.r rVar) throws S20.G {
        return i(this.c, j2, rVar);
    }

    public U20.B h(long j2, java.lang.String str, T20.r rVar) throws S20.G {
        if (!this.c.startsWith("KQ")) {
            return i(this.c, j2, rVar);
        }
        if (str.equals("Ljava/lang/String;")) {
            return i("KS", j2, rVar);
        }
        return i("K" + str + this.c.substring(2), j2, rVar);
    }

    public int hashCode() {
        java.lang.String str = this.e;
        int iHashCode = str != null ? str.hashCode() + 31 : 1;
        java.lang.String str2 = this.c;
        if (str2 != null) {
            iHashCode = (iHashCode * 31) + str2.hashCode();
        }
        return (((iHashCode * 31) + this.b) * 31) + this.a;
    }

    public boolean j() {
        return this.f;
    }

    public int k() {
        if (this.c == R60.h.X1) {
            return 1;
        }
        return this.g;
    }

    public void l(int i2) {
        this.g = i2;
    }

    public java.lang.String toString() {
        return R[this.a] + ": " + this.e;
    }

    public c(java.lang.String str, int i2, java.lang.String str2, int i3, boolean z2) throws S20.G {
        this.b = i3;
        this.a = i2;
        if (i3 >= 0) {
            this.d = 1 << i3;
        } else {
            this.d = 0L;
        }
        if (i2 != 0 && i2 != 3 && i2 != 1 && i2 != 2) {
            throw new S20.G("Attribute context out of range: " + i2);
        }
        if (str2 == null) {
            throw new S20.G("Cannot have a null layout");
        }
        if (str == null || str.length() == 0) {
            throw new S20.G("Cannot have an unnamed layout");
        }
        this.e = str;
        this.c = str2;
        this.f = z2;
    }
}
