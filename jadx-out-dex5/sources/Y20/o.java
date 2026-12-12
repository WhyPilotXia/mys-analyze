package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o {
    public static java.lang.String a(java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.lang.String name = new java.io.File(str).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf < 0 ? name : name.substring(0, iLastIndexOf);
    }

    public static java.lang.String b(java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.lang.String name = new java.io.File(str).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf < 0 ? "" : name.substring(iLastIndexOf + 1);
    }
}
