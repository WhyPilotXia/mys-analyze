package com.mihoyo.platform.account.sdk.report;

@android.annotation.SuppressLint({"StaticFieldLeak"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PersistenceWorker {
    private static final int PERSISTENCE = 1;
    private static android.os.Handler sHandler;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.report.PersistenceWorker INSTANCE = new com.mihoyo.platform.account.sdk.report.PersistenceWorker();
    private static int persistenceLimitation = 500;
    private static int deprecatedPercentage = 10;

    public static final class MsgObject {

        @D60.l
        private java.lang.String detail;

        public MsgObject(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "detail");
            this.detail = str;
        }

        @D60.l
        public final java.lang.String getDetail() {
            return this.detail;
        }

        public final void setDetail(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "<set-?>");
            this.detail = str;
        }
    }

    private PersistenceWorker() {
    }

    private final void initReportThread() {
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("porte-persistence-thread");
        handlerThread.start();
        sHandler = new android.os.Handler(handlerThread.getLooper()) { // from class: com.mihoyo.platform.account.sdk.report.PersistenceWorker.initReportThread.1
            @Override // android.os.Handler
            public void handleMessage(@D60.l android.os.Message message) throws android.database.SQLException {
                kotlin.jvm.internal.K.p(message, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                java.lang.Object obj = message.obj;
                kotlin.jvm.internal.K.n(obj, "null cannot be cast to non-null type com.mihoyo.platform.account.sdk.report.PersistenceWorker.MsgObject");
                com.mihoyo.platform.account.sdk.report.PersistenceWorker.MsgObject msgObject = (com.mihoyo.platform.account.sdk.report.PersistenceWorker.MsgObject) obj;
                if (message.what == 1) {
                    com.mihoyo.platform.account.sdk.report.PersistenceWorker.INSTANCE.persistenceRecord(msgObject.getDetail());
                }
            }
        };
    }

    private final android.os.Message obtainMessage(int i, java.lang.Object obj) {
        android.os.Message messageObtain = android.os.Message.obtain();
        messageObtain.what = i;
        messageObtain.obj = obj;
        kotlin.jvm.internal.K.o(messageObtain, "message");
        return messageObtain;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persistenceRecord(java.lang.String str) throws android.database.SQLException {
        com.mihoyo.platform.account.sdk.report.db.ReportEventDao reportEventDao = com.mihoyo.platform.account.sdk.report.db.ReportEventDao.INSTANCE;
        int iCount = reportEventDao.count();
        if (iCount > persistenceLimitation) {
            reportEventDao.deleteOldestEvents((iCount * deprecatedPercentage) / 100);
        }
        reportEventDao.insert(str);
    }

    public final void init() {
        initReportThread();
    }

    public final void recordEvent(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "event");
        try {
            java.lang.String strEncrypt = com.mihoyo.platform.account.sdk.utils.CryptoUtils.INSTANCE.encrypt(str);
            if (strEncrypt == null) {
                return;
            }
            android.os.Message messageObtainMessage = obtainMessage(1, new com.mihoyo.platform.account.sdk.report.PersistenceWorker.MsgObject(strEncrypt));
            android.os.Handler handler = sHandler;
            if (handler == null) {
                kotlin.jvm.internal.K.S("sHandler");
                handler = null;
            }
            handler.sendMessage(messageObtainMessage);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
    }
}
