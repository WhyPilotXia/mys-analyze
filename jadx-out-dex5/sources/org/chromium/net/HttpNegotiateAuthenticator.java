package org.chromium.net;

@Lw.m
@Mw.d("net::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class HttpNegotiateAuthenticator {
    public static final java.lang.String c = "net_auth";
    public static final /* synthetic */ boolean d = false;
    public android.os.Bundle a;
    public final java.lang.String b;

    @i.n0
    public class a implements android.accounts.AccountManagerCallback<android.accounts.Account[]> {
        public final org.chromium.net.HttpNegotiateAuthenticator.d a;

        public a(org.chromium.net.HttpNegotiateAuthenticator.d requestData) {
            this.a = requestData;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(android.accounts.AccountManagerFuture<android.accounts.Account[]> future) throws android.accounts.OperationCanceledException, java.io.IOException, android.accounts.AuthenticatorException {
            try {
                android.accounts.Account[] result = future.getResult();
                if (result.length == 0) {
                    f50.C0909l0.L(org.chromium.net.HttpNegotiateAuthenticator.c, "ERR_MISSING_AUTH_CREDENTIALS: No account provided for the kerberos authentication. Please verify the configuration policies and that the CONTACTS runtime permission is granted. ");
                    org.chromium.net.E.b().a(this.a.a, org.chromium.net.M.z6, null);
                    return;
                }
                if (result.length > 1) {
                    f50.C0909l0.M(org.chromium.net.HttpNegotiateAuthenticator.c, "ERR_MISSING_AUTH_CREDENTIALS: Found %d accounts eligible for the kerberos authentication. Please fix the configuration by providing a single account.", java.lang.Integer.valueOf(result.length));
                    org.chromium.net.E.b().a(this.a.a, org.chromium.net.M.z6, null);
                } else if (org.chromium.net.HttpNegotiateAuthenticator.this.b(f50.C0869I.f(), "android.permission.USE_CREDENTIALS", true)) {
                    f50.C0909l0.b(org.chromium.net.HttpNegotiateAuthenticator.c, "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: USE_CREDENTIALS permission not granted. Aborting authentication.");
                    org.chromium.net.E.b().a(this.a.a, org.chromium.net.M.B6, null);
                } else {
                    org.chromium.net.HttpNegotiateAuthenticator.d dVar = this.a;
                    android.accounts.Account account = result[0];
                    dVar.e = account;
                    dVar.b.getAuthToken(account, dVar.d, dVar.c, true, (android.accounts.AccountManagerCallback<android.os.Bundle>) org.chromium.net.HttpNegotiateAuthenticator.this.new b(dVar), new android.os.Handler(org.chromium.base.ThreadUtils.j()));
                }
            } catch (android.accounts.AuthenticatorException | android.accounts.OperationCanceledException | java.io.IOException e) {
                f50.C0909l0.Y(org.chromium.net.HttpNegotiateAuthenticator.c, "ERR_UNEXPECTED: Error while attempting to retrieve accounts.", e);
                org.chromium.net.E.b().a(this.a.a, -9, null);
            }
        }
    }

    @i.n0
    public class b implements android.accounts.AccountManagerCallback<android.os.Bundle> {
        public final org.chromium.net.HttpNegotiateAuthenticator.d a;

        public class a extends android.content.BroadcastReceiver {
            public final /* synthetic */ android.content.Context a;

            public a(final android.content.Context val$appContext) {
                this.a = val$appContext;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(android.content.Context context, android.content.Intent intent) {
                this.a.unregisterReceiver(this);
                android.accounts.AccountManager accountManager = org.chromium.net.HttpNegotiateAuthenticator.b.this.a.b;
                android.accounts.Account account = org.chromium.net.HttpNegotiateAuthenticator.b.this.a.e;
                java.lang.String str = org.chromium.net.HttpNegotiateAuthenticator.b.this.a.d;
                android.os.Bundle bundle = org.chromium.net.HttpNegotiateAuthenticator.b.this.a.c;
                org.chromium.net.HttpNegotiateAuthenticator.b bVar = org.chromium.net.HttpNegotiateAuthenticator.b.this;
                accountManager.getAuthToken(account, str, bundle, true, (android.accounts.AccountManagerCallback<android.os.Bundle>) org.chromium.net.HttpNegotiateAuthenticator.this.new b(bVar.a), (android.os.Handler) null);
            }
        }

        public b(org.chromium.net.HttpNegotiateAuthenticator.d requestData) {
            this.a = requestData;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(android.accounts.AccountManagerFuture<android.os.Bundle> future) throws android.accounts.OperationCanceledException, java.io.IOException, android.accounts.AuthenticatorException {
            try {
                android.os.Bundle result = future.getResult();
                if (!result.containsKey("intent")) {
                    org.chromium.net.HttpNegotiateAuthenticator.this.c(result, this.a);
                } else {
                    android.content.Context contextF = f50.C0869I.f();
                    f50.C0869I.s(contextF, new org.chromium.net.HttpNegotiateAuthenticator.b.a(contextF), new android.content.IntentFilter("android.accounts.LOGIN_ACCOUNTS_CHANGED"));
                }
            } catch (android.accounts.AuthenticatorException | android.accounts.OperationCanceledException | java.io.IOException e) {
                f50.C0909l0.Y(org.chromium.net.HttpNegotiateAuthenticator.c, "ERR_UNEXPECTED: Error while attempting to obtain a token.", e);
                org.chromium.net.E.b().a(this.a.a, -9, null);
            }
        }
    }

    public interface c {
        void a(long nativeJavaNegotiateResultWrapper, int status, java.lang.String authToken);
    }

    public static class d {
        public final long a;
        public final android.accounts.AccountManager b;
        public final android.os.Bundle c;
        public final java.lang.String d;
        public android.accounts.Account e;

        public d(long nativeResultObject, android.accounts.AccountManager accountManager, android.os.Bundle options, java.lang.String authTokenType) {
            this.a = nativeResultObject;
            this.b = accountManager;
            this.c = options;
            this.d = authTokenType;
        }
    }

    public HttpNegotiateAuthenticator(java.lang.String accountType) {
        this.b = accountType;
    }

    @internal.org.jni_zero.CalledByNative
    @i.n0
    public static org.chromium.net.HttpNegotiateAuthenticator create(java.lang.String accountType) {
        return new org.chromium.net.HttpNegotiateAuthenticator(accountType);
    }

    @i.n0
    public boolean b(android.content.Context context, java.lang.String permission, boolean onlyPreM) {
        return (onlyPreM || context.checkPermission(permission, android.os.Process.myPid(), android.os.Process.myUid()) == 0) ? false : true;
    }

    public final void c(android.os.Bundle result, org.chromium.net.HttpNegotiateAuthenticator.d requestData) {
        this.a = result.getBundle(org.chromium.net.F.b);
        int i = -9;
        switch (result.getInt(org.chromium.net.F.d, 1)) {
            case 0:
                i = 0;
                break;
            case 2:
                i = -3;
                break;
            case 3:
                i = org.chromium.net.M.A6;
                break;
            case 4:
                i = org.chromium.net.M.g6;
                break;
            case 5:
                i = org.chromium.net.M.w6;
                break;
            case 6:
                i = org.chromium.net.M.x6;
                break;
            case 7:
                i = org.chromium.net.M.z6;
                break;
            case 8:
                i = org.chromium.net.M.C6;
                break;
            case 9:
                i = org.chromium.net.M.o6;
                break;
        }
        org.chromium.net.E.b().a(requestData.a, i, result.getString("authtoken"));
    }

    public final void d(android.content.Context ctx, android.app.Activity activity, org.chromium.net.HttpNegotiateAuthenticator.d requestData, java.lang.String[] features) {
        if (!b(ctx, "android.permission.GET_ACCOUNTS", false)) {
            requestData.b.getAuthTokenByFeatures(this.b, requestData.d, features, activity, null, requestData.c, new org.chromium.net.HttpNegotiateAuthenticator.b(requestData), new android.os.Handler(org.chromium.base.ThreadUtils.j()));
        } else {
            f50.C0909l0.c(c, "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: %s permission not granted. Aborting authentication", "android.permission.GET_ACCOUNTS");
            org.chromium.net.E.b().a(requestData.a, org.chromium.net.M.B6, null);
        }
    }

    public final void e(android.content.Context ctx, org.chromium.net.HttpNegotiateAuthenticator.d requestData, java.lang.String[] features) {
        if (!b(ctx, "android.permission.GET_ACCOUNTS", true)) {
            requestData.b.getAccountsByTypeAndFeatures(this.b, features, new org.chromium.net.HttpNegotiateAuthenticator.a(requestData), new android.os.Handler(org.chromium.base.ThreadUtils.j()));
        } else {
            f50.C0909l0.b(c, "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: GET_ACCOUNTS permission not granted. Aborting authentication.");
            org.chromium.net.E.b().a(requestData.a, org.chromium.net.M.B6, null);
        }
    }

    @internal.org.jni_zero.CalledByNative
    @i.n0
    public void getNextAuthToken(final long nativeResultObject, final java.lang.String principal, java.lang.String authToken, boolean canDelegate) {
        android.content.Context contextF = f50.C0869I.f();
        java.lang.String[] strArr = {org.chromium.net.F.e};
        android.os.Bundle bundle = new android.os.Bundle();
        if (authToken != null) {
            bundle.putString(org.chromium.net.F.a, authToken);
        }
        android.os.Bundle bundle2 = this.a;
        if (bundle2 != null) {
            bundle.putBundle(org.chromium.net.F.b, bundle2);
        }
        bundle.putBoolean(org.chromium.net.F.c, canDelegate);
        org.chromium.net.HttpNegotiateAuthenticator.d dVar = new org.chromium.net.HttpNegotiateAuthenticator.d(nativeResultObject, android.accounts.AccountManager.get(contextF), bundle, org.chromium.net.F.f + principal);
        android.app.Activity activityL = org.chromium.base.ApplicationStatus.l();
        if (activityL == null) {
            e(contextF, dVar, strArr);
        } else {
            d(contextF, activityL, dVar, strArr);
        }
    }
}
