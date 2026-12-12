package N30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g implements java.security.PrivilegedAction {
    public final /* synthetic */ java.net.URL a;

    public g(java.net.URL url) {
        this.a = url;
    }

    @Override // java.security.PrivilegedAction
    public java.lang.Object run() throws java.io.IOException {
        try {
            java.io.InputStream inputStreamOpenStream = this.a.openStream();
            if (inputStreamOpenStream == null) {
                return null;
            }
            java.util.Properties properties = new java.util.Properties();
            properties.load(inputStreamOpenStream);
            inputStreamOpenStream.close();
            return properties;
        } catch (java.io.IOException unused) {
            if (!N30.i.y()) {
                return null;
            }
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("Unable to read URL ");
            stringBuffer.append(this.a);
            N30.i.A(stringBuffer.toString());
            return null;
        }
    }
}
