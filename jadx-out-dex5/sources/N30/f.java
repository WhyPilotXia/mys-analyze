package N30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f implements java.security.PrivilegedAction {
    public final /* synthetic */ java.lang.ClassLoader a;
    public final /* synthetic */ java.lang.String b;

    public f(java.lang.ClassLoader classLoader, java.lang.String str) {
        this.a = classLoader;
        this.b = str;
    }

    @Override // java.security.PrivilegedAction
    public java.lang.Object run() {
        try {
            java.lang.ClassLoader classLoader = this.a;
            return classLoader != null ? classLoader.getResources(this.b) : java.lang.ClassLoader.getSystemResources(this.b);
        } catch (java.io.IOException e) {
            if (N30.i.y()) {
                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                stringBuffer.append("Exception while trying to find configuration file ");
                stringBuffer.append(this.b);
                stringBuffer.append(":");
                stringBuffer.append(e.getMessage());
                N30.i.A(stringBuffer.toString());
            }
            return null;
        } catch (java.lang.NoSuchMethodError unused) {
            return null;
        }
    }
}
