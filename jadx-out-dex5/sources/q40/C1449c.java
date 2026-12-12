package q40;

@Q30.c
/* renamed from: q40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1449c extends q40.C1450d implements g40.m, java.io.Serializable {
    public static final long n = -7744598295706617057L;
    public java.lang.String k;
    public int[] l;
    public boolean m;

    public C1449c(java.lang.String str, java.lang.String str2) {
        super(str, str2);
    }

    @Override // q40.C1450d, g40.InterfaceC0960b
    public boolean a() {
        return !this.m && super.a();
    }

    @Override // q40.C1450d
    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        q40.C1449c c1449c = (q40.C1449c) super.clone();
        int[] iArr = this.l;
        if (iArr != null) {
            c1449c.l = (int[]) iArr.clone();
        }
        return c1449c;
    }

    @Override // q40.C1450d, g40.InterfaceC0960b
    public java.lang.String d() {
        return this.k;
    }

    @Override // g40.m
    public void f(java.lang.String str) {
        this.k = str;
    }

    @Override // q40.C1450d, g40.InterfaceC0960b
    public int[] getPorts() {
        return this.l;
    }

    @Override // g40.m
    public void j(boolean z) {
        this.m = z;
    }

    @Override // q40.C1450d, g40.InterfaceC0960b
    public boolean k(java.util.Date date) {
        return this.m || super.k(date);
    }

    @Override // g40.m
    public void l(int[] iArr) {
        this.l = iArr;
    }
}
