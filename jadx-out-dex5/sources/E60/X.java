package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class X implements java.io.Serializable {
    public static final long e = 1;
    public final java.lang.String a;
    public final java.lang.String b;
    public final long c;
    public final int d;

    public X(e60.n0 n0Var) {
        this((e60.D0) n0Var.z().l(e60.D0.i));
    }

    public static void a(java.lang.StringBuilder sb, java.lang.String str) {
        int i = 0;
        while (i < str.length() && str.charAt(i) <= ' ') {
            i++;
        }
        int length = str.length();
        while (length > i && str.charAt(length - 1) <= ' ') {
            length--;
        }
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\n' && cCharAt != '<' && cCharAt != '>') {
                sb.append(cCharAt);
            }
            i++;
        }
    }

    public static void b(java.lang.StringBuilder sb, int i) {
        char c;
        if (i < 0) {
            i = -i;
            c = Y30.f.h;
        } else {
            c = '+';
        }
        int i2 = i / 60;
        int i3 = i % 60;
        sb.append(c);
        if (i2 < 10) {
            sb.append('0');
        }
        sb.append(i2);
        if (i3 < 10) {
            sb.append('0');
        }
        sb.append(i3);
    }

    public static java.util.TimeZone e(int i) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(8);
        sb.append("GMT");
        b(sb, i);
        return java.util.TimeZone.getTimeZone(sb.toString());
    }

    public java.lang.String c() {
        return this.b;
    }

    public java.util.TimeZone d() {
        return e(this.d);
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof e60.X) {
            e60.X x = (e60.X) obj;
            if (getName().equals(x.getName()) && c().equals(x.c()) && this.c / 1000 == x.c / 1000) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        return this.d;
    }

    public java.util.Date g() {
        return new java.util.Date(this.c);
    }

    public java.lang.String getName() {
        return this.a;
    }

    public java.lang.String h() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        a(sb, getName());
        sb.append(" <");
        a(sb, c());
        sb.append("> ");
        sb.append(this.c / 1000);
        sb.append(' ');
        b(sb, this.d);
        return sb.toString();
    }

    public int hashCode() {
        return (c().hashCode() * 31) + ((int) (this.c / 1000));
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("EEE MMM d HH:mm:ss yyyy Z", java.util.Locale.US);
        simpleDateFormat.setTimeZone(d());
        sb.append("PersonIdent[");
        sb.append(getName());
        sb.append(org.slf4j.helpers.c.f);
        sb.append(c());
        sb.append(org.slf4j.helpers.c.f);
        sb.append(simpleDateFormat.format(java.lang.Long.valueOf(this.c)));
        sb.append("]");
        return sb.toString();
    }

    public X(e60.X x) {
        this(x.getName(), x.c());
    }

    public X(java.lang.String str, java.lang.String str2) {
        this(str, str2, v60.g0.i().f());
    }

    public X(java.lang.String str, java.lang.String str2, y60.c cVar) {
        this(str, str2, cVar.f());
    }

    public X(e60.X x, java.util.Date date, java.util.TimeZone timeZone) {
        this(x.getName(), x.c(), date, timeZone);
    }

    public X(e60.X x, java.util.Date date) {
        this(x.getName(), x.c(), date.getTime(), x.d);
    }

    public X(java.lang.String str, java.lang.String str2, java.util.Date date, java.util.TimeZone timeZone) {
        this(str, str2, date.getTime(), timeZone.getOffset(date.getTime()) / 60000);
    }

    public X(e60.X x, long j, int i) {
        this(x.getName(), x.c(), j, i);
    }

    public X(java.lang.String str, java.lang.String str2, long j) {
        this(str, str2, j, v60.g0.i().r(j));
    }

    public X(e60.D0 d0) {
        this(d0.e(), d0.d());
    }

    public X(java.lang.String str, java.lang.String str2, long j, int i) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException(P50.a.d().c9);
        }
        if (str2 != null) {
            this.a = str;
            this.b = str2;
            this.c = j;
            this.d = i;
            return;
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().b9);
    }
}
