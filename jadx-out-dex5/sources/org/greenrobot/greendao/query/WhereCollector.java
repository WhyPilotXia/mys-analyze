package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
class WhereCollector<T> {
    private final org.greenrobot.greendao.AbstractDao<T, ?> dao;
    private final java.lang.String tablePrefix;
    private final java.util.List<org.greenrobot.greendao.query.WhereCondition> whereConditions = new java.util.ArrayList();

    public WhereCollector(org.greenrobot.greendao.AbstractDao<T, ?> abstractDao, java.lang.String str) {
        this.dao = abstractDao;
        this.tablePrefix = str;
    }

    public void add(org.greenrobot.greendao.query.WhereCondition whereCondition, org.greenrobot.greendao.query.WhereCondition... whereConditionArr) {
        checkCondition(whereCondition);
        this.whereConditions.add(whereCondition);
        for (org.greenrobot.greendao.query.WhereCondition whereCondition2 : whereConditionArr) {
            checkCondition(whereCondition2);
            this.whereConditions.add(whereCondition2);
        }
    }

    public void addCondition(java.lang.StringBuilder sb, java.util.List<java.lang.Object> list, org.greenrobot.greendao.query.WhereCondition whereCondition) {
        checkCondition(whereCondition);
        whereCondition.appendTo(sb, this.tablePrefix);
        whereCondition.appendValuesTo(list);
    }

    public void appendWhereClause(java.lang.StringBuilder sb, java.lang.String str, java.util.List<java.lang.Object> list) {
        java.util.ListIterator<org.greenrobot.greendao.query.WhereCondition> listIterator = this.whereConditions.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            org.greenrobot.greendao.query.WhereCondition next = listIterator.next();
            next.appendTo(sb, str);
            next.appendValuesTo(list);
        }
    }

    public void checkCondition(org.greenrobot.greendao.query.WhereCondition whereCondition) {
        if (whereCondition instanceof org.greenrobot.greendao.query.WhereCondition.PropertyCondition) {
            checkProperty(((org.greenrobot.greendao.query.WhereCondition.PropertyCondition) whereCondition).property);
        }
    }

    public void checkProperty(org.greenrobot.greendao.Property property) {
        org.greenrobot.greendao.AbstractDao<T, ?> abstractDao = this.dao;
        if (abstractDao != null) {
            for (org.greenrobot.greendao.Property property2 : abstractDao.getProperties()) {
                if (property == property2) {
                    return;
                }
            }
            throw new org.greenrobot.greendao.DaoException("Property '" + property.name + "' is not part of " + this.dao);
        }
    }

    public org.greenrobot.greendao.query.WhereCondition combineWhereConditions(java.lang.String str, org.greenrobot.greendao.query.WhereCondition whereCondition, org.greenrobot.greendao.query.WhereCondition whereCondition2, org.greenrobot.greendao.query.WhereCondition... whereConditionArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("(");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        addCondition(sb, arrayList, whereCondition);
        sb.append(str);
        addCondition(sb, arrayList, whereCondition2);
        for (org.greenrobot.greendao.query.WhereCondition whereCondition3 : whereConditionArr) {
            sb.append(str);
            addCondition(sb, arrayList, whereCondition3);
        }
        sb.append(')');
        return new org.greenrobot.greendao.query.WhereCondition.StringCondition(sb.toString(), arrayList.toArray());
    }

    public boolean isEmpty() {
        return this.whereConditions.isEmpty();
    }
}
