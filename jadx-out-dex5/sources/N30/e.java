package N30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e implements java.security.PrivilegedAction {
    public final /* synthetic */ java.lang.ClassLoader a;
    public final /* synthetic */ java.lang.String b;

    public e(java.lang.ClassLoader classLoader, java.lang.String str) {
        this.a = classLoader;
        this.b = str;
    }

    @Override // java.security.PrivilegedAction
    public java.lang.Object run() {
        java.lang.ClassLoader classLoader = this.a;
        return classLoader != null ? classLoader.getResourceAsStream(this.b) : java.lang.ClassLoader.getSystemResourceAsStream(this.b);
    }
}
