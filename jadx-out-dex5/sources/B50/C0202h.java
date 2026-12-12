package B50;

/* renamed from: B50.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0202h {
    public static final B50.C0202h f = new B50.C0202h(B50.C0202h.a.ERROR, (java.util.List<java.lang.String>) null);
    public static final B50.C0202h g = new B50.C0202h(B50.C0202h.a.NOT_TRIED, (java.util.List<java.lang.String>) null);
    public final B50.C0202h.a a;
    public final java.util.List<java.lang.String> b;
    public final java.util.List<java.lang.String> c;
    public final java.util.List<java.lang.String> d;
    public final java.util.List<java.lang.String> e;

    /* renamed from: B50.h$a */
    public enum a {
        NOT_TRIED,
        OK,
        CONFLICTS,
        NONDELETED,
        ERROR;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static B50.C0202h.a[] valuesCustom() {
            B50.C0202h.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            B50.C0202h.a[] aVarArr = new B50.C0202h.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C0202h(B50.C0202h.a aVar, java.util.List<java.lang.String> list) {
        this(aVar, list, null, null);
    }

    public java.util.List<java.lang.String> a() {
        return this.b;
    }

    public java.util.List<java.lang.String> b() {
        return this.d;
    }

    public java.util.List<java.lang.String> c() {
        return this.e;
    }

    public B50.C0202h.a d() {
        return this.a;
    }

    public java.util.List<java.lang.String> e() {
        return this.c;
    }

    public C0202h(B50.C0202h.a aVar, java.util.List<java.lang.String> list, java.util.List<java.lang.String> list2, java.util.List<java.lang.String> list3) {
        this.a = aVar;
        if (aVar == B50.C0202h.a.CONFLICTS) {
            this.b = list;
        } else {
            this.b = new java.util.ArrayList(0);
        }
        if (aVar == B50.C0202h.a.NONDELETED) {
            this.c = list;
        } else {
            this.c = new java.util.ArrayList(0);
        }
        this.d = list2;
        this.e = list3;
    }

    public C0202h(java.util.List<java.lang.String> list, java.util.List<java.lang.String> list2) {
        this.a = B50.C0202h.a.OK;
        this.b = new java.util.ArrayList(0);
        this.c = new java.util.ArrayList(0);
        this.d = list;
        this.e = list2;
    }
}
