package com.mihoyo.platform.account.miyosummer;

@kotlin.jvm.internal.r0({"SMAP\nPorteAuthManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PorteAuthManager.kt\ncom/mihoyo/platform/account/miyosummer/PorteAuthManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n1#2:244\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteAuthManager {

    @D60.m
    private static com.mihoyo.platform.account.miyosummer.constant.AuthGameInfo authGameInfo;

    @D60.m
    private static com.mihoyo.platform.account.sdk.bean.GameAuthInfo authInfo;

    @D60.m
    @android.annotation.SuppressLint({"StaticFieldLeak"})
    private static com.mihoyo.platform.account.sdk.callback.ILoginCallback authLoginCallback;
    private static boolean isAuthFlowFinished;

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.PorteAuthManager INSTANCE = new com.mihoyo.platform.account.miyosummer.PorteAuthManager();

    @D60.l
    private static com.mihoyo.platform.account.miyosummer.constant.AuthLoginType authLoginType = com.mihoyo.platform.account.miyosummer.constant.AuthLoginType.NONE;

    @D60.m
    private static lz.o<? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.miyosummer.callback.IGetMYSIconCallback, Ky.N0> mysIconInvoke = com.mihoyo.platform.account.miyosummer.PorteAuthManager$mysIconInvoke$1.INSTANCE;

    /* renamed from: com.mihoyo.platform.account.miyosummer.PorteAuthManager$startAuthFlow$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ kotlin.jvm.internal.k0.a $interrupt;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(kotlin.jvm.internal.k0.a aVar) {
            super(0);
            this.$interrupt = aVar;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m1invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m1invoke() {
            if (com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount() == null) {
                this.$interrupt.a = true;
            }
        }
    }

    private PorteAuthManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void authLoginCancel() {
        authLoginType = com.mihoyo.platform.account.miyosummer.constant.AuthLoginType.NONE;
        cleanAuthLoginCallback$mys_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void authLoginOpen(android.content.Context context, com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo, com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        authLoginType = com.mihoyo.platform.account.miyosummer.constant.AuthLoginType.NONE;
        cleanAuthLoginCallback$mys_release();
        if (gameAuthInfo == null) {
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("mys", "auth_view_open", Ny.o0.M(new Ky.V[]{Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, Mt.f.c), Ky.r0.a(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG, "authInfo is null")}));
        } else {
            setAuthGameInfo$mys_release$default(this, gameAuthInfo.getAuthKey(), null, null, 6, null);
            com.mihoyo.platform.account.miyosummer.view.auth.PorteAuthActivity.Companion.open$mys_release(context, gameAuthInfo, iLoginCallback);
        }
    }

    private final boolean isLoginOpendByMYS() {
        androidx.appcompat.app.AppCompatActivity activity = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getActivity();
        if (activity == null) {
            return false;
        }
        return !kotlin.jvm.internal.K.g("auth", activity.getIntent() != null ? r0.getStringExtra("open_type") : null);
    }

    private final com.mihoyo.platform.account.sdk.bean.GameAuthInfo parseUriParameter(android.net.Uri uri) {
        return new com.mihoyo.platform.account.sdk.bean.GameAuthInfo(uri.getQueryParameter("app_name"), uri.getQueryParameter("pkg_name"), uri.getQueryParameter("app_sign"), uri.getQueryParameter("auth_key"));
    }

    public static /* synthetic */ void setAuthGameInfo$mys_release$default(com.mihoyo.platform.account.miyosummer.PorteAuthManager porteAuthManager, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        porteAuthManager.setAuthGameInfo$mys_release(str, str2, str3);
    }

    private final void startAuthFlow(final android.content.Context context, final com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback) {
        if (com.mihoyo.platform.account.sdk.Porte.INSTANCE.loginCurrentAccount() != null) {
            authLoginOpen(context, authInfo, null);
            return;
        }
        if (!isLoginOpendByMYS()) {
            authLoginType = com.mihoyo.platform.account.miyosummer.constant.AuthLoginType.LOGIN_VIEW_NOT_OPEN;
            authLoginCallback = new com.mihoyo.platform.account.sdk.callback.ILoginCallback() { // from class: com.mihoyo.platform.account.miyosummer.PorteAuthManager.startAuthFlow.3
                @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
                public void onAuthLoginEnd(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback.DefaultImpls.onAuthLoginEnd(this, account);
                }

                @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
                public void onCancel(int i) {
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = iLoginCallback;
                    if (iLoginCallback2 != null) {
                        iLoginCallback2.onCancel(i);
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
                public void onClose(int i) {
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = iLoginCallback;
                    if (iLoginCallback2 != null) {
                        iLoginCallback2.onClose(i);
                    }
                    if (i != com.mihoyo.platform.account.sdk.constant.CloseReason.LOGIN_SUCCESS.getReason()) {
                        com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE.authLoginCancel();
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
                public void onFailed(int i, @D60.l java.lang.String str) {
                    kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = iLoginCallback;
                    if (iLoginCallback2 != null) {
                        iLoginCallback2.onFailed(i, str);
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
                public void onSuccess(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback2 = iLoginCallback;
                    if (iLoginCallback2 != null) {
                        iLoginCallback2.onAuthLoginEnd(account);
                    }
                    com.mihoyo.platform.account.miyosummer.PorteAuthManager porteAuthManager = com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE;
                    porteAuthManager.authLoginOpen(context, porteAuthManager.getAuthInfo$mys_release(), iLoginCallback);
                }
            };
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.authOpenLogin$mys_release(context, null);
        } else {
            authLoginType = com.mihoyo.platform.account.miyosummer.constant.AuthLoginType.LOGIN_VIEW_ALREADY_OPEN;
            final kotlin.jvm.internal.k0.a aVar = new kotlin.jvm.internal.k0.a();
            authLoginCallback = new com.mihoyo.platform.account.sdk.callback.ILoginCallback() { // from class: com.mihoyo.platform.account.miyosummer.PorteAuthManager.startAuthFlow.1
                @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
                public void onAuthLoginEnd(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback.DefaultImpls.onAuthLoginEnd(this, account);
                }

                @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
                public void onCancel(int i) {
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback mysCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getMysCallback$mys_release();
                    if (mysCallback$mys_release != null) {
                        mysCallback$mys_release.onCancel(i);
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
                public void onClose(int i) {
                    com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion;
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback mysCallback$mys_release = companion.getMysCallback$mys_release();
                    if (mysCallback$mys_release != null) {
                        mysCallback$mys_release.onClose(i);
                    }
                    if (i != com.mihoyo.platform.account.sdk.constant.CloseReason.LOGIN_SUCCESS.getReason()) {
                        com.mihoyo.platform.account.miyosummer.PorteAuthManager porteAuthManager = com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE;
                        porteAuthManager.authLoginCancel();
                        androidx.appcompat.app.AppCompatActivity activity = companion.getActivity();
                        if (activity != null) {
                            porteAuthManager.backToGame$mys_release(activity, -1, null, null);
                        }
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
                public void onFailed(int i, @D60.l java.lang.String str) {
                    kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback mysCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getMysCallback$mys_release();
                    if (mysCallback$mys_release != null) {
                        mysCallback$mys_release.onFailed(i, str);
                    }
                }

                @Override // com.mihoyo.platform.account.sdk.callback.ILoginCallback
                public void onSuccess(@D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
                    if (aVar.a) {
                        com.mihoyo.platform.account.sdk.callback.ILoginCallback mysCallback$mys_release = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getMysCallback$mys_release();
                        if (mysCallback$mys_release != null) {
                            mysCallback$mys_release.onSuccess(account);
                            return;
                        }
                        return;
                    }
                    com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion companion = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion;
                    com.mihoyo.platform.account.sdk.callback.ILoginCallback mysCallback$mys_release2 = companion.getMysCallback$mys_release();
                    if (mysCallback$mys_release2 != null) {
                        mysCallback$mys_release2.onAuthLoginEnd(account);
                    }
                    com.mihoyo.platform.account.miyosummer.PorteAuthManager porteAuthManager = com.mihoyo.platform.account.miyosummer.PorteAuthManager.INSTANCE;
                    porteAuthManager.authLoginOpen(context, porteAuthManager.getAuthInfo$mys_release(), companion.getMysCallback$mys_release());
                }
            };
            com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.authCallLogin$mys_release(context, new com.mihoyo.platform.account.miyosummer.PorteAuthManager.AnonymousClass2(aVar));
        }
    }

    public final void authLogin(@D60.l android.content.Context context, @D60.l android.net.Uri uri, @D60.m com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, @D60.m lz.o<? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.miyosummer.callback.IGetMYSIconCallback, Ky.N0> oVar) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(uri, "uri");
        android.content.Context applicationContext = context.getApplicationContext();
        if (com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext() == null) {
            if (iLoginCallback != null) {
                iLoginCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.SDK_NOT_INIT_ERROR, "");
            }
        } else {
            isAuthFlowFinished = false;
            mysIconInvoke = oVar;
            authInfo = parseUriParameter(uri);
            kotlin.jvm.internal.K.o(applicationContext, "appContext");
            startAuthFlow(applicationContext, iLoginCallback);
        }
    }

    public final void backToGame$mys_release(@D60.l android.app.Activity activity, int i, @D60.m java.lang.String str, @D60.m java.lang.String str2) {
        java.lang.String appName;
        kotlin.jvm.internal.K.p(activity, "activity");
        try {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("mdk_");
            com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo = authInfo;
            sb.append(gameAuthInfo != null ? gameAuthInfo.getAuthKey() : null);
            sb.append("://auth?result_code=");
            sb.append(i);
            sb.append("&ticket=");
            sb.append(str);
            sb.append("&nick_name=");
            sb.append(str2);
            android.content.Intent intent = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(sb.toString()));
            intent.setFlags(x60.c.C);
            isAuthFlowFinished = true;
            activity.startActivity(intent);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportError(e.getMessage());
            com.mihoyo.platform.account.sdk.report.PorteUITracking porteUITracking = com.mihoyo.platform.account.sdk.report.PorteUITracking.INSTANCE;
            int stage = com.mihoyo.platform.account.sdk.constant.AuthLoginStage.BACK_TO_GAME_FAILED.getStage();
            java.lang.String str3 = "";
            if (str == null) {
                str = "";
            }
            Ky.V vA = Ky.r0.a("ticket", str);
            com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo2 = authInfo;
            if (gameAuthInfo2 != null && (appName = gameAuthInfo2.getAppName()) != null) {
                str3 = appName;
            }
            porteUITracking.reportAuthLogin(stage, Ny.o0.M(new Ky.V[]{vA, Ky.r0.a("appName", str3)}));
        }
    }

    public final void cleanAuthLoginCallback$mys_release() {
        authLoginCallback = null;
    }

    @D60.m
    public final com.mihoyo.platform.account.miyosummer.constant.AuthGameInfo getAuthGameInfo() {
        return authGameInfo;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.bean.GameAuthInfo getAuthInfo$mys_release() {
        return authInfo;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.callback.ILoginCallback getAuthLoginCallback$mys_release() {
        return authLoginCallback;
    }

    public final void getMYSIcon$mys_release(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l com.mihoyo.platform.account.miyosummer.callback.IGetMYSIconCallback iGetMYSIconCallback) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID);
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_MID);
        kotlin.jvm.internal.K.p(str3, "token");
        kotlin.jvm.internal.K.p(iGetMYSIconCallback, Mt.a.b);
        lz.o<? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.miyosummer.callback.IGetMYSIconCallback, Ky.N0> oVar = mysIconInvoke;
        if (oVar != null) {
            oVar.invoke(str, str2, str3, iGetMYSIconCallback);
        }
    }

    public final boolean isAuthFlowFinished() {
        return isAuthFlowFinished;
    }

    public final boolean isAuthLink(@D60.l android.net.Uri uri) {
        kotlin.jvm.internal.K.p(uri, "uri");
        return kotlin.jvm.internal.K.g(uri.getHost(), "auth");
    }

    public final void setAuthGameInfo$mys_release(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        authGameInfo = new com.mihoyo.platform.account.miyosummer.constant.AuthGameInfo(str, str2, str3);
    }

    public final void setAuthInfo$mys_release(@D60.m com.mihoyo.platform.account.sdk.bean.GameAuthInfo gameAuthInfo) {
        authInfo = gameAuthInfo;
    }
}
