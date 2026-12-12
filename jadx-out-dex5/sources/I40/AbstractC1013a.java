package i40;

@Q30.c
/* renamed from: i40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1013a implements P30.InterfaceC0313m {
    public P30.InterfaceC0306f a;
    public P30.InterfaceC0306f b;
    public boolean c;

    @Override // P30.InterfaceC0313m
    public P30.InterfaceC0306f a() {
        return this.a;
    }

    public void c(boolean z) {
        this.c = z;
    }

    public void d(P30.InterfaceC0306f interfaceC0306f) {
        this.b = interfaceC0306f;
    }

    public void f(java.lang.String str) {
        d(str != null ? new v40.C1653b("Content-Encoding", str) : null);
    }

    @Override // P30.InterfaceC0313m
    @java.lang.Deprecated
    public void g() throws java.io.IOException {
    }

    public void h(P30.InterfaceC0306f interfaceC0306f) {
        this.a = interfaceC0306f;
    }

    @Override // P30.InterfaceC0313m
    public P30.InterfaceC0306f i() {
        return this.b;
    }

    public void j(java.lang.String str) {
        h(str != null ? new v40.C1653b("Content-Type", str) : null);
    }

    @Override // P30.InterfaceC0313m
    public boolean k() {
        return this.c;
    }
}
