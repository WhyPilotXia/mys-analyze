package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q {
    public static volatile W50.q[] c = new W50.q[0];
    public static final W50.q d = d(e60.C0802s.m);
    public static final W50.q e = d("idx");
    public static final W50.q f = d("keep");
    public static final W50.q g = d("bitmap");
    public static final W50.q h = d("ref");
    public final java.lang.String a;
    public final int b;

    public q(java.lang.String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static synchronized W50.q d(java.lang.String str) {
        W50.q[] qVarArr = new W50.q[c.length + 1];
        for (int i = 0; i < c.length; i++) {
            W50.q qVar = c[i];
            if (qVar.b().equals(str)) {
                return qVar;
            }
            qVarArr[i] = qVar;
        }
        if (c.length >= 32) {
            throw new java.lang.IllegalStateException("maximum number of pack extensions exceeded");
        }
        W50.q qVar2 = new W50.q(str, c.length);
        qVarArr[c.length] = qVar2;
        c = qVarArr;
        return qVar2;
    }

    public static W50.q[] e() {
        return c;
    }

    public int a() {
        return 1 << c();
    }

    public java.lang.String b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public java.lang.String toString() {
        return java.lang.String.format("PackExt[%s, bit=0x%s]", b(), java.lang.Integer.toHexString(a()));
    }
}
