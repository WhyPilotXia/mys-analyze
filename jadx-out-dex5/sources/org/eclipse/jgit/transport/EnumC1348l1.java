package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.l1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum EnumC1348l1 {
    AUTO_FOLLOW(""),
    NO_TAGS("--no-tags"),
    FETCH_TAGS("--tags");

    private final java.lang.String option;

    EnumC1348l1(java.lang.String str) {
        this.option = str;
    }

    public static org.eclipse.jgit.transport.EnumC1348l1 fromOption(java.lang.String str) {
        if (str == null || str.length() == 0) {
            return AUTO_FOLLOW;
        }
        for (org.eclipse.jgit.transport.EnumC1348l1 enumC1348l1 : valuesCustom()) {
            if (enumC1348l1.option().equals(str)) {
                return enumC1348l1;
            }
        }
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().t6, str));
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static org.eclipse.jgit.transport.EnumC1348l1[] valuesCustom() {
        org.eclipse.jgit.transport.EnumC1348l1[] enumC1348l1ArrValuesCustom = values();
        int length = enumC1348l1ArrValuesCustom.length;
        org.eclipse.jgit.transport.EnumC1348l1[] enumC1348l1Arr = new org.eclipse.jgit.transport.EnumC1348l1[length];
        java.lang.System.arraycopy(enumC1348l1ArrValuesCustom, 0, enumC1348l1Arr, 0, length);
        return enumC1348l1Arr;
    }

    public java.lang.String option() {
        return this.option;
    }
}
