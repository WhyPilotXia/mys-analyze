package org.greenrobot.greendao.internal;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class SqlUtils {
    private static final char[] HEX_ARRAY = org.eclipse.jgit.transport.L.b.toCharArray();

    public static java.lang.StringBuilder appendColumn(java.lang.StringBuilder sb, java.lang.String str) {
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        return sb;
    }

    public static java.lang.StringBuilder appendColumns(java.lang.StringBuilder sb, java.lang.String str, java.lang.String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            appendColumn(sb, str, strArr[i]);
            if (i < length - 1) {
                sb.append(v40.C1658g.c);
            }
        }
        return sb;
    }

    public static java.lang.StringBuilder appendColumnsEqValue(java.lang.StringBuilder sb, java.lang.String str, java.lang.String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            appendColumn(sb, str, strArr[i]).append(r20.d.c);
            if (i < strArr.length - 1) {
                sb.append(v40.C1658g.c);
            }
        }
        return sb;
    }

    public static java.lang.StringBuilder appendColumnsEqualPlaceholders(java.lang.StringBuilder sb, java.lang.String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            appendColumn(sb, strArr[i]).append(r20.d.c);
            if (i < strArr.length - 1) {
                sb.append(v40.C1658g.c);
            }
        }
        return sb;
    }

    public static java.lang.StringBuilder appendPlaceholders(java.lang.StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < i - 1) {
                sb.append("?,");
            } else {
                sb.append('?');
            }
        }
        return sb;
    }

    public static java.lang.StringBuilder appendProperty(java.lang.StringBuilder sb, java.lang.String str, org.greenrobot.greendao.Property property) {
        if (str != null) {
            sb.append(str);
            sb.append('.');
        }
        sb.append('\"');
        sb.append(property.columnName);
        sb.append('\"');
        return sb;
    }

    public static java.lang.String createSqlCount(java.lang.String str) {
        return "SELECT COUNT(*) FROM \"" + str + '\"';
    }

    public static java.lang.String createSqlDelete(java.lang.String str, java.lang.String[] strArr) {
        java.lang.String str2 = '\"' + str + '\"';
        java.lang.StringBuilder sb = new java.lang.StringBuilder("DELETE FROM ");
        sb.append(str2);
        if (strArr != null && strArr.length > 0) {
            sb.append(" WHERE ");
            appendColumnsEqValue(sb, str2, strArr);
        }
        return sb.toString();
    }

    public static java.lang.String createSqlInsert(java.lang.String str, java.lang.String str2, java.lang.String[] strArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
        sb.append('\"');
        sb.append(str2);
        sb.append('\"');
        sb.append(" (");
        appendColumns(sb, strArr);
        sb.append(") VALUES (");
        appendPlaceholders(sb, strArr.length);
        sb.append(')');
        return sb.toString();
    }

    public static java.lang.String createSqlSelect(java.lang.String str, java.lang.String str2, java.lang.String[] strArr, boolean z) {
        if (str2 == null || str2.length() < 0) {
            throw new org.greenrobot.greendao.DaoException("Table alias required");
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(z ? "SELECT DISTINCT " : "SELECT ");
        appendColumns(sb, str2, strArr).append(" FROM ");
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        return sb.toString();
    }

    public static java.lang.String createSqlSelectCountStar(java.lang.String str, java.lang.String str2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("SELECT COUNT(*) FROM ");
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        sb.append(' ');
        if (str2 != null) {
            sb.append(str2);
            sb.append(' ');
        }
        return sb.toString();
    }

    public static java.lang.String createSqlUpdate(java.lang.String str, java.lang.String[] strArr, java.lang.String[] strArr2) {
        java.lang.String str2 = '\"' + str + '\"';
        java.lang.StringBuilder sb = new java.lang.StringBuilder("UPDATE ");
        sb.append(str2);
        sb.append(" SET ");
        appendColumnsEqualPlaceholders(sb, strArr);
        sb.append(" WHERE ");
        appendColumnsEqValue(sb, str2, strArr2);
        return sb.toString();
    }

    public static java.lang.String escapeBlobArgument(byte[] bArr) {
        return "X'" + toHex(bArr) + '\'';
    }

    public static java.lang.String toHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = b & v60.C1740a.b;
            int i3 = i * 2;
            char[] cArr2 = HEX_ARRAY;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[b & 15];
        }
        return new java.lang.String(cArr);
    }

    public static java.lang.StringBuilder appendColumn(java.lang.StringBuilder sb, java.lang.String str, java.lang.String str2) {
        sb.append(str);
        sb.append(".\"");
        sb.append(str2);
        sb.append('\"');
        return sb;
    }

    public static java.lang.StringBuilder appendColumns(java.lang.StringBuilder sb, java.lang.String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            sb.append('\"');
            sb.append(strArr[i]);
            sb.append('\"');
            if (i < length - 1) {
                sb.append(v40.C1658g.c);
            }
        }
        return sb;
    }
}
