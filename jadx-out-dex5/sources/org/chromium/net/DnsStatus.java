package org.chromium.net;

@Lw.m
@Mw.d("net::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DnsStatus {
    public final java.util.List<java.net.InetAddress> a;
    public final boolean b;
    public final java.lang.String c;
    public final java.lang.String d;

    public DnsStatus(java.util.List<java.net.InetAddress> dnsServers, boolean privateDnsActive, java.lang.String privateDnsServerName, java.lang.String searchDomains) {
        this.a = dnsServers;
        this.b = privateDnsActive;
        this.c = privateDnsServerName == null ? "" : privateDnsServerName;
        this.d = searchDomains == null ? "" : searchDomains;
    }

    @internal.org.jni_zero.CalledByNative
    public byte[][] getDnsServers() {
        byte[][] bArr = new byte[this.a.size()][];
        for (int i = 0; i < this.a.size(); i++) {
            bArr[i] = this.a.get(i).getAddress();
        }
        return bArr;
    }

    @internal.org.jni_zero.CalledByNative
    public boolean getPrivateDnsActive() {
        return this.b;
    }

    @internal.org.jni_zero.CalledByNative
    public java.lang.String getPrivateDnsServerName() {
        return this.c;
    }

    @internal.org.jni_zero.CalledByNative
    public java.lang.String getSearchDomains() {
        return this.d;
    }
}
