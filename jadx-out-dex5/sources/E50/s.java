package e50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum s {
    NULL,
    INT,
    LONG,
    FLOAT,
    DOUBLE,
    BOOLEAN,
    CHAR,
    STRING,
    ALL,
    PRIMITIVE;

    public static java.util.List<e50.s> allLiteralKinds() {
        java.util.ArrayList arrayList = new java.util.ArrayList(java.util.Arrays.asList(values()));
        arrayList.remove(ALL);
        arrayList.remove(PRIMITIVE);
        return arrayList;
    }

    public static java.util.List<e50.s> primitiveLiteralKinds() {
        return java.util.Arrays.asList(INT, LONG, FLOAT, DOUBLE, BOOLEAN, CHAR);
    }
}
