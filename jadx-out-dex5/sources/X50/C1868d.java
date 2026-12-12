package x50;

/* renamed from: x50.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1868d {
    public static final java.lang.String b = "d";
    public static final int c = -1;
    public static final java.lang.String d = "QUIC";
    public static final java.lang.String e = "AsyncDNS";
    public static final java.lang.String f = "StaleDNS";
    public static final java.util.Set<java.lang.String> g = x50.C1867c.a(new java.lang.String[]{"CHLO", "SHLO", "SCFG", "REJ", "CETV", "PRST", "SCUP", "ALPN", "P256", "C255", "AESG", "CC20", "QBIC", "AFCW", "IFW5", "IFW6", "IFW7", "IFW8", "IFW9", "IFWA", "TBBR", "1RTT", "2RTT", "LRTT", "BBS1", "BBS2", "BBS3", "BBS4", "BBS5", "BBRR", "BBR1", "BBR2", "BBR3", "BBR4", "BBR5", "BBR9", "BBRA", "BBRB", "BBRS", "BBQ1", "BBQ2", "BBQ3", "BBQ5", "BBQ6", "BBQ7", "BBQ8", "BBQ9", "BBQ0", "RENO", "TPCC", "BYTE", "IW03", "IW10", "IW20", "IW50", "B2ON", "B2NA", "B2NE", "B2RP", "B2LO", "B2HR", "B2SL", "B2H2", "B2RC", "BSAO", "B2DL", "B201", "B202", "B203", "B204", "B205", "B206", "B207", "NTLP", "1TLP", "1RTO", "NRTO", "TIME", "ATIM", "MIN1", "MIN4", "MAD0", "MAD2", "MAD3", "1ACK", "AKD3", "AKDU", "AFFE", "AFF1", "AFF2", "SSLR", "NPRR", "2RTO", "3RTO", "4RTO", "5RTO", "6RTO", "CBHD", "NBHD", "CONH", "LFAK", "STMP", "EACK", "ILD0", "ILD1", "ILD2", "ILD3", "ILD4", "RUNT", "NSTP", "NRTT", "1PTO", "2PTO", "6PTO", "7PTO", "8PTO", "PTOS", "PTOA", "PEB1", "PEB2", "PVS1", "PAG1", "PAG2", "PSDA", "PLE1", "PLE2", "APTO", "ELDT", "RVCM", "TCID", "MPTH", "NCMR", "DFER", "NPCO", "BWRE", "BWMX", "BWID", "BWI1", "BWRS", "BWS2", "BWS3", "BWS4", "BWS5", "BWS6", "BWP0", "BWP1", "BWP2", "BWP3", "BWP4", "BWG4", "BWG7", "BWG8", "BWS7", "BWM3", "BWM4", "ICW1", "DTOS", "FIDT", "3AFF", "10AF", "MTUH", "MTUL", "NSLC", "NCHP", "NBPE", "X509", "X59R", "CHID", "VER ", "NONC", "NONP", "KEXS", "AEAD", "COPT", "CLOP", "ICSL", "MIBS", "MIUS", "ADE ", "IRTT", "TRTT", "SNI ", "PUBS", "SCID", "ORBT", "PDMD", "PROF", "CCRT", "EXPY", "STTL", "SFCW", "CFCW", "UAID", "XLCT", "QLVE", "PDP1", "PDP2", "PDP3", "PDP5", "QNZ2", "MAD", "IGNP", "SRWP", "ROWF", "ROWR", "GSR0", "GSR1", "GSR2", "GSR3", "NRES", "INVC", "GWCH", "YTCH", "ACH0", "RREJ", "CADR", "ASAD", "SRST", "CIDK", "CIDS", "RNON", "RSEQ", "PAD ", "EPID", "SNO0", "STK0", "CRT255", "CSCT"});
    public org.json.JSONObject a;

    public C1868d(java.lang.String experimentalOptions) {
        this.a = new org.json.JSONObject();
        if (C(experimentalOptions)) {
            return;
        }
        try {
            this.a = (org.json.JSONObject) new org.json.JSONTokener(experimentalOptions).nextValue();
        } catch (java.lang.ClassCastException | org.json.JSONException e2) {
            java.lang.String str = b;
            if (android.util.Log.isLoggable(str, 2)) {
                android.util.Log.v(str, java.lang.String.format("Experimental options could not be parsed, using default values. Error: %s", e2.getMessage()));
            }
        }
    }

    public x50.EnumC1870f A() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(d, "store_server_configs_in_properties", null, java.lang.Boolean.class));
    }

    public java.lang.String B() {
        return (java.lang.String) q(d, "user_agent_id", null, java.lang.String.class);
    }

    public final boolean C(java.lang.String str) {
        return str == null || str.isEmpty();
    }

    public final java.lang.String D(java.lang.String str) {
        if (C(str)) {
            return str;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str2 : str.split(",", -1)) {
            if (g.contains(str2.toUpperCase(java.util.Locale.ROOT).trim())) {
                arrayList.add(str2);
            }
        }
        return java.lang.String.join(",", arrayList);
    }

    public x50.EnumC1870f a() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(d, "allow_port_migration", null, java.lang.Boolean.class));
    }

    public x50.EnumC1870f b() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(e, "enable", null, java.lang.Boolean.class));
    }

    public x50.EnumC1870f c() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(d, "close_sessions_on_ip_change", null, java.lang.Boolean.class));
    }

    public java.lang.String d() {
        return D((java.lang.String) q(d, "connection_options", null, java.lang.String.class));
    }

    public x50.EnumC1870f e() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(d, "disable_bidirectional_streams", null, java.lang.Boolean.class));
    }

    public x50.EnumC1870f f() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) p("disable_ipv6_on_wifi", null, java.lang.Boolean.class));
    }

    public x50.EnumC1870f g() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(d, "enable_socket_recv_optimization", null, java.lang.Boolean.class));
    }

    public x50.EnumC1870f h() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(d, "goaway_sessions_on_ip_change", null, java.lang.Boolean.class));
    }

    public java.lang.String i() {
        return (java.lang.String) q(d, "host_whitelist", null, java.lang.String.class);
    }

    public int j() {
        return ((java.lang.Integer) q(d, "idle_connection_timeout_seconds", -1, java.lang.Integer.class)).intValue();
    }

    public int k() {
        return ((java.lang.Integer) q(d, "max_idle_time_before_crypto_handshake_seconds", -1, java.lang.Integer.class)).intValue();
    }

    public int l() {
        return ((java.lang.Integer) q(d, "max_server_configs_stored_in_properties", -1, java.lang.Integer.class)).intValue();
    }

    public int m() {
        return ((java.lang.Integer) q(d, "max_time_before_crypto_handshake_seconds", -1, java.lang.Integer.class)).intValue();
    }

    public x50.EnumC1870f n() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(d, "migrate_sessions_early_v2", null, java.lang.Boolean.class));
    }

    public x50.EnumC1870f o() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(d, "migrate_sessions_on_network_change_v2", null, java.lang.Boolean.class));
    }

    public final <T> T p(java.lang.String option, T defaultValue, java.lang.Class<T> clazz) {
        if (this.a.length() == 0) {
            return defaultValue;
        }
        try {
            return clazz.cast(this.a.get(option));
        } catch (java.lang.ClassCastException | org.json.JSONException e2) {
            java.lang.String str = b;
            if (!android.util.Log.isLoggable(str, 2)) {
                return defaultValue;
            }
            android.util.Log.v(str, java.lang.String.format("Failed to get %s options: %s", option, e2.getMessage()));
            return defaultValue;
        }
    }

    public final <T> T q(java.lang.String experimentalOptionFieldTrialName, java.lang.String option, T defaultValue, java.lang.Class<T> clazz) throws org.json.JSONException {
        org.json.JSONObject jSONObject;
        if (this.a.length() == 0) {
            return defaultValue;
        }
        try {
            jSONObject = this.a.getJSONObject(experimentalOptionFieldTrialName);
        } catch (org.json.JSONException e2) {
            java.lang.String str = b;
            if (android.util.Log.isLoggable(str, 2)) {
                android.util.Log.v(str, java.lang.String.format("Failed to get %s options: %s", experimentalOptionFieldTrialName, e2.getMessage()));
            }
            jSONObject = null;
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            return defaultValue;
        }
        try {
            return clazz.cast(jSONObject.get(option));
        } catch (java.lang.ClassCastException | org.json.JSONException e3) {
            java.lang.String str2 = b;
            if (!android.util.Log.isLoggable(str2, 2)) {
                return defaultValue;
            }
            android.util.Log.v(str2, java.lang.String.format("Failed to get %s options: %s", option, e3.getMessage()));
            return defaultValue;
        }
    }

    public x50.EnumC1870f r() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(d, "race_stale_dns_on_connection", null, java.lang.Boolean.class));
    }

    public x50.EnumC1870f s() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(f, "allow_other_network", null, java.lang.Boolean.class));
    }

    public int t() {
        return ((java.lang.Integer) q(f, "delay_ms", -1, java.lang.Integer.class)).intValue();
    }

    public x50.EnumC1870f u() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(f, "enable", null, java.lang.Boolean.class));
    }

    public int v() {
        return ((java.lang.Integer) q(f, "max_expired_time_ms", -1, java.lang.Integer.class)).intValue();
    }

    public int w() {
        return ((java.lang.Integer) q(f, "max_stale_uses", -1, java.lang.Integer.class)).intValue();
    }

    public int x() {
        return ((java.lang.Integer) q(f, "persist_delay_ms", -1, java.lang.Integer.class)).intValue();
    }

    public x50.EnumC1870f y() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(f, "persist_to_disk", null, java.lang.Boolean.class));
    }

    public x50.EnumC1870f z() {
        return x50.EnumC1870f.fromBoolean((java.lang.Boolean) q(f, "use_stale_on_name_not_resolved", null, java.lang.Boolean.class));
    }
}
