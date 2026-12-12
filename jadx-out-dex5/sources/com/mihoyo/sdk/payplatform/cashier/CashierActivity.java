package com.mihoyo.sdk.payplatform.cashier;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CashierActivity extends android.app.Activity implements Jt.c {
    public boolean a = true;
    public com.mihoyo.sdk.payplatform.cashier.ContentWebView b;
    public Jt.e c;
    public java.util.Map<java.lang.String, java.lang.String> d;
    public java.lang.String e;

    public class a implements android.view.View.OnSystemUiVisibilityChangeListener {
        public final /* synthetic */ android.view.View a;

        public a(android.view.View view) {
            this.a = view;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i) {
            this.a.setSystemUiVisibility(5894);
        }
    }

    @Override // Jt.c
    public void a() throws org.json.JSONException {
        if (this.c != null && !android.text.TextUtils.isEmpty(this.e)) {
            try {
                org.json.JSONObject jSONObject = new org.json.JSONObject(this.e).getJSONObject("data");
                this.c.a(jSONObject.getInt(Mt.a.e), jSONObject.getString("message"));
            } catch (org.json.JSONException e) {
                e.printStackTrace();
            }
        }
        finish();
    }

    @Override // Jt.c
    public void b() {
        this.a = false;
    }

    @Override // Jt.c
    public void c(java.lang.String str) {
        this.e = str;
    }

    public final void d() {
        android.view.View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(5894);
        decorView.setOnSystemUiVisibilityChangeListener(new com.mihoyo.sdk.payplatform.cashier.CashierActivity.a(decorView));
        decorView.setSystemUiVisibility(5894);
    }

    @Override // android.app.Activity
    public void onBackPressed() throws org.json.JSONException {
        if (this.a) {
            super.onBackPressed();
        } else {
            this.b.c();
        }
    }

    @Override // android.app.Activity
    public void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        try {
            android.content.Intent intent = getIntent();
            this.c = Jt.b.a().a;
            this.d = ((Jt.f) intent.getSerializableExtra("PAY_PARAM")).a();
            this.b = new com.mihoyo.sdk.payplatform.cashier.ContentWebView(this, this, this.d);
            requestWindowFeature(1);
            android.view.Window window = getWindow();
            android.view.WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
            d();
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().clearFlags(x60.c.A);
            getWindow().getDecorView().setSystemUiVisibility(5894);
            getWindow().setStatusBarColor(0);
            setContentView(this.b);
        } catch (java.lang.Exception unused) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        d();
    }
}
