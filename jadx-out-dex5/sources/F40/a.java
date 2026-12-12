package F40;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 F40.a, still in use, count: 1, list:
  (r0v0 F40.a) from 0x009c: FILLED_NEW_ARRAY (r0v0 F40.a), (r1v1 F40.a), (r3v3 F40.a), (r12v1 F40.a), (r13v1 F40.a) A[WRAPPED] elemType: F40.a
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    GENERAL("bBhHsS", null),
    CHAR("cC", java.lang.Character.class, java.lang.Byte.class, java.lang.Short.class, java.lang.Integer.class),
    INT("doxX", java.lang.Byte.class, java.lang.Short.class, java.lang.Integer.class, java.lang.Long.class, java.math.BigInteger.class),
    FLOAT("eEfgGaA", java.lang.Float.class, java.lang.Double.class, java.math.BigDecimal.class),
    TIME("tT", java.lang.Long.class, java.util.Calendar.class, java.util.Date.class),
    CHAR_AND_INT(null, java.lang.Byte.class, java.lang.Short.class, java.lang.Integer.class),
    INT_AND_TIME(null, java.lang.Long.class),
    NULL(null, new java.lang.Class[0]),
    UNUSED(null, null);

    private static final F40.a[] conversionCategoriesForIntersect;
    private static final F40.a[] conversionCategoriesForUnion;
    private static final F40.a[] conversionCategoriesWithChar;
    public final java.lang.String chars;
    public final java.lang.Class<?>[] types;

    static {
        F40.a aVar = CHAR;
        F40.a aVar2 = INT;
        F40.a aVar3 = FLOAT;
        F40.a aVar4 = TIME;
        F40.a aVar5 = CHAR_AND_INT;
        F40.a aVar6 = INT_AND_TIME;
        F40.a aVar7 = NULL;
        conversionCategoriesWithChar = new F40.a[]{aVar, aVar, aVar2, aVar3, aVar4};
        conversionCategoriesForIntersect = new F40.a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
        conversionCategoriesForUnion = new F40.a[]{aVar7, aVar5, aVar6, aVar, aVar2, aVar3, aVar4};
    }

    private a(java.lang.String str, java.lang.Class... clsArr) {
        this.chars = str;
        if (clsArr == null) {
            this.types = clsArr;
            return;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(clsArr.length);
        for (java.lang.Class cls : clsArr) {
            arrayList.add(cls);
            java.lang.Class<? extends java.lang.Object> clsUnwrapPrimitive = unwrapPrimitive(cls);
            if (clsUnwrapPrimitive != null) {
                arrayList.add(clsUnwrapPrimitive);
            }
        }
        this.types = (java.lang.Class[]) arrayList.toArray(new java.lang.Class[arrayList.size()]);
    }

    private static <E> java.util.Set<E> arrayToSet(E[] eArr) {
        return new java.util.HashSet(java.util.Arrays.asList(eArr));
    }

    public static F40.a fromConversionChar(char c) {
        for (F40.a aVar : conversionCategoriesWithChar) {
            if (aVar.chars.contains(java.lang.String.valueOf(c))) {
                return aVar;
            }
        }
        throw new java.lang.IllegalArgumentException("Bad conversion character " + c);
    }

    public static F40.a intersect(F40.a aVar, F40.a aVar2) {
        F40.a aVar3 = UNUSED;
        if (aVar == aVar3) {
            return aVar2;
        }
        if (aVar2 == aVar3) {
            return aVar;
        }
        F40.a aVar4 = GENERAL;
        if (aVar == aVar4) {
            return aVar2;
        }
        if (aVar2 == aVar4) {
            return aVar;
        }
        java.util.Set setArrayToSet = arrayToSet(aVar.types);
        setArrayToSet.retainAll(arrayToSet(aVar2.types));
        for (F40.a aVar5 : conversionCategoriesForIntersect) {
            if (arrayToSet(aVar5.types).equals(setArrayToSet)) {
                return aVar5;
            }
        }
        throw new java.lang.RuntimeException();
    }

    public static boolean isSubsetOf(F40.a aVar, F40.a aVar2) {
        return intersect(aVar, aVar2) == aVar;
    }

    public static F40.a union(F40.a aVar, F40.a aVar2) {
        F40.a aVar3 = UNUSED;
        if (aVar == aVar3 || aVar2 == aVar3 || aVar == (aVar3 = GENERAL) || aVar2 == aVar3) {
            return aVar3;
        }
        F40.a aVar4 = CHAR_AND_INT;
        if ((aVar == aVar4 && aVar2 == INT_AND_TIME) || (aVar == INT_AND_TIME && aVar2 == aVar4)) {
            return INT;
        }
        java.util.Set setArrayToSet = arrayToSet(aVar.types);
        setArrayToSet.addAll(arrayToSet(aVar2.types));
        for (F40.a aVar5 : conversionCategoriesForUnion) {
            if (arrayToSet(aVar5.types).equals(setArrayToSet)) {
                return aVar5;
            }
        }
        return GENERAL;
    }

    private static java.lang.Class<? extends java.lang.Object> unwrapPrimitive(java.lang.Class<?> cls) {
        if (cls == java.lang.Byte.class) {
            return java.lang.Byte.TYPE;
        }
        if (cls == java.lang.Character.class) {
            return java.lang.Character.TYPE;
        }
        if (cls == java.lang.Short.class) {
            return java.lang.Short.TYPE;
        }
        if (cls == java.lang.Integer.class) {
            return java.lang.Integer.TYPE;
        }
        if (cls == java.lang.Long.class) {
            return java.lang.Long.TYPE;
        }
        if (cls == java.lang.Float.class) {
            return java.lang.Float.TYPE;
        }
        if (cls == java.lang.Double.class) {
            return java.lang.Double.TYPE;
        }
        if (cls == java.lang.Boolean.class) {
            return java.lang.Boolean.TYPE;
        }
        return null;
    }

    public static F40.a valueOf(java.lang.String str) {
        return (F40.a) java.lang.Enum.valueOf(F40.a.class, str);
    }

    public static F40.a[] values() {
        return (F40.a[]) $VALUES.clone();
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
    @d50.InterfaceC0691d
    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(name());
        sb.append(" conversion category");
        java.lang.Class<?>[] clsArr = this.types;
        if (clsArr == null || clsArr.length == 0) {
            return sb.toString();
        }
        java.util.StringJoiner stringJoiner = new java.util.StringJoiner(org.slf4j.helpers.c.f, "(one of: ", ")");
        for (java.lang.Class<?> cls : this.types) {
            stringJoiner.add(cls.getSimpleName());
        }
        sb.append(org.eclipse.jgit.transport.M.c);
        sb.append(stringJoiner);
        return sb.toString();
    }
}
