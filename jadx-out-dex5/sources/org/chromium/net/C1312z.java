package org.chromium.net;

/* renamed from: org.chromium.net.z, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1312z {

    @java.lang.FunctionalInterface
    /* renamed from: org.chromium.net.z$a */
    public interface a {
        void a(org.json.JSONObject experimentalOptions) throws org.json.JSONException;
    }

    public static org.json.JSONObject a(org.json.JSONObject jsonOptions, java.util.List<org.chromium.net.C1312z.a> patches) {
        if (jsonOptions == null && patches.isEmpty()) {
            return null;
        }
        if (jsonOptions == null) {
            jsonOptions = new org.json.JSONObject();
        }
        java.util.Iterator<org.chromium.net.C1312z.a> it = patches.iterator();
        while (it.hasNext()) {
            try {
                it.next().a(jsonOptions);
            } catch (org.json.JSONException e) {
                throw new java.lang.IllegalStateException("Unable to apply JSON patch!", e);
            }
        }
        return jsonOptions;
    }

    public static void b(org.json.JSONObject experimentalOptions, org.chromium.net.C1298k options) throws org.json.JSONException {
        org.json.JSONObject jSONObjectC = c(experimentalOptions, x50.C1868d.d);
        if (options.d() != null) {
            jSONObjectC.put("migrate_sessions_on_network_change_v2", options.d());
        }
        if (options.c() != null) {
            jSONObjectC.put("allow_server_migration", options.c());
        }
        if (options.j() != null) {
            jSONObjectC.put("migrate_idle_sessions", options.j());
        }
        if (options.f() != null) {
            jSONObjectC.put("idle_session_migration_period_seconds", options.f());
        }
        if (options.k() != null) {
            jSONObjectC.put("retry_on_alternate_network_before_handshake", options.k());
        }
        if (options.h() != null) {
            jSONObjectC.put("max_time_on_non_default_network_seconds", options.h());
        }
        if (options.g() != null) {
            jSONObjectC.put("max_migrations_to_non_default_network_on_path_degrading", options.g());
        }
        if (options.i() != null) {
            jSONObjectC.put("max_migrations_to_non_default_network_on_write_error", options.i());
        }
        if (options.e() != null) {
            boolean zBooleanValue = options.e().booleanValue();
            jSONObjectC.put("allow_port_migration", zBooleanValue);
            if (options.b() != null) {
                boolean zBooleanValue2 = options.b().booleanValue();
                if (!zBooleanValue && zBooleanValue2) {
                    throw new java.lang.IllegalArgumentException("Unable to turn on non-default network usage without path degradation migration!");
                }
                if (!zBooleanValue || !zBooleanValue2) {
                    jSONObjectC.put("migrate_sessions_early_v2", false);
                } else {
                    jSONObjectC.put("migrate_sessions_early_v2", true);
                    jSONObjectC.put("migrate_sessions_on_network_change_v2", true);
                }
            }
        }
    }

    public static org.json.JSONObject c(org.json.JSONObject jsonObject, java.lang.String key) throws org.json.JSONException {
        org.json.JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject(key);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new org.json.JSONObject();
            try {
                jsonObject.put(key, jSONObjectOptJSONObject);
            } catch (org.json.JSONException e) {
                throw new java.lang.IllegalArgumentException("Failed adding a default object for key [" + key + "]", e);
            }
        }
        return jSONObjectOptJSONObject;
    }

    public static void d(org.json.JSONObject experimentalOptions, org.chromium.net.C1308v options) throws org.json.JSONException {
        org.json.JSONObject jSONObjectC = c(experimentalOptions, x50.C1868d.e);
        if (options.g() != null) {
            jSONObjectC.put("enable", options.g());
        }
        org.json.JSONObject jSONObjectC2 = c(experimentalOptions, x50.C1868d.f);
        if (options.b() != null) {
            jSONObjectC2.put("enable", options.b());
        }
        if (options.c() != null) {
            jSONObjectC2.put("persist_to_disk", options.c());
        }
        if (options.d() != null) {
            jSONObjectC2.put("persist_delay_ms", options.d());
        }
        if (options.f() != null) {
            org.chromium.net.C1308v.c cVarF = options.f();
            if (cVarF.b() != null) {
                jSONObjectC2.put("allow_other_network", cVarF.b());
            }
            if (cVarF.c() != null) {
                jSONObjectC2.put("delay_ms", cVarF.c());
            }
            if (cVarF.e() != null) {
                jSONObjectC2.put("use_stale_on_name_not_resolved", cVarF.e());
            }
            if (cVarF.d() != null) {
                jSONObjectC2.put("max_expired_time_ms", cVarF.d());
            }
        }
        org.json.JSONObject jSONObjectC3 = c(experimentalOptions, x50.C1868d.d);
        if (options.e() != null) {
            jSONObjectC3.put("race_stale_dns_on_connection", options.e());
        }
    }

    public static void e(org.json.JSONObject experimentalOptions, org.chromium.net.q0 options) throws org.json.JSONException {
        org.json.JSONObject jSONObjectC = c(experimentalOptions, x50.C1868d.d);
        if (!options.q().isEmpty()) {
            jSONObjectC.put("host_whitelist", java.lang.String.join(",", options.q()));
        }
        if (!options.h().isEmpty()) {
            jSONObjectC.put("quic_version", java.lang.String.join(",", options.h()));
        }
        if (!options.d().isEmpty()) {
            jSONObjectC.put("connection_options", java.lang.String.join(",", options.d()));
        }
        if (!options.b().isEmpty()) {
            jSONObjectC.put("client_connection_options", java.lang.String.join(",", options.b()));
        }
        if (!options.i().isEmpty()) {
            jSONObjectC.put("set_quic_flags", java.lang.String.join(",", options.i()));
        }
        if (options.m() != null) {
            jSONObjectC.put("max_server_configs_stored_in_properties", options.m());
        }
        if (options.k() != null) {
            jSONObjectC.put("user_agent_id", options.k());
        }
        if (options.s() != null) {
            jSONObjectC.put("retry_without_alt_svc_on_quic_errors", options.s());
        }
        if (options.g() != null) {
            jSONObjectC.put("disable_tls_zero_rtt", !options.g().booleanValue());
        }
        if (options.p() != null) {
            jSONObjectC.put("max_idle_time_before_crypto_handshake_seconds", options.p());
        }
        if (options.e() != null) {
            jSONObjectC.put("max_time_before_crypto_handshake_seconds", options.e());
        }
        if (options.l() != null) {
            jSONObjectC.put("idle_connection_timeout_seconds", options.l());
        }
        if (options.r() != null) {
            jSONObjectC.put("retransmittable_on_wire_timeout_milliseconds", options.r());
        }
        if (options.c() != null) {
            jSONObjectC.put("close_sessions_on_ip_change", options.c());
        }
        if (options.j() != null) {
            jSONObjectC.put("goaway_sessions_on_ip_change", options.j());
        }
        if (options.o() != null) {
            jSONObjectC.put("initial_delay_for_broken_alternative_service_seconds", options.o());
        }
        if (options.n() != null) {
            jSONObjectC.put("exponential_backoff_on_initial_delay", options.n());
        }
        if (options.f() != null) {
            jSONObjectC.put("delay_main_job_with_available_spdy_session", options.f());
        }
    }

    public static org.json.JSONObject f(java.lang.String jsonString) {
        if (jsonString == null || jsonString.isEmpty()) {
            return null;
        }
        try {
            return new org.json.JSONObject(jsonString);
        } catch (org.json.JSONException e) {
            throw new java.lang.IllegalArgumentException("Experimental options parsing failed", e);
        }
    }
}
