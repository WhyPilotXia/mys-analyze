package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Join<SRC, DST> {
    final org.greenrobot.greendao.AbstractDao<DST, ?> daoDestination;
    final org.greenrobot.greendao.Property joinPropertyDestination;
    final org.greenrobot.greendao.Property joinPropertySource;
    final java.lang.String sourceTablePrefix;
    final java.lang.String tablePrefix;
    final org.greenrobot.greendao.query.WhereCollector<DST> whereCollector;

    public Join(java.lang.String str, org.greenrobot.greendao.Property property, org.greenrobot.greendao.AbstractDao<DST, ?> abstractDao, org.greenrobot.greendao.Property property2, java.lang.String str2) {
        this.sourceTablePrefix = str;
        this.joinPropertySource = property;
        this.daoDestination = abstractDao;
        this.joinPropertyDestination = property2;
        this.tablePrefix = str2;
        this.whereCollector = new org.greenrobot.greendao.query.WhereCollector<>(abstractDao, str2);
    }

    public org.greenrobot.greendao.query.WhereCondition and(org.greenrobot.greendao.query.WhereCondition whereCondition, org.greenrobot.greendao.query.WhereCondition whereCondition2, org.greenrobot.greendao.query.WhereCondition... whereConditionArr) {
        return this.whereCollector.combineWhereConditions(" AND ", whereCondition, whereCondition2, whereConditionArr);
    }

    public java.lang.String getTablePrefix() {
        return this.tablePrefix;
    }

    public org.greenrobot.greendao.query.WhereCondition or(org.greenrobot.greendao.query.WhereCondition whereCondition, org.greenrobot.greendao.query.WhereCondition whereCondition2, org.greenrobot.greendao.query.WhereCondition... whereConditionArr) {
        return this.whereCollector.combineWhereConditions(" OR ", whereCondition, whereCondition2, whereConditionArr);
    }

    public org.greenrobot.greendao.query.Join<SRC, DST> where(org.greenrobot.greendao.query.WhereCondition whereCondition, org.greenrobot.greendao.query.WhereCondition... whereConditionArr) {
        this.whereCollector.add(whereCondition, whereConditionArr);
        return this;
    }

    public org.greenrobot.greendao.query.Join<SRC, DST> whereOr(org.greenrobot.greendao.query.WhereCondition whereCondition, org.greenrobot.greendao.query.WhereCondition whereCondition2, org.greenrobot.greendao.query.WhereCondition... whereConditionArr) {
        this.whereCollector.add(or(whereCondition, whereCondition2, whereConditionArr), new org.greenrobot.greendao.query.WhereCondition[0]);
        return this;
    }
}
