package org.greenrobot.greendao.test;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractDaoTestSinglePk<D extends org.greenrobot.greendao.AbstractDao<T, K>, T, K> extends org.greenrobot.greendao.test.AbstractDaoTest<D, T, K> {
    private org.greenrobot.greendao.Property pkColumn;
    protected java.util.Set<K> usedPks;

    public AbstractDaoTestSinglePk(java.lang.Class<D> cls) {
        super(cls);
        this.usedPks = new java.util.HashSet();
    }

    public boolean checkKeyIsNullable() {
        if (createEntity(null) != null) {
            return true;
        }
        org.greenrobot.greendao.DaoLog.d("Test is not available for entities with non-null keys");
        return false;
    }

    public abstract T createEntity(K k);

    public T createEntityWithRandomPk() {
        return createEntity(nextPk());
    }

    public abstract K createRandomPk();

    public K nextPk() {
        for (int i = 0; i < 100000; i++) {
            K kCreateRandomPk = createRandomPk();
            if (this.usedPks.add(kCreateRandomPk)) {
                return kCreateRandomPk;
            }
        }
        throw new java.lang.IllegalStateException("Could not find a new PK");
    }

    public android.database.Cursor queryWithDummyColumnsInFront(int i, java.lang.String str, K k) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("SELECT ");
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(str);
            sb.append(",");
        }
        org.greenrobot.greendao.internal.SqlUtils.appendColumns(sb, "T", this.dao.getAllColumns()).append(" FROM ");
        sb.append('\"');
        sb.append(this.dao.getTablename());
        sb.append('\"');
        sb.append(" T");
        if (k != null) {
            sb.append(" WHERE ");
            android.test.AndroidTestCase.assertEquals(1, this.dao.getPkColumns().length);
            sb.append(this.dao.getPkColumns()[0]);
            sb.append("=");
            android.database.DatabaseUtils.appendValueToSql(sb, k);
        }
        android.database.Cursor cursorRawQuery = this.db.rawQuery(sb.toString(), null);
        android.test.AndroidTestCase.assertTrue(cursorRawQuery.moveToFirst());
        for (int i3 = 0; i3 < i; i3++) {
            try {
                android.test.AndroidTestCase.assertEquals(str, cursorRawQuery.getString(i3));
            } catch (java.lang.RuntimeException e) {
                cursorRawQuery.close();
                throw e;
            }
        }
        if (k != null) {
            android.test.AndroidTestCase.assertEquals(1, cursorRawQuery.getCount());
        }
        return cursorRawQuery;
    }

    public void runLoadPkTest(int i) {
        K kNextPk = nextPk();
        this.dao.insert(createEntity(kNextPk));
        android.database.Cursor cursorQueryWithDummyColumnsInFront = queryWithDummyColumnsInFront(i, "42", kNextPk);
        try {
            android.test.AndroidTestCase.assertEquals(kNextPk, this.daoAccess.readKey(cursorQueryWithDummyColumnsInFront, i));
        } finally {
            cursorQueryWithDummyColumnsInFront.close();
        }
    }

    @Override // org.greenrobot.greendao.test.AbstractDaoTest, org.greenrobot.greendao.test.DbTest
    public void setUp() throws java.lang.Exception {
        super.setUp();
        for (org.greenrobot.greendao.Property property : this.daoAccess.getProperties()) {
            if (property.primaryKey) {
                if (this.pkColumn != null) {
                    throw new java.lang.RuntimeException("Test does not work with multiple PK columns");
                }
                this.pkColumn = property;
            }
        }
        if (this.pkColumn == null) {
            throw new java.lang.RuntimeException("Test does not work without a PK column");
        }
    }

    public void testCount() throws android.database.SQLException {
        this.dao.deleteAll();
        android.test.AndroidTestCase.assertEquals(0L, this.dao.count());
        this.dao.insert(createEntityWithRandomPk());
        android.test.AndroidTestCase.assertEquals(1L, this.dao.count());
        this.dao.insert(createEntityWithRandomPk());
        android.test.AndroidTestCase.assertEquals(2L, this.dao.count());
    }

    public void testDelete() {
        K kNextPk = nextPk();
        this.dao.deleteByKey(kNextPk);
        this.dao.insert(createEntity(kNextPk));
        android.test.AndroidTestCase.assertNotNull(this.dao.load(kNextPk));
        this.dao.deleteByKey(kNextPk);
        android.test.AndroidTestCase.assertNull(this.dao.load(kNextPk));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void testDeleteAll() throws android.database.SQLException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < 10; i++) {
            arrayList.add(createEntityWithRandomPk());
        }
        this.dao.insertInTx(arrayList);
        this.dao.deleteAll();
        android.test.AndroidTestCase.assertEquals(0L, this.dao.count());
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            java.lang.Object key = this.daoAccess.getKey(it.next());
            android.test.AndroidTestCase.assertNotNull(key);
            android.test.AndroidTestCase.assertNull(this.dao.load(key));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void testDeleteByKeyInTx() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < 10; i++) {
            arrayList.add(createEntityWithRandomPk());
        }
        this.dao.insertInTx(arrayList);
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        arrayList2.add(this.daoAccess.getKey(arrayList.get(0)));
        arrayList2.add(this.daoAccess.getKey(arrayList.get(3)));
        arrayList2.add(this.daoAccess.getKey(arrayList.get(4)));
        arrayList2.add(this.daoAccess.getKey(arrayList.get(8)));
        this.dao.deleteByKeyInTx(arrayList2);
        android.test.AndroidTestCase.assertEquals(arrayList.size() - arrayList2.size(), this.dao.count());
        for (java.lang.Object obj : arrayList2) {
            android.test.AndroidTestCase.assertNotNull(obj);
            android.test.AndroidTestCase.assertNull(this.dao.load(obj));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void testDeleteInTx() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < 10; i++) {
            arrayList.add(createEntityWithRandomPk());
        }
        this.dao.insertInTx(arrayList);
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        arrayList2.add(arrayList.get(0));
        arrayList2.add(arrayList.get(3));
        arrayList2.add(arrayList.get(4));
        arrayList2.add(arrayList.get(8));
        this.dao.deleteInTx(arrayList2);
        android.test.AndroidTestCase.assertEquals(arrayList.size() - arrayList2.size(), this.dao.count());
        java.util.Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            java.lang.Object key = this.daoAccess.getKey(it.next());
            android.test.AndroidTestCase.assertNotNull(key);
            android.test.AndroidTestCase.assertNull(this.dao.load(key));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void testInsertAndLoad() {
        K kNextPk = nextPk();
        T tCreateEntity = createEntity(kNextPk);
        this.dao.insert(tCreateEntity);
        android.test.AndroidTestCase.assertEquals(kNextPk, this.daoAccess.getKey(tCreateEntity));
        java.lang.Object objLoad = this.dao.load(kNextPk);
        android.test.AndroidTestCase.assertNotNull(objLoad);
        android.test.AndroidTestCase.assertEquals(this.daoAccess.getKey(tCreateEntity), this.daoAccess.getKey(objLoad));
    }

    public void testInsertInTx() throws android.database.SQLException {
        this.dao.deleteAll();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < 20; i++) {
            arrayList.add(createEntityWithRandomPk());
        }
        this.dao.insertInTx(arrayList);
        android.test.AndroidTestCase.assertEquals(arrayList.size(), this.dao.count());
    }

    public void testInsertOrReplaceInTx() throws android.database.SQLException {
        this.dao.deleteAll();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (int i = 0; i < 20; i++) {
            T tCreateEntityWithRandomPk = createEntityWithRandomPk();
            if (i % 2 == 0) {
                arrayList.add(tCreateEntityWithRandomPk);
            }
            arrayList2.add(tCreateEntityWithRandomPk);
        }
        this.dao.insertOrReplaceInTx(arrayList);
        this.dao.insertOrReplaceInTx(arrayList2);
        android.test.AndroidTestCase.assertEquals(arrayList2.size(), this.dao.count());
    }

    public void testInsertOrReplaceTwice() {
        T tCreateEntityWithRandomPk = createEntityWithRandomPk();
        long jInsert = this.dao.insert(tCreateEntityWithRandomPk);
        long jInsertOrReplace = this.dao.insertOrReplace(tCreateEntityWithRandomPk);
        if (this.dao.getPkProperty().type == java.lang.Long.class) {
            android.test.AndroidTestCase.assertEquals(jInsert, jInsertOrReplace);
        }
    }

    public void testInsertTwice() {
        T tCreateEntity = createEntity(nextPk());
        this.dao.insert(tCreateEntity);
        try {
            this.dao.insert(tCreateEntity);
            android.test.AndroidTestCase.fail("Inserting twice should not work");
        } catch (android.database.SQLException unused) {
        }
    }

    public void testLoadAll() throws android.database.SQLException {
        this.dao.deleteAll();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < 15; i++) {
            arrayList.add(createEntity(nextPk()));
        }
        this.dao.insertInTx(arrayList);
        android.test.AndroidTestCase.assertEquals(arrayList.size(), this.dao.loadAll().size());
    }

    public void testLoadPk() {
        runLoadPkTest(0);
    }

    public void testLoadPkWithOffset() {
        runLoadPkTest(10);
    }

    public void testQuery() {
        this.dao.insert(createEntityWithRandomPk());
        K kNextPk = nextPk();
        this.dao.insert(createEntity(kNextPk));
        this.dao.insert(createEntityWithRandomPk());
        java.util.List<T> listQueryRaw = this.dao.queryRaw("WHERE " + this.dao.getPkColumns()[0] + r20.d.c, kNextPk.toString());
        android.test.AndroidTestCase.assertEquals(1, listQueryRaw.size());
        android.test.AndroidTestCase.assertEquals(kNextPk, this.daoAccess.getKey(listQueryRaw.get(0)));
    }

    public void testReadWithOffset() {
        K kNextPk = nextPk();
        this.dao.insert(createEntity(kNextPk));
        android.database.Cursor cursorQueryWithDummyColumnsInFront = queryWithDummyColumnsInFront(5, "42", kNextPk);
        try {
            android.test.AndroidTestCase.assertEquals(kNextPk, this.daoAccess.getKey(this.daoAccess.readEntity(cursorQueryWithDummyColumnsInFront, 5)));
        } finally {
            cursorQueryWithDummyColumnsInFront.close();
        }
    }

    public void testRowId() {
        android.test.AndroidTestCase.assertTrue(this.dao.insert(createEntityWithRandomPk()) != this.dao.insert(createEntityWithRandomPk()));
    }

    public void testSave() throws android.database.SQLException {
        if (checkKeyIsNullable()) {
            this.dao.deleteAll();
            T tCreateEntity = createEntity(null);
            if (tCreateEntity != null) {
                this.dao.save(tCreateEntity);
                this.dao.save(tCreateEntity);
                android.test.AndroidTestCase.assertEquals(1L, this.dao.count());
            }
        }
    }

    public void testSaveInTx() throws android.database.SQLException {
        if (checkKeyIsNullable()) {
            this.dao.deleteAll();
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            for (int i = 0; i < 20; i++) {
                T tCreateEntity = createEntity(null);
                if (i % 2 == 0) {
                    arrayList.add(tCreateEntity);
                }
                arrayList2.add(tCreateEntity);
            }
            this.dao.saveInTx(arrayList);
            this.dao.saveInTx(arrayList2);
            android.test.AndroidTestCase.assertEquals(arrayList2.size(), this.dao.count());
        }
    }

    public void testUpdate() throws android.database.SQLException {
        this.dao.deleteAll();
        T tCreateEntityWithRandomPk = createEntityWithRandomPk();
        this.dao.insert(tCreateEntityWithRandomPk);
        this.dao.update(tCreateEntityWithRandomPk);
        android.test.AndroidTestCase.assertEquals(1L, this.dao.count());
    }
}
