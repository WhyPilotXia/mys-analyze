package O50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends O50.a {
    public final boolean d;
    public final char e;
    public final java.lang.String f;

    public c(java.lang.String str, java.lang.Character ch, boolean z, boolean z2) {
        super(str, z);
        char cG = O50.e.g(ch);
        this.e = cG;
        str = z2 ? O50.e.e(str) : str;
        boolean z3 = false;
        if (str.length() != 0 && str.charAt(0) == cG) {
            z3 = true;
        }
        this.d = z3;
        if (z3) {
            this.f = str.substring(1);
        } else {
            this.f = str;
        }
    }

    @Override // N50.b
    public boolean a(java.lang.String str, int i, int i2) {
        java.lang.String str2 = this.f;
        int length = str2.length();
        if (length != i2 - i) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (str2.charAt(i3) != str.charAt(i3 + i)) {
                return false;
            }
        }
        return true;
    }

    @Override // N50.b
    public boolean b(java.lang.String str, boolean z, boolean z2) {
        boolean zA;
        int length = str.length();
        int i = (length <= 0 || str.charAt(0) != this.e) ? 0 : 1;
        if (z2) {
            int i2 = length - 1;
            int iLastIndexOf = str.lastIndexOf(this.e, i2);
            if (iLastIndexOf == i2) {
                iLastIndexOf = str.lastIndexOf(this.e, iLastIndexOf - 1);
                length--;
            }
            if (iLastIndexOf < i) {
                zA = a(str, i, length);
            } else {
                zA = !this.d && a(str, iLastIndexOf + 1, length);
            }
            return (zA && this.b) ? z : zA;
        }
        while (i < length) {
            int iIndexOf = str.indexOf(this.e, i);
            if (iIndexOf < 0) {
                iIndexOf = length;
            }
            if (iIndexOf > i && a(str, i, iIndexOf)) {
                return !this.b || z || iIndexOf < length;
            }
            if (this.d) {
                break;
            }
            i = iIndexOf + 1;
        }
        return false;
    }
}
