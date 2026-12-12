package Jt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public static Jt.b b = new Jt.b();
    public Jt.e a;

    public static Jt.b a() {
        return b;
    }

    public void b(android.app.Activity activity, java.util.Map<java.lang.String, java.lang.String> map, Jt.e eVar) {
        if (activity == null || map == null || eVar == null) {
            return;
        }
        this.a = eVar;
        android.content.Intent intent = new android.content.Intent(activity, (java.lang.Class<?>) com.mihoyo.sdk.payplatform.cashier.CashierActivity.class);
        intent.setFlags(x60.c.C);
        intent.putExtra("PAY_PARAM", new Jt.f(map));
        activity.startActivity(intent);
        activity.overridePendingTransition(0, 0);
    }
}
