package com.mihoyo.platform.h5log.sdk;

@kotlin.jvm.internal.r0({"SMAP\nH5LogReport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H5LogReport.kt\ncom/mihoyo/platform/h5log/sdk/H5LogReport\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,383:1\n1855#2,2:384\n1855#2,2:386\n1855#2,2:388\n*S KotlinDebug\n*F\n+ 1 H5LogReport.kt\ncom/mihoyo/platform/h5log/sdk/H5LogReport\n*L\n183#1:384,2\n267#1:386,2\n289#1:388,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class H5LogReport implements com.mihoyo.platform.h5log.sdk.IH5LogReportModule {
    private static final int BATCH_NUM_LIMIT = 20;

    @D60.l
    public static final com.mihoyo.platform.h5log.sdk.H5LogReport.Companion Companion = new com.mihoyo.platform.h5log.sdk.H5LogReport.Companion(null);

    @D60.l
    private static final java.lang.String H5LOG_DB_IS_UPDATE = "h5log_db_is_update";
    private static final long TIME_INTERVAL = 10000;
    private static final long TIME_OUT = 15;
    private static final int WHAT_REPORT = 2;
    private static final int WHAT_SAVE = 1;

    @D60.l
    private static final java.util.Map<java.lang.String, com.mihoyo.platform.h5log.sdk.H5LogReport> instanceMap;

    @D60.l
    private static final java.lang.String launchTraceId;

    @D60.l
    private final java.lang.String TAG;
    private android.content.Context applicationContext;

    @D60.m
    private com.mihoyo.platform.h5log.sdk.BaseParams baseParams;
    private com.mihoyo.platform.h5log.sdk.ReportConfig config;

    @D60.l
    private final java.lang.String dbName;
    private com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils;
    private boolean isStart;

    @D60.m
    private android.os.Handler kibanaHandler;

    @D60.m
    private okhttp3.OkHttpClient okHttpClient;
    private com.mihoyo.platform.h5log.sdk.H5logHost reportHost;

    @D60.l
    private final java.lang.String spName;

    @D60.l
    private final java.lang.String threadName;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final com.mihoyo.platform.h5log.sdk.H5LogReport getInstance(@D60.l java.lang.String str) {
            com.mihoyo.platform.h5log.sdk.H5LogReport h5LogReport;
            kotlin.jvm.internal.K.p(str, "alias");
            com.mihoyo.platform.h5log.sdk.H5LogReport h5LogReport2 = (com.mihoyo.platform.h5log.sdk.H5LogReport) com.mihoyo.platform.h5log.sdk.H5LogReport.instanceMap.get(str);
            if (h5LogReport2 != null) {
                return h5LogReport2;
            }
            synchronized (this) {
                h5LogReport = (com.mihoyo.platform.h5log.sdk.H5LogReport) com.mihoyo.platform.h5log.sdk.H5LogReport.instanceMap.get(str);
                if (h5LogReport == null) {
                    h5LogReport = new com.mihoyo.platform.h5log.sdk.H5LogReport(str);
                    com.mihoyo.platform.h5log.sdk.H5LogReport.instanceMap.put(str, h5LogReport);
                }
            }
            return h5LogReport;
        }

        private Companion() {
        }
    }

    static {
        java.lang.String string = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.K.o(string, "randomUUID().toString()");
        launchTraceId = string;
        instanceMap = new java.util.LinkedHashMap();
    }

    public H5LogReport(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "alias");
        this.TAG = "H5LogReport";
        this.spName = "h5log_sp_" + str;
        this.dbName = "h5log_db_" + str;
        this.threadName = "h5log_thread_" + str;
    }

    private final void checkAesSecret(android.content.Context context) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntityEncrypt;
        if (com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getBoolean(context, this.spName, H5LOG_DB_IS_UPDATE)) {
            com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils = this.dbUtils;
            com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils2 = null;
            if (dbUtils == null) {
                kotlin.jvm.internal.K.S("dbUtils");
                dbUtils = null;
            }
            java.util.List listFindAll = dbUtils.findAll(com.mihoyo.platform.h5log.sdk.KibanaEntity.class);
            kotlin.jvm.internal.K.o(listFindAll, "dbUtils.findAll(KibanaEntity::class.java)");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            if (!listFindAll.isEmpty()) {
                java.util.Iterator it = listFindAll.iterator();
                while (it.hasNext()) {
                    com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntity = (com.mihoyo.platform.h5log.sdk.KibanaEntity) it.next();
                    if (!kibanaEntity.isAes() && (kibanaEntityEncrypt = encrypt(context, kibanaEntity)) != null) {
                        arrayList.add(kibanaEntityEncrypt);
                        it.remove();
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils3 = this.dbUtils;
                if (dbUtils3 == null) {
                    kotlin.jvm.internal.K.S("dbUtils");
                } else {
                    dbUtils2 = dbUtils3;
                }
                dbUtils2.saveOrUpdateAll(arrayList);
            }
            com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.saveBoolean(context, this.spName, H5LOG_DB_IS_UPDATE, false);
        }
    }

    private final com.mihoyo.platform.h5log.sdk.KibanaEntity decrypt(android.content.Context context, com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntity) {
        try {
            kibanaEntity.setAes(true);
            return (com.mihoyo.platform.h5log.sdk.KibanaEntity) com.mihoyo.platform.utilities.ClassFieldAESUtils.decrypt(context, kibanaEntity);
        } catch (java.lang.Exception e) {
            android.util.Log.w(this.TAG, Ky.q.i(e));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void delete(java.util.List<com.mihoyo.platform.h5log.sdk.KibanaEntity> list) {
        synchronized (this) {
            try {
                if (list != null) {
                    try {
                        for (com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntity : list) {
                            com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils = this.dbUtils;
                            java.lang.Integer numValueOf = null;
                            if (dbUtils == null) {
                                kotlin.jvm.internal.K.S("dbUtils");
                                dbUtils = null;
                            }
                            if (kibanaEntity != null) {
                                numValueOf = java.lang.Integer.valueOf(kibanaEntity.getId());
                            }
                            dbUtils.deleteById(com.mihoyo.platform.h5log.sdk.KibanaEntity.class, numValueOf);
                        }
                        Ky.N0 n0 = Ky.N0.a;
                    } catch (com.mihoyo.platform.h5log.sdk.db.DbException e) {
                        android.util.Log.w(this.TAG, Ky.q.i(e));
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private final com.mihoyo.platform.h5log.sdk.KibanaEntity encrypt(android.content.Context context, com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntity) {
        try {
            kibanaEntity.setAes(true);
            return (com.mihoyo.platform.h5log.sdk.KibanaEntity) com.mihoyo.platform.utilities.ClassFieldAESUtils.encrypt(context, kibanaEntity);
        } catch (java.lang.Exception e) {
            android.util.Log.w(this.TAG, Ky.q.i(e));
            return null;
        }
    }

    private final boolean hasData() {
        boolean z;
        synchronized (this) {
            z = false;
            try {
                try {
                    com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils = this.dbUtils;
                    if (dbUtils == null) {
                        kotlin.jvm.internal.K.S("dbUtils");
                        dbUtils = null;
                    }
                    if (dbUtils.count(com.mihoyo.platform.h5log.sdk.KibanaEntity.class) != 0) {
                        z = true;
                    }
                } catch (com.mihoyo.platform.h5log.sdk.db.DbException e) {
                    android.util.Log.w(this.TAG, Ky.q.i(e));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return z;
    }

    private final void initMessageHandler() {
        android.os.HandlerThread handlerThread = new android.os.HandlerThread(this.threadName);
        handlerThread.start();
        this.kibanaHandler = new android.os.Handler(handlerThread.getLooper(), new android.os.Handler.Callback() { // from class: com.mihoyo.platform.h5log.sdk.b
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(android.os.Message message) {
                return com.mihoyo.platform.h5log.sdk.H5LogReport.initMessageHandler$lambda$1(this.a, message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initMessageHandler$lambda$1(com.mihoyo.platform.h5log.sdk.H5LogReport h5LogReport, android.os.Message message) {
        kotlin.jvm.internal.K.p(h5LogReport, "this$0");
        kotlin.jvm.internal.K.p(message, "it");
        int i = message.what;
        if (i == 1) {
            java.lang.Object obj = message.obj;
            if (obj instanceof com.mihoyo.platform.h5log.sdk.KibanaEntity) {
                try {
                    kotlin.jvm.internal.K.n(obj, "null cannot be cast to non-null type com.mihoyo.platform.h5log.sdk.KibanaEntity");
                    h5LogReport.saveData((com.mihoyo.platform.h5log.sdk.KibanaEntity) obj);
                } catch (java.lang.Exception e) {
                    android.util.Log.w(h5LogReport.TAG, Ky.q.i(e));
                }
            }
        } else if (i == 2) {
            try {
                if (h5LogReport.hasData()) {
                    h5LogReport.uploadData();
                }
            } catch (java.lang.Exception e2) {
                android.util.Log.w(h5LogReport.TAG, Ky.q.i(e2));
            }
            android.os.Handler handler = h5LogReport.kibanaHandler;
            if (handler != null) {
                handler.sendMessageDelayed(android.os.Message.obtain(handler, 2, null), TIME_INTERVAL);
            }
        }
        return true;
    }

    private final java.util.List<com.mihoyo.platform.h5log.sdk.KibanaEntity> queryNewestData() {
        java.util.ArrayList arrayList;
        synchronized (this) {
            try {
                try {
                    com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils = this.dbUtils;
                    if (dbUtils == null) {
                        kotlin.jvm.internal.K.S("dbUtils");
                        dbUtils = null;
                    }
                    java.util.List<com.mihoyo.platform.h5log.sdk.KibanaEntity> listFindAll = dbUtils.findAll(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(com.mihoyo.platform.h5log.sdk.KibanaEntity.class).orderBy("id", true).limit(20));
                    kotlin.jvm.internal.K.o(listFindAll, "dbUtils.findAll(\n       …_LIMIT)\n                )");
                    arrayList = new java.util.ArrayList();
                    for (com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntity : listFindAll) {
                        android.content.Context context = this.applicationContext;
                        if (context == null) {
                            kotlin.jvm.internal.K.S("applicationContext");
                            context = null;
                        }
                        com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntityDecrypt = decrypt(context, kibanaEntity);
                        if (kibanaEntityDecrypt == null) {
                            com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils2 = this.dbUtils;
                            if (dbUtils2 == null) {
                                kotlin.jvm.internal.K.S("dbUtils");
                                dbUtils2 = null;
                            }
                            dbUtils2.delete(kibanaEntity);
                        } else {
                            arrayList.add(kibanaEntityDecrypt);
                        }
                    }
                } catch (com.mihoyo.platform.h5log.sdk.db.DbException e) {
                    android.util.Log.w(this.TAG, Ky.q.i(e));
                    return null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    private final void saveData(com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntity) {
        android.content.Context context = this.applicationContext;
        com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils = null;
        if (context == null) {
            kotlin.jvm.internal.K.S("applicationContext");
            context = null;
        }
        com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntityEncrypt = encrypt(context, kibanaEntity);
        if (kibanaEntityEncrypt == null) {
            return;
        }
        synchronized (this) {
            try {
                try {
                    com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils2 = this.dbUtils;
                    if (dbUtils2 == null) {
                        kotlin.jvm.internal.K.S("dbUtils");
                        dbUtils2 = null;
                    }
                    if (dbUtils2.count(com.mihoyo.platform.h5log.sdk.KibanaEntity.class) >= 1000) {
                        com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils3 = this.dbUtils;
                        if (dbUtils3 == null) {
                            kotlin.jvm.internal.K.S("dbUtils");
                            dbUtils3 = null;
                        }
                        java.util.List<?> listFindAll = dbUtils3.findAll(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(com.mihoyo.platform.h5log.sdk.KibanaEntity.class).orderBy("id", true).limit(300));
                        com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils4 = this.dbUtils;
                        if (dbUtils4 == null) {
                            kotlin.jvm.internal.K.S("dbUtils");
                            dbUtils4 = null;
                        }
                        dbUtils4.deleteAll(listFindAll);
                    }
                    com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils5 = this.dbUtils;
                    if (dbUtils5 == null) {
                        kotlin.jvm.internal.K.S("dbUtils");
                    } else {
                        dbUtils = dbUtils5;
                    }
                    dbUtils.saveOrUpdate(kibanaEntityEncrypt);
                    Ky.N0 n0 = Ky.N0.a;
                } catch (com.mihoyo.platform.h5log.sdk.db.DbException e) {
                    android.util.Log.w(this.TAG, Ky.q.i(e));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(com.mihoyo.platform.h5log.sdk.H5LogReport h5LogReport, com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, int i, int i2) {
        kotlin.jvm.internal.K.p(h5LogReport, "this$0");
        if (i != i2) {
            kotlin.jvm.internal.K.o(dbUtils, "dbUtils");
            h5LogReport.updateTable(dbUtils, com.mihoyo.platform.h5log.sdk.KibanaEntity.class);
        }
    }

    private final void startReport() {
        if (this.isStart) {
            return;
        }
        this.isStart = true;
        android.os.Message.obtain(this.kibanaHandler, 2, null).sendToTarget();
    }

    private final void updateTable(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, java.lang.Class<?> cls) {
        try {
            if (dbUtils.tableIsExist(cls)) {
                com.mihoyo.platform.utilities.PreferenceUtils preferenceUtils = com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE;
                android.content.Context context = this.applicationContext;
                if (context == null) {
                    kotlin.jvm.internal.K.S("applicationContext");
                    context = null;
                }
                preferenceUtils.saveBoolean(context, this.spName, H5LOG_DB_IS_UPDATE, true);
                java.util.HashMap map = new java.util.HashMap();
                android.database.Cursor cursorExecQuery = dbUtils.execQuery("select * from plat_h5log_table");
                int columnCount = cursorExecQuery.getColumnCount();
                for (int i = 0; i < columnCount; i++) {
                    java.lang.String columnName = cursorExecQuery.getColumnName(i);
                    kotlin.jvm.internal.K.o(columnName, "cursor.getColumnName(i)");
                    map.put(columnName, cursorExecQuery.getColumnName(i));
                }
                cursorExecQuery.close();
                java.util.Map<java.lang.String, java.lang.Integer> col = com.mihoyo.platform.h5log.sdk.KibanaEntity.Companion.getCol();
                for (java.lang.String str : col.keySet()) {
                    if (!map.containsKey(str)) {
                        map.put(str, str);
                        java.lang.Integer num = col.get(str);
                        if (num != null && 1 == num.intValue()) {
                            dbUtils.execNonQuery("alter table plat_h5log_table add " + str + " TEXT ");
                        } else {
                            java.lang.Integer num2 = col.get(str);
                            if (num2 == null || num2.intValue() != 0) {
                                java.lang.Integer num3 = col.get(str);
                                if (num3 == null || 2 != num3.intValue()) {
                                    java.lang.Integer num4 = col.get(str);
                                    if (num4 != null && 3 == num4.intValue()) {
                                    }
                                }
                            }
                            dbUtils.execNonQuery("alter table plat_h5log_table add " + str + " INTEGER ");
                        }
                    }
                }
            }
        } catch (com.mihoyo.platform.h5log.sdk.db.DbException e) {
            e.printStackTrace();
        }
    }

    private final void uploadData() {
        Q10.e eVarNewCall;
        java.util.List<com.mihoyo.platform.h5log.sdk.KibanaEntity> listA1;
        java.lang.String data;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        final java.util.List<com.mihoyo.platform.h5log.sdk.KibanaEntity> listQueryNewestData = queryNewestData();
        com.mihoyo.platform.h5log.sdk.H5logHost h5logHost = null;
        if (listQueryNewestData != null && (listA1 = Ny.N.a1(listQueryNewestData)) != null) {
            for (com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntity : listA1) {
                if (kibanaEntity != null && (data = kibanaEntity.getData()) != null) {
                    try {
                        java.util.Map maps = com.mihoyo.platform.utilities.JsonHelper.INSTANCE.toMaps(data);
                        if (maps == null) {
                            android.util.Log.w(this.TAG, "single data is null");
                        } else {
                            com.mihoyo.platform.h5log.sdk.BaseParams baseParams = this.baseParams;
                            arrayList.add(Ny.o0.n0(maps, Ky.r0.a("device_fp", baseParams != null ? baseParams.getDeviceFp() : null)));
                        }
                    } catch (org.json.JSONException e) {
                        android.util.Log.w(this.TAG, "report find single data error" + e.getMessage());
                    }
                }
            }
        }
        java.util.HashMap mapM = Ny.o0.M(new Ky.V[]{Ky.r0.a("data", arrayList)});
        com.mihoyo.platform.utilities.JsonHelper jsonHelper = com.mihoyo.platform.utilities.JsonHelper.INSTANCE;
        Q10.F fH = Q10.F.Companion.h(jsonHelper.toJSONString(Ny.o0.M(new Ky.V[]{Ky.r0.a("data", com.mihoyo.platform.utilities.RC4Utils.encrypt(jsonHelper.toJSONString(mapM)))})), Q10.z.i.d("application/json; charset=utf-8"));
        Q10.E.a aVar = new Q10.E.a();
        com.mihoyo.platform.h5log.sdk.H5logHost h5logHost2 = this.reportHost;
        if (h5logHost2 == null) {
            kotlin.jvm.internal.K.S("reportHost");
        } else {
            h5logHost = h5logHost2;
        }
        Q10.E eB = aVar.C(h5logHost.getUrl()).a("Content-Type", "application/json").a("Accept", "application/json").r(fH).b();
        okhttp3.OkHttpClient okHttpClient = this.okHttpClient;
        if (okHttpClient == null || (eVarNewCall = okHttpClient.newCall(eB)) == null) {
            return;
        }
        eVarNewCall.enqueue(new Q10.f() { // from class: com.mihoyo.platform.h5log.sdk.H5LogReport.uploadData.2
            public void onFailure(@D60.l Q10.e eVar, @D60.l java.io.IOException iOException) {
                kotlin.jvm.internal.K.p(eVar, "call");
                kotlin.jvm.internal.K.p(iOException, "e");
                android.util.Log.w(com.mihoyo.platform.h5log.sdk.H5LogReport.this.TAG, Ky.q.i(iOException));
            }

            public void onResponse(@D60.l Q10.e eVar, @D60.l Q10.G g) {
                kotlin.jvm.internal.K.p(eVar, "call");
                kotlin.jvm.internal.K.p(g, "response");
                if (g.R() == 200) {
                    com.mihoyo.platform.h5log.sdk.H5LogReport.this.delete(listQueryNewestData);
                    return;
                }
                android.util.Log.w(com.mihoyo.platform.h5log.sdk.H5LogReport.this.TAG, "h5log upload response err: " + g.R() + ' ' + g.v0());
            }
        });
    }

    @Override // com.mihoyo.platform.h5log.sdk.IH5LogReportModule
    public void alarm(int i, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        kotlin.jvm.internal.K.p(str, "tkMessage");
        java.util.Map<java.lang.String, ? extends java.lang.Object> mapJ0 = Ny.o0.j0(new Ky.V[]{Ky.r0.a("tk_code", java.lang.Integer.valueOf(i)), Ky.r0.a("tk_message", str)});
        if (map != null && !map.isEmpty()) {
            mapJ0.putAll(map);
        }
        report(str2, str3, mapJ0);
    }

    @Override // com.mihoyo.platform.h5log.sdk.IReportModule
    public void report(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        java.util.Map<java.lang.String, ? extends java.lang.Object> linkedHashMap;
        try {
            com.mihoyo.platform.h5log.sdk.KibanaEntity kibanaEntity = new com.mihoyo.platform.h5log.sdk.KibanaEntity();
            if (map == null || (linkedHashMap = Ny.o0.J0(map)) == null) {
                linkedHashMap = new java.util.LinkedHashMap<>();
            }
            linkedHashMap.put("launch_trace_id", launchTraceId);
            linkedHashMap.put("module", str);
            linkedHashMap.put("function", str2);
            kibanaEntity.setData(new com.mihoyo.platform.h5log.sdk.SingleDataEntity(this.baseParams).toJson(linkedHashMap));
            android.os.Handler handler = this.kibanaHandler;
            if (handler != null) {
                handler.sendMessage(android.os.Message.obtain(handler, 1, kibanaEntity));
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mihoyo.platform.h5log.sdk.IH5LogReportModule
    public void setDeviceFp(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "deviceFp");
        com.mihoyo.platform.h5log.sdk.BaseParams baseParams = this.baseParams;
        if (baseParams == null) {
            return;
        }
        baseParams.setDeviceFp(str);
    }

    @Override // com.mihoyo.platform.h5log.sdk.IH5LogReportModule
    public void setUp(@D60.l android.content.Context context, @D60.l com.mihoyo.platform.h5log.sdk.ReportConfig reportConfig, @D60.l com.mihoyo.platform.h5log.sdk.BaseParams baseParams) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(reportConfig, "config");
        kotlin.jvm.internal.K.p(baseParams, ht.c.e);
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.applicationContext = applicationContext;
        this.config = reportConfig;
        this.baseParams = baseParams;
        com.combosdk.support.base.utils.CryptoUtils.init(applicationContext);
        this.reportHost = new com.mihoyo.platform.h5log.sdk.H5logHost(reportConfig.getEnv(), reportConfig.getTopic());
        com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtilsCreate = com.mihoyo.platform.h5log.sdk.db.DbUtils.create(context, this.dbName, 2, new com.mihoyo.platform.h5log.sdk.db.DbUtils.DbUpgradeListener() { // from class: com.mihoyo.platform.h5log.sdk.a
            @Override // com.mihoyo.platform.h5log.sdk.db.DbUtils.DbUpgradeListener
            public final void onUpgrade(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, int i, int i2) {
                com.mihoyo.platform.h5log.sdk.H5LogReport.setUp$lambda$0(this.a, dbUtils, i, i2);
            }
        });
        kotlin.jvm.internal.K.o(dbUtilsCreate, "create(context, dbName, …)\n            }\n        }");
        this.dbUtils = dbUtilsCreate;
        checkAesSecret(context);
        okhttp3.OkHttpClient.a aVar = new okhttp3.OkHttpClient.a();
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
        this.okHttpClient = bn.f.a(aVar.k(TIME_OUT, timeUnit).j0(TIME_OUT, timeUnit).R0(TIME_OUT, timeUnit).m(new Q10.k(5, 20L, timeUnit)));
        initMessageHandler();
        startReport();
    }
}
