package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l implements java.security.PrivilegedAction {
    public final /* synthetic */ java.lang.String a;

    public l(java.lang.String str) {
        this.a = str;
    }

    @Override // java.security.PrivilegedAction
    public java.lang.Object run() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        java.lang.ClassLoader classLoaderU = O30.m.u();
        return classLoaderU != null ? classLoaderU.getResourceAsStream(this.a) : java.lang.ClassLoader.getSystemResourceAsStream(this.a);
    }
}
