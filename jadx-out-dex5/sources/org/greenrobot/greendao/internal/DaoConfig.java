package org.greenrobot.greendao.internal;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class DaoConfig implements java.lang.Cloneable {
    public final java.lang.String[] allColumns;
    public final org.greenrobot.greendao.database.Database db;
    private org.greenrobot.greendao.identityscope.IdentityScope<?, ?> identityScope;
    public final boolean keyIsNumeric;
    public final java.lang.String[] nonPkColumns;
    public final java.lang.String[] pkColumns;
    public final org.greenrobot.greendao.Property pkProperty;
    public final org.greenrobot.greendao.Property[] properties;
    public final org.greenrobot.greendao.internal.TableStatements statements;
    public final java.lang.String tablename;

    public DaoConfig(org.greenrobot.greendao.database.Database database, java.lang.Class<? extends org.greenrobot.greendao.AbstractDao<?, ?>> cls) {
        this.db = database;
        try {
            this.tablename = (java.lang.String) cls.getField("TABLENAME").get(null);
            org.greenrobot.greendao.Property[] propertyArrReflectProperties = reflectProperties(cls);
            this.properties = propertyArrReflectProperties;
            this.allColumns = new java.lang.String[propertyArrReflectProperties.length];
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            org.greenrobot.greendao.Property property = null;
            for (int i = 0; i < propertyArrReflectProperties.length; i++) {
                org.greenrobot.greendao.Property property2 = propertyArrReflectProperties[i];
                java.lang.String str = property2.columnName;
                this.allColumns[i] = str;
                if (property2.primaryKey) {
                    arrayList.add(str);
                    property = property2;
                } else {
                    arrayList2.add(str);
                }
            }
            this.nonPkColumns = (java.lang.String[]) arrayList2.toArray(new java.lang.String[arrayList2.size()]);
            java.lang.String[] strArr = (java.lang.String[]) arrayList.toArray(new java.lang.String[arrayList.size()]);
            this.pkColumns = strArr;
            org.greenrobot.greendao.Property property3 = strArr.length == 1 ? property : null;
            this.pkProperty = property3;
            this.statements = new org.greenrobot.greendao.internal.TableStatements(database, this.tablename, this.allColumns, strArr);
            if (property3 == null) {
                this.keyIsNumeric = false;
            } else {
                java.lang.Class<?> cls2 = property3.type;
                this.keyIsNumeric = cls2.equals(java.lang.Long.TYPE) || cls2.equals(java.lang.Long.class) || cls2.equals(java.lang.Integer.TYPE) || cls2.equals(java.lang.Integer.class) || cls2.equals(java.lang.Short.TYPE) || cls2.equals(java.lang.Short.class) || cls2.equals(java.lang.Byte.TYPE) || cls2.equals(java.lang.Byte.class);
            }
        } catch (java.lang.Exception e) {
            throw new org.greenrobot.greendao.DaoException("Could not init DAOConfig", e);
        }
    }

    private static org.greenrobot.greendao.Property[] reflectProperties(java.lang.Class<? extends org.greenrobot.greendao.AbstractDao<?, ?>> cls) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException {
        java.lang.reflect.Field[] declaredFields = java.lang.Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.reflect.Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                java.lang.Object obj = field.get(null);
                if (obj instanceof org.greenrobot.greendao.Property) {
                    arrayList.add((org.greenrobot.greendao.Property) obj);
                }
            }
        }
        org.greenrobot.greendao.Property[] propertyArr = new org.greenrobot.greendao.Property[arrayList.size()];
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            org.greenrobot.greendao.Property property = (org.greenrobot.greendao.Property) it.next();
            int i = property.ordinal;
            if (propertyArr[i] != null) {
                throw new org.greenrobot.greendao.DaoException("Duplicate property ordinals");
            }
            propertyArr[i] = property;
        }
        return propertyArr;
    }

    public void clearIdentityScope() {
        org.greenrobot.greendao.identityscope.IdentityScope<?, ?> identityScope = this.identityScope;
        if (identityScope != null) {
            identityScope.clear();
        }
    }

    public org.greenrobot.greendao.identityscope.IdentityScope<?, ?> getIdentityScope() {
        return this.identityScope;
    }

    public void initIdentityScope(org.greenrobot.greendao.identityscope.IdentityScopeType identityScopeType) {
        if (identityScopeType == org.greenrobot.greendao.identityscope.IdentityScopeType.None) {
            this.identityScope = null;
            return;
        }
        if (identityScopeType != org.greenrobot.greendao.identityscope.IdentityScopeType.Session) {
            throw new java.lang.IllegalArgumentException("Unsupported type: " + identityScopeType);
        }
        if (this.keyIsNumeric) {
            this.identityScope = new org.greenrobot.greendao.identityscope.IdentityScopeLong();
        } else {
            this.identityScope = new org.greenrobot.greendao.identityscope.IdentityScopeObject();
        }
    }

    public void setIdentityScope(org.greenrobot.greendao.identityscope.IdentityScope<?, ?> identityScope) {
        this.identityScope = identityScope;
    }

    public org.greenrobot.greendao.internal.DaoConfig clone() {
        return new org.greenrobot.greendao.internal.DaoConfig(this);
    }

    public DaoConfig(org.greenrobot.greendao.internal.DaoConfig daoConfig) {
        this.db = daoConfig.db;
        this.tablename = daoConfig.tablename;
        this.properties = daoConfig.properties;
        this.allColumns = daoConfig.allColumns;
        this.pkColumns = daoConfig.pkColumns;
        this.nonPkColumns = daoConfig.nonPkColumns;
        this.pkProperty = daoConfig.pkProperty;
        this.statements = daoConfig.statements;
        this.keyIsNumeric = daoConfig.keyIsNumeric;
    }
}
