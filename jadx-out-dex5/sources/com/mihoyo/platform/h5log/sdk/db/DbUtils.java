package com.mihoyo.platform.h5log.sdk.db;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DbUtils {
    public static final java.lang.String DB_TABLE_NAME = "plat_h5log_table";
    public static final int DB_VERSION = 2;
    private static final java.lang.String TAG = "DbUtils";
    private static java.util.HashMap<java.lang.String, com.mihoyo.platform.h5log.sdk.db.DbUtils> daoMap = new java.util.HashMap<>();
    private com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig daoConfig;
    private android.database.sqlite.SQLiteDatabase database;
    private boolean debug = false;
    private boolean allowTransaction = false;
    private java.util.concurrent.locks.Lock writeLock = new java.util.concurrent.locks.ReentrantLock();
    private volatile boolean writeLocked = false;
    private final com.mihoyo.platform.h5log.sdk.db.DbUtils.FindTempCache findTempCache = new com.mihoyo.platform.h5log.sdk.db.DbUtils.FindTempCache();

    public static class DaoConfig {
        private android.content.Context context;
        private java.lang.String dbDir;
        private com.mihoyo.platform.h5log.sdk.db.DbUtils.DbUpgradeListener dbUpgradeListener;
        private java.lang.String dbName = "xUtils.db";
        private int dbVersion = 1;

        public DaoConfig(android.content.Context context) {
            if (context.getApplicationContext() != null) {
                this.context = context.getApplicationContext();
            } else {
                this.context = context;
            }
        }

        public android.content.Context getContext() {
            return this.context;
        }

        public java.lang.String getDbDir() {
            return this.dbDir;
        }

        public java.lang.String getDbName() {
            return this.dbName;
        }

        public com.mihoyo.platform.h5log.sdk.db.DbUtils.DbUpgradeListener getDbUpgradeListener() {
            return this.dbUpgradeListener;
        }

        public int getDbVersion() {
            return this.dbVersion;
        }

        public void setDbDir(java.lang.String str) {
            this.dbDir = str;
        }

        public void setDbName(java.lang.String str) {
            if (android.text.TextUtils.isEmpty(str)) {
                return;
            }
            this.dbName = str;
        }

        public void setDbUpgradeListener(com.mihoyo.platform.h5log.sdk.db.DbUtils.DbUpgradeListener dbUpgradeListener) {
            this.dbUpgradeListener = dbUpgradeListener;
        }

        public void setDbVersion(int i) {
            this.dbVersion = i;
        }
    }

    public interface DbUpgradeListener {
        void onUpgrade(com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils, int i, int i2);
    }

    public class FindTempCache {
        private final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> cache;
        private long seq;

        public java.lang.Object get(java.lang.String str) {
            return this.cache.get(str);
        }

        public void put(java.lang.String str, java.lang.Object obj) {
            if (str == null || obj == null) {
                return;
            }
            this.cache.put(str, obj);
        }

        public void setSeq(long j) {
            if (this.seq != j) {
                this.cache.clear();
                this.seq = j;
            }
        }

        private FindTempCache() {
            this.cache = new java.util.concurrent.ConcurrentHashMap<>();
            this.seq = 0L;
        }
    }

    private DbUtils(com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig daoConfig) {
        if (daoConfig == null) {
            throw new java.lang.IllegalArgumentException("daoConfig may not be null");
        }
        this.database = createDatabase(daoConfig);
        this.daoConfig = daoConfig;
    }

    private void beginTransaction() {
        if (this.allowTransaction) {
            this.database.beginTransaction();
        } else {
            this.writeLock.lock();
            this.writeLocked = true;
        }
    }

    public static com.mihoyo.platform.h5log.sdk.db.DbUtils create(android.content.Context context) {
        return getInstance(new com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig(context));
    }

    private android.database.sqlite.SQLiteDatabase createDatabase(com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig daoConfig) {
        java.lang.String dbDir = daoConfig.getDbDir();
        if (android.text.TextUtils.isEmpty(dbDir)) {
            return daoConfig.getContext().openOrCreateDatabase(daoConfig.getDbName(), 0, null);
        }
        java.io.File file = new java.io.File(dbDir);
        if (file.exists() || file.mkdirs()) {
            return android.database.sqlite.SQLiteDatabase.openOrCreateDatabase(new java.io.File(dbDir, daoConfig.getDbName()), (android.database.sqlite.SQLiteDatabase.CursorFactory) null);
        }
        return null;
    }

    private void debugSql(java.lang.String str) {
        if (this.debug) {
            android.util.Log.d(TAG, str);
        }
    }

    private void endTransaction() {
        if (this.allowTransaction) {
            this.database.endTransaction();
        }
        if (this.writeLocked) {
            this.writeLock.unlock();
            this.writeLocked = false;
        }
    }

    private static synchronized com.mihoyo.platform.h5log.sdk.db.DbUtils getInstance(com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig daoConfig) {
        com.mihoyo.platform.h5log.sdk.db.DbUtils dbUtils;
        try {
            dbUtils = daoMap.get(daoConfig.getDbName());
            if (dbUtils == null) {
                dbUtils = new com.mihoyo.platform.h5log.sdk.db.DbUtils(daoConfig);
                daoMap.put(daoConfig.getDbName(), dbUtils);
            } else {
                dbUtils.daoConfig = daoConfig;
            }
            android.database.sqlite.SQLiteDatabase sQLiteDatabase = dbUtils.database;
            int version = sQLiteDatabase.getVersion();
            int dbVersion = daoConfig.getDbVersion();
            if (version != dbVersion) {
                if (version != 0) {
                    com.mihoyo.platform.h5log.sdk.db.DbUtils.DbUpgradeListener dbUpgradeListener = daoConfig.getDbUpgradeListener();
                    if (dbUpgradeListener != null) {
                        dbUpgradeListener.onUpgrade(dbUtils, version, dbVersion);
                    } else {
                        try {
                            dbUtils.dropDb();
                        } catch (com.mihoyo.platform.h5log.sdk.db.DbException e) {
                            android.util.Log.e(TAG, e.getMessage());
                        }
                    }
                }
                sQLiteDatabase.setVersion(dbVersion);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return dbUtils;
    }

    private long getLastAutoIncrementId(java.lang.String str) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        android.database.Cursor cursorExecQuery = execQuery("SELECT seq FROM sqlite_sequence WHERE name='" + str + "'");
        if (cursorExecQuery != null) {
            try {
                j = cursorExecQuery.moveToNext() ? cursorExecQuery.getLong(0) : -1L;
            } finally {
            }
        }
        return j;
    }

    private boolean saveBindingIdWithoutTransaction(java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.db.table.Table table = com.mihoyo.platform.h5log.sdk.db.table.Table.get(this, obj.getClass());
        com.mihoyo.platform.h5log.sdk.db.table.Id id = table.id;
        if (!id.isAutoIncrement()) {
            execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildInsertSqlInfo(this, obj));
            return true;
        }
        execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildInsertSqlInfo(this, obj));
        long lastAutoIncrementId = getLastAutoIncrementId(table.tableName);
        if (lastAutoIncrementId == -1) {
            return false;
        }
        id.setAutoIncrementId(obj, lastAutoIncrementId);
        return true;
    }

    private void saveOrUpdateWithoutTransaction(java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.db.table.Id id = com.mihoyo.platform.h5log.sdk.db.table.Table.get(this, obj.getClass()).id;
        if (!id.isAutoIncrement()) {
            execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildReplaceSqlInfo(this, obj));
        } else if (id.getColumnValue(obj) != null) {
            execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildUpdateSqlInfo(this, obj, new java.lang.String[0]));
        } else {
            saveBindingIdWithoutTransaction(obj);
        }
    }

    private void setTransactionSuccessful() {
        if (this.allowTransaction) {
            this.database.setTransactionSuccessful();
        }
    }

    public void close() {
        java.lang.String dbName = this.daoConfig.getDbName();
        if (daoMap.containsKey(dbName)) {
            daoMap.remove(dbName);
            this.database.close();
        }
    }

    public com.mihoyo.platform.h5log.sdk.db.DbUtils configAllowTransaction(boolean z) {
        this.allowTransaction = z;
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.DbUtils configDebug(boolean z) {
        this.debug = z;
        return this;
    }

    public long count(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector selector) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        java.lang.Class<?> entityType = selector.getEntityType();
        if (!tableIsExist(entityType)) {
            return 0L;
        }
        return findDbModelFirst(selector.select("count(" + com.mihoyo.platform.h5log.sdk.db.table.Table.get(this, entityType).id.getColumnName() + ") as count")).getLong("count");
    }

    public void createTableIfNotExist(java.lang.Class<?> cls) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (tableIsExist(cls)) {
            return;
        }
        execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildCreateTableSqlInfo(this, cls));
        java.lang.String execAfterTableCreated = com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getExecAfterTableCreated(cls);
        if (android.text.TextUtils.isEmpty(execAfterTableCreated)) {
            return;
        }
        execNonQuery(execAfterTableCreated);
    }

    public void delete(java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (tableIsExist(obj.getClass())) {
            try {
                beginTransaction();
                execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildDeleteSqlInfo(this, obj));
                setTransactionSuccessful();
            } finally {
                endTransaction();
            }
        }
    }

    public void deleteAll(java.util.List<?> list) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (list == null || list.size() == 0 || !tableIsExist(list.get(0).getClass())) {
            return;
        }
        try {
            beginTransaction();
            java.util.Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildDeleteSqlInfo(this, it.next()));
            }
            setTransactionSuccessful();
            endTransaction();
        } catch (java.lang.Throwable th) {
            endTransaction();
            throw th;
        }
    }

    public void deleteById(java.lang.Class<?> cls, java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (tableIsExist(cls)) {
            try {
                beginTransaction();
                execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildDeleteSqlInfo(this, cls, obj));
                setTransactionSuccessful();
            } finally {
                endTransaction();
            }
        }
    }

    public void dropDb() throws com.mihoyo.platform.h5log.sdk.db.DbException {
        android.database.Cursor cursorExecQuery = execQuery("SELECT name FROM sqlite_master WHERE type='table' AND name<>'sqlite_sequence'");
        if (cursorExecQuery != null) {
            while (cursorExecQuery.moveToNext()) {
                try {
                    try {
                        java.lang.String string = cursorExecQuery.getString(0);
                        execNonQuery("DROP TABLE " + string);
                        com.mihoyo.platform.h5log.sdk.db.table.Table.remove(this, string);
                    } catch (java.lang.Throwable th) {
                        android.util.Log.e(TAG, th.getMessage());
                    }
                } catch (java.lang.Throwable th2) {
                    try {
                        throw new com.mihoyo.platform.h5log.sdk.db.DbException(th2);
                    } finally {
                        com.mihoyo.platform.h5log.sdk.db.IOUtils.closeQuietly(cursorExecQuery);
                    }
                }
            }
        }
    }

    public void dropTable(java.lang.Class<?> cls) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (tableIsExist(cls)) {
            execNonQuery("DROP TABLE " + com.mihoyo.platform.h5log.sdk.db.table.TableUtils.getTableName(cls));
            com.mihoyo.platform.h5log.sdk.db.table.Table.remove(this, cls);
        }
    }

    public void execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo sqlInfo) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        debugSql(sqlInfo.getSql());
        try {
            if (sqlInfo.getBindArgs() != null) {
                this.database.execSQL(sqlInfo.getSql(), sqlInfo.getBindArgsAsArray());
            } else {
                this.database.execSQL(sqlInfo.getSql());
            }
        } catch (java.lang.Throwable th) {
            throw new com.mihoyo.platform.h5log.sdk.db.DbException(th);
        }
    }

    public android.database.Cursor execQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo sqlInfo) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        debugSql(sqlInfo.getSql());
        try {
            return this.database.rawQuery(sqlInfo.getSql(), sqlInfo.getBindArgsAsStrArray());
        } catch (java.lang.Throwable th) {
            throw new com.mihoyo.platform.h5log.sdk.db.DbException(th);
        }
    }

    public <T> java.util.List<T> findAll(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector selector) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (!tableIsExist(selector.getEntityType())) {
            return null;
        }
        java.lang.String string = selector.toString();
        long seq = com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.FindCacheSequence.getSeq();
        this.findTempCache.setSeq(seq);
        java.lang.Object obj = this.findTempCache.get(string);
        if (obj != null) {
            return (java.util.List) obj;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        android.database.Cursor cursorExecQuery = execQuery(string);
        if (cursorExecQuery != null) {
            while (cursorExecQuery.moveToNext()) {
                try {
                    arrayList.add(com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.getEntity(this, cursorExecQuery, selector.getEntityType(), seq));
                } finally {
                }
            }
            this.findTempCache.put(string, arrayList);
        }
        return arrayList;
    }

    public <T> T findById(java.lang.Class<T> cls, java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (!tableIsExist(cls)) {
            return null;
        }
        java.lang.String string = com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(cls).where(com.mihoyo.platform.h5log.sdk.db.table.Table.get(this, cls).id.getColumnName(), "=", obj).limit(1).toString();
        long seq = com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.FindCacheSequence.getSeq();
        this.findTempCache.setSeq(seq);
        T t = (T) this.findTempCache.get(string);
        if (t != null) {
            return t;
        }
        android.database.Cursor cursorExecQuery = execQuery(string);
        if (cursorExecQuery != null) {
            try {
                if (cursorExecQuery.moveToNext()) {
                    T t2 = (T) com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.getEntity(this, cursorExecQuery, cls, seq);
                    this.findTempCache.put(string, t2);
                    return t2;
                }
            } finally {
            }
        }
        return null;
    }

    public java.util.List<com.mihoyo.platform.h5log.sdk.db.table.DbModel> findDbModelAll(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo sqlInfo) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        android.database.Cursor cursorExecQuery = execQuery(sqlInfo);
        if (cursorExecQuery != null) {
            while (cursorExecQuery.moveToNext()) {
                try {
                    arrayList.add(com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.getDbModel(cursorExecQuery));
                } finally {
                }
            }
        }
        return arrayList;
    }

    public com.mihoyo.platform.h5log.sdk.db.table.DbModel findDbModelFirst(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfo sqlInfo) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        android.database.Cursor cursorExecQuery = execQuery(sqlInfo);
        if (cursorExecQuery == null) {
            return null;
        }
        try {
            if (cursorExecQuery.moveToNext()) {
                return com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.getDbModel(cursorExecQuery);
            }
            return null;
        } finally {
        }
    }

    public <T> T findFirst(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector selector) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (!tableIsExist(selector.getEntityType())) {
            return null;
        }
        java.lang.String string = selector.limit(1).toString();
        long seq = com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.FindCacheSequence.getSeq();
        this.findTempCache.setSeq(seq);
        T t = (T) this.findTempCache.get(string);
        if (t != null) {
            return t;
        }
        android.database.Cursor cursorExecQuery = execQuery(string);
        if (cursorExecQuery != null) {
            try {
                if (cursorExecQuery.moveToNext()) {
                    T t2 = (T) com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.getEntity(this, cursorExecQuery, selector.getEntityType(), seq);
                    this.findTempCache.put(string, t2);
                    return t2;
                }
            } finally {
            }
        }
        return null;
    }

    public com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig getDaoConfig() {
        return this.daoConfig;
    }

    public android.database.sqlite.SQLiteDatabase getDatabase() {
        return this.database;
    }

    public void replace(java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        try {
            beginTransaction();
            createTableIfNotExist(obj.getClass());
            execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildReplaceSqlInfo(this, obj));
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public void replaceAll(java.util.List<?> list) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            beginTransaction();
            createTableIfNotExist(list.get(0).getClass());
            java.util.Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildReplaceSqlInfo(this, it.next()));
            }
            setTransactionSuccessful();
            endTransaction();
        } catch (java.lang.Throwable th) {
            endTransaction();
            throw th;
        }
    }

    public void save(java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        try {
            beginTransaction();
            createTableIfNotExist(obj.getClass());
            execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildInsertSqlInfo(this, obj));
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public void saveAll(java.util.List<?> list) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            beginTransaction();
            createTableIfNotExist(list.get(0).getClass());
            java.util.Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildInsertSqlInfo(this, it.next()));
            }
            setTransactionSuccessful();
            endTransaction();
        } catch (java.lang.Throwable th) {
            endTransaction();
            throw th;
        }
    }

    public boolean saveBindingId(java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        try {
            beginTransaction();
            createTableIfNotExist(obj.getClass());
            boolean zSaveBindingIdWithoutTransaction = saveBindingIdWithoutTransaction(obj);
            setTransactionSuccessful();
            return zSaveBindingIdWithoutTransaction;
        } finally {
            endTransaction();
        }
    }

    public void saveBindingIdAll(java.util.List<?> list) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            beginTransaction();
            createTableIfNotExist(list.get(0).getClass());
            java.util.Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                if (!saveBindingIdWithoutTransaction(it.next())) {
                    throw new com.mihoyo.platform.h5log.sdk.db.DbException("saveBindingId error, transaction will not commit!");
                }
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public void saveOrUpdate(java.lang.Object obj) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        try {
            beginTransaction();
            createTableIfNotExist(obj.getClass());
            saveOrUpdateWithoutTransaction(obj);
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public void saveOrUpdateAll(java.util.List<?> list) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            beginTransaction();
            createTableIfNotExist(list.get(0).getClass());
            java.util.Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                saveOrUpdateWithoutTransaction(it.next());
            }
            setTransactionSuccessful();
            endTransaction();
        } catch (java.lang.Throwable th) {
            endTransaction();
            throw th;
        }
    }

    public boolean tableIsExist(java.lang.Class<?> cls) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        com.mihoyo.platform.h5log.sdk.db.table.Table table = com.mihoyo.platform.h5log.sdk.db.table.Table.get(this, cls);
        if (table.isCheckedDatabase()) {
            return true;
        }
        android.database.Cursor cursorExecQuery = execQuery("SELECT COUNT(*) AS c FROM sqlite_master WHERE type='table' AND name='" + table.tableName + "'");
        if (cursorExecQuery != null) {
            try {
                if (cursorExecQuery.moveToNext() && cursorExecQuery.getInt(0) > 0) {
                    table.setCheckedDatabase(true);
                    return true;
                }
            } finally {
            }
        }
        return false;
    }

    public void update(java.lang.Object obj, java.lang.String... strArr) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (tableIsExist(obj.getClass())) {
            try {
                beginTransaction();
                execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildUpdateSqlInfo(this, obj, strArr));
                setTransactionSuccessful();
            } finally {
                endTransaction();
            }
        }
    }

    public void updateAll(java.util.List<?> list, java.lang.String... strArr) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (list == null || list.size() == 0 || !tableIsExist(list.get(0).getClass())) {
            return;
        }
        try {
            beginTransaction();
            java.util.Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildUpdateSqlInfo(this, it.next(), strArr));
            }
            setTransactionSuccessful();
            endTransaction();
        } catch (java.lang.Throwable th) {
            endTransaction();
            throw th;
        }
    }

    public static com.mihoyo.platform.h5log.sdk.db.DbUtils create(android.content.Context context, java.lang.String str) {
        com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig daoConfig = new com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig(context);
        daoConfig.setDbName(str);
        return getInstance(daoConfig);
    }

    public android.database.Cursor execQuery(java.lang.String str) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        debugSql(str);
        try {
            return this.database.rawQuery(str, null);
        } catch (java.lang.Throwable th) {
            throw new com.mihoyo.platform.h5log.sdk.db.DbException(th);
        }
    }

    public static com.mihoyo.platform.h5log.sdk.db.DbUtils create(android.content.Context context, java.lang.String str, java.lang.String str2) {
        com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig daoConfig = new com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig(context);
        daoConfig.setDbDir(str);
        daoConfig.setDbName(str2);
        return getInstance(daoConfig);
    }

    public long count(java.lang.Class<?> cls) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        return count(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(cls));
    }

    public void execNonQuery(java.lang.String str) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        debugSql(str);
        try {
            this.database.execSQL(str);
        } catch (java.lang.Throwable th) {
            throw new com.mihoyo.platform.h5log.sdk.db.DbException(th);
        }
    }

    public void delete(java.lang.Class<?> cls, com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (tableIsExist(cls)) {
            try {
                beginTransaction();
                execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildDeleteSqlInfo(this, cls, whereBuilder));
                setTransactionSuccessful();
            } finally {
                endTransaction();
            }
        }
    }

    public void update(java.lang.Object obj, com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder, java.lang.String... strArr) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (tableIsExist(obj.getClass())) {
            try {
                beginTransaction();
                execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildUpdateSqlInfo(this, obj, whereBuilder, strArr));
                setTransactionSuccessful();
            } finally {
                endTransaction();
            }
        }
    }

    public java.util.List<com.mihoyo.platform.h5log.sdk.db.table.DbModel> findDbModelAll(com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector dbModelSelector) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (!tableIsExist(dbModelSelector.getEntityType())) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        android.database.Cursor cursorExecQuery = execQuery(dbModelSelector.toString());
        if (cursorExecQuery != null) {
            while (cursorExecQuery.moveToNext()) {
                try {
                    arrayList.add(com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.getDbModel(cursorExecQuery));
                } finally {
                }
            }
        }
        return arrayList;
    }

    public com.mihoyo.platform.h5log.sdk.db.table.DbModel findDbModelFirst(com.mihoyo.platform.h5log.sdk.db.sqlite.DbModelSelector dbModelSelector) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        android.database.Cursor cursorExecQuery;
        if (!tableIsExist(dbModelSelector.getEntityType()) || (cursorExecQuery = execQuery(dbModelSelector.limit(1).toString())) == null) {
            return null;
        }
        try {
            if (cursorExecQuery.moveToNext()) {
                return com.mihoyo.platform.h5log.sdk.db.sqlite.CursorUtils.getDbModel(cursorExecQuery);
            }
            return null;
        } finally {
        }
    }

    public static com.mihoyo.platform.h5log.sdk.db.DbUtils create(android.content.Context context, java.lang.String str, int i, com.mihoyo.platform.h5log.sdk.db.DbUtils.DbUpgradeListener dbUpgradeListener) {
        com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig daoConfig = new com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig(context);
        daoConfig.setDbName(str);
        daoConfig.setDbVersion(i);
        daoConfig.setDbUpgradeListener(dbUpgradeListener);
        return getInstance(daoConfig);
    }

    public void deleteAll(java.lang.Class<?> cls) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        delete(cls, null);
    }

    public void updateAll(java.util.List<?> list, com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder, java.lang.String... strArr) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        if (list == null || list.size() == 0 || !tableIsExist(list.get(0).getClass())) {
            return;
        }
        try {
            beginTransaction();
            java.util.Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                execNonQuery(com.mihoyo.platform.h5log.sdk.db.sqlite.SqlInfoBuilder.buildUpdateSqlInfo(this, it.next(), whereBuilder, strArr));
            }
            setTransactionSuccessful();
            endTransaction();
        } catch (java.lang.Throwable th) {
            endTransaction();
            throw th;
        }
    }

    public <T> T findFirst(java.lang.Class<T> cls) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        return (T) findFirst(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(cls));
    }

    public static com.mihoyo.platform.h5log.sdk.db.DbUtils create(android.content.Context context, java.lang.String str, java.lang.String str2, int i, com.mihoyo.platform.h5log.sdk.db.DbUtils.DbUpgradeListener dbUpgradeListener) {
        com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig daoConfig = new com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig(context);
        daoConfig.setDbDir(str);
        daoConfig.setDbName(str2);
        daoConfig.setDbVersion(i);
        daoConfig.setDbUpgradeListener(dbUpgradeListener);
        return getInstance(daoConfig);
    }

    public <T> java.util.List<T> findAll(java.lang.Class<T> cls) throws com.mihoyo.platform.h5log.sdk.db.DbException {
        return findAll(com.mihoyo.platform.h5log.sdk.db.sqlite.Selector.from(cls));
    }

    public static com.mihoyo.platform.h5log.sdk.db.DbUtils create(com.mihoyo.platform.h5log.sdk.db.DbUtils.DaoConfig daoConfig) {
        return getInstance(daoConfig);
    }
}
