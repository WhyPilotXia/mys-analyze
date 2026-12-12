package O50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends O50.c {
    public f(java.lang.String str, java.lang.Character ch, boolean z) {
        super(str, ch, z, true);
        java.lang.String str2 = this.f;
        if (str2.charAt(str2.length() - 1) == '*') {
            return;
        }
        throw new java.lang.IllegalArgumentException("Pattern must have trailing asterisk: " + str);
    }

    @Override // O50.c, N50.b
    public boolean a(java.lang.String str, int i, int i2) {
        java.lang.String str2 = this.f;
        int length = str2.length() - 1;
        if (length == 0) {
            return true;
        }
        if (length > i2 - i) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (str2.charAt(i3) != str.charAt(i3 + i)) {
                return false;
            }
        }
        return true;
    }
}
