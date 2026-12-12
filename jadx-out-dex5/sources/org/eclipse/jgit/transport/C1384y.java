package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.y, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1384y {
    public final org.eclipse.jgit.transport.C1378w a;
    public java.net.InetAddress b;
    public java.io.InputStream c;
    public java.io.OutputStream d;

    public C1384y(org.eclipse.jgit.transport.C1378w c1378w) {
        this.a = c1378w;
    }

    public void a(java.net.Socket socket) throws s60.C1572f, java.io.IOException, s60.C1573g {
        this.c = new java.io.BufferedInputStream(socket.getInputStream());
        this.d = new java.io.BufferedOutputStream(socket.getOutputStream());
        if (this.a.i() > 0) {
            socket.setSoTimeout(this.a.i() * 1000);
        }
        java.lang.String strK = new org.eclipse.jgit.transport.C1323d0(this.c).k();
        int iIndexOf = strK.indexOf(A20.i.n1);
        java.util.List listAsList = iIndexOf != -1 ? java.util.Arrays.asList(strK.substring(iIndexOf + 2).split("\u0000")) : null;
        int iIndexOf2 = strK.indexOf(0);
        if (iIndexOf2 >= 0) {
            strK = strK.substring(0, iIndexOf2);
        }
        org.eclipse.jgit.transport.A aM = b().m(strK);
        if (aM == null) {
            return;
        }
        socket.setSoTimeout(0);
        aM.c(this, strK, listAsList);
    }

    public org.eclipse.jgit.transport.C1378w b() {
        return this.a;
    }

    public java.io.InputStream c() {
        return this.c;
    }

    public java.io.OutputStream d() {
        return this.d;
    }

    public java.net.InetAddress e() {
        return this.b;
    }

    public void f(java.net.InetAddress inetAddress) {
        this.b = inetAddress;
    }
}
