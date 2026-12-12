package C20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h {
    public final java.util.Map<java.lang.String, java.lang.String> a = new java.util.HashMap();
    public final java.util.Map<java.lang.String, java.lang.String> b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final java.lang.String g;

    public h(java.util.Map<java.lang.String, java.lang.String> map, java.lang.String str) {
        this.b = java.util.Collections.unmodifiableMap(map);
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
            int length = entry.getKey().length();
            i = length > i ? length : i;
            i2 = length < i2 ? length : i2;
            java.lang.String value = entry.getValue();
            int length2 = value.length();
            if (length2 > 0) {
                if (!this.a.containsKey(value)) {
                    this.a.put(value, entry.getKey());
                }
                i4 = length2 > i4 ? length2 : i4;
                if (length2 < i3) {
                    i3 = length2;
                }
            }
        }
        this.c = i;
        this.e = i4;
        this.d = i2;
        this.f = i3;
        this.g = str;
    }

    public java.lang.String a(java.lang.String str) {
        java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ENGLISH);
        int length = lowerCase.length();
        for (int i = this.f; i <= this.e && i < length; i++) {
            int i2 = length - i;
            java.lang.String str2 = this.a.get(lowerCase.substring(i2));
            if (str2 != null) {
                return str.substring(0, i2) + str2;
            }
        }
        return str + this.g;
    }

    public java.lang.String b(java.lang.String str) {
        java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ENGLISH);
        int length = lowerCase.length();
        for (int i = this.d; i <= this.c && i < length; i++) {
            int i2 = length - i;
            java.lang.String str2 = this.b.get(lowerCase.substring(i2));
            if (str2 != null) {
                return str.substring(0, i2) + str2;
            }
        }
        return str;
    }

    public boolean c(java.lang.String str) {
        java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ENGLISH);
        int length = lowerCase.length();
        for (int i = this.d; i <= this.c && i < length; i++) {
            if (this.b.containsKey(lowerCase.substring(length - i))) {
                return true;
            }
        }
        return false;
    }
}
