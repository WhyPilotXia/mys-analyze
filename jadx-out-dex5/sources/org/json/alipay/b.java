package org.json.alipay;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public static final java.lang.Object a = new org.json.alipay.b.a(0);
    public java.util.Map b;

    public static final class a {
        public a() {
        }

        public final java.lang.Object clone() {
            return this;
        }

        public final boolean equals(java.lang.Object obj) {
            return obj == null || obj == this;
        }

        public final java.lang.String toString() {
            return "null";
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public b() {
        this.b = new java.util.HashMap();
    }

    public static void b(java.lang.Object obj) throws org.json.alipay.JSONException {
        if (obj != null) {
            if (obj instanceof java.lang.Double) {
                java.lang.Double d = (java.lang.Double) obj;
                if (d.isInfinite() || d.isNaN()) {
                    throw new org.json.alipay.JSONException("JSON does not allow non-finite numbers.");
                }
                return;
            }
            if (obj instanceof java.lang.Float) {
                java.lang.Float f = (java.lang.Float) obj;
                if (f.isInfinite() || f.isNaN()) {
                    throw new org.json.alipay.JSONException("JSON does not allow non-finite numbers.");
                }
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0034. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String c(java.lang.String str) {
        java.lang.String str2;
        if (str == null || str.length() == 0) {
            return "\"\"";
        }
        int length = str.length();
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer(length + 4);
        stringBuffer.append('\"');
        int i = 0;
        char c = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\f') {
                str2 = "\\f";
            } else if (cCharAt != '\r') {
                if (cCharAt == '\"') {
                    stringBuffer.append('\\');
                    stringBuffer.append(cCharAt);
                } else if (cCharAt != '/') {
                    if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                str2 = "\\b";
                                break;
                            case '\t':
                                str2 = "\\t";
                                break;
                            case '\n':
                                str2 = "\\n";
                                break;
                            default:
                                if (cCharAt < ' ' || ((cCharAt >= 128 && cCharAt < 160) || (cCharAt >= 8192 && cCharAt < 8448))) {
                                    str2 = "\\u" + ("000" + java.lang.Integer.toHexString(cCharAt)).substring(r4.length() - 4);
                                    break;
                                }
                                break;
                        }
                    }
                    stringBuffer.append(cCharAt);
                } else {
                    if (c == '<') {
                    }
                    stringBuffer.append(cCharAt);
                }
                i++;
                c = cCharAt;
            } else {
                str2 = "\\r";
            }
            stringBuffer.append(str2);
            i++;
            c = cCharAt;
        }
        stringBuffer.append('\"');
        return stringBuffer.toString();
    }

    public final java.lang.Object a(java.lang.String str) throws org.json.alipay.JSONException {
        java.lang.Object obj = str == null ? null : this.b.get(str);
        if (obj != null) {
            return obj;
        }
        throw new org.json.alipay.JSONException("JSONObject[" + c(str) + "] not found.");
    }

    public java.lang.String toString() {
        try {
            java.util.Iterator itA = a();
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer("{");
            while (itA.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(v40.C1658g.c);
                }
                java.lang.Object next = itA.next();
                stringBuffer.append(c(next.toString()));
                stringBuffer.append(f40.C0860a.d);
                stringBuffer.append(a(this.b.get(next)));
            }
            stringBuffer.append(org.slf4j.helpers.i.b);
            return stringBuffer.toString();
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    public b(java.lang.String str) {
        this(new org.json.alipay.c(str));
    }

    public static java.lang.String a(java.lang.Object obj) throws org.json.alipay.JSONException {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (!(obj instanceof java.lang.Number)) {
            return ((obj instanceof java.lang.Boolean) || (obj instanceof org.json.alipay.b) || (obj instanceof org.json.alipay.a)) ? obj.toString() : obj instanceof java.util.Map ? new org.json.alipay.b((java.util.Map) obj).toString() : obj instanceof java.util.Collection ? new org.json.alipay.a((java.util.Collection) obj).toString() : obj.getClass().isArray() ? new org.json.alipay.a(obj).toString() : c(obj.toString());
        }
        java.lang.Number number = (java.lang.Number) obj;
        b(number);
        java.lang.String string = number.toString();
        if (string.indexOf(46) <= 0 || string.indexOf(101) >= 0 || string.indexOf(69) >= 0) {
            return string;
        }
        while (string.endsWith("0")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.endsWith(".") ? string.substring(0, string.length() - 1) : string;
    }

    public final boolean b(java.lang.String str) {
        return this.b.containsKey(str);
    }

    public b(java.util.Map map) {
        this.b = map == null ? new java.util.HashMap() : map;
    }

    public final java.util.Iterator a() {
        return this.b.keySet().iterator();
    }

    public b(org.json.alipay.c cVar) throws org.json.alipay.JSONException {
        this();
        if (cVar.c() != '{') {
            throw cVar.a("A JSONObject text must begin with '{'");
        }
        while (true) {
            char c = cVar.c();
            if (c == 0) {
                throw cVar.a("A JSONObject text must end with '}'");
            }
            if (c == '}') {
                return;
            }
            cVar.a();
            java.lang.String string = cVar.d().toString();
            char c2 = cVar.c();
            if (c2 == '=') {
                if (cVar.b() != '>') {
                    cVar.a();
                }
            } else if (c2 != ':') {
                throw cVar.a("Expected a ':' after a key");
            }
            java.lang.Object objD = cVar.d();
            if (string == null) {
                throw new org.json.alipay.JSONException("Null key.");
            }
            if (objD != null) {
                b(objD);
                this.b.put(string, objD);
            } else {
                this.b.remove(string);
            }
            char c3 = cVar.c();
            if (c3 != ',' && c3 != ';') {
                if (c3 != '}') {
                    throw cVar.a("Expected a ',' or '}'");
                }
                return;
            } else if (cVar.c() == '}') {
                return;
            } else {
                cVar.a();
            }
        }
    }
}
