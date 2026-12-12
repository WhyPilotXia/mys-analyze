package Lt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public static Lt.g d = new Lt.g();
    public java.lang.String a = "";
    public boolean b = false;
    public boolean c = false;

    public static Lt.g b() {
        return d;
    }

    public final void a() throws java.lang.ClassNotFoundException {
        try {
            this.c = true;
        } catch (java.lang.Exception e) {
            this.c = false;
            Lt.e.c("pay init,wx not dependencies:" + e.getMessage());
        }
        try {
            java.lang.Class.forName("com.alipay.sdk.app.PayTask");
            this.b = true;
        } catch (java.lang.Exception unused) {
            this.b = false;
            Lt.e.c("pay init,ali not dependencies");
        }
    }

    public java.lang.String c() {
        return this.a;
    }

    public void d(java.lang.String str, java.util.Map<java.lang.String, java.lang.String> map) throws java.lang.ClassNotFoundException {
        if (map == null || str == null) {
            Lt.e.c("pay init error,param or payType null");
            return;
        }
        if (Lt.h.b.equals(str) && map.containsKey("appId")) {
            this.a = map.get("appId");
        }
        a();
    }

    public boolean e() {
        return this.b;
    }

    public boolean f() {
        return this.c;
    }
}
