package N30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h implements java.security.PrivilegedAction {
    public final /* synthetic */ java.lang.String a;
    public final /* synthetic */ java.lang.String b;

    public h(java.lang.String str, java.lang.String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // java.security.PrivilegedAction
    public java.lang.Object run() {
        return java.lang.System.getProperty(this.a, this.b);
    }
}
