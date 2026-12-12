package O50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends O50.c {
    public b(java.lang.String str, java.lang.Character ch, boolean z) {
        super(str, ch, z, true);
        if (this.f.charAt(0) == '*') {
            return;
        }
        throw new java.lang.IllegalArgumentException("Pattern must have leading asterisk: " + str);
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
        int i3 = i2 - 1;
        while (length > 0) {
            if (str2.charAt(length) != str.charAt(i3)) {
                return false;
            }
            length--;
            i3--;
        }
        return true;
    }
}
