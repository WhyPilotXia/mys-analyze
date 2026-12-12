package C50;

/* renamed from: C50.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0223d extends C50.AbstractC0228i {
    public static final long c = 1;
    public java.util.List<java.lang.String> b;

    public C0223d(java.util.List<java.lang.String> list, H50.C0243d c0243d) {
        super(c0243d.getMessage(), c0243d);
        this.b = list;
    }

    public C50.C0223d a(java.lang.String str) {
        if (this.b == null) {
            this.b = new java.util.LinkedList();
        }
        this.b.add(str);
        return this;
    }

    public java.util.List<java.lang.String> b() {
        return this.b;
    }

    public C0223d(java.lang.String str, java.lang.Throwable th) {
        super(str, th);
    }

    public C0223d(java.lang.String str, java.util.List<java.lang.String> list, java.lang.Throwable th) {
        super(str, th);
        this.b = list;
    }

    public C0223d(java.lang.String str) {
        super(str);
    }

    public C0223d(java.lang.String str, java.util.List<java.lang.String> list) {
        super(str);
        this.b = list;
    }
}
