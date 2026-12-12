package Kt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public java.lang.String a;
    public java.lang.String b;
    public java.lang.String c;
    public java.lang.String d;
    public java.lang.String e;
    public java.lang.String f;
    public java.lang.String g;

    public b(java.util.Map<java.lang.String, java.lang.String> map, boolean z) {
        if (map == null) {
            return;
        }
        for (java.lang.String str : map.keySet()) {
            if (android.text.TextUtils.equals(str, "resultStatus")) {
                this.a = map.get(str);
            } else if (android.text.TextUtils.equals(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT)) {
                this.b = map.get(str);
            } else if (android.text.TextUtils.equals(str, "memo")) {
                this.c = map.get(str);
            }
        }
        for (java.lang.String str2 : this.b.split(Y30.i.b)) {
            if (str2.startsWith("alipay_open_id")) {
                this.f = i(h("alipay_open_id=", str2), z);
            } else if (str2.startsWith("auth_code")) {
                this.e = i(h("auth_code=", str2), z);
            } else if (str2.startsWith("result_code")) {
                this.d = i(h("result_code=", str2), z);
            } else if (str2.startsWith("target_id")) {
                this.g = i(h("target_id=", str2), z);
            }
        }
    }

    public java.lang.String a() {
        return this.f;
    }

    public java.lang.String b() {
        return this.e;
    }

    public java.lang.String c() {
        return this.c;
    }

    public java.lang.String d() {
        return this.b;
    }

    public java.lang.String e() {
        return this.d;
    }

    public java.lang.String f() {
        return this.a;
    }

    public java.lang.String g() {
        return this.g;
    }

    public final java.lang.String h(java.lang.String str, java.lang.String str2) {
        return str2.substring(str.length());
    }

    public final java.lang.String i(java.lang.String str, boolean z) {
        if (!z || android.text.TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.startsWith(q20.g.g)) {
            str = str.replaceFirst(q20.g.g, "");
        }
        return str.endsWith(q20.g.g) ? str.substring(0, str.length() - 1) : str;
    }

    public java.lang.String toString() {
        return "authCode={" + this.e + "}; resultStatus={" + this.a + "}; memo={" + this.c + "}; result={" + this.b + "}";
    }
}
