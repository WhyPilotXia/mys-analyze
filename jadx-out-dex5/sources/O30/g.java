package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g implements java.security.PrivilegedAction {
    public final /* synthetic */ java.lang.ClassLoader a;
    public final /* synthetic */ O30.h b;

    public g(O30.h hVar, java.lang.ClassLoader classLoader) {
        this.b = hVar;
        this.a = classLoader;
    }

    @Override // java.security.PrivilegedAction
    public java.lang.Object run() {
        return this.a.getParent();
    }
}
