package Kt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a implements Kt.c {

    /* renamed from: Kt.a$a, reason: collision with other inner class name */
    public class RunnableC0047a implements java.lang.Runnable {
        public final /* synthetic */ java.lang.String a;
        public final /* synthetic */ android.app.Activity b;

        public RunnableC0047a(java.lang.String str, android.app.Activity activity) {
            this.a = str;
            this.b = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                java.util.Map mapAuthV2 = new com.alipay.sdk.app.AuthTask(this.b).authV2(new org.json.JSONObject(this.a).getJSONObject("data").getString("infoStr"), true);
                if (mapAuthV2 == null) {
                    Lt.e.b("ali login result null");
                    Ot.a.c().d(-1, "alipay login null", null);
                    return;
                }
                Kt.b bVar = new Kt.b(mapAuthV2, true);
                int i = (Tt.c.b.equals(bVar.f()) && "200".equals(bVar.e())) ? 0 : -1;
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put(Mt.a.e, bVar.b());
                jSONObject.put("target", bVar.g());
                jSONObject.put(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, bVar.d());
                Ot.a.c().d(i, i == 0 ? Mt.f.b : bVar.c(), jSONObject);
            } catch (java.lang.Throwable th) {
                Lt.e.a("ali login error:" + th.getMessage());
                Ot.a.c().d(-1, "alipay error:" + th.getMessage(), null);
            }
        }
    }

    @Override // Kt.c
    public void a(java.lang.String str, android.app.Activity activity) {
        new java.lang.Thread(new Kt.a.RunnableC0047a(str, activity)).start();
    }
}
