package U50;

/* renamed from: U50.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0391h implements e60.InterfaceC0800p {
    public static final java.lang.String c = "checkout: moving from ";
    public java.lang.String a;
    public java.lang.String b;

    public C0391h(e60.k0 k0Var) {
        java.lang.String strC = k0Var.c();
        int iIndexOf = strC.indexOf(" to ", 22);
        int length = strC.length();
        this.a = strC.substring(22, iIndexOf);
        this.b = strC.substring(iIndexOf + 4, length);
    }

    @Override // e60.InterfaceC0800p
    public java.lang.String a() {
        return this.a;
    }

    @Override // e60.InterfaceC0800p
    public java.lang.String b() {
        return this.b;
    }
}
