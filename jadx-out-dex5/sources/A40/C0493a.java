package a40;

@Q30.c
/* renamed from: a40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0493a implements a40.InterfaceC0505m {
    public final a40.q a;
    public final boolean b;

    public C0493a(a40.q qVar, boolean z) {
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Connection may not be null.");
        }
        this.a = qVar;
        this.b = z;
    }

    @Override // a40.InterfaceC0505m
    public boolean c(java.io.InputStream inputStream) throws java.io.IOException {
        try {
            if (this.b) {
                inputStream.close();
                this.a.x1();
            }
            this.a.o();
            return false;
        } catch (java.lang.Throwable th) {
            this.a.o();
            throw th;
        }
    }

    @Override // a40.InterfaceC0505m
    public boolean f(java.io.InputStream inputStream) throws java.io.IOException {
        this.a.d();
        return false;
    }

    @Override // a40.InterfaceC0505m
    public boolean j(java.io.InputStream inputStream) throws java.io.IOException {
        try {
            if (this.b) {
                inputStream.close();
                this.a.x1();
            }
            this.a.o();
            return false;
        } catch (java.lang.Throwable th) {
            this.a.o();
            throw th;
        }
    }
}
