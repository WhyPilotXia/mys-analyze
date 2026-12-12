package Ns;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {
    public double a;
    public double b;
    public double c;
    public double d;
    public double e;
    public double f;
    public double g;
    public double h;
    public double i;
    public double j;

    @D60.l
    public java.lang.String k = "";

    public final void A(double d) {
        this.c = d;
    }

    public final void B(double d) {
        this.d = d;
    }

    public final void C(double d) {
        this.e = d;
    }

    public final void D(double d) {
        this.b = d;
    }

    public final void E(double d) {
        this.a = d;
    }

    public final void F(double d) {
        this.a = d;
    }

    public final void G(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.k = str;
    }

    public final void H(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, e60.C0805v.i);
        if (this.k.length() == 0) {
            this.k = str;
        }
    }

    public final double a() {
        return this.h;
    }

    public final double b() {
        return this.i;
    }

    public final double c() {
        return this.j;
    }

    public final double d() {
        return this.g;
    }

    public final double e() {
        return this.f;
    }

    public final double f() {
        return this.c;
    }

    public final double g() {
        return this.d;
    }

    public final double h() {
        return this.e;
    }

    public final double i() {
        return this.b;
    }

    public final double j() {
        return this.a;
    }

    @D60.l
    public final java.lang.String k() {
        return this.k;
    }

    public final void l() {
        if (this.f > 0.0d) {
            return;
        }
        this.f = android.os.SystemClock.elapsedRealtime();
    }

    public final void m() {
        if (this.c > 0.0d) {
            return;
        }
        this.c = android.os.SystemClock.elapsedRealtime();
    }

    public final void n() {
        if (this.d > 0.0d) {
            return;
        }
        this.d = android.os.SystemClock.elapsedRealtime();
    }

    public final void o() {
        if (this.e > 0.0d) {
            return;
        }
        this.e = android.os.SystemClock.elapsedRealtime();
    }

    public final void p() {
        if (this.h > 0.0d) {
            return;
        }
        this.h = android.os.SystemClock.elapsedRealtime();
    }

    public final void q() {
        if (this.i > 0.0d) {
            return;
        }
        this.i = android.os.SystemClock.elapsedRealtime();
    }

    public final void r() {
        if (this.j > 0.0d) {
            return;
        }
        this.j = android.os.SystemClock.elapsedRealtime();
    }

    public final void s() {
        if (this.g > 0.0d) {
            return;
        }
        this.g = android.os.SystemClock.elapsedRealtime();
    }

    public final void t() {
        if (this.b > 0.0d) {
            return;
        }
        this.b = android.os.SystemClock.elapsedRealtime();
    }

    public final void u(@D60.m com.mihoyo.metrics.bean.MetricsResult metricsResult) {
        if (metricsResult != null) {
            com.mihoyo.metrics.bean.MetricsResult metricsResult2 = new com.mihoyo.metrics.bean.MetricsResult(new java.util.HashMap(metricsResult.getMetrics()), new java.util.HashMap(metricsResult.getDimensions()), new java.util.HashMap(metricsResult.getExtra()));
            if (this.b > 0.0d) {
                metricsResult2.getMetrics().put("api_request_start", java.lang.Double.valueOf(this.b - this.a));
            }
            if (this.c > 0.0d && this.b > 0.0d) {
                metricsResult2.getMetrics().put("api_request_end1_cost", java.lang.Double.valueOf(this.c - this.b));
            }
            if (this.d > 0.0d && this.b > 0.0d) {
                metricsResult2.getMetrics().put("api_request_end2_cost", java.lang.Double.valueOf(this.d - this.b));
            }
            if (this.e > 0.0d && this.b > 0.0d) {
                metricsResult2.getMetrics().put("api_request_end3_cost", java.lang.Double.valueOf(this.e - this.b));
            }
            if (this.f > 0.0d && this.b > 0.0d) {
                metricsResult2.getMetrics().put("api_request_end_cost", java.lang.Double.valueOf(this.f - this.b));
            }
            if (this.g > 0.0d) {
                metricsResult2.getMetrics().put("api_process_data_start", java.lang.Double.valueOf(this.g - this.a));
            }
            if (this.i > 0.0d) {
                java.util.HashMap<java.lang.String, java.lang.Double> metrics = metricsResult2.getMetrics();
                double d = this.i;
                double d2 = this.g;
                if (d2 <= 0.0d) {
                    d2 = this.f;
                }
                metrics.put("api_process_data_end1_cost", java.lang.Double.valueOf(d - d2));
            }
            if (this.j > 0.0d) {
                java.util.HashMap<java.lang.String, java.lang.Double> metrics2 = metricsResult2.getMetrics();
                double d3 = this.j;
                double d4 = this.g;
                if (d4 <= 0.0d) {
                    d4 = this.f;
                }
                metrics2.put("api_process_data_end2_cost", java.lang.Double.valueOf(d3 - d4));
            }
            if (this.h > 0.0d) {
                java.util.HashMap<java.lang.String, java.lang.Double> metrics3 = metricsResult2.getMetrics();
                double d5 = this.h;
                double d6 = this.g;
                if (d6 <= 0.0d) {
                    d6 = this.f;
                }
                metrics3.put("api_process_data_end_cost", java.lang.Double.valueOf(d5 - d6));
                metricsResult2.getMetrics().put("api_process_data_end", java.lang.Double.valueOf(this.h - this.a));
            }
            metricsResult2.getDimensions().put("trace_tag", this.k);
            kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2B = Gs.a.a.b();
            if (function2B != null) {
                function2B.invoke("trace_page_loading_tti", metricsResult2);
            }
        }
    }

    public final void v(double d) {
        this.h = d;
    }

    public final void w(double d) {
        this.i = d;
    }

    public final void x(double d) {
        this.j = d;
    }

    public final void y(double d) {
        this.g = d;
    }

    public final void z(double d) {
        this.f = d;
    }
}
