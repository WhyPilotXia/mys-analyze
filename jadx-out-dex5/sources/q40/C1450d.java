package q40;

@Q30.c
/* renamed from: q40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1450d implements g40.n, g40.InterfaceC0959a, java.lang.Cloneable, java.io.Serializable {
    public static final long j = -3869795591041535538L;
    public final java.lang.String a;
    public java.util.Map<java.lang.String, java.lang.String> b;
    public java.lang.String c;
    public java.lang.String d;
    public java.lang.String e;
    public java.util.Date f;
    public java.lang.String g;
    public boolean h;
    public int i;

    public C1450d(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Name may not be null");
        }
        this.a = str;
        this.b = new java.util.HashMap();
        this.c = str2;
    }

    @Override // g40.n
    public void A(java.lang.String str) {
        this.g = str;
    }

    @Override // g40.InterfaceC0960b
    public boolean a() {
        return this.f != null;
    }

    @Override // g40.InterfaceC0959a
    public java.lang.String b(java.lang.String str) {
        return this.b.get(str);
    }

    @Override // g40.InterfaceC0960b
    public java.lang.String c() {
        return this.d;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        q40.C1450d c1450d = (q40.C1450d) super.clone();
        c1450d.b = new java.util.HashMap(this.b);
        return c1450d;
    }

    @Override // g40.InterfaceC0960b
    public java.lang.String d() {
        return null;
    }

    @Override // g40.InterfaceC0960b
    public java.util.Date e() {
        return this.f;
    }

    @Override // g40.InterfaceC0959a
    public boolean g(java.lang.String str) {
        return this.b.get(str) != null;
    }

    @Override // g40.InterfaceC0960b
    public java.lang.String getName() {
        return this.a;
    }

    @Override // g40.InterfaceC0960b
    public java.lang.String getPath() {
        return this.g;
    }

    @Override // g40.InterfaceC0960b
    public int[] getPorts() {
        return null;
    }

    @Override // g40.InterfaceC0960b
    public java.lang.String getValue() {
        return this.c;
    }

    @Override // g40.InterfaceC0960b
    public int getVersion() {
        return this.i;
    }

    @Override // g40.InterfaceC0960b
    public boolean h() {
        return this.h;
    }

    @Override // g40.InterfaceC0960b
    public java.lang.String i() {
        return this.e;
    }

    @Override // g40.InterfaceC0960b
    public boolean k(java.util.Date date) {
        if (date == null) {
            throw new java.lang.IllegalArgumentException("Date may not be null");
        }
        java.util.Date date2 = this.f;
        return date2 != null && date2.getTime() <= date.getTime();
    }

    public void m(java.lang.String str, java.lang.String str2) {
        this.b.put(str, str2);
    }

    public java.lang.String toString() {
        return "[version: " + java.lang.Integer.toString(this.i) + "][name: " + this.a + "][value: " + this.c + "][domain: " + this.e + "][path: " + this.g + "][expiry: " + this.f + "]";
    }

    @Override // g40.n
    public void u(int i) {
        this.i = i;
    }

    @Override // g40.n
    public void v(boolean z) {
        this.h = z;
    }

    @Override // g40.n
    public void w(java.util.Date date) {
        this.f = date;
    }

    @Override // g40.n
    public void x(java.lang.String str) {
        this.d = str;
    }

    @Override // g40.n
    public void y(java.lang.String str) {
        this.c = str;
    }

    @Override // g40.n
    public void z(java.lang.String str) {
        if (str != null) {
            this.e = str.toLowerCase(java.util.Locale.ENGLISH);
        } else {
            this.e = null;
        }
    }
}
