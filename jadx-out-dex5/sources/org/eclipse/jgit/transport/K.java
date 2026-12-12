package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class K {
    public static final java.lang.String A = "push-options";
    public static final java.lang.String B = "ref-in-want";
    public static final java.lang.String C = "server-option";
    public static final java.lang.String D = "server-option";
    public static final java.lang.String E = "ls-refs";
    public static final java.lang.String F = "fetch";
    public static final java.lang.String a = "include-tag";
    public static final java.lang.String b = "multi_ack";
    public static final java.lang.String c = "multi_ack_detailed";
    public static final java.lang.String d = "thin-pack";
    public static final java.lang.String e = "side-band";
    public static final java.lang.String f = "side-band-64k";
    public static final java.lang.String g = "ofs-delta";
    public static final java.lang.String h = "shallow";
    public static final java.lang.String i = "deepen-relative";
    public static final java.lang.String j = "no-progress";
    public static final java.lang.String k = "no-done";
    public static final java.lang.String l = "allow-tip-sha1-in-want";
    public static final java.lang.String m = "allow-reachable-sha1-in-want";
    public static final java.lang.String n = "symref";
    public static final java.lang.String o = "push-cert";
    public static final java.lang.String p = "filter";
    public static final java.lang.String q = "want-ref";
    public static final java.lang.String r = "sideband-all";
    public static final java.lang.String s = "atomic";
    public static final java.lang.String t = "quiet";
    public static final java.lang.String u = "report-status";
    public static final java.lang.String v = "delete-refs";
    public static final java.lang.String w = "ofs-delta";
    public static final java.lang.String x = "side-band-64k";
    public static final java.lang.String y = "push-cert";
    public static final java.lang.String z = "agent";

    public enum a {
        OFF,
        CONTINUE,
        DETAILED;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.K.a[] valuesCustom() {
            org.eclipse.jgit.transport.K.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            org.eclipse.jgit.transport.K.a[] aVarArr = new org.eclipse.jgit.transport.K.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }
}
