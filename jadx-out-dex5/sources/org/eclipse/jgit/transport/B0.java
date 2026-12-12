package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class B0 {
    public final org.eclipse.jgit.transport.C1363q1 a;

    public B0(org.eclipse.jgit.transport.C1363q1 c1363q1) {
        this.a = c1363q1;
    }

    public static java.lang.String e(org.eclipse.jgit.transport.C1323d0 c1323d0, java.util.function.Consumer<java.lang.String> consumer, java.util.function.Consumer<java.lang.String> consumer2) throws java.io.IOException {
        java.lang.String strJ = c1323d0.j();
        while (!org.eclipse.jgit.transport.C1323d0.f(strJ) && !org.eclipse.jgit.transport.C1323d0.g(strJ)) {
            if (strJ.startsWith("server-option=")) {
                consumer.accept(strJ.substring(14));
            } else if (strJ.startsWith(c60.C0573b.d)) {
                consumer2.accept(strJ.substring(6));
            }
            strJ = c1323d0.j();
        }
        return strJ;
    }

    public org.eclipse.jgit.transport.H j(org.eclipse.jgit.transport.C1323d0 c1323d0) throws java.io.IOException {
        final org.eclipse.jgit.transport.H.a aVarI = org.eclipse.jgit.transport.H.i();
        aVarI.a("side-band-64k");
        java.lang.String strE = e(c1323d0, new java.util.function.Consumer() { // from class: org.eclipse.jgit.transport.z0
            @Override // java.util.function.Consumer
            public final void accept(java.lang.Object obj) {
                aVarI.f((java.lang.String) obj);
            }
        }, new java.util.function.Consumer() { // from class: org.eclipse.jgit.transport.A0
            @Override // java.util.function.Consumer
            public final void accept(java.lang.Object obj) {
                aVarI.m((java.lang.String) obj);
            }
        });
        if (org.eclipse.jgit.transport.C1323d0.g(strE)) {
            return aVarI.i();
        }
        if (!org.eclipse.jgit.transport.C1323d0.f(strE)) {
            throw new H50.F(java.text.MessageFormat.format(P50.a.d().Kc, strE));
        }
        java.util.Iterator<java.lang.String> it = c1323d0.l().iterator();
        boolean z = false;
        while (it.hasNext()) {
            java.lang.String next = it.next();
            if (next.startsWith("want ")) {
                aVarI.g(e60.M.J0(next.substring(5)));
            } else if (this.a.g() && next.startsWith("want-ref ")) {
                aVarI.h(next.substring(9));
            } else if (next.startsWith("have ")) {
                aVarI.e(e60.M.J0(next.substring(5)));
            } else if (next.equals(B50.S.s)) {
                aVarI.p();
            } else if (next.equals("thin-pack")) {
                aVarI.a("thin-pack");
            } else if (next.equals("no-progress")) {
                aVarI.a("no-progress");
            } else if (next.equals("include-tag")) {
                aVarI.a("include-tag");
            } else if (next.equals("ofs-delta")) {
                aVarI.a("ofs-delta");
            } else if (next.startsWith("shallow ")) {
                aVarI.b(e60.M.J0(next.substring(8)));
            } else if (next.startsWith("deepen ")) {
                int i = java.lang.Integer.parseInt(next.substring(7));
                if (i <= 0) {
                    throw new H50.F(java.text.MessageFormat.format(P50.a.d().E5, java.lang.Integer.valueOf(i)));
                }
                if (aVarI.j() != 0) {
                    throw new H50.F(P50.a.d().d3);
                }
                if (aVarI.l()) {
                    throw new H50.F(P50.a.d().c3);
                }
                aVarI.o(i);
            } else if (next.startsWith("deepen-not ")) {
                aVarI.c(next.substring(11));
                if (aVarI.k() != 0) {
                    throw new H50.F(P50.a.d().c3);
                }
            } else if (next.equals(org.eclipse.jgit.transport.K.i)) {
                aVarI.a(org.eclipse.jgit.transport.K.i);
            } else if (next.startsWith("deepen-since ")) {
                int i2 = java.lang.Integer.parseInt(next.substring(13));
                if (i2 <= 0) {
                    throw new H50.F(java.text.MessageFormat.format(P50.a.d().v6, next));
                }
                if (aVarI.k() != 0) {
                    throw new H50.F(P50.a.d().d3);
                }
                aVarI.n(i2);
            } else if (this.a.e() && next.startsWith("filter ")) {
                if (z) {
                    throw new H50.F(P50.a.d().Xb);
                }
                aVarI.q(org.eclipse.jgit.transport.I.c(next.substring(7)));
                z = true;
            } else if (this.a.h() && next.equals(org.eclipse.jgit.transport.K.r)) {
                aVarI.r(true);
            } else {
                if (!next.startsWith("packfile-uris ")) {
                    throw new H50.F(java.text.MessageFormat.format(P50.a.d().Kc, next));
                }
                java.lang.String[] strArrSplit = next.substring(14).split(",");
                for (java.lang.String str : strArrSplit) {
                    aVarI.d(str);
                }
            }
        }
        return aVarI.i();
    }

    public org.eclipse.jgit.transport.U k(org.eclipse.jgit.transport.C1323d0 c1323d0) throws java.io.IOException {
        final org.eclipse.jgit.transport.U.a aVarA = org.eclipse.jgit.transport.U.a();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.String strE = e(c1323d0, new java.util.function.Consumer() { // from class: org.eclipse.jgit.transport.x0
            @Override // java.util.function.Consumer
            public final void accept(java.lang.Object obj) {
                aVarA.a((java.lang.String) obj);
            }
        }, new java.util.function.Consumer() { // from class: org.eclipse.jgit.transport.y0
            @Override // java.util.function.Consumer
            public final void accept(java.lang.Object obj) {
                aVarA.c((java.lang.String) obj);
            }
        });
        if (org.eclipse.jgit.transport.C1323d0.g(strE)) {
            return aVarA.b();
        }
        if (!org.eclipse.jgit.transport.C1323d0.f(strE)) {
            throw new H50.F(java.text.MessageFormat.format(P50.a.d().Kc, strE));
        }
        java.util.Iterator<java.lang.String> it = c1323d0.l().iterator();
        while (it.hasNext()) {
            java.lang.String next = it.next();
            if (next.equals("peel")) {
                aVarA.d(true);
            } else if (next.equals("symrefs")) {
                aVarA.f(true);
            } else {
                if (!next.startsWith("ref-prefix ")) {
                    throw new H50.F(java.text.MessageFormat.format(P50.a.d().Kc, next));
                }
                arrayList.add(next.substring(11));
            }
        }
        return aVarA.e(arrayList).b();
    }
}
