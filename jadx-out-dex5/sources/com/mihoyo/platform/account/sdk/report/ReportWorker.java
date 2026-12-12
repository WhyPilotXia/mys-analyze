package com.mihoyo.platform.account.sdk.report;

@kotlin.jvm.internal.r0({"SMAP\nReportWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportWorker.kt\ncom/mihoyo/platform/account/sdk/report/ReportWorker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1549#2:191\n1620#2,3:192\n*S KotlinDebug\n*F\n+ 1 ReportWorker.kt\ncom/mihoyo/platform/account/sdk/report/ReportWorker\n*L\n61#1:191\n61#1:192,3\n*E\n"})
@android.annotation.SuppressLint({"StaticFieldLeak"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ReportWorker {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.report.ReportWorker INSTANCE = new com.mihoyo.platform.account.sdk.report.ReportWorker();
    private static final int REPORT = 20;

    @D60.l
    private static final java.lang.String SECRET_KEY = "mihoyo2020hk4e";
    private static boolean isUpLoading;

    @D60.l
    private static final android.os.Handler sHandler;

    /* renamed from: com.mihoyo.platform.account.sdk.report.ReportWorker$reportInternal$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06521 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Object, Ky.N0> {
        final /* synthetic */ int $reportCounts;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06521(int i) {
            super(1);
            this.$reportCounts = i;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws android.database.SQLException {
            m38invoke(obj);
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m38invoke(@D60.l java.lang.Object obj) throws android.database.SQLException {
            kotlin.jvm.internal.K.p(obj, "it");
            java.lang.String string = obj.toString();
            if (android.text.TextUtils.isEmpty(string)) {
                com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("data upload post failed!");
                return;
            }
            try {
                if (new org.json.JSONObject(string).getInt(Mt.a.e) == 0) {
                    com.mihoyo.platform.account.sdk.report.ReportWorker reportWorker = com.mihoyo.platform.account.sdk.report.ReportWorker.INSTANCE;
                    com.mihoyo.platform.account.sdk.report.ReportWorker.isUpLoading = false;
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("trace report succeed[" + this.$reportCounts + ']');
                    reportWorker.reportSucceed(this.$reportCounts);
                } else {
                    com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("data upload ret data err! " + string);
                }
            } catch (org.json.JSONException e) {
                com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning("data upload ret data err! " + e.getMessage());
            }
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.report.ReportWorker$reportInternal$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        public static final com.mihoyo.platform.account.sdk.report.ReportWorker.AnonymousClass2 INSTANCE = new com.mihoyo.platform.account.sdk.report.ReportWorker.AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((java.lang.Throwable) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l java.lang.Throwable th) {
            kotlin.jvm.internal.K.p(th, "it");
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.i("data upload err! " + th.getMessage());
        }
    }

    static {
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("porte-report-thread");
        handlerThread.start();
        sHandler = new android.os.Handler(handlerThread.getLooper()) { // from class: com.mihoyo.platform.account.sdk.report.ReportWorker.1
            @Override // android.os.Handler
            public void handleMessage(@D60.l android.os.Message message) throws android.database.SQLException {
                kotlin.jvm.internal.K.p(message, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                if (message.what == 20) {
                    com.mihoyo.platform.account.sdk.report.ReportWorker.INSTANCE.report();
                }
            }
        };
    }

    private ReportWorker() {
    }

    private final java.lang.String byte2hex(byte[] bArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i = 0; bArr != null && i < bArr.length; i++) {
            java.lang.String hexString = java.lang.Integer.toHexString(bArr[i] & v60.C1740a.b);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.K.o(string, "hs.toString()");
        java.lang.String lowerCase = string.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.K.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void report() throws android.database.SQLException {
        int size = 0;
        try {
            java.util.ArrayList<java.lang.String> arrayListQueryCountEvents = com.mihoyo.platform.account.sdk.report.db.ReportEventDao.INSTANCE.queryCountEvents(20);
            if (arrayListQueryCountEvents.isEmpty()) {
                return;
            }
            size = arrayListQueryCountEvents.size();
            java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(arrayListQueryCountEvents, 10));
            java.util.Iterator<T> it = arrayListQueryCountEvents.iterator();
            while (it.hasNext()) {
                com.mihoyo.platform.account.sdk.report.ReportEntity reportEntity = (com.mihoyo.platform.account.sdk.report.ReportEntity) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.decrypt((java.lang.String) it.next()), com.mihoyo.platform.account.sdk.report.ReportEntity.class);
                if (reportEntity != null && reportEntity.getUploadContent() != null) {
                    com.mihoyo.platform.account.sdk.report.UploadContent uploadContent = reportEntity.getUploadContent();
                    kotlin.jvm.internal.K.n(uploadContent, "null cannot be cast to non-null type com.mihoyo.platform.account.sdk.report.UploadContent");
                    com.mihoyo.platform.account.sdk.report.DeviceInfo deviceInfo = uploadContent.getDeviceInfo();
                    if (deviceInfo != null) {
                        deviceInfo.setDeviceId(com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getDeviceID());
                    }
                    com.mihoyo.platform.account.sdk.report.DeviceInfo deviceInfo2 = uploadContent.getDeviceInfo();
                    if (deviceInfo2 != null) {
                        deviceInfo2.setSourceDeviceId(com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getSourceDeviceID());
                    }
                    com.mihoyo.platform.account.sdk.report.DeviceInfo deviceInfo3 = uploadContent.getDeviceInfo();
                    if (deviceInfo3 != null) {
                        deviceInfo3.setDeviceFp(com.mihoyo.platform.account.sdk.risk.RiskManager.INSTANCE.getDeviceFp());
                    }
                }
                arrayList.add(reportEntity);
            }
            reportInternal(arrayList);
            scheduleNext();
        } catch (java.security.GeneralSecurityException e) {
            if (size > 0) {
                com.mihoyo.platform.account.sdk.report.db.ReportEventDao.INSTANCE.deleteOldestEvents(size);
            }
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        } catch (java.lang.Exception e2) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(e2.getMessage());
        }
    }

    private final void reportInternal(java.util.List<com.mihoyo.platform.account.sdk.report.ReportEntity> list) throws java.security.NoSuchAlgorithmException {
        int size = list.size();
        java.lang.String jSONString = com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toJSONString(Ny.S.v2(list));
        java.util.Map<java.lang.String, java.lang.String> mapJ0 = Ny.o0.j0(new Ky.V[]{Ky.r0.a("cms-signature", "hmac-sha1"), Ky.r0.a("CONTENT-TYPE", "application/json; charset=utf-8"), Ky.r0.a("CONTENT-MD5", com.mihoyo.platform.utilities.CryptoExtendKt.md5(jSONString)), Ky.r0.a("DATE", java.lang.String.valueOf(java.lang.System.currentTimeMillis() / 1000))});
        mapJ0.put("Authorization", sha1("POST\n" + mapJ0.get("CONTENT-MD5") + '\n' + mapJ0.get("CONTENT-TYPE") + '\n' + mapJ0.get("DATE") + '\n' + mapJ0.get("cms-signature"), SECRET_KEY));
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils porteLogUtils = com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("trace report start[");
        sb.append(size);
        sb.append(']');
        porteLogUtils.i(sb.toString());
        com.mihoyo.platform.account.sdk.report.ReportApiService reportApiService = (com.mihoyo.platform.account.sdk.report.ReportApiService) com.mihoyo.platform.account.sdk.network.HttpUtils.create$default(com.mihoyo.platform.account.sdk.network.HttpUtils.INSTANCE, com.mihoyo.platform.account.sdk.report.ReportApiService.class, com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getDataUploadUrl$passport_sdk_release(), 0, 4, null);
        if (reportApiService == null) {
            return;
        }
        isUpLoading = true;
        com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe(com.mihoyo.platform.account.sdk.network.RxExtendKt.dispatchDefault(reportApiService.postMsg(mapJ0, com.mihoyo.platform.account.sdk.network.RequestUtils.INSTANCE.createBody(jSONString))), new com.mihoyo.platform.account.sdk.report.ReportWorker.C06521(size), com.mihoyo.platform.account.sdk.report.ReportWorker.AnonymousClass2.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportSucceed(int i) throws android.database.SQLException {
        com.mihoyo.platform.account.sdk.report.db.ReportEventDao.INSTANCE.deleteOldestEvents(i);
    }

    private final void scheduleNext() {
        if (isUpLoading) {
            return;
        }
        android.os.Message messageObtain = android.os.Message.obtain();
        messageObtain.what = 20;
        sHandler.sendMessageDelayed(messageObtain, 6000L);
    }

    private final java.lang.String sha1(java.lang.String str, java.lang.String str2) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.d("sha1 :\n" + str + "\n key :" + str2);
        try {
            java.nio.charset.Charset charset = JA.g.b;
            byte[] bytes = str2.getBytes(charset);
            kotlin.jvm.internal.K.o(bytes, "this as java.lang.String).getBytes(charset)");
            javax.crypto.spec.SecretKeySpec secretKeySpec = new javax.crypto.spec.SecretKeySpec(bytes, org.eclipse.jgit.transport.C1328f.j);
            javax.crypto.Mac mac = javax.crypto.Mac.getInstance(org.eclipse.jgit.transport.C1328f.j);
            mac.init(secretKeySpec);
            byte[] bytes2 = str.getBytes(charset);
            kotlin.jvm.internal.K.o(bytes2, "this as java.lang.String).getBytes(charset)");
            return byte2hex(mac.doFinal(bytes2));
        } catch (java.security.InvalidKeyException e) {
            e.printStackTrace();
            return "";
        } catch (java.security.NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public final void init() {
    }

    public final void start() {
        if (sHandler.hasMessages(20)) {
            return;
        }
        scheduleNext();
    }
}
