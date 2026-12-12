package org.greenrobot.greendao;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class InternalQueryDaoAccess<T> {
    private final org.greenrobot.greendao.AbstractDao<T, ?> dao;

    public InternalQueryDaoAccess(org.greenrobot.greendao.AbstractDao<T, ?> abstractDao) {
        this.dao = abstractDao;
    }

    public org.greenrobot.greendao.internal.TableStatements getStatements() {
        return this.dao.getStatements();
    }

    public java.util.List<T> loadAllAndCloseCursor(android.database.Cursor cursor) {
        return this.dao.loadAllAndCloseCursor(cursor);
    }

    public T loadCurrent(android.database.Cursor cursor, int i, boolean z) {
        return this.dao.loadCurrent(cursor, i, z);
    }

    public T loadUniqueAndCloseCursor(android.database.Cursor cursor) {
        return this.dao.loadUniqueAndCloseCursor(cursor);
    }

    public static <T2> org.greenrobot.greendao.internal.TableStatements getStatements(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao) {
        return abstractDao.getStatements();
    }
}
