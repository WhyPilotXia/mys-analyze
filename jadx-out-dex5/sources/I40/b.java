package I40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum b {
    UNUSED(null, null),
    GENERAL(null, null),
    DATE(new java.lang.Class[]{java.util.Date.class, java.lang.Number.class}, new java.lang.String[]{"date", "time"}),
    NUMBER(new java.lang.Class[]{java.lang.Number.class}, new java.lang.String[]{"number", "choice"});

    private static final I40.b[] conversionCategoriesForIntersect;
    private static final I40.b[] namedCategories;
    public final java.lang.String[] strings;
    public final java.lang.Class<?>[] types;

    static {
        I40.b bVar = DATE;
        I40.b bVar2 = NUMBER;
        namedCategories = new I40.b[]{bVar, bVar2};
        conversionCategoriesForIntersect = new I40.b[]{bVar, bVar2};
    }

    b(java.lang.Class[] clsArr, java.lang.String[] strArr) {
        this.types = clsArr;
        this.strings = strArr;
    }

    private static <E> java.util.Set<E> arrayToSet(E[] eArr) {
        return new java.util.HashSet(java.util.Arrays.asList(eArr));
    }

    public static I40.b intersect(I40.b bVar, I40.b bVar2) {
        I40.b bVar3 = UNUSED;
        if (bVar == bVar3) {
            return bVar2;
        }
        if (bVar2 == bVar3) {
            return bVar;
        }
        I40.b bVar4 = GENERAL;
        if (bVar == bVar4) {
            return bVar2;
        }
        if (bVar2 == bVar4) {
            return bVar;
        }
        java.util.Set setArrayToSet = arrayToSet(bVar.types);
        setArrayToSet.retainAll(arrayToSet(bVar2.types));
        for (I40.b bVar5 : conversionCategoriesForIntersect) {
            if (arrayToSet(bVar5.types).equals(setArrayToSet)) {
                return bVar5;
            }
        }
        throw new java.lang.RuntimeException();
    }

    public static boolean isSubsetOf(I40.b bVar, I40.b bVar2) {
        return intersect(bVar, bVar2) == bVar;
    }

    public static I40.b stringToI18nConversionCategory(java.lang.String str) {
        java.lang.String lowerCase = str.toLowerCase();
        for (I40.b bVar : namedCategories) {
            for (java.lang.String str2 : bVar.strings) {
                if (str2.equals(lowerCase)) {
                    return bVar;
                }
            }
        }
        throw new java.lang.IllegalArgumentException("Invalid format type " + lowerCase);
    }

    public static I40.b union(I40.b bVar, I40.b bVar2) {
        I40.b bVar3 = UNUSED;
        return (bVar == bVar3 || bVar2 == bVar3 || bVar == (bVar3 = GENERAL) || bVar2 == bVar3 || bVar == (bVar3 = DATE) || bVar2 == bVar3) ? bVar3 : NUMBER;
    }

    public boolean isAssignableFrom(java.lang.Class<?> cls) {
        java.lang.Class<?>[] clsArr = this.types;
        if (clsArr == null || cls == java.lang.Void.TYPE) {
            return true;
        }
        for (java.lang.Class<?> cls2 : clsArr) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(name());
        if (this.types == null) {
            sb.append(" conversion category (all types)");
        } else {
            java.util.StringJoiner stringJoiner = new java.util.StringJoiner(org.slf4j.helpers.c.f, " conversion category (one of: ", ")");
            for (java.lang.Class<?> cls : this.types) {
                stringJoiner.add(cls.getCanonicalName());
            }
            sb.append(stringJoiner);
        }
        return sb.toString();
    }
}
