package org.chromium.net;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s0 extends org.chromium.net.NetworkChangeNotifierAutoDetect.h implements org.chromium.base.ApplicationStatus.f {
    public boolean c;

    @Override // org.chromium.base.ApplicationStatus.f
    public void a(int newState) {
        if (org.chromium.base.ApplicationStatus.hasVisibleActivities()) {
            d();
        } else {
            e();
        }
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.h
    public void b() {
        if (this.c) {
            return;
        }
        org.chromium.base.ApplicationStatus.F(this);
        this.c = true;
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.h
    public void c(org.chromium.net.NetworkChangeNotifierAutoDetect notifier) {
        super.c(notifier);
        org.chromium.base.ApplicationStatus.x(this);
        a(0);
    }
}
