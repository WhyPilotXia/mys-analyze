package v60;

/* renamed from: v60.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1742c extends java.net.Authenticator {
    public static final java.util.Collection<v60.AbstractC1742c.a> a = new java.util.concurrent.CopyOnWriteArrayList();

    /* renamed from: v60.c$a */
    public static class a {
        public final java.lang.String a;
        public final int b;
        public final java.lang.String c;
        public final java.lang.String d;

        public a(java.lang.String str, int i, java.lang.String str2, java.lang.String str3) {
            this.a = str;
            this.b = i;
            this.c = str2;
            this.d = str3;
        }

        public java.net.PasswordAuthentication a() {
            return new java.net.PasswordAuthentication(this.c, this.d.toCharArray());
        }
    }

    public static void a(v60.AbstractC1742c.a aVar) {
        a.add(aVar);
    }

    public abstract java.net.PasswordAuthentication b();

    @Override // java.net.Authenticator
    public final java.net.PasswordAuthentication getPasswordAuthentication() {
        java.lang.String requestingHost = getRequestingHost();
        int requestingPort = getRequestingPort();
        for (v60.AbstractC1742c.a aVar : a) {
            if (aVar.a.equals(requestingHost) && aVar.b == requestingPort) {
                return aVar.a();
            }
        }
        java.net.PasswordAuthentication passwordAuthenticationB = b();
        if (passwordAuthenticationB == null) {
            return null;
        }
        v60.AbstractC1742c.a aVar2 = new v60.AbstractC1742c.a(requestingHost, requestingPort, passwordAuthenticationB.getUserName(), new java.lang.String(passwordAuthenticationB.getPassword()));
        a(aVar2);
        return aVar2.a();
    }
}
