package org.greenrobot.greendao.internal;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class TableStatements {
    private final java.lang.String[] allColumns;
    private org.greenrobot.greendao.database.DatabaseStatement countStatement;
    private final org.greenrobot.greendao.database.Database db;
    private org.greenrobot.greendao.database.DatabaseStatement deleteStatement;
    private org.greenrobot.greendao.database.DatabaseStatement insertOrReplaceStatement;
    private org.greenrobot.greendao.database.DatabaseStatement insertStatement;
    private final java.lang.String[] pkColumns;
    private volatile java.lang.String selectAll;
    private volatile java.lang.String selectByKey;
    private volatile java.lang.String selectByRowId;
    private volatile java.lang.String selectKeys;
    private final java.lang.String tablename;
    private org.greenrobot.greendao.database.DatabaseStatement updateStatement;

    public TableStatements(org.greenrobot.greendao.database.Database database, java.lang.String str, java.lang.String[] strArr, java.lang.String[] strArr2) {
        this.db = database;
        this.tablename = str;
        this.allColumns = strArr;
        this.pkColumns = strArr2;
    }

    public org.greenrobot.greendao.database.DatabaseStatement getCountStatement() {
        if (this.countStatement == null) {
            this.countStatement = this.db.compileStatement(org.greenrobot.greendao.internal.SqlUtils.createSqlCount(this.tablename));
        }
        return this.countStatement;
    }

    public org.greenrobot.greendao.database.DatabaseStatement getDeleteStatement() {
        if (this.deleteStatement == null) {
            org.greenrobot.greendao.database.DatabaseStatement databaseStatementCompileStatement = this.db.compileStatement(org.greenrobot.greendao.internal.SqlUtils.createSqlDelete(this.tablename, this.pkColumns));
            synchronized (this) {
                try {
                    if (this.deleteStatement == null) {
                        this.deleteStatement = databaseStatementCompileStatement;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            if (this.deleteStatement != databaseStatementCompileStatement) {
                databaseStatementCompileStatement.close();
            }
        }
        return this.deleteStatement;
    }

    public org.greenrobot.greendao.database.DatabaseStatement getInsertOrReplaceStatement() {
        if (this.insertOrReplaceStatement == null) {
            org.greenrobot.greendao.database.DatabaseStatement databaseStatementCompileStatement = this.db.compileStatement(org.greenrobot.greendao.internal.SqlUtils.createSqlInsert("INSERT OR REPLACE INTO ", this.tablename, this.allColumns));
            synchronized (this) {
                try {
                    if (this.insertOrReplaceStatement == null) {
                        this.insertOrReplaceStatement = databaseStatementCompileStatement;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            if (this.insertOrReplaceStatement != databaseStatementCompileStatement) {
                databaseStatementCompileStatement.close();
            }
        }
        return this.insertOrReplaceStatement;
    }

    public org.greenrobot.greendao.database.DatabaseStatement getInsertStatement() {
        if (this.insertStatement == null) {
            org.greenrobot.greendao.database.DatabaseStatement databaseStatementCompileStatement = this.db.compileStatement(org.greenrobot.greendao.internal.SqlUtils.createSqlInsert("INSERT INTO ", this.tablename, this.allColumns));
            synchronized (this) {
                try {
                    if (this.insertStatement == null) {
                        this.insertStatement = databaseStatementCompileStatement;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            if (this.insertStatement != databaseStatementCompileStatement) {
                databaseStatementCompileStatement.close();
            }
        }
        return this.insertStatement;
    }

    public java.lang.String getSelectAll() {
        if (this.selectAll == null) {
            this.selectAll = org.greenrobot.greendao.internal.SqlUtils.createSqlSelect(this.tablename, "T", this.allColumns, false);
        }
        return this.selectAll;
    }

    public java.lang.String getSelectByKey() {
        if (this.selectByKey == null) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(getSelectAll());
            sb.append("WHERE ");
            org.greenrobot.greendao.internal.SqlUtils.appendColumnsEqValue(sb, "T", this.pkColumns);
            this.selectByKey = sb.toString();
        }
        return this.selectByKey;
    }

    public java.lang.String getSelectByRowId() {
        if (this.selectByRowId == null) {
            this.selectByRowId = getSelectAll() + "WHERE ROWID=?";
        }
        return this.selectByRowId;
    }

    public java.lang.String getSelectKeys() {
        if (this.selectKeys == null) {
            this.selectKeys = org.greenrobot.greendao.internal.SqlUtils.createSqlSelect(this.tablename, "T", this.pkColumns, false);
        }
        return this.selectKeys;
    }

    public org.greenrobot.greendao.database.DatabaseStatement getUpdateStatement() {
        if (this.updateStatement == null) {
            org.greenrobot.greendao.database.DatabaseStatement databaseStatementCompileStatement = this.db.compileStatement(org.greenrobot.greendao.internal.SqlUtils.createSqlUpdate(this.tablename, this.allColumns, this.pkColumns));
            synchronized (this) {
                try {
                    if (this.updateStatement == null) {
                        this.updateStatement = databaseStatementCompileStatement;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            if (this.updateStatement != databaseStatementCompileStatement) {
                databaseStatementCompileStatement.close();
            }
        }
        return this.updateStatement;
    }
}
