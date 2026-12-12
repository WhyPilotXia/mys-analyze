package org.greenrobot.greendao.test;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractDaoTestStringPk<D extends org.greenrobot.greendao.AbstractDao<T, java.lang.String>, T> extends org.greenrobot.greendao.test.AbstractDaoTestSinglePk<D, T, java.lang.String> {
    public AbstractDaoTestStringPk(java.lang.Class<D> cls) {
        super(cls);
    }

    @Override // org.greenrobot.greendao.test.AbstractDaoTestSinglePk
    public java.lang.String createRandomPk() {
        int iNextInt = this.random.nextInt(30) + 1;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i = 0; i < iNextInt; i++) {
            sb.append((char) (this.random.nextInt(25) + 97));
        }
        return sb.toString();
    }
}
