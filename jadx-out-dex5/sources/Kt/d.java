package Kt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements Kt.c {
    @Override // Kt.c
    public void a(java.lang.String str, android.app.Activity activity) {
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str).getJSONObject("data");
            com.tencent.mm.opensdk.openapi.IWXAPI iwxapiCreateWXAPI = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(activity, Lt.g.b().c());
            iwxapiCreateWXAPI.registerApp(Lt.g.b().c());
            com.tencent.mm.opensdk.modelmsg.SendAuth.Req req = new com.tencent.mm.opensdk.modelmsg.SendAuth.Req();
            req.scope = jSONObject.getString("scope");
            req.state = jSONObject.getString("state");
            iwxapiCreateWXAPI.sendReq(req);
        } catch (java.lang.Throwable th) {
            Lt.e.a("wx login error:" + th.getMessage());
            Ot.a.c().d(-1, "wx login error:" + th.getMessage(), null);
        }
    }
}
