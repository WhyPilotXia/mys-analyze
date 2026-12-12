package org.greenrobot.greendao.test;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractDaoTestLongPk<D extends org.greenrobot.greendao.AbstractDao<T, java.lang.Long>, T> extends org.greenrobot.greendao.test.AbstractDaoTestSinglePk<D, T, java.lang.Long> {
    public AbstractDaoTestLongPk(java.lang.Class<D> cls) {
        super(cls);
    }

    public void testAssignPk() {
        if (!this.daoAccess.isEntityUpdateable()) {
            org.greenrobot.greendao.DaoLog.d("Skipping testAssignPk for not updateable " + this.daoClass);
            return;
        }
        T tCreateEntity = createEntity(null);
        if (tCreateEntity == null) {
            org.greenrobot.greendao.DaoLog.d("Skipping testAssignPk for " + this.daoClass + " (createEntity returned null for null key)");
            return;
        }
        T tCreateEntity2 = createEntity(null);
        this.dao.insert(tCreateEntity);
        this.dao.insert(tCreateEntity2);
        java.lang.Long l = (java.lang.Long) this.daoAccess.getKey(tCreateEntity);
        android.test.AndroidTestCase.assertNotNull(l);
        java.lang.Long l2 = (java.lang.Long) this.daoAccess.getKey(tCreateEntity2);
        android.test.AndroidTestCase.assertNotNull(l2);
        android.test.AndroidTestCase.assertFalse(l.equals(l2));
        android.test.AndroidTestCase.assertNotNull(this.dao.load(l));
        android.test.AndroidTestCase.assertNotNull(this.dao.load(l2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.test.AbstractDaoTestSinglePk
    public java.lang.Long createRandomPk() {
        return java.lang.Long.valueOf(this.random.nextLong());
    }
}
