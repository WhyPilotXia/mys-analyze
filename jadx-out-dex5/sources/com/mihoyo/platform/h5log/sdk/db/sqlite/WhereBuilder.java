package com.mihoyo.platform.h5log.sdk.db.sqlite;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class WhereBuilder {
    private final java.util.List<java.lang.String> whereItems = new java.util.ArrayList();

    private WhereBuilder() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v8 */
    private void appendCondition(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.Object obj) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (this.whereItems.size() > 0) {
            sb.append(org.eclipse.jgit.transport.M.c);
        }
        if (!android.text.TextUtils.isEmpty(str)) {
            sb.append(str + org.eclipse.jgit.transport.M.c);
        }
        sb.append(str2);
        if ("!=".equals(str3)) {
            str3 = "<>";
        } else if ("==".equals(str3)) {
            str3 = "=";
        }
        if (obj != null) {
            sb.append(org.eclipse.jgit.transport.M.c + str3 + org.eclipse.jgit.transport.M.c);
            int i = 0;
            ?? arrayList = 0;
            ?? arrayList2 = 0;
            if ("IN".equalsIgnoreCase(str3)) {
                if (obj instanceof java.lang.Iterable) {
                    arrayList2 = (java.lang.Iterable) obj;
                } else if (obj.getClass().isArray()) {
                    arrayList2 = new java.util.ArrayList();
                    int length = java.lang.reflect.Array.getLength(obj);
                    while (i < length) {
                        arrayList2.add(java.lang.reflect.Array.get(obj, i));
                        i++;
                    }
                }
                if (arrayList2 == 0) {
                    throw new java.lang.IllegalArgumentException("value must be an Array or an Iterable.");
                }
                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer("(");
                java.util.Iterator it = ((java.lang.Iterable) arrayList2).iterator();
                while (it.hasNext()) {
                    java.lang.Object objConvert2DbColumnValueIfNeeded = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.convert2DbColumnValueIfNeeded(it.next());
                    if (com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType.TEXT.equals(com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverterFactory.getDbColumnType(objConvert2DbColumnValueIfNeeded.getClass()))) {
                        java.lang.String string = objConvert2DbColumnValueIfNeeded.toString();
                        if (string.indexOf(39) != -1) {
                            string = string.replace("'", "''");
                        }
                        stringBuffer.append("'" + string + "'");
                    } else {
                        stringBuffer.append(objConvert2DbColumnValueIfNeeded);
                    }
                    stringBuffer.append(",");
                }
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                stringBuffer.append(")");
                sb.append(stringBuffer.toString());
            } else if ("BETWEEN".equalsIgnoreCase(str3)) {
                if (obj instanceof java.lang.Iterable) {
                    arrayList = (java.lang.Iterable) obj;
                } else if (obj.getClass().isArray()) {
                    arrayList = new java.util.ArrayList();
                    int length2 = java.lang.reflect.Array.getLength(obj);
                    while (i < length2) {
                        arrayList.add(java.lang.reflect.Array.get(obj, i));
                        i++;
                    }
                }
                if (arrayList == 0) {
                    throw new java.lang.IllegalArgumentException("value must be an Array or an Iterable.");
                }
                java.util.Iterator it2 = ((java.lang.Iterable) arrayList).iterator();
                if (!it2.hasNext()) {
                    throw new java.lang.IllegalArgumentException("value must have tow items.");
                }
                java.lang.Object next = it2.next();
                if (!it2.hasNext()) {
                    throw new java.lang.IllegalArgumentException("value must have tow items.");
                }
                java.lang.Object next2 = it2.next();
                java.lang.Object objConvert2DbColumnValueIfNeeded2 = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.convert2DbColumnValueIfNeeded(next);
                java.lang.Object objConvert2DbColumnValueIfNeeded3 = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.convert2DbColumnValueIfNeeded(next2);
                if (com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType.TEXT.equals(com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverterFactory.getDbColumnType(objConvert2DbColumnValueIfNeeded2.getClass()))) {
                    java.lang.String string2 = objConvert2DbColumnValueIfNeeded2.toString();
                    if (string2.indexOf(39) != -1) {
                        string2 = string2.replace("'", "''");
                    }
                    java.lang.String string3 = objConvert2DbColumnValueIfNeeded3.toString();
                    if (string3.indexOf(39) != -1) {
                        string3 = string3.replace("'", "''");
                    }
                    sb.append("'" + string2 + "'");
                    sb.append(" AND ");
                    sb.append("'" + string3 + "'");
                } else {
                    sb.append(objConvert2DbColumnValueIfNeeded2);
                    sb.append(" AND ");
                    sb.append(objConvert2DbColumnValueIfNeeded3);
                }
            } else {
                java.lang.Object objConvert2DbColumnValueIfNeeded4 = com.mihoyo.platform.h5log.sdk.db.table.ColumnUtils.convert2DbColumnValueIfNeeded(obj);
                if (com.mihoyo.platform.h5log.sdk.db.sqlite.ColumnDbType.TEXT.equals(com.mihoyo.platform.h5log.sdk.db.converter.ColumnConverterFactory.getDbColumnType(objConvert2DbColumnValueIfNeeded4.getClass()))) {
                    java.lang.String string4 = objConvert2DbColumnValueIfNeeded4.toString();
                    if (string4.indexOf(39) != -1) {
                        string4 = string4.replace("'", "''");
                    }
                    sb.append("'" + string4 + "'");
                } else {
                    sb.append(objConvert2DbColumnValueIfNeeded4);
                }
            }
        } else if ("=".equals(str3)) {
            sb.append(" IS NULL");
        } else if ("<>".equals(str3)) {
            sb.append(" IS NOT NULL");
        } else {
            sb.append(org.eclipse.jgit.transport.M.c + str3 + " NULL");
        }
        this.whereItems.add(sb.toString());
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder b() {
        return new com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder();
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder and(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        appendCondition(this.whereItems.size() == 0 ? null : "AND", str, str2, obj);
        return this;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder expr(java.lang.String str) {
        this.whereItems.add(org.eclipse.jgit.transport.M.c + str);
        return this;
    }

    public int getWhereItemSize() {
        return this.whereItems.size();
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder or(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        appendCondition(this.whereItems.size() == 0 ? null : "OR", str, str2, obj);
        return this;
    }

    public java.lang.String toString() {
        if (this.whereItems.size() == 0) {
            return "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator<java.lang.String> it = this.whereItems.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    public static com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder b(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder whereBuilder = new com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder();
        whereBuilder.appendCondition(null, str, str2, obj);
        return whereBuilder;
    }

    public com.mihoyo.platform.h5log.sdk.db.sqlite.WhereBuilder expr(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        appendCondition(null, str, str2, obj);
        return this;
    }
}
