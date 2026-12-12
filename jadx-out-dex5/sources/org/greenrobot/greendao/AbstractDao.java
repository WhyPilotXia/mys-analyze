package org.greenrobot.greendao;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractDao<T, K> {
    protected final org.greenrobot.greendao.internal.DaoConfig config;
    protected final org.greenrobot.greendao.database.Database db;
    protected final org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope;
    protected final org.greenrobot.greendao.identityscope.IdentityScopeLong<T> identityScopeLong;
    protected final boolean isStandardSQLite;
    protected final int pkOrdinal;
    private volatile org.greenrobot.greendao.rx.RxDao<T, K> rxDao;
    private volatile org.greenrobot.greendao.rx.RxDao<T, K> rxDaoPlain;
    protected final org.greenrobot.greendao.AbstractDaoSession session;
    protected final org.greenrobot.greendao.internal.TableStatements statements;

    public AbstractDao(org.greenrobot.greendao.internal.DaoConfig daoConfig) {
        this(daoConfig, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteByKeyInsideSynchronized(K k, org.greenrobot.greendao.database.DatabaseStatement databaseStatement) {
        if (k instanceof java.lang.Long) {
            databaseStatement.bindLong(1, ((java.lang.Long) k).longValue());
        } else {
            if (k == 0) {
                throw new org.greenrobot.greendao.DaoException("Cannot delete entity, key is null");
            }
            databaseStatement.bindString(1, k.toString());
        }
        databaseStatement.execute();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:12:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x0038, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:26:0x0053), top: B:51:0x0021, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063 A[Catch: all -> 0x001c, TryCatch #2 {, blocks: (B:4:0x000f, B:6:0x0013, B:32:0x005f, B:34:0x0063, B:35:0x0066, B:28:0x0057, B:30:0x005b, B:31:0x005e, B:12:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x0038, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:26:0x0053), top: B:53:0x000f, outer: #0, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void deleteInTxInternal(java.lang.Iterable<T> iterable, java.lang.Iterable<K> iterable2) {
        java.util.ArrayList arrayList;
        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope;
        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope2;
        assertSinglePk();
        org.greenrobot.greendao.database.DatabaseStatement deleteStatement = this.statements.getDeleteStatement();
        this.db.beginTransaction();
        try {
            synchronized (deleteStatement) {
                org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope3 = this.identityScope;
                if (identityScope3 != null) {
                    identityScope3.lock();
                    arrayList = new java.util.ArrayList();
                } else {
                    arrayList = null;
                }
                if (iterable != null) {
                    try {
                        java.util.Iterator<T> it = iterable.iterator();
                        while (it.hasNext()) {
                            K keyVerified = getKeyVerified(it.next());
                            deleteByKeyInsideSynchronized(keyVerified, deleteStatement);
                            if (arrayList != null) {
                                arrayList.add(keyVerified);
                            }
                        }
                        if (iterable2 != null) {
                            for (K k : iterable2) {
                                deleteByKeyInsideSynchronized(k, deleteStatement);
                                if (arrayList != null) {
                                    arrayList.add(k);
                                }
                            }
                        }
                        identityScope = this.identityScope;
                        if (identityScope != null) {
                            identityScope.unlock();
                        }
                    } catch (java.lang.Throwable th) {
                        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope4 = this.identityScope;
                        if (identityScope4 != null) {
                            identityScope4.unlock();
                        }
                        throw th;
                    }
                } else {
                    if (iterable2 != null) {
                    }
                    identityScope = this.identityScope;
                    if (identityScope != null) {
                    }
                }
            }
            this.db.setTransactionSuccessful();
            if (arrayList != null && (identityScope2 = this.identityScope) != null) {
                identityScope2.remove((java.lang.Iterable) arrayList);
            }
        } finally {
            this.db.endTransaction();
        }
    }

    private long executeInsert(T t, org.greenrobot.greendao.database.DatabaseStatement databaseStatement, boolean z) {
        long jInsertInsideTx;
        if (this.db.isDbLockedByCurrentThread()) {
            jInsertInsideTx = insertInsideTx(t, databaseStatement);
        } else {
            this.db.beginTransaction();
            try {
                jInsertInsideTx = insertInsideTx(t, databaseStatement);
                this.db.setTransactionSuccessful();
            } finally {
                this.db.endTransaction();
            }
        }
        if (z) {
            updateKeyAfterInsertAndAttach(t, jInsertInsideTx, true);
        }
        return jInsertInsideTx;
    }

    private void executeInsertInTx(org.greenrobot.greendao.database.DatabaseStatement databaseStatement, java.lang.Iterable<T> iterable, boolean z) {
        this.db.beginTransaction();
        try {
            synchronized (databaseStatement) {
                org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope = this.identityScope;
                if (identityScope != null) {
                    identityScope.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        android.database.sqlite.SQLiteStatement sQLiteStatement = (android.database.sqlite.SQLiteStatement) databaseStatement.getRawStatement();
                        for (T t : iterable) {
                            bindValues(sQLiteStatement, (android.database.sqlite.SQLiteStatement) t);
                            if (z) {
                                updateKeyAfterInsertAndAttach(t, sQLiteStatement.executeInsert(), false);
                            } else {
                                sQLiteStatement.execute();
                            }
                        }
                    } else {
                        for (T t2 : iterable) {
                            bindValues(databaseStatement, (org.greenrobot.greendao.database.DatabaseStatement) t2);
                            if (z) {
                                updateKeyAfterInsertAndAttach(t2, databaseStatement.executeInsert(), false);
                            } else {
                                databaseStatement.execute();
                            }
                        }
                    }
                    org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope2 = this.identityScope;
                    if (identityScope2 != null) {
                        identityScope2.unlock();
                    }
                } catch (java.lang.Throwable th) {
                    org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope3 = this.identityScope;
                    if (identityScope3 != null) {
                        identityScope3.unlock();
                    }
                    throw th;
                }
            }
            this.db.setTransactionSuccessful();
        } finally {
            this.db.endTransaction();
        }
    }

    private long insertInsideTx(T t, org.greenrobot.greendao.database.DatabaseStatement databaseStatement) {
        synchronized (databaseStatement) {
            try {
                if (!this.isStandardSQLite) {
                    bindValues(databaseStatement, (org.greenrobot.greendao.database.DatabaseStatement) t);
                    return databaseStatement.executeInsert();
                }
                android.database.sqlite.SQLiteStatement sQLiteStatement = (android.database.sqlite.SQLiteStatement) databaseStatement.getRawStatement();
                bindValues(sQLiteStatement, (android.database.sqlite.SQLiteStatement) t);
                return sQLiteStatement.executeInsert();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private void loadAllUnlockOnWindowBounds(android.database.Cursor cursor, android.database.CursorWindow cursorWindow, java.util.List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i = 0;
        while (true) {
            list.add(loadCurrent(cursor, 0, false));
            if (i + 1 >= startPosition) {
                android.database.CursorWindow cursorWindowMoveToNextUnlocked = moveToNextUnlocked(cursor);
                if (cursorWindowMoveToNextUnlocked == null) {
                    return;
                } else {
                    startPosition = cursorWindowMoveToNextUnlocked.getStartPosition() + cursorWindowMoveToNextUnlocked.getNumRows();
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i += 2;
        }
    }

    private android.database.CursorWindow moveToNextUnlocked(android.database.Cursor cursor) {
        this.identityScope.unlock();
        try {
            if (cursor.moveToNext()) {
                return ((android.database.CrossProcessCursor) cursor).getWindow();
            }
            this.identityScope.lock();
            return null;
        } finally {
            this.identityScope.lock();
        }
    }

    public void assertSinglePk() {
        if (this.config.pkColumns.length == 1) {
            return;
        }
        throw new org.greenrobot.greendao.DaoException(this + " (" + this.config.tablename + ") does not have a single-column primary key");
    }

    public void attachEntity(T t) {
    }

    public abstract void bindValues(android.database.sqlite.SQLiteStatement sQLiteStatement, T t);

    public abstract void bindValues(org.greenrobot.greendao.database.DatabaseStatement databaseStatement, T t);

    public long count() {
        return this.statements.getCountStatement().simpleQueryForLong();
    }

    public void delete(T t) {
        assertSinglePk();
        deleteByKey(getKeyVerified(t));
    }

    public void deleteAll() throws android.database.SQLException {
        this.db.execSQL("DELETE FROM '" + this.config.tablename + "'");
        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope != null) {
            identityScope.clear();
        }
    }

    public void deleteByKey(K k) {
        assertSinglePk();
        org.greenrobot.greendao.database.DatabaseStatement deleteStatement = this.statements.getDeleteStatement();
        if (this.db.isDbLockedByCurrentThread()) {
            synchronized (deleteStatement) {
                deleteByKeyInsideSynchronized(k, deleteStatement);
            }
        } else {
            this.db.beginTransaction();
            try {
                synchronized (deleteStatement) {
                    deleteByKeyInsideSynchronized(k, deleteStatement);
                }
                this.db.setTransactionSuccessful();
            } finally {
                this.db.endTransaction();
            }
        }
        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope != null) {
            identityScope.remove((org.greenrobot.greendao.identityscope.IdentityScope<K, T>) k);
        }
    }

    public void deleteByKeyInTx(java.lang.Iterable<K> iterable) {
        deleteInTxInternal(null, iterable);
    }

    public void deleteInTx(java.lang.Iterable<T> iterable) {
        deleteInTxInternal(iterable, null);
    }

    public boolean detach(T t) {
        if (this.identityScope == null) {
            return false;
        }
        return this.identityScope.detach(getKeyVerified(t), t);
    }

    public void detachAll() {
        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope != null) {
            identityScope.clear();
        }
    }

    public java.lang.String[] getAllColumns() {
        return this.config.allColumns;
    }

    public org.greenrobot.greendao.database.Database getDatabase() {
        return this.db;
    }

    public abstract K getKey(T t);

    public K getKeyVerified(T t) {
        K key = getKey(t);
        if (key != null) {
            return key;
        }
        if (t == null) {
            throw new java.lang.NullPointerException("Entity may not be null");
        }
        throw new org.greenrobot.greendao.DaoException("Entity has no key");
    }

    public java.lang.String[] getNonPkColumns() {
        return this.config.nonPkColumns;
    }

    public java.lang.String[] getPkColumns() {
        return this.config.pkColumns;
    }

    public org.greenrobot.greendao.Property getPkProperty() {
        return this.config.pkProperty;
    }

    public org.greenrobot.greendao.Property[] getProperties() {
        return this.config.properties;
    }

    public org.greenrobot.greendao.AbstractDaoSession getSession() {
        return this.session;
    }

    public org.greenrobot.greendao.internal.TableStatements getStatements() {
        return this.config.statements;
    }

    public java.lang.String getTablename() {
        return this.config.tablename;
    }

    public abstract boolean hasKey(T t);

    public long insert(T t) {
        return executeInsert(t, this.statements.getInsertStatement(), true);
    }

    public void insertInTx(java.lang.Iterable<T> iterable) {
        insertInTx(iterable, isEntityUpdateable());
    }

    public long insertOrReplace(T t) {
        return executeInsert(t, this.statements.getInsertOrReplaceStatement(), true);
    }

    public void insertOrReplaceInTx(java.lang.Iterable<T> iterable, boolean z) {
        executeInsertInTx(this.statements.getInsertOrReplaceStatement(), iterable, z);
    }

    public long insertWithoutSettingPk(T t) {
        return executeInsert(t, this.statements.getInsertOrReplaceStatement(), false);
    }

    public abstract boolean isEntityUpdateable();

    public T load(K k) {
        T t;
        assertSinglePk();
        if (k == null) {
            return null;
        }
        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope = this.identityScope;
        return (identityScope == null || (t = identityScope.get(k)) == null) ? loadUniqueAndCloseCursor(this.db.rawQuery(this.statements.getSelectByKey(), new java.lang.String[]{k.toString()})) : t;
    }

    public java.util.List<T> loadAll() {
        return loadAllAndCloseCursor(this.db.rawQuery(this.statements.getSelectAll(), null));
    }

    public java.util.List<T> loadAllAndCloseCursor(android.database.Cursor cursor) {
        try {
            return loadAllFromCursor(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.util.List<T> loadAllFromCursor(android.database.Cursor cursor) {
        android.database.CursorWindow window;
        boolean z;
        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope;
        int count = cursor.getCount();
        if (count == 0) {
            return new java.util.ArrayList();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(count);
        if (cursor instanceof android.database.CrossProcessCursor) {
            window = ((android.database.CrossProcessCursor) cursor).getWindow();
            if (window != null) {
                if (window.getNumRows() == count) {
                    cursor = new org.greenrobot.greendao.internal.FastCursor(window);
                    z = true;
                } else {
                    org.greenrobot.greendao.DaoLog.d("Window vs. result size: " + window.getNumRows() + K50.c.r + count);
                }
            }
            if (cursor.moveToFirst()) {
                org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope2 = this.identityScope;
                if (identityScope2 != null) {
                    identityScope2.lock();
                    this.identityScope.reserveRoom(count);
                }
                if (z || window == null) {
                    do {
                        arrayList.add(loadCurrent(cursor, 0, false));
                    } while (cursor.moveToNext());
                    identityScope = this.identityScope;
                    if (identityScope != null) {
                        identityScope.unlock();
                    }
                } else {
                    try {
                        if (this.identityScope != null) {
                            loadAllUnlockOnWindowBounds(cursor, window, arrayList);
                        }
                        identityScope = this.identityScope;
                        if (identityScope != null) {
                        }
                    } catch (java.lang.Throwable th) {
                        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope3 = this.identityScope;
                        if (identityScope3 != null) {
                            identityScope3.unlock();
                        }
                        throw th;
                    }
                }
            }
            return arrayList;
        }
        window = null;
        z = false;
        if (cursor.moveToFirst()) {
        }
        return arrayList;
    }

    public T loadByRowId(long j) {
        return loadUniqueAndCloseCursor(this.db.rawQuery(this.statements.getSelectByRowId(), new java.lang.String[]{java.lang.Long.toString(j)}));
    }

    public final T loadCurrent(android.database.Cursor cursor, int i, boolean z) {
        if (this.identityScopeLong != null) {
            if (i != 0 && cursor.isNull(this.pkOrdinal + i)) {
                return null;
            }
            long j = cursor.getLong(this.pkOrdinal + i);
            org.greenrobot.greendao.identityscope.IdentityScopeLong<T> identityScopeLong = this.identityScopeLong;
            T t = z ? identityScopeLong.get2(j) : identityScopeLong.get2NoLock(j);
            if (t != null) {
                return t;
            }
            T entity = readEntity(cursor, i);
            attachEntity(entity);
            if (z) {
                this.identityScopeLong.put2(j, entity);
            } else {
                this.identityScopeLong.put2NoLock(j, entity);
            }
            return entity;
        }
        if (this.identityScope == null) {
            if (i != 0 && readKey(cursor, i) == null) {
                return null;
            }
            T entity2 = readEntity(cursor, i);
            attachEntity(entity2);
            return entity2;
        }
        K key = readKey(cursor, i);
        if (i != 0 && key == null) {
            return null;
        }
        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope = this.identityScope;
        T noLock = z ? identityScope.get(key) : identityScope.getNoLock(key);
        if (noLock != null) {
            return noLock;
        }
        T entity3 = readEntity(cursor, i);
        attachEntity(key, entity3, z);
        return entity3;
    }

    public final <O> O loadCurrentOther(org.greenrobot.greendao.AbstractDao<O, ?> abstractDao, android.database.Cursor cursor, int i) {
        return abstractDao.loadCurrent(cursor, i, true);
    }

    public T loadUnique(android.database.Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return loadCurrent(cursor, 0, true);
        }
        throw new org.greenrobot.greendao.DaoException("Expected unique result, but count was " + cursor.getCount());
    }

    public T loadUniqueAndCloseCursor(android.database.Cursor cursor) {
        try {
            return loadUnique(cursor);
        } finally {
            cursor.close();
        }
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> queryBuilder() {
        return org.greenrobot.greendao.query.QueryBuilder.internalCreate(this);
    }

    public java.util.List<T> queryRaw(java.lang.String str, java.lang.String... strArr) {
        return loadAllAndCloseCursor(this.db.rawQuery(this.statements.getSelectAll() + str, strArr));
    }

    public org.greenrobot.greendao.query.Query<T> queryRawCreate(java.lang.String str, java.lang.Object... objArr) {
        return queryRawCreateListArgs(str, java.util.Arrays.asList(objArr));
    }

    public org.greenrobot.greendao.query.Query<T> queryRawCreateListArgs(java.lang.String str, java.util.Collection<java.lang.Object> collection) {
        return org.greenrobot.greendao.query.Query.internalCreate(this, this.statements.getSelectAll() + str, collection.toArray());
    }

    public abstract T readEntity(android.database.Cursor cursor, int i);

    public abstract void readEntity(android.database.Cursor cursor, T t, int i);

    public abstract K readKey(android.database.Cursor cursor, int i);

    public void refresh(T t) {
        assertSinglePk();
        K keyVerified = getKeyVerified(t);
        android.database.Cursor cursorRawQuery = this.db.rawQuery(this.statements.getSelectByKey(), new java.lang.String[]{keyVerified.toString()});
        try {
            if (!cursorRawQuery.moveToFirst()) {
                throw new org.greenrobot.greendao.DaoException("Entity does not exist in the database anymore: " + t.getClass() + " with key " + keyVerified);
            }
            if (cursorRawQuery.isLast()) {
                readEntity(cursorRawQuery, t, 0);
                attachEntity(keyVerified, t, true);
            } else {
                throw new org.greenrobot.greendao.DaoException("Expected unique result, but count was " + cursorRawQuery.getCount());
            }
        } finally {
            cursorRawQuery.close();
        }
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public org.greenrobot.greendao.rx.RxDao<T, K> rx() {
        if (this.rxDao == null) {
            this.rxDao = new org.greenrobot.greendao.rx.RxDao<>(this, rx.schedulers.Schedulers.io());
        }
        return this.rxDao;
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public org.greenrobot.greendao.rx.RxDao<T, K> rxPlain() {
        if (this.rxDaoPlain == null) {
            this.rxDaoPlain = new org.greenrobot.greendao.rx.RxDao<>(this);
        }
        return this.rxDaoPlain;
    }

    public void save(T t) {
        if (hasKey(t)) {
            update(t);
        } else {
            insert(t);
        }
    }

    public void saveInTx(T... tArr) {
        saveInTx(java.util.Arrays.asList(tArr));
    }

    public void update(T t) {
        assertSinglePk();
        org.greenrobot.greendao.database.DatabaseStatement updateStatement = this.statements.getUpdateStatement();
        if (this.db.isDbLockedByCurrentThread()) {
            synchronized (updateStatement) {
                try {
                    if (this.isStandardSQLite) {
                        updateInsideSynchronized((org.greenrobot.greendao.AbstractDao<T, K>) t, (android.database.sqlite.SQLiteStatement) updateStatement.getRawStatement(), true);
                    } else {
                        updateInsideSynchronized((org.greenrobot.greendao.AbstractDao<T, K>) t, updateStatement, true);
                    }
                } finally {
                }
            }
            return;
        }
        this.db.beginTransaction();
        try {
            synchronized (updateStatement) {
                updateInsideSynchronized((org.greenrobot.greendao.AbstractDao<T, K>) t, updateStatement, true);
            }
            this.db.setTransactionSuccessful();
        } finally {
            this.db.endTransaction();
        }
    }

    public void updateInTx(java.lang.Iterable<T> iterable) {
        org.greenrobot.greendao.database.DatabaseStatement updateStatement = this.statements.getUpdateStatement();
        this.db.beginTransaction();
        try {
            synchronized (updateStatement) {
                org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope = this.identityScope;
                if (identityScope != null) {
                    identityScope.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        android.database.sqlite.SQLiteStatement sQLiteStatement = (android.database.sqlite.SQLiteStatement) updateStatement.getRawStatement();
                        java.util.Iterator<T> it = iterable.iterator();
                        while (it.hasNext()) {
                            updateInsideSynchronized((org.greenrobot.greendao.AbstractDao<T, K>) it.next(), sQLiteStatement, false);
                        }
                    } else {
                        java.util.Iterator<T> it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            updateInsideSynchronized((org.greenrobot.greendao.AbstractDao<T, K>) it2.next(), updateStatement, false);
                        }
                    }
                    org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope2 = this.identityScope;
                    if (identityScope2 != null) {
                        identityScope2.unlock();
                    }
                } catch (java.lang.Throwable th) {
                    org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope3 = this.identityScope;
                    if (identityScope3 != null) {
                        identityScope3.unlock();
                    }
                    throw th;
                }
            }
            this.db.setTransactionSuccessful();
            this.db.endTransaction();
            e = null;
        } catch (java.lang.RuntimeException e) {
            e = e;
            try {
                this.db.endTransaction();
            } catch (java.lang.RuntimeException e2) {
                org.greenrobot.greendao.DaoLog.w("Could not end transaction (rethrowing initial exception)", e2);
                throw e;
            }
        } catch (java.lang.Throwable th2) {
            this.db.endTransaction();
            throw th2;
        }
        if (e != null) {
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateInsideSynchronized(T t, org.greenrobot.greendao.database.DatabaseStatement databaseStatement, boolean z) {
        bindValues(databaseStatement, (org.greenrobot.greendao.database.DatabaseStatement) t);
        int length = this.config.allColumns.length + 1;
        java.lang.Object key = getKey(t);
        if (key instanceof java.lang.Long) {
            databaseStatement.bindLong(length, ((java.lang.Long) key).longValue());
        } else {
            if (key == null) {
                throw new org.greenrobot.greendao.DaoException("Cannot update entity without key - was it inserted before?");
            }
            databaseStatement.bindString(length, key.toString());
        }
        databaseStatement.execute();
        attachEntity(key, t, z);
    }

    public abstract K updateKeyAfterInsert(T t, long j);

    public void updateKeyAfterInsertAndAttach(T t, long j, boolean z) {
        if (j != -1) {
            attachEntity(updateKeyAfterInsert(t, j), t, z);
        } else {
            org.greenrobot.greendao.DaoLog.w("Could not insert row (executeInsert returned -1)");
        }
    }

    public AbstractDao(org.greenrobot.greendao.internal.DaoConfig daoConfig, org.greenrobot.greendao.AbstractDaoSession abstractDaoSession) {
        this.config = daoConfig;
        this.session = abstractDaoSession;
        org.greenrobot.greendao.database.Database database = daoConfig.db;
        this.db = database;
        this.isStandardSQLite = database.getRawDatabase() instanceof android.database.sqlite.SQLiteDatabase;
        org.greenrobot.greendao.identityscope.IdentityScopeLong<T> identityScopeLong = (org.greenrobot.greendao.identityscope.IdentityScope<K, T>) daoConfig.getIdentityScope();
        this.identityScope = identityScopeLong;
        if (identityScopeLong instanceof org.greenrobot.greendao.identityscope.IdentityScopeLong) {
            this.identityScopeLong = identityScopeLong;
        } else {
            this.identityScopeLong = null;
        }
        this.statements = daoConfig.statements;
        org.greenrobot.greendao.Property property = daoConfig.pkProperty;
        this.pkOrdinal = property != null ? property.ordinal : -1;
    }

    public final void attachEntity(K k, T t, boolean z) {
        attachEntity(t);
        org.greenrobot.greendao.identityscope.IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope == null || k == null) {
            return;
        }
        if (z) {
            identityScope.put(k, t);
        } else {
            identityScope.putNoLock(k, t);
        }
    }

    public void deleteByKeyInTx(K... kArr) {
        deleteInTxInternal(null, java.util.Arrays.asList(kArr));
    }

    public void deleteInTx(T... tArr) {
        deleteInTxInternal(java.util.Arrays.asList(tArr), null);
    }

    public void insertInTx(T... tArr) {
        insertInTx(java.util.Arrays.asList(tArr), isEntityUpdateable());
    }

    public void saveInTx(java.lang.Iterable<T> iterable) {
        java.util.Iterator<T> it = iterable.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (hasKey(it.next())) {
                i++;
            } else {
                i2++;
            }
        }
        if (i <= 0 || i2 <= 0) {
            if (i2 > 0) {
                insertInTx(iterable);
                return;
            } else {
                if (i > 0) {
                    updateInTx(iterable);
                    return;
                }
                return;
            }
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(i);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(i2);
        for (T t : iterable) {
            if (hasKey(t)) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        this.db.beginTransaction();
        try {
            updateInTx(arrayList);
            insertInTx(arrayList2);
            this.db.setTransactionSuccessful();
        } finally {
            this.db.endTransaction();
        }
    }

    public void insertInTx(java.lang.Iterable<T> iterable, boolean z) {
        executeInsertInTx(this.statements.getInsertStatement(), iterable, z);
    }

    public void insertOrReplaceInTx(java.lang.Iterable<T> iterable) {
        insertOrReplaceInTx(iterable, isEntityUpdateable());
    }

    public void insertOrReplaceInTx(T... tArr) {
        insertOrReplaceInTx(java.util.Arrays.asList(tArr), isEntityUpdateable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateInsideSynchronized(T t, android.database.sqlite.SQLiteStatement sQLiteStatement, boolean z) {
        bindValues(sQLiteStatement, (android.database.sqlite.SQLiteStatement) t);
        int length = this.config.allColumns.length + 1;
        java.lang.Object key = getKey(t);
        if (key instanceof java.lang.Long) {
            sQLiteStatement.bindLong(length, ((java.lang.Long) key).longValue());
        } else if (key != null) {
            sQLiteStatement.bindString(length, key.toString());
        } else {
            throw new org.greenrobot.greendao.DaoException("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        attachEntity(key, t, z);
    }

    public void updateInTx(T... tArr) {
        updateInTx(java.util.Arrays.asList(tArr));
    }
}
