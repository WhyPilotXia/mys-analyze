package N30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements java.security.PrivilegedAction {
    public final /* synthetic */ java.lang.String a;
    public final /* synthetic */ java.lang.ClassLoader b;

    public d(java.lang.String str, java.lang.ClassLoader classLoader) {
        this.a = str;
        this.b = classLoader;
    }

    @Override // java.security.PrivilegedAction
    public java.lang.Object run() {
        return N30.i.d(this.a, this.b);
    }
}
