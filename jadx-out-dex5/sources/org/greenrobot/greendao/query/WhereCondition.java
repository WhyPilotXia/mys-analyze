package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface WhereCondition {
    void appendTo(java.lang.StringBuilder sb, java.lang.String str);

    void appendValuesTo(java.util.List<java.lang.Object> list);

    public static class StringCondition extends org.greenrobot.greendao.query.WhereCondition.AbstractCondition {
        protected final java.lang.String string;

        public StringCondition(java.lang.String str) {
            this.string = str;
        }

        @Override // org.greenrobot.greendao.query.WhereCondition
        public void appendTo(java.lang.StringBuilder sb, java.lang.String str) {
            sb.append(this.string);
        }

        public StringCondition(java.lang.String str, java.lang.Object obj) {
            super(obj);
            this.string = str;
        }

        public StringCondition(java.lang.String str, java.lang.Object... objArr) {
            super(objArr);
            this.string = str;
        }
    }

    public static class PropertyCondition extends org.greenrobot.greendao.query.WhereCondition.AbstractCondition {
        public final java.lang.String op;
        public final org.greenrobot.greendao.Property property;

        public PropertyCondition(org.greenrobot.greendao.Property property, java.lang.String str) {
            this.property = property;
            this.op = str;
        }

        private static java.lang.Object checkValueForType(org.greenrobot.greendao.Property property, java.lang.Object obj) {
            if (obj != null && obj.getClass().isArray()) {
                throw new org.greenrobot.greendao.DaoException("Illegal value: found array, but simple object required");
            }
            java.lang.Class<?> cls = property.type;
            if (cls == java.util.Date.class) {
                if (obj instanceof java.util.Date) {
                    return java.lang.Long.valueOf(((java.util.Date) obj).getTime());
                }
                if (obj instanceof java.lang.Long) {
                    return obj;
                }
                throw new org.greenrobot.greendao.DaoException("Illegal date value: expected java.util.Date or Long for value " + obj);
            }
            if (cls == java.lang.Boolean.TYPE || cls == java.lang.Boolean.class) {
                if (obj instanceof java.lang.Boolean) {
                    return java.lang.Integer.valueOf(((java.lang.Boolean) obj).booleanValue() ? 1 : 0);
                }
                if (obj instanceof java.lang.Number) {
                    int iIntValue = ((java.lang.Number) obj).intValue();
                    if (iIntValue != 0 && iIntValue != 1) {
                        throw new org.greenrobot.greendao.DaoException("Illegal boolean value: numbers must be 0 or 1, but was " + obj);
                    }
                } else if (obj instanceof java.lang.String) {
                    java.lang.String str = (java.lang.String) obj;
                    if ("TRUE".equalsIgnoreCase(str)) {
                        return 1;
                    }
                    if ("FALSE".equalsIgnoreCase(str)) {
                        return 0;
                    }
                    throw new org.greenrobot.greendao.DaoException("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + obj);
                }
            }
            return obj;
        }

        private static java.lang.Object[] checkValuesForType(org.greenrobot.greendao.Property property, java.lang.Object[] objArr) {
            for (int i = 0; i < objArr.length; i++) {
                objArr[i] = checkValueForType(property, objArr[i]);
            }
            return objArr;
        }

        @Override // org.greenrobot.greendao.query.WhereCondition
        public void appendTo(java.lang.StringBuilder sb, java.lang.String str) {
            org.greenrobot.greendao.internal.SqlUtils.appendProperty(sb, str, this.property).append(this.op);
        }

        public PropertyCondition(org.greenrobot.greendao.Property property, java.lang.String str, java.lang.Object obj) {
            super(checkValueForType(property, obj));
            this.property = property;
            this.op = str;
        }

        public PropertyCondition(org.greenrobot.greendao.Property property, java.lang.String str, java.lang.Object[] objArr) {
            super(checkValuesForType(property, objArr));
            this.property = property;
            this.op = str;
        }
    }

    public static abstract class AbstractCondition implements org.greenrobot.greendao.query.WhereCondition {
        protected final boolean hasSingleValue;
        protected final java.lang.Object value;
        protected final java.lang.Object[] values;

        public AbstractCondition() {
            this.hasSingleValue = false;
            this.value = null;
            this.values = null;
        }

        @Override // org.greenrobot.greendao.query.WhereCondition
        public void appendValuesTo(java.util.List<java.lang.Object> list) {
            if (this.hasSingleValue) {
                list.add(this.value);
                return;
            }
            java.lang.Object[] objArr = this.values;
            if (objArr != null) {
                for (java.lang.Object obj : objArr) {
                    list.add(obj);
                }
            }
        }

        public AbstractCondition(java.lang.Object obj) {
            this.value = obj;
            this.hasSingleValue = true;
            this.values = null;
        }

        public AbstractCondition(java.lang.Object[] objArr) {
            this.value = null;
            this.hasSingleValue = false;
            this.values = objArr;
        }
    }
}
