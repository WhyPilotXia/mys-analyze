package D50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    public static volatile /* synthetic */ int[] d;
    public final java.lang.String a;
    public final D50.a.EnumC0012a b;
    public final java.lang.String c;

    /* renamed from: D50.a$a, reason: collision with other inner class name */
    public enum EnumC0012a {
        SET,
        UNSET,
        UNSPECIFIED,
        CUSTOM;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static D50.a.EnumC0012a[] valuesCustom() {
            D50.a.EnumC0012a[] enumC0012aArrValuesCustom = values();
            int length = enumC0012aArrValuesCustom.length;
            D50.a.EnumC0012a[] enumC0012aArr = new D50.a.EnumC0012a[length];
            java.lang.System.arraycopy(enumC0012aArrValuesCustom, 0, enumC0012aArr, 0, length);
            return enumC0012aArr;
        }
    }

    public a(java.lang.String str, D50.a.EnumC0012a enumC0012a) {
        this(str, enumC0012a, null);
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = d;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[D50.a.EnumC0012a.valuesCustom().length];
        try {
            iArr2[D50.a.EnumC0012a.CUSTOM.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[D50.a.EnumC0012a.SET.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[D50.a.EnumC0012a.UNSET.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[D50.a.EnumC0012a.UNSPECIFIED.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        d = iArr2;
        return iArr2;
    }

    public java.lang.String b() {
        return this.a;
    }

    public D50.a.EnumC0012a c() {
        return this.b;
    }

    public java.lang.String d() {
        return this.c;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D50.a)) {
            return false;
        }
        D50.a aVar = (D50.a) obj;
        if (!this.a.equals(aVar.a) || this.b != aVar.b) {
            return false;
        }
        java.lang.String str = this.c;
        if (str == null) {
            if (aVar.c != null) {
                return false;
            }
        } else if (!str.equals(aVar.c)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() + 31) * 31) + this.b.hashCode()) * 31;
        java.lang.String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public java.lang.String toString() {
        int i = a()[this.b.ordinal()];
        if (i == 1) {
            return this.a;
        }
        if (i == 2) {
            return "-" + this.a;
        }
        if (i == 3) {
            return "!" + this.a;
        }
        return java.lang.String.valueOf(this.a) + "=" + this.c;
    }

    public a(java.lang.String str, D50.a.EnumC0012a enumC0012a, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.NullPointerException("The key of an attribute should not be null");
        }
        if (enumC0012a == null) {
            throw new java.lang.NullPointerException("The state of an attribute should not be null");
        }
        this.a = str;
        this.b = enumC0012a;
        this.c = str2;
    }

    public a(java.lang.String str, java.lang.String str2) {
        this(str, D50.a.EnumC0012a.CUSTOM, str2);
    }
}
