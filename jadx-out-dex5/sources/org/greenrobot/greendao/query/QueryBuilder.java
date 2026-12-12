package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class QueryBuilder<T> {
    public static boolean LOG_SQL;
    public static boolean LOG_VALUES;
    private final org.greenrobot.greendao.AbstractDao<T, ?> dao;
    private boolean distinct;
    private final java.util.List<org.greenrobot.greendao.query.Join<T, ?>> joins;
    private java.lang.Integer limit;
    private java.lang.Integer offset;
    private java.lang.StringBuilder orderBuilder;
    private java.lang.String stringOrderCollation;
    private final java.lang.String tablePrefix;
    private final java.util.List<java.lang.Object> values;
    private final org.greenrobot.greendao.query.WhereCollector<T> whereCollector;

    public QueryBuilder(org.greenrobot.greendao.AbstractDao<T, ?> abstractDao) {
        this(abstractDao, "T");
    }

    private <J> org.greenrobot.greendao.query.Join<T, J> addJoin(java.lang.String str, org.greenrobot.greendao.Property property, org.greenrobot.greendao.AbstractDao<J, ?> abstractDao, org.greenrobot.greendao.Property property2) {
        org.greenrobot.greendao.query.Join<T, J> join = new org.greenrobot.greendao.query.Join<>(str, property, abstractDao, property2, "J" + (this.joins.size() + 1));
        this.joins.add(join);
        return join;
    }

    private void appendJoinsAndWheres(java.lang.StringBuilder sb, java.lang.String str) {
        this.values.clear();
        for (org.greenrobot.greendao.query.Join<T, ?> join : this.joins) {
            sb.append(" JOIN ");
            sb.append('\"');
            sb.append(join.daoDestination.getTablename());
            sb.append('\"');
            sb.append(' ');
            sb.append(join.tablePrefix);
            sb.append(" ON ");
            org.greenrobot.greendao.internal.SqlUtils.appendProperty(sb, join.sourceTablePrefix, join.joinPropertySource).append('=');
            org.greenrobot.greendao.internal.SqlUtils.appendProperty(sb, join.tablePrefix, join.joinPropertyDestination);
        }
        boolean zIsEmpty = this.whereCollector.isEmpty();
        boolean z = !zIsEmpty;
        if (!zIsEmpty) {
            sb.append(" WHERE ");
            this.whereCollector.appendWhereClause(sb, str, this.values);
        }
        for (org.greenrobot.greendao.query.Join<T, ?> join2 : this.joins) {
            if (!join2.whereCollector.isEmpty()) {
                if (z) {
                    sb.append(" AND ");
                } else {
                    sb.append(" WHERE ");
                    z = true;
                }
                join2.whereCollector.appendWhereClause(sb, join2.tablePrefix, this.values);
            }
        }
    }

    private int checkAddLimit(java.lang.StringBuilder sb) {
        if (this.limit == null) {
            return -1;
        }
        sb.append(" LIMIT ?");
        this.values.add(this.limit);
        return this.values.size() - 1;
    }

    private int checkAddOffset(java.lang.StringBuilder sb) {
        if (this.offset == null) {
            return -1;
        }
        if (this.limit == null) {
            throw new java.lang.IllegalStateException("Offset cannot be set without limit");
        }
        sb.append(" OFFSET ?");
        this.values.add(this.offset);
        return this.values.size() - 1;
    }

    private void checkLog(java.lang.String str) {
        if (LOG_SQL) {
            org.greenrobot.greendao.DaoLog.d("Built SQL for query: " + str);
        }
        if (LOG_VALUES) {
            org.greenrobot.greendao.DaoLog.d("Values for query: " + this.values);
        }
    }

    private void checkOrderBuilder() {
        java.lang.StringBuilder sb = this.orderBuilder;
        if (sb == null) {
            this.orderBuilder = new java.lang.StringBuilder();
        } else if (sb.length() > 0) {
            this.orderBuilder.append(",");
        }
    }

    private java.lang.StringBuilder createSelectBuilder() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(org.greenrobot.greendao.internal.SqlUtils.createSqlSelect(this.dao.getTablename(), this.tablePrefix, this.dao.getAllColumns(), this.distinct));
        appendJoinsAndWheres(sb, this.tablePrefix);
        java.lang.StringBuilder sb2 = this.orderBuilder;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((java.lang.CharSequence) this.orderBuilder);
        }
        return sb;
    }

    public static <T2> org.greenrobot.greendao.query.QueryBuilder<T2> internalCreate(org.greenrobot.greendao.AbstractDao<T2, ?> abstractDao) {
        return new org.greenrobot.greendao.query.QueryBuilder<>(abstractDao);
    }

    private void orderAscOrDesc(java.lang.String str, org.greenrobot.greendao.Property... propertyArr) {
        java.lang.String str2;
        for (org.greenrobot.greendao.Property property : propertyArr) {
            checkOrderBuilder();
            append(this.orderBuilder, property);
            if (java.lang.String.class.equals(property.type) && (str2 = this.stringOrderCollation) != null) {
                this.orderBuilder.append(str2);
            }
            this.orderBuilder.append(str);
        }
    }

    public org.greenrobot.greendao.query.WhereCondition and(org.greenrobot.greendao.query.WhereCondition whereCondition, org.greenrobot.greendao.query.WhereCondition whereCondition2, org.greenrobot.greendao.query.WhereCondition... whereConditionArr) {
        return this.whereCollector.combineWhereConditions(" AND ", whereCondition, whereCondition2, whereConditionArr);
    }

    public java.lang.StringBuilder append(java.lang.StringBuilder sb, org.greenrobot.greendao.Property property) {
        this.whereCollector.checkProperty(property);
        sb.append(this.tablePrefix);
        sb.append('.');
        sb.append('\'');
        sb.append(property.columnName);
        sb.append('\'');
        return sb;
    }

    public org.greenrobot.greendao.query.Query<T> build() {
        java.lang.StringBuilder sbCreateSelectBuilder = createSelectBuilder();
        int iCheckAddLimit = checkAddLimit(sbCreateSelectBuilder);
        int iCheckAddOffset = checkAddOffset(sbCreateSelectBuilder);
        java.lang.String string = sbCreateSelectBuilder.toString();
        checkLog(string);
        return org.greenrobot.greendao.query.Query.create(this.dao, string, this.values.toArray(), iCheckAddLimit, iCheckAddOffset);
    }

    public org.greenrobot.greendao.query.CountQuery<T> buildCount() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(org.greenrobot.greendao.internal.SqlUtils.createSqlSelectCountStar(this.dao.getTablename(), this.tablePrefix));
        appendJoinsAndWheres(sb, this.tablePrefix);
        java.lang.String string = sb.toString();
        checkLog(string);
        return org.greenrobot.greendao.query.CountQuery.create(this.dao, string, this.values.toArray());
    }

    public org.greenrobot.greendao.query.CursorQuery buildCursor() {
        java.lang.StringBuilder sbCreateSelectBuilder = createSelectBuilder();
        int iCheckAddLimit = checkAddLimit(sbCreateSelectBuilder);
        int iCheckAddOffset = checkAddOffset(sbCreateSelectBuilder);
        java.lang.String string = sbCreateSelectBuilder.toString();
        checkLog(string);
        return org.greenrobot.greendao.query.CursorQuery.create(this.dao, string, this.values.toArray(), iCheckAddLimit, iCheckAddOffset);
    }

    public org.greenrobot.greendao.query.DeleteQuery<T> buildDelete() {
        if (!this.joins.isEmpty()) {
            throw new org.greenrobot.greendao.DaoException("JOINs are not supported for DELETE queries");
        }
        java.lang.String tablename = this.dao.getTablename();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(org.greenrobot.greendao.internal.SqlUtils.createSqlDelete(tablename, null));
        appendJoinsAndWheres(sb, this.tablePrefix);
        java.lang.String strReplace = sb.toString().replace(this.tablePrefix + ".\"", '\"' + tablename + "\".\"");
        checkLog(strReplace);
        return org.greenrobot.greendao.query.DeleteQuery.create(this.dao, strReplace, this.values.toArray());
    }

    public long count() {
        return buildCount().count();
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> distinct() {
        this.distinct = true;
        return this;
    }

    public <J> org.greenrobot.greendao.query.Join<T, J> join(java.lang.Class<J> cls, org.greenrobot.greendao.Property property) {
        return join(this.dao.getPkProperty(), cls, property);
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> limit(int i) {
        this.limit = java.lang.Integer.valueOf(i);
        return this;
    }

    public java.util.List<T> list() {
        return build().list();
    }

    public org.greenrobot.greendao.query.CloseableListIterator<T> listIterator() {
        return build().listIterator();
    }

    public org.greenrobot.greendao.query.LazyList<T> listLazy() {
        return build().listLazy();
    }

    public org.greenrobot.greendao.query.LazyList<T> listLazyUncached() {
        return build().listLazyUncached();
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> offset(int i) {
        this.offset = java.lang.Integer.valueOf(i);
        return this;
    }

    public org.greenrobot.greendao.query.WhereCondition or(org.greenrobot.greendao.query.WhereCondition whereCondition, org.greenrobot.greendao.query.WhereCondition whereCondition2, org.greenrobot.greendao.query.WhereCondition... whereConditionArr) {
        return this.whereCollector.combineWhereConditions(" OR ", whereCondition, whereCondition2, whereConditionArr);
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> orderAsc(org.greenrobot.greendao.Property... propertyArr) {
        orderAscOrDesc(" ASC", propertyArr);
        return this;
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> orderCustom(org.greenrobot.greendao.Property property, java.lang.String str) {
        checkOrderBuilder();
        append(this.orderBuilder, property).append(' ');
        this.orderBuilder.append(str);
        return this;
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> orderDesc(org.greenrobot.greendao.Property... propertyArr) {
        orderAscOrDesc(" DESC", propertyArr);
        return this;
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> orderRaw(java.lang.String str) {
        checkOrderBuilder();
        this.orderBuilder.append(str);
        return this;
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> preferLocalizedStringOrder() {
        if (this.dao.getDatabase().getRawDatabase() instanceof android.database.sqlite.SQLiteDatabase) {
            this.stringOrderCollation = " COLLATE LOCALIZED";
        }
        return this;
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public org.greenrobot.greendao.rx.RxQuery<T> rx() {
        return build().__InternalRx();
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public org.greenrobot.greendao.rx.RxQuery<T> rxPlain() {
        return build().__internalRxPlain();
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> stringOrderCollation(java.lang.String str) {
        if (str != null && !str.startsWith(org.eclipse.jgit.transport.M.c)) {
            str = org.eclipse.jgit.transport.M.c + str;
        }
        this.stringOrderCollation = str;
        return this;
    }

    public T unique() {
        return build().unique();
    }

    public T uniqueOrThrow() {
        return build().uniqueOrThrow();
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> where(org.greenrobot.greendao.query.WhereCondition whereCondition, org.greenrobot.greendao.query.WhereCondition... whereConditionArr) {
        this.whereCollector.add(whereCondition, whereConditionArr);
        return this;
    }

    public org.greenrobot.greendao.query.QueryBuilder<T> whereOr(org.greenrobot.greendao.query.WhereCondition whereCondition, org.greenrobot.greendao.query.WhereCondition whereCondition2, org.greenrobot.greendao.query.WhereCondition... whereConditionArr) {
        this.whereCollector.add(or(whereCondition, whereCondition2, whereConditionArr), new org.greenrobot.greendao.query.WhereCondition[0]);
        return this;
    }

    public QueryBuilder(org.greenrobot.greendao.AbstractDao<T, ?> abstractDao, java.lang.String str) {
        this.dao = abstractDao;
        this.tablePrefix = str;
        this.values = new java.util.ArrayList();
        this.joins = new java.util.ArrayList();
        this.whereCollector = new org.greenrobot.greendao.query.WhereCollector<>(abstractDao, str);
        this.stringOrderCollation = " COLLATE NOCASE";
    }

    public <J> org.greenrobot.greendao.query.Join<T, J> join(org.greenrobot.greendao.Property property, java.lang.Class<J> cls) {
        org.greenrobot.greendao.AbstractDao<?, ?> dao = this.dao.getSession().getDao(cls);
        return addJoin(this.tablePrefix, property, dao, dao.getPkProperty());
    }

    public <J> org.greenrobot.greendao.query.Join<T, J> join(org.greenrobot.greendao.Property property, java.lang.Class<J> cls, org.greenrobot.greendao.Property property2) {
        return addJoin(this.tablePrefix, property, this.dao.getSession().getDao(cls), property2);
    }

    public <J> org.greenrobot.greendao.query.Join<T, J> join(org.greenrobot.greendao.query.Join<?, T> join, org.greenrobot.greendao.Property property, java.lang.Class<J> cls, org.greenrobot.greendao.Property property2) {
        return addJoin(join.tablePrefix, property, this.dao.getSession().getDao(cls), property2);
    }
}
