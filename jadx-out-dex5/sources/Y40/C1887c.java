package y40;

@Q30.c
/* renamed from: y40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1887c implements y40.InterfaceC1890f {
    public final y40.InterfaceC1890f a;
    public final y40.InterfaceC1890f b;

    public C1887c(y40.InterfaceC1890f interfaceC1890f, y40.InterfaceC1890f interfaceC1890f2) {
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        this.a = interfaceC1890f;
        this.b = interfaceC1890f2;
    }

    @Override // y40.InterfaceC1890f
    public void a(java.lang.String str, java.lang.Object obj) {
        this.a.a(str, obj);
    }

    @Override // y40.InterfaceC1890f
    public java.lang.Object b(java.lang.String str) {
        java.lang.Object objB = this.a.b(str);
        return objB == null ? this.b.b(str) : objB;
    }

    @Override // y40.InterfaceC1890f
    public java.lang.Object c(java.lang.String str) {
        return this.a.c(str);
    }

    public y40.InterfaceC1890f d() {
        return this.b;
    }

    public java.lang.String toString() {
        return "[local: " + this.a + "defaults: " + this.b + "]";
    }
}
