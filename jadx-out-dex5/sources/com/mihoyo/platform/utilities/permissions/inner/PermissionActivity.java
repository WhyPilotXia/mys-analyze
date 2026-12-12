package com.mihoyo.platform.utilities.permissions.inner;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PermissionActivity extends androidx.fragment.app.FragmentActivity {

    @D60.m
    private android.window.OnBackInvokedCallback backInvokedCallback;

    @D60.m
    private android.widget.FrameLayout parentView;
    private com.mihoyo.platform.utilities.permissions.inner.PermissionManager permissionManager;
    private final int goSettingRequestCode = -9999;
    private int requestCode = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public final void openNotificationSettingForResult(android.app.Activity activity, int i) {
        android.content.Intent intent = new android.content.Intent();
        android.content.Context applicationContext = activity.getApplicationContext();
        java.lang.String packageName = applicationContext.getApplicationContext().getPackageName();
        int i2 = applicationContext.getApplicationInfo().uid;
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
        intent.putExtra("android.provider.extra.CHANNEL_ID", i2);
        activity.startActivityForResult(intent, i);
    }

    private final void requestPermission(final com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2Request) {
        com.mihoyo.platform.utilities.permissions.inner.PermissionManager permissionManager = this.permissionManager;
        if (permissionManager == null) {
            kotlin.jvm.internal.K.S("permissionManager");
            permissionManager = null;
        }
        permissionManager.requestPermissions(permissionV2Request.getPermissions(), new com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback() { // from class: com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.requestPermission.1
            @Override // com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback
            public void onPermissionDenied() {
                com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.INSTANCE.onPermissionCallBack(com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.this.requestCode, com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_DENIED);
                com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.this.finish();
            }

            @Override // com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback
            public void onPermissionGranted() {
                com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.INSTANCE.onPermissionCallBack(com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.this.requestCode, com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_GRANTED);
                com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.this.finish();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Activity, com.mihoyo.platform.utilities.permissions.inner.PermissionActivity] */
            @Override // com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback
            public void onPermissionRejectRequest() {
                if (permissionV2Request.getShowInfo().getSlice()) {
                    com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.INSTANCE.onPermissionCallBack(com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.this.requestCode, com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_REJECT_REQUEST);
                    com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.this.finish();
                } else if (permissionV2Request.getShowInfo().getRejectPopDescription().length() == 0) {
                    com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.INSTANCE.onPermissionCallBack(com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.this.requestCode, com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_FAILED);
                    com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.this.finish();
                } else {
                    com.mihoyo.platform.utilities.permissions.XPermissionUtils xPermissionUtils = com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE;
                    ?? r1 = com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.this;
                    com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2Request2 = permissionV2Request;
                    xPermissionUtils.gotoSettingForPermissionV2(r1, permissionV2Request2, new com.mihoyo.platform.utilities.permissions.inner.PermissionActivity$requestPermission$1$onPermissionRejectRequest$1(permissionV2Request2, r1), new com.mihoyo.platform.utilities.permissions.inner.PermissionActivity$requestPermission$1$onPermissionRejectRequest$2(com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.this));
                }
            }
        }, this.requestCode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setBarFullTransparent() {
        getWindow().getDecorView().setSystemUiVisibility(5894);
        android.view.Window window = getWindow();
        android.view.WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        window.setAttributes(attributes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i, int i2, @D60.m android.content.Intent intent) {
        super.onActivityResult(i, i2, intent);
        int i3 = this.requestCode;
        if (i == this.goSettingRequestCode + i3) {
            com.mihoyo.platform.utilities.permissions.XPermissionV2Utils xPermissionV2Utils = com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.INSTANCE;
            com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2RequestQueryRequestByRequestCode = xPermissionV2Utils.queryRequestByRequestCode(i3);
            if (permissionV2RequestQueryRequestByRequestCode == null || !com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.checkSelfPermission(this, permissionV2RequestQueryRequestByRequestCode.getPermissions()[0])) {
                xPermissionV2Utils.onPermissionCallBack(this.requestCode, com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_REJECT_REQUEST);
            } else {
                xPermissionV2Utils.onPermissionCallBack(this.requestCode, com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_GRANTED);
            }
            finish();
            return;
        }
        android.util.Log.i("PermissionActivity", "requestCode=" + i + " resultCode=" + i2 + " data=" + intent);
    }

    public void onBackPressed() {
        android.util.Log.d("PermissionActivity", "onBackPressed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@D60.m android.os.Bundle bundle) {
        android.view.ViewGroup viewGroup;
        android.widget.FrameLayout frameLayout;
        super.onCreate(bundle);
        this.permissionManager = new com.mihoyo.platform.utilities.permissions.inner.PermissionManager(this);
        setBarFullTransparent();
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            android.window.OnBackInvokedCallback onBackInvokedCallback = new android.window.OnBackInvokedCallback() { // from class: com.mihoyo.platform.utilities.permissions.inner.c
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    android.util.Log.i("PermissionActivity", "onBackInvoked in Activity");
                }
            };
            be.b.a(getOnBackInvokedDispatcher(), 0, onBackInvokedCallback);
            this.backInvokedCallback = onBackInvokedCallback;
        }
        android.content.Intent intent = getIntent();
        android.os.Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras == null) {
            finish();
            return;
        }
        int i = extras.getInt("request_code", -1);
        this.requestCode = i;
        if (i == -1) {
            finish();
            return;
        }
        com.mihoyo.platform.utilities.permissions.XPermissionV2Utils xPermissionV2Utils = com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.INSTANCE;
        com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2RequestQueryRequestByRequestCode = xPermissionV2Utils.queryRequestByRequestCode(i);
        if (permissionV2RequestQueryRequestByRequestCode == null) {
            xPermissionV2Utils.onPermissionCallBack(this.requestCode, com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_FAILED);
            finish();
            return;
        }
        if (permissionV2RequestQueryRequestByRequestCode.getPermissions().length == 0) {
            xPermissionV2Utils.onPermissionCallBack(this.requestCode, com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_FAILED);
            finish();
            return;
        }
        android.widget.FrameLayout frameLayout2 = new android.widget.FrameLayout(this);
        this.parentView = frameLayout2;
        setContentView(frameLayout2, new android.view.ViewGroup.LayoutParams(-1, -1));
        overridePendingTransition(0, 0);
        kotlin.jvm.functions.Function2<android.app.Activity, com.mihoyo.platform.utilities.permissions.PermissionV2Request, android.view.ViewGroup> permissionTipsView = permissionV2RequestQueryRequestByRequestCode.getShowInfo().getPermissionTipsView();
        if (permissionTipsView != null && (viewGroup = (android.view.ViewGroup) permissionTipsView.invoke(this, permissionV2RequestQueryRequestByRequestCode)) != null && (frameLayout = this.parentView) != null) {
            frameLayout.addView(viewGroup);
        }
        requestPermission(permissionV2RequestQueryRequestByRequestCode);
    }

    public void onDestroy() {
        android.window.OnBackInvokedCallback onBackInvokedCallback;
        super.onDestroy();
        if (android.os.Build.VERSION.SDK_INT >= 33 && (onBackInvokedCallback = this.backInvokedCallback) != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(onBackInvokedCallback);
        }
        android.util.Log.d("PermissionActivity", "onDestroy");
    }

    public void onPause() {
        super.onPause();
        android.util.Log.d("PermissionActivity", "onResume");
    }

    public void onRequestPermissionsResult(int i, @D60.l java.lang.String[] strArr, @D60.l int[] iArr) {
        kotlin.jvm.internal.K.p(strArr, "permissions");
        kotlin.jvm.internal.K.p(iArr, "grantResults");
        super.onRequestPermissionsResult(i, strArr, iArr);
        com.mihoyo.platform.utilities.permissions.inner.PermissionManager permissionManager = this.permissionManager;
        if (permissionManager == null) {
            kotlin.jvm.internal.K.S("permissionManager");
            permissionManager = null;
        }
        permissionManager.onRequestPermissionsResult(i, strArr, iArr);
    }

    public void onResume() {
        super.onResume();
        android.util.Log.d("PermissionActivity", "onResume");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean z) {
        super/*android.app.Activity*/.onWindowFocusChanged(z);
        if (z) {
            setBarFullTransparent();
        }
    }
}
