package org.jsoup.parser;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class c {
    public static final org.jsoup.parser.c Initial = new org.jsoup.parser.c.k("Initial", 0);
    public static final org.jsoup.parser.c BeforeHtml = new org.jsoup.parser.c("BeforeHtml", 1) { // from class: org.jsoup.parser.c.r
        {
            org.jsoup.parser.c.k kVar = null;
        }

        private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            bVar.k0("html");
            bVar.Y0(org.jsoup.parser.c.BeforeHead);
            return bVar.m(iVar);
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (iVar.k()) {
                bVar.C(this);
                return false;
            }
            if (iVar.j()) {
                bVar.d0(iVar.b());
                return true;
            }
            if (org.jsoup.parser.c.isWhitespace(iVar)) {
                bVar.c0(iVar.a());
                return true;
            }
            if (iVar.n() && iVar.e().K().equals("html")) {
                bVar.Z(iVar.e());
                bVar.Y0(org.jsoup.parser.c.BeforeHead);
                return true;
            }
            if ((!iVar.m() || !G60.f.d(iVar.d().K(), org.jsoup.parser.c.z.e)) && iVar.m()) {
                bVar.C(this);
                return false;
            }
            return anythingElse(iVar, bVar);
        }
    };
    public static final org.jsoup.parser.c BeforeHead = new org.jsoup.parser.c("BeforeHead", 2) { // from class: org.jsoup.parser.c.s
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (org.jsoup.parser.c.isWhitespace(iVar)) {
                bVar.c0(iVar.a());
                return true;
            }
            if (iVar.j()) {
                bVar.d0(iVar.b());
                return true;
            }
            if (iVar.k()) {
                bVar.C(this);
                return false;
            }
            if (iVar.n() && iVar.e().K().equals("html")) {
                return org.jsoup.parser.c.InBody.process(iVar, bVar);
            }
            if (iVar.n() && iVar.e().K().equals(B50.S.F)) {
                bVar.V0(bVar.Z(iVar.e()));
                bVar.Y0(org.jsoup.parser.c.InHead);
                return true;
            }
            if (iVar.m() && G60.f.d(iVar.d().K(), org.jsoup.parser.c.z.e)) {
                bVar.o(B50.S.F);
                return bVar.m(iVar);
            }
            if (iVar.m()) {
                bVar.C(this);
                return false;
            }
            bVar.o(B50.S.F);
            return bVar.m(iVar);
        }
    };
    public static final org.jsoup.parser.c InHead = new org.jsoup.parser.c("InHead", 3) { // from class: org.jsoup.parser.c.t
        {
            org.jsoup.parser.c.k kVar = null;
        }

        private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.m mVar) {
            mVar.n(B50.S.F);
            return mVar.m(iVar);
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (org.jsoup.parser.c.isWhitespace(iVar)) {
                bVar.c0(iVar.a());
                return true;
            }
            int i2 = org.jsoup.parser.c.q.a[iVar.a.ordinal()];
            if (i2 == 1) {
                bVar.d0(iVar.b());
            } else {
                if (i2 == 2) {
                    bVar.C(this);
                    return false;
                }
                if (i2 == 3) {
                    org.jsoup.parser.i.h hVarE = iVar.e();
                    java.lang.String strK = hVarE.K();
                    if (strK.equals("html")) {
                        return org.jsoup.parser.c.InBody.process(iVar, bVar);
                    }
                    if (G60.f.d(strK, org.jsoup.parser.c.z.a)) {
                        H60.j jVarE0 = bVar.e0(hVarE);
                        if (strK.equals("base") && jVarE0.D("href")) {
                            bVar.s0(jVarE0);
                        }
                    } else if (strK.equals("meta")) {
                        bVar.e0(hVarE);
                    } else if (strK.equals("title")) {
                        org.jsoup.parser.c.handleRcData(hVarE, bVar);
                    } else if (G60.f.d(strK, org.jsoup.parser.c.z.b)) {
                        org.jsoup.parser.c.handleRawtext(hVarE, bVar);
                    } else if (strK.equals("noscript")) {
                        bVar.Z(hVarE);
                        bVar.Y0(org.jsoup.parser.c.InHeadNoscript);
                    } else if (strK.equals("script")) {
                        bVar.c.B(org.jsoup.parser.l.ScriptData);
                        bVar.r0();
                        bVar.Y0(org.jsoup.parser.c.Text);
                        bVar.Z(hVarE);
                    } else {
                        if (strK.equals(B50.S.F)) {
                            bVar.C(this);
                            return false;
                        }
                        if (!strK.equals("template")) {
                            return anythingElse(iVar, bVar);
                        }
                        bVar.Z(hVarE);
                        bVar.h0();
                        bVar.D(false);
                        org.jsoup.parser.c cVar = org.jsoup.parser.c.InTemplate;
                        bVar.Y0(cVar);
                        bVar.I0(cVar);
                    }
                } else {
                    if (i2 != 4) {
                        return anythingElse(iVar, bVar);
                    }
                    java.lang.String strK2 = iVar.d().K();
                    if (strK2.equals(B50.S.F)) {
                        bVar.z0();
                        bVar.Y0(org.jsoup.parser.c.AfterHead);
                    } else {
                        if (G60.f.d(strK2, org.jsoup.parser.c.z.c)) {
                            return anythingElse(iVar, bVar);
                        }
                        if (!strK2.equals("template")) {
                            bVar.C(this);
                            return false;
                        }
                        if (bVar.w0(strK2)) {
                            bVar.H(true);
                            if (!strK2.equals(bVar.a().d2())) {
                                bVar.C(this);
                            }
                            bVar.B0(strK2);
                            bVar.v();
                            bVar.D0();
                            bVar.S0();
                        } else {
                            bVar.C(this);
                        }
                    }
                }
            }
            return true;
        }
    };
    public static final org.jsoup.parser.c InHeadNoscript = new org.jsoup.parser.c("InHeadNoscript", 4) { // from class: org.jsoup.parser.c.u
        {
            org.jsoup.parser.c.k kVar = null;
        }

        private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            bVar.C(this);
            bVar.c0(new org.jsoup.parser.i.c().t(iVar.toString()));
            return true;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (iVar.k()) {
                bVar.C(this);
                return true;
            }
            if (iVar.n() && iVar.e().K().equals("html")) {
                return bVar.F0(iVar, org.jsoup.parser.c.InBody);
            }
            if (iVar.m() && iVar.d().K().equals("noscript")) {
                bVar.z0();
                bVar.Y0(org.jsoup.parser.c.InHead);
                return true;
            }
            if (org.jsoup.parser.c.isWhitespace(iVar) || iVar.j() || (iVar.n() && G60.f.d(iVar.e().K(), org.jsoup.parser.c.z.f))) {
                return bVar.F0(iVar, org.jsoup.parser.c.InHead);
            }
            if (iVar.m() && iVar.d().K().equals(C20.f.g)) {
                return anythingElse(iVar, bVar);
            }
            if ((!iVar.n() || !G60.f.d(iVar.e().K(), org.jsoup.parser.c.z.I)) && !iVar.m()) {
                return anythingElse(iVar, bVar);
            }
            bVar.C(this);
            return false;
        }
    };
    public static final org.jsoup.parser.c AfterHead = new org.jsoup.parser.c("AfterHead", 5) { // from class: org.jsoup.parser.c.v
        {
            org.jsoup.parser.c.k kVar = null;
        }

        private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            bVar.o("body");
            bVar.D(true);
            return bVar.m(iVar);
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (org.jsoup.parser.c.isWhitespace(iVar)) {
                bVar.c0(iVar.a());
                return true;
            }
            if (iVar.j()) {
                bVar.d0(iVar.b());
                return true;
            }
            if (iVar.k()) {
                bVar.C(this);
                return true;
            }
            if (!iVar.n()) {
                if (!iVar.m()) {
                    anythingElse(iVar, bVar);
                    return true;
                }
                java.lang.String strK = iVar.d().K();
                if (G60.f.d(strK, org.jsoup.parser.c.z.d)) {
                    anythingElse(iVar, bVar);
                    return true;
                }
                if (strK.equals("template")) {
                    bVar.F0(iVar, org.jsoup.parser.c.InHead);
                    return true;
                }
                bVar.C(this);
                return false;
            }
            org.jsoup.parser.i.h hVarE = iVar.e();
            java.lang.String strK2 = hVarE.K();
            if (strK2.equals("html")) {
                return bVar.F0(iVar, org.jsoup.parser.c.InBody);
            }
            if (strK2.equals("body")) {
                bVar.Z(hVarE);
                bVar.D(false);
                bVar.Y0(org.jsoup.parser.c.InBody);
                return true;
            }
            if (strK2.equals("frameset")) {
                bVar.Z(hVarE);
                bVar.Y0(org.jsoup.parser.c.InFrameset);
                return true;
            }
            if (!G60.f.d(strK2, org.jsoup.parser.c.z.g)) {
                if (strK2.equals(B50.S.F)) {
                    bVar.C(this);
                    return false;
                }
                anythingElse(iVar, bVar);
                return true;
            }
            bVar.C(this);
            H60.j jVarN = bVar.N();
            bVar.G0(jVarN);
            bVar.F0(iVar, org.jsoup.parser.c.InHead);
            bVar.M0(jVarN);
            return true;
        }
    };
    public static final org.jsoup.parser.c InBody = new org.jsoup.parser.c("InBody", 6) { // from class: org.jsoup.parser.c.w
        private static final int MaxStackScan = 24;

        {
            org.jsoup.parser.c.k kVar = null;
        }

        private boolean inBodyEndTag(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            org.jsoup.parser.i.g gVarD;
            java.lang.String strK;
            gVarD = iVar.d();
            strK = gVarD.K();
            strK.hashCode();
            switch (strK) {
                case "template":
                    bVar.F0(iVar, org.jsoup.parser.c.InHead);
                    return true;
                case "p":
                    if (!bVar.Q(strK)) {
                        bVar.C(this);
                        bVar.o(strK);
                        return bVar.m(gVarD);
                    }
                    bVar.G(strK);
                    if (!bVar.b(strK)) {
                        bVar.C(this);
                    }
                    bVar.B0(strK);
                    return true;
                case "br":
                    bVar.C(this);
                    bVar.o(C20.f.g);
                    return false;
                case "dd":
                case "dt":
                    if (!bVar.S(strK)) {
                        bVar.C(this);
                        return false;
                    }
                    bVar.G(strK);
                    if (!bVar.b(strK)) {
                        bVar.C(this);
                    }
                    bVar.B0(strK);
                    return true;
                case "h1":
                case "h2":
                case "h3":
                case "h4":
                case "h5":
                case "h6":
                    java.lang.String[] strArr = org.jsoup.parser.c.z.i;
                    if (!bVar.U(strArr)) {
                        bVar.C(this);
                        return false;
                    }
                    bVar.G(strK);
                    if (!bVar.b(strK)) {
                        bVar.C(this);
                    }
                    bVar.C0(strArr);
                    return true;
                case "li":
                    if (!bVar.R(strK)) {
                        bVar.C(this);
                        return false;
                    }
                    bVar.G(strK);
                    if (!bVar.b(strK)) {
                        bVar.C(this);
                    }
                    bVar.B0(strK);
                    return true;
                case "body":
                    if (!bVar.S("body")) {
                        bVar.C(this);
                        return false;
                    }
                    anyOtherEndTag(iVar, bVar);
                    bVar.Y0(org.jsoup.parser.c.AfterBody);
                    return true;
                case "form":
                    if (!bVar.w0("template")) {
                        H60.m mVarL = bVar.L();
                        bVar.T0(null);
                        if (mVarL == null || !bVar.S(strK)) {
                            bVar.C(this);
                            return false;
                        }
                        bVar.F();
                        if (!bVar.b(strK)) {
                            bVar.C(this);
                        }
                        bVar.M0(mVarL);
                    } else {
                        if (!bVar.S(strK)) {
                            bVar.C(this);
                            return false;
                        }
                        bVar.F();
                        if (!bVar.b(strK)) {
                            bVar.C(this);
                        }
                        bVar.B0(strK);
                    }
                    return true;
                case "html":
                    if (bVar.n("body")) {
                        return bVar.m(gVarD);
                    }
                    return true;
                case "span":
                case "sarcasm":
                    return anyOtherEndTag(iVar, bVar);
                default:
                    if (G60.f.d(strK, org.jsoup.parser.c.z.q)) {
                        return inBodyEndTagAdoption(iVar, bVar);
                    }
                    if (G60.f.d(strK, org.jsoup.parser.c.z.p)) {
                        if (!bVar.S(strK)) {
                            bVar.C(this);
                            return false;
                        }
                        bVar.F();
                        if (!bVar.b(strK)) {
                            bVar.C(this);
                        }
                        bVar.B0(strK);
                    } else {
                        if (!G60.f.d(strK, org.jsoup.parser.c.z.l)) {
                            return anyOtherEndTag(iVar, bVar);
                        }
                        if (!bVar.S("name")) {
                            if (!bVar.S(strK)) {
                                bVar.C(this);
                                return false;
                            }
                            bVar.F();
                            if (!bVar.b(strK)) {
                                bVar.C(this);
                            }
                            bVar.B0(strK);
                            bVar.v();
                        }
                    }
                    return true;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v10 */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6, types: [int] */
        private boolean inBodyEndTagAdoption(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            java.lang.String strK = iVar.d().K();
            java.util.ArrayList<H60.j> arrayListP = bVar.P();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < 8) {
                H60.j jVarI = bVar.I(strK);
                if (jVarI == null) {
                    return anyOtherEndTag(iVar, bVar);
                }
                if (!bVar.v0(jVarI)) {
                    bVar.C(this);
                    bVar.L0(jVarI);
                    return true;
                }
                if (!bVar.S(jVarI.d2())) {
                    bVar.C(this);
                    return z2;
                }
                if (bVar.a() != jVarI) {
                    bVar.C(this);
                }
                int size = arrayListP.size();
                H60.j jVar = null;
                int iE0 = -1;
                boolean z3 = z2;
                int i3 = 1;
                H60.j jVar2 = null;
                while (true) {
                    if (i3 >= size || i3 >= 64) {
                        break;
                    }
                    H60.j jVar3 = arrayListP.get(i3);
                    if (jVar3 != jVarI) {
                        if (z3 && bVar.p0(jVar3)) {
                            jVar = jVar3;
                            break;
                        }
                    } else {
                        jVar2 = arrayListP.get(i3 - 1);
                        iE0 = bVar.E0(jVar3);
                        z3 = true;
                    }
                    i3++;
                }
                if (jVar == null) {
                    bVar.B0(jVarI.d2());
                    bVar.L0(jVarI);
                    return true;
                }
                H60.j jVarT = jVar;
                H60.j jVar4 = jVarT;
                for (?? r8 = z2; r8 < 3; r8++) {
                    if (bVar.v0(jVarT)) {
                        jVarT = bVar.t(jVarT);
                    }
                    if (!bVar.n0(jVarT)) {
                        bVar.M0(jVarT);
                    } else {
                        if (jVarT == jVarI) {
                            break;
                        }
                        H60.j jVar5 = new H60.j(bVar.r(jVarT.M(), org.jsoup.parser.f.d), bVar.J());
                        bVar.O0(jVarT, jVar5);
                        bVar.Q0(jVarT, jVar5);
                        if (jVar4 == jVar) {
                            iE0 = bVar.E0(jVar5) + 1;
                        }
                        if (jVar4.T() != null) {
                            jVar4.X();
                        }
                        jVar5.x0(jVar4);
                        jVarT = jVar5;
                        jVar4 = jVarT;
                    }
                }
                if (jVar2 != null) {
                    if (G60.f.d(jVar2.d2(), org.jsoup.parser.c.z.r)) {
                        if (jVar4.T() != null) {
                            jVar4.X();
                        }
                        bVar.g0(jVar4);
                    } else {
                        if (jVar4.T() != null) {
                            jVar4.X();
                        }
                        jVar2.x0(jVar4);
                    }
                }
                H60.j jVar6 = new H60.j(jVarI.D2(), bVar.J());
                jVar6.j().k(jVarI.j());
                jVar6.y0(jVar.q());
                jVar.x0(jVar6);
                bVar.L0(jVarI);
                bVar.J0(jVar6, iE0);
                bVar.M0(jVarI);
                bVar.j0(jVar, jVar6);
                i2++;
                z2 = false;
            }
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0038  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private boolean inBodyStartTag(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) throws java.io.IOException {
            char c;
            H60.j jVarM;
            H60.m mVarL;
            org.jsoup.parser.i.h hVarE = iVar.e();
            java.lang.String strK = hVarE.K();
            strK.hashCode();
            switch (strK.hashCode()) {
                case -1644953643:
                    if (!strK.equals("frameset")) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case -1377687758:
                    if (strK.equals("button")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1191214428:
                    if (strK.equals("iframe")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1134665583:
                    if (strK.equals("keygen")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1010136971:
                    if (strK.equals("option")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1003243718:
                    if (strK.equals("textarea")) {
                        c = 5;
                        break;
                    }
                    break;
                case -906021636:
                    if (strK.equals("select")) {
                        c = 6;
                        break;
                    }
                    break;
                case -891985998:
                    if (strK.equals("strike")) {
                        c = 7;
                        break;
                    }
                    break;
                case -891980137:
                    if (strK.equals("strong")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -80773204:
                    if (strK.equals("optgroup")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 97:
                    if (strK.equals("a")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 98:
                    if (strK.equals("b")) {
                        c = 11;
                        break;
                    }
                    break;
                case com.mihoyo.platform.utilities.permissions.XPermissionUtils.CODE_CAMERA /* 105 */:
                    if (strK.equals("i")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 115:
                    if (strK.equals(org.chromium.net.AbstractC1305s.a)) {
                        c = '\r';
                        break;
                    }
                    break;
                case 117:
                    if (strK.equals("u")) {
                        c = 14;
                        break;
                    }
                    break;
                case 3152:
                    if (strK.equals(C20.f.g)) {
                        c = 15;
                        break;
                    }
                    break;
                case 3200:
                    if (strK.equals("dd")) {
                        c = 16;
                        break;
                    }
                    break;
                case 3216:
                    if (strK.equals("dt")) {
                        c = 17;
                        break;
                    }
                    break;
                case 3240:
                    if (strK.equals("em")) {
                        c = 18;
                        break;
                    }
                    break;
                case 3273:
                    if (strK.equals("h1")) {
                        c = 19;
                        break;
                    }
                    break;
                case 3274:
                    if (strK.equals("h2")) {
                        c = 20;
                        break;
                    }
                    break;
                case 3275:
                    if (strK.equals("h3")) {
                        c = 21;
                        break;
                    }
                    break;
                case 3276:
                    if (strK.equals("h4")) {
                        c = 22;
                        break;
                    }
                    break;
                case 3277:
                    if (strK.equals("h5")) {
                        c = 23;
                        break;
                    }
                    break;
                case 3278:
                    if (strK.equals("h6")) {
                        c = 24;
                        break;
                    }
                    break;
                case 3338:
                    if (strK.equals("hr")) {
                        c = 25;
                        break;
                    }
                    break;
                case 3453:
                    if (strK.equals("li")) {
                        c = 26;
                        break;
                    }
                    break;
                case 3646:
                    if (strK.equals("rp")) {
                        c = 27;
                        break;
                    }
                    break;
                case 3650:
                    if (strK.equals("rt")) {
                        c = 28;
                        break;
                    }
                    break;
                case 3712:
                    if (strK.equals("tt")) {
                        c = 29;
                        break;
                    }
                    break;
                case 97536:
                    if (strK.equals("big")) {
                        c = 30;
                        break;
                    }
                    break;
                case 104387:
                    if (strK.equals("img")) {
                        c = 31;
                        break;
                    }
                    break;
                case 111267:
                    if (strK.equals("pre")) {
                        c = ' ';
                        break;
                    }
                    break;
                case 114276:
                    if (strK.equals("svg")) {
                        c = '!';
                        break;
                    }
                    break;
                case 117511:
                    if (strK.equals("wbr")) {
                        c = '\"';
                        break;
                    }
                    break;
                case 118811:
                    if (strK.equals("xmp")) {
                        c = '#';
                        break;
                    }
                    break;
                case 3002509:
                    if (strK.equals("area")) {
                        c = '$';
                        break;
                    }
                    break;
                case 3029410:
                    if (strK.equals("body")) {
                        c = '%';
                        break;
                    }
                    break;
                case 3059181:
                    if (strK.equals(Mt.a.e)) {
                        c = '&';
                        break;
                    }
                    break;
                case 3148879:
                    if (strK.equals("font")) {
                        c = '\'';
                        break;
                    }
                    break;
                case 3148996:
                    if (strK.equals("form")) {
                        c = '(';
                        break;
                    }
                    break;
                case 3213227:
                    if (strK.equals("html")) {
                        c = ')';
                        break;
                    }
                    break;
                case 3344136:
                    if (strK.equals("math")) {
                        c = '*';
                        break;
                    }
                    break;
                case 3386833:
                    if (strK.equals("nobr")) {
                        c = '+';
                        break;
                    }
                    break;
                case 3536714:
                    if (strK.equals("span")) {
                        c = v40.C1658g.c;
                        break;
                    }
                    break;
                case 96620249:
                    if (strK.equals("embed")) {
                        c = Y30.f.h;
                        break;
                    }
                    break;
                case 100313435:
                    if (strK.equals("image")) {
                        c = '.';
                        break;
                    }
                    break;
                case 100358090:
                    if (strK.equals("input")) {
                        c = '/';
                        break;
                    }
                    break;
                case 109548807:
                    if (strK.equals("small")) {
                        c = '0';
                        break;
                    }
                    break;
                case 110115790:
                    if (strK.equals("table")) {
                        c = '1';
                        break;
                    }
                    break;
                case 181975684:
                    if (strK.equals("listing")) {
                        c = '2';
                        break;
                    }
                    break;
                case 1973234167:
                    if (strK.equals("plaintext")) {
                        c = '3';
                        break;
                    }
                    break;
                case 2091304424:
                    if (strK.equals("isindex")) {
                        c = '4';
                        break;
                    }
                    break;
                case 2115613112:
                    if (strK.equals("noembed")) {
                        c = '5';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    bVar.C(this);
                    java.util.ArrayList<H60.j> arrayListP = bVar.P();
                    if (arrayListP.size() == 1) {
                        return false;
                    }
                    if ((arrayListP.size() > 2 && !arrayListP.get(1).d2().equals("body")) || !bVar.E()) {
                        return false;
                    }
                    H60.j jVar = arrayListP.get(1);
                    if (jVar.T() != null) {
                        jVar.X();
                    }
                    while (arrayListP.size() > 1) {
                        arrayListP.remove(arrayListP.size() - 1);
                    }
                    bVar.Z(hVarE);
                    bVar.Y0(org.jsoup.parser.c.InFrameset);
                    return true;
                case 1:
                    if (bVar.Q("button")) {
                        bVar.C(this);
                        bVar.n("button");
                        bVar.m(hVarE);
                    } else {
                        bVar.K0();
                        bVar.Z(hVarE);
                        bVar.D(false);
                    }
                    return true;
                case 2:
                    bVar.D(false);
                    org.jsoup.parser.c.handleRawtext(hVarE, bVar);
                    return true;
                case 3:
                case 15:
                case 31:
                case '\"':
                case '$':
                case org.apache.commons.compress.archivers.zip.W.h /* 45 */:
                    bVar.K0();
                    bVar.e0(hVarE);
                    bVar.D(false);
                    return true;
                case 4:
                case '\t':
                    if (bVar.b("option")) {
                        bVar.n("option");
                    }
                    bVar.K0();
                    bVar.Z(hVarE);
                    return true;
                case 5:
                    bVar.Z(hVarE);
                    if (!hVarE.G()) {
                        bVar.c.B(org.jsoup.parser.l.Rcdata);
                        bVar.r0();
                        bVar.D(false);
                        bVar.Y0(org.jsoup.parser.c.Text);
                    }
                    return true;
                case 6:
                    bVar.K0();
                    bVar.Z(hVarE);
                    bVar.D(false);
                    if (!hVarE.n) {
                        org.jsoup.parser.c cVarW0 = bVar.W0();
                        if (cVarW0.equals(org.jsoup.parser.c.InTable) || cVarW0.equals(org.jsoup.parser.c.InCaption) || cVarW0.equals(org.jsoup.parser.c.InTableBody) || cVarW0.equals(org.jsoup.parser.c.InRow) || cVarW0.equals(org.jsoup.parser.c.InCell)) {
                            bVar.Y0(org.jsoup.parser.c.InSelectInTable);
                        } else {
                            bVar.Y0(org.jsoup.parser.c.InSelect);
                        }
                    }
                    return true;
                case 7:
                case '\b':
                case 11:
                case '\f':
                case '\r':
                case 14:
                case 18:
                case 29:
                case 30:
                case '&':
                case '\'':
                case '0':
                    bVar.K0();
                    bVar.H0(bVar.Z(hVarE));
                    return true;
                case '\n':
                    if (bVar.I("a") != null) {
                        bVar.C(this);
                        bVar.n("a");
                        H60.j jVarM2 = bVar.M("a");
                        if (jVarM2 != null) {
                            bVar.L0(jVarM2);
                            bVar.M0(jVarM2);
                        }
                    }
                    bVar.K0();
                    bVar.H0(bVar.Z(hVarE));
                    return true;
                case 16:
                case 17:
                    bVar.D(false);
                    java.util.ArrayList<H60.j> arrayListP2 = bVar.P();
                    int size = arrayListP2.size();
                    int i2 = size - 1;
                    int i3 = i2 >= 24 ? size - 25 : 0;
                    while (true) {
                        if (i2 >= i3) {
                            H60.j jVar2 = arrayListP2.get(i2);
                            if (G60.f.d(jVar2.d2(), org.jsoup.parser.c.z.k)) {
                                bVar.n(jVar2.d2());
                            } else if (!bVar.p0(jVar2) || G60.f.d(jVar2.d2(), org.jsoup.parser.c.z.j)) {
                                i2--;
                            }
                        }
                    }
                    if (bVar.Q("p")) {
                        bVar.n("p");
                    }
                    bVar.Z(hVarE);
                    return true;
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    if (bVar.Q("p")) {
                        bVar.n("p");
                    }
                    if (G60.f.d(bVar.a().d2(), org.jsoup.parser.c.z.i)) {
                        bVar.C(this);
                        bVar.z0();
                    }
                    bVar.Z(hVarE);
                    return true;
                case 25:
                    if (bVar.Q("p")) {
                        bVar.n("p");
                    }
                    bVar.e0(hVarE);
                    bVar.D(false);
                    return true;
                case 26:
                    bVar.D(false);
                    java.util.ArrayList<H60.j> arrayListP3 = bVar.P();
                    int size2 = arrayListP3.size() - 1;
                    while (true) {
                        if (size2 > 0) {
                            H60.j jVar3 = arrayListP3.get(size2);
                            if (jVar3.d2().equals("li")) {
                                bVar.n("li");
                            } else if (!bVar.p0(jVar3) || G60.f.d(jVar3.d2(), org.jsoup.parser.c.z.j)) {
                                size2--;
                            }
                        }
                    }
                    if (bVar.Q("p")) {
                        bVar.n("p");
                    }
                    bVar.Z(hVarE);
                    return true;
                case 27:
                case 28:
                    if (bVar.S("ruby")) {
                        bVar.F();
                        if (!bVar.b("ruby")) {
                            bVar.C(this);
                            bVar.A0("ruby");
                        }
                        bVar.Z(hVarE);
                    }
                    return true;
                case ' ':
                case '2':
                    if (bVar.Q("p")) {
                        bVar.n("p");
                    }
                    bVar.Z(hVarE);
                    bVar.b.E(b60.C0535b.h);
                    bVar.D(false);
                    return true;
                case h30.i.h /* 33 */:
                    bVar.K0();
                    bVar.Z(hVarE);
                    return true;
                case '#':
                    if (bVar.Q("p")) {
                        bVar.n("p");
                    }
                    bVar.K0();
                    bVar.D(false);
                    org.jsoup.parser.c.handleRawtext(hVarE, bVar);
                    return true;
                case '%':
                    bVar.C(this);
                    java.util.ArrayList<H60.j> arrayListP4 = bVar.P();
                    if (arrayListP4.size() == 1) {
                        return false;
                    }
                    if ((arrayListP4.size() > 2 && !arrayListP4.get(1).d2().equals("body")) || bVar.w0("template")) {
                        return false;
                    }
                    bVar.D(false);
                    if (hVarE.F() && (jVarM = bVar.M("body")) != null) {
                        java.util.Iterator<H60.a> it = hVarE.o.iterator();
                        while (it.hasNext()) {
                            H60.a next = it.next();
                            if (!jVarM.D(next.getKey())) {
                                jVarM.j().K(next);
                            }
                        }
                    }
                    return true;
                case '(':
                    if (bVar.L() != null && !bVar.w0("template")) {
                        bVar.C(this);
                        return false;
                    }
                    if (bVar.Q("p")) {
                        bVar.A("p");
                    }
                    bVar.f0(hVarE, true, true);
                    return true;
                case ')':
                    bVar.C(this);
                    if (bVar.w0("template")) {
                        return false;
                    }
                    if (bVar.P().size() > 0) {
                        H60.j jVar4 = bVar.P().get(0);
                        if (hVarE.F()) {
                            java.util.Iterator<H60.a> it2 = hVarE.o.iterator();
                            while (it2.hasNext()) {
                                H60.a next2 = it2.next();
                                if (!jVar4.D(next2.getKey())) {
                                    jVar4.j().K(next2);
                                }
                            }
                        }
                    }
                    return true;
                case '*':
                    bVar.K0();
                    bVar.Z(hVarE);
                    return true;
                case '+':
                    bVar.K0();
                    if (bVar.S("nobr")) {
                        bVar.C(this);
                        bVar.n("nobr");
                        bVar.K0();
                    }
                    bVar.H0(bVar.Z(hVarE));
                    return true;
                case h30.i.i /* 44 */:
                    bVar.K0();
                    bVar.Z(hVarE);
                    return true;
                case '.':
                    if (bVar.M("svg") == null) {
                        return bVar.m(hVarE.I("img"));
                    }
                    bVar.Z(hVarE);
                    return true;
                case '/':
                    bVar.K0();
                    if (!bVar.e0(hVarE).i("type").equalsIgnoreCase("hidden")) {
                        bVar.D(false);
                    }
                    return true;
                case '1':
                    if (bVar.K().k3() != H60.f.b.quirks && bVar.Q("p")) {
                        bVar.n("p");
                    }
                    bVar.Z(hVarE);
                    bVar.D(false);
                    bVar.Y0(org.jsoup.parser.c.InTable);
                    return true;
                case '3':
                    if (bVar.Q("p")) {
                        bVar.n("p");
                    }
                    bVar.Z(hVarE);
                    bVar.c.B(org.jsoup.parser.l.PLAINTEXT);
                    return true;
                case '4':
                    bVar.C(this);
                    if (bVar.L() != null) {
                        return false;
                    }
                    bVar.o("form");
                    if (hVarE.E("action") && (mVarL = bVar.L()) != null && hVarE.E("action")) {
                        mVarL.j().L("action", hVarE.o.v("action"));
                    }
                    bVar.o("hr");
                    bVar.o("label");
                    bVar.m(new org.jsoup.parser.i.c().t(hVarE.E("prompt") ? hVarE.o.v("prompt") : "This is a searchable index. Enter search keywords: "));
                    H60.b bVar2 = new H60.b();
                    if (hVarE.F()) {
                        java.util.Iterator<H60.a> it3 = hVarE.o.iterator();
                        while (it3.hasNext()) {
                            H60.a next3 = it3.next();
                            if (!G60.f.d(next3.getKey(), org.jsoup.parser.c.z.n)) {
                                bVar2.K(next3);
                            }
                        }
                    }
                    bVar2.L("name", "isindex");
                    bVar.p("input", bVar2);
                    bVar.n("label");
                    bVar.o("hr");
                    bVar.n("form");
                    return true;
                case '5':
                    org.jsoup.parser.c.handleRawtext(hVarE, bVar);
                    return true;
                default:
                    if (!org.jsoup.parser.h.j(strK)) {
                        bVar.Z(hVarE);
                    } else if (G60.f.d(strK, org.jsoup.parser.c.z.h)) {
                        if (bVar.Q("p")) {
                            bVar.n("p");
                        }
                        bVar.Z(hVarE);
                    } else {
                        if (G60.f.d(strK, org.jsoup.parser.c.z.g)) {
                            return bVar.F0(iVar, org.jsoup.parser.c.InHead);
                        }
                        if (G60.f.d(strK, org.jsoup.parser.c.z.l)) {
                            bVar.K0();
                            bVar.Z(hVarE);
                            bVar.h0();
                            bVar.D(false);
                        } else {
                            if (!G60.f.d(strK, org.jsoup.parser.c.z.m)) {
                                if (G60.f.d(strK, org.jsoup.parser.c.z.o)) {
                                    bVar.C(this);
                                    return false;
                                }
                                bVar.K0();
                                bVar.Z(hVarE);
                                return true;
                            }
                            bVar.e0(hVarE);
                        }
                    }
                    return true;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean anyOtherEndTag(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            java.lang.String str = iVar.d().f;
            java.util.ArrayList<H60.j> arrayListP = bVar.P();
            if (bVar.M(str) != null) {
                int size = arrayListP.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    H60.j jVar = arrayListP.get(size);
                    if (jVar.d2().equals(str)) {
                        bVar.G(str);
                        if (!bVar.b(str)) {
                            bVar.C(this);
                        }
                        bVar.B0(str);
                    } else {
                        if (bVar.p0(jVar)) {
                            bVar.C(this);
                            return false;
                        }
                        size--;
                    }
                }
            } else {
                bVar.C(this);
                return false;
            }
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            switch (org.jsoup.parser.c.q.a[iVar.a.ordinal()]) {
                case 1:
                    bVar.d0(iVar.b());
                    return true;
                case 2:
                    bVar.C(this);
                    return false;
                case 3:
                    return inBodyStartTag(iVar, bVar);
                case 4:
                    return inBodyEndTag(iVar, bVar);
                case 5:
                    org.jsoup.parser.i.c cVarA = iVar.a();
                    if (cVarA.u().equals(org.jsoup.parser.c.nullString)) {
                        bVar.C(this);
                        return false;
                    }
                    if (bVar.E() && org.jsoup.parser.c.isWhitespace(cVarA)) {
                        bVar.K0();
                        bVar.c0(cVarA);
                        return true;
                    }
                    bVar.K0();
                    bVar.c0(cVarA);
                    bVar.D(false);
                    return true;
                case 6:
                    if (bVar.X0() > 0) {
                        return bVar.F0(iVar, org.jsoup.parser.c.InTemplate);
                    }
                    return true;
                default:
                    return true;
            }
        }
    };
    public static final org.jsoup.parser.c Text = new org.jsoup.parser.c("Text", 7) { // from class: org.jsoup.parser.c.x
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (iVar.i()) {
                bVar.c0(iVar.a());
                return true;
            }
            if (iVar.l()) {
                bVar.C(this);
                bVar.z0();
                bVar.Y0(bVar.y0());
                return bVar.m(iVar);
            }
            if (!iVar.m()) {
                return true;
            }
            bVar.z0();
            bVar.Y0(bVar.y0());
            return true;
        }
    };
    public static final org.jsoup.parser.c InTable = new org.jsoup.parser.c("InTable", 8) { // from class: org.jsoup.parser.c.y
        {
            org.jsoup.parser.c.k kVar = null;
        }

        public boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            bVar.C(this);
            bVar.U0(true);
            bVar.F0(iVar, org.jsoup.parser.c.InBody);
            bVar.U0(false);
            return true;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (iVar.i() && G60.f.d(bVar.a().d2(), org.jsoup.parser.c.z.A)) {
                bVar.u0();
                bVar.r0();
                bVar.Y0(org.jsoup.parser.c.InTableText);
                return bVar.m(iVar);
            }
            if (iVar.j()) {
                bVar.d0(iVar.b());
                return true;
            }
            if (iVar.k()) {
                bVar.C(this);
                return false;
            }
            if (!iVar.n()) {
                if (!iVar.m()) {
                    if (!iVar.l()) {
                        return anythingElse(iVar, bVar);
                    }
                    if (bVar.b("html")) {
                        bVar.C(this);
                    }
                    return true;
                }
                java.lang.String strK = iVar.d().K();
                if (strK.equals("table")) {
                    if (!bVar.Y(strK)) {
                        bVar.C(this);
                        return false;
                    }
                    bVar.B0("table");
                    bVar.S0();
                } else {
                    if (G60.f.d(strK, org.jsoup.parser.c.z.z)) {
                        bVar.C(this);
                        return false;
                    }
                    if (!strK.equals("template")) {
                        return anythingElse(iVar, bVar);
                    }
                    bVar.F0(iVar, org.jsoup.parser.c.InHead);
                }
                return true;
            }
            org.jsoup.parser.i.h hVarE = iVar.e();
            java.lang.String strK2 = hVarE.K();
            if (strK2.equals("caption")) {
                bVar.y();
                bVar.h0();
                bVar.Z(hVarE);
                bVar.Y0(org.jsoup.parser.c.InCaption);
            } else if (strK2.equals("colgroup")) {
                bVar.y();
                bVar.Z(hVarE);
                bVar.Y0(org.jsoup.parser.c.InColumnGroup);
            } else {
                if (strK2.equals("col")) {
                    bVar.y();
                    bVar.o("colgroup");
                    return bVar.m(iVar);
                }
                if (G60.f.d(strK2, org.jsoup.parser.c.z.s)) {
                    bVar.y();
                    bVar.Z(hVarE);
                    bVar.Y0(org.jsoup.parser.c.InTableBody);
                } else {
                    if (G60.f.d(strK2, org.jsoup.parser.c.z.t)) {
                        bVar.y();
                        bVar.o("tbody");
                        return bVar.m(iVar);
                    }
                    if (strK2.equals("table")) {
                        bVar.C(this);
                        if (!bVar.Y(strK2)) {
                            return false;
                        }
                        bVar.B0(strK2);
                        if (bVar.S0()) {
                            return bVar.m(iVar);
                        }
                        bVar.Z(hVarE);
                        return true;
                    }
                    if (G60.f.d(strK2, org.jsoup.parser.c.z.u)) {
                        return bVar.F0(iVar, org.jsoup.parser.c.InHead);
                    }
                    if (strK2.equals("input")) {
                        if (!hVarE.F() || !hVarE.o.v("type").equalsIgnoreCase("hidden")) {
                            return anythingElse(iVar, bVar);
                        }
                        bVar.e0(hVarE);
                    } else {
                        if (!strK2.equals("form")) {
                            return anythingElse(iVar, bVar);
                        }
                        bVar.C(this);
                        if (bVar.L() != null || bVar.w0("template")) {
                            return false;
                        }
                        bVar.f0(hVarE, false, false);
                    }
                }
            }
            return true;
        }
    };
    public static final org.jsoup.parser.c InTableText = new org.jsoup.parser.c("InTableText", 9) { // from class: org.jsoup.parser.c.a
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (iVar.a == org.jsoup.parser.i.j.Character) {
                org.jsoup.parser.i.c cVarA = iVar.a();
                if (cVarA.u().equals(org.jsoup.parser.c.nullString)) {
                    bVar.C(this);
                    return false;
                }
                bVar.O().add(cVarA.u());
                return true;
            }
            if (bVar.O().size() > 0) {
                for (java.lang.String str : bVar.O()) {
                    if (org.jsoup.parser.c.isWhitespace(str)) {
                        bVar.c0(new org.jsoup.parser.i.c().t(str));
                    } else {
                        bVar.C(this);
                        if (G60.f.d(bVar.a().d2(), org.jsoup.parser.c.z.A)) {
                            bVar.U0(true);
                            bVar.F0(new org.jsoup.parser.i.c().t(str), org.jsoup.parser.c.InBody);
                            bVar.U0(false);
                        } else {
                            bVar.F0(new org.jsoup.parser.i.c().t(str), org.jsoup.parser.c.InBody);
                        }
                    }
                }
                bVar.u0();
            }
            bVar.Y0(bVar.y0());
            return bVar.m(iVar);
        }
    };
    public static final org.jsoup.parser.c InCaption = new org.jsoup.parser.c("InCaption", 10) { // from class: org.jsoup.parser.c.b
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (iVar.m() && iVar.d().K().equals("caption")) {
                if (!bVar.Y(iVar.d().K())) {
                    bVar.C(this);
                    return false;
                }
                bVar.F();
                if (!bVar.b("caption")) {
                    bVar.C(this);
                }
                bVar.B0("caption");
                bVar.v();
                bVar.Y0(org.jsoup.parser.c.InTable);
                return true;
            }
            if ((iVar.n() && G60.f.d(iVar.e().K(), org.jsoup.parser.c.z.y)) || (iVar.m() && iVar.d().K().equals("table"))) {
                bVar.C(this);
                if (bVar.n("caption")) {
                    return bVar.m(iVar);
                }
                return true;
            }
            if (!iVar.m() || !G60.f.d(iVar.d().K(), org.jsoup.parser.c.z.J)) {
                return bVar.F0(iVar, org.jsoup.parser.c.InBody);
            }
            bVar.C(this);
            return false;
        }
    };
    public static final org.jsoup.parser.c InColumnGroup = new org.jsoup.parser.c("InColumnGroup", 11) { // from class: org.jsoup.parser.c.c
        {
            org.jsoup.parser.c.k kVar = null;
        }

        private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (!bVar.b("colgroup")) {
                bVar.C(this);
                return false;
            }
            bVar.z0();
            bVar.Y0(org.jsoup.parser.c.InTable);
            bVar.m(iVar);
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
        @Override // org.jsoup.parser.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            boolean z2 = false;
            if (org.jsoup.parser.c.isWhitespace(iVar)) {
                bVar.c0(iVar.a());
                return true;
            }
            int i2 = org.jsoup.parser.c.q.a[iVar.a.ordinal()];
            if (i2 == 1) {
                bVar.d0(iVar.b());
            } else if (i2 == 2) {
                bVar.C(this);
            } else if (i2 == 3) {
                org.jsoup.parser.i.h hVarE = iVar.e();
                java.lang.String strK = hVarE.K();
                strK.hashCode();
                switch (strK.hashCode()) {
                    case -1321546630:
                        if (!strK.equals("template")) {
                            z2 = -1;
                            break;
                        }
                        break;
                    case 98688:
                        if (strK.equals("col")) {
                            z2 = true;
                            break;
                        }
                        break;
                    case 3213227:
                        if (strK.equals("html")) {
                            z2 = 2;
                            break;
                        }
                        break;
                }
                switch (z2) {
                    case false:
                        bVar.F0(iVar, org.jsoup.parser.c.InHead);
                        break;
                    case true:
                        bVar.e0(hVarE);
                        break;
                    case true:
                        return bVar.F0(iVar, org.jsoup.parser.c.InBody);
                    default:
                        return anythingElse(iVar, bVar);
                }
            } else {
                if (i2 != 4) {
                    if (i2 == 6 && bVar.b("html")) {
                        return true;
                    }
                    return anythingElse(iVar, bVar);
                }
                java.lang.String strK2 = iVar.d().K();
                strK2.hashCode();
                if (strK2.equals("template")) {
                    bVar.F0(iVar, org.jsoup.parser.c.InHead);
                } else {
                    if (!strK2.equals("colgroup")) {
                        return anythingElse(iVar, bVar);
                    }
                    if (!bVar.b(strK2)) {
                        bVar.C(this);
                        return false;
                    }
                    bVar.z0();
                    bVar.Y0(org.jsoup.parser.c.InTable);
                }
            }
            return true;
        }
    };
    public static final org.jsoup.parser.c InTableBody = new org.jsoup.parser.c("InTableBody", 12) { // from class: org.jsoup.parser.c.d
        {
            org.jsoup.parser.c.k kVar = null;
        }

        private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            return bVar.F0(iVar, org.jsoup.parser.c.InTable);
        }

        private boolean exitTableBody(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (!bVar.Y("tbody") && !bVar.Y("thead") && !bVar.S("tfoot")) {
                bVar.C(this);
                return false;
            }
            bVar.x();
            bVar.n(bVar.a().d2());
            return bVar.m(iVar);
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            int i2 = org.jsoup.parser.c.q.a[iVar.a.ordinal()];
            if (i2 == 3) {
                org.jsoup.parser.i.h hVarE = iVar.e();
                java.lang.String strK = hVarE.K();
                if (strK.equals("tr")) {
                    bVar.x();
                    bVar.Z(hVarE);
                    bVar.Y0(org.jsoup.parser.c.InRow);
                    return true;
                }
                if (!G60.f.d(strK, org.jsoup.parser.c.z.v)) {
                    return G60.f.d(strK, org.jsoup.parser.c.z.B) ? exitTableBody(iVar, bVar) : anythingElse(iVar, bVar);
                }
                bVar.C(this);
                bVar.o("tr");
                return bVar.m(hVarE);
            }
            if (i2 != 4) {
                return anythingElse(iVar, bVar);
            }
            java.lang.String strK2 = iVar.d().K();
            if (!G60.f.d(strK2, org.jsoup.parser.c.z.H)) {
                if (strK2.equals("table")) {
                    return exitTableBody(iVar, bVar);
                }
                if (!G60.f.d(strK2, org.jsoup.parser.c.z.C)) {
                    return anythingElse(iVar, bVar);
                }
                bVar.C(this);
                return false;
            }
            if (!bVar.Y(strK2)) {
                bVar.C(this);
                return false;
            }
            bVar.x();
            bVar.z0();
            bVar.Y0(org.jsoup.parser.c.InTable);
            return true;
        }
    };
    public static final org.jsoup.parser.c InRow = new org.jsoup.parser.c("InRow", 13) { // from class: org.jsoup.parser.c.e
        {
            org.jsoup.parser.c.k kVar = null;
        }

        private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            return bVar.F0(iVar, org.jsoup.parser.c.InTable);
        }

        private boolean handleMissingTr(org.jsoup.parser.i iVar, org.jsoup.parser.m mVar) {
            if (mVar.n("tr")) {
                return mVar.m(iVar);
            }
            return false;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (iVar.n()) {
                org.jsoup.parser.i.h hVarE = iVar.e();
                java.lang.String strK = hVarE.K();
                if (!G60.f.d(strK, org.jsoup.parser.c.z.v)) {
                    return G60.f.d(strK, org.jsoup.parser.c.z.D) ? handleMissingTr(iVar, bVar) : anythingElse(iVar, bVar);
                }
                bVar.z();
                bVar.Z(hVarE);
                bVar.Y0(org.jsoup.parser.c.InCell);
                bVar.h0();
                return true;
            }
            if (!iVar.m()) {
                return anythingElse(iVar, bVar);
            }
            java.lang.String strK2 = iVar.d().K();
            if (strK2.equals("tr")) {
                if (!bVar.Y(strK2)) {
                    bVar.C(this);
                    return false;
                }
                bVar.z();
                bVar.z0();
                bVar.Y0(org.jsoup.parser.c.InTableBody);
                return true;
            }
            if (strK2.equals("table")) {
                return handleMissingTr(iVar, bVar);
            }
            if (!G60.f.d(strK2, org.jsoup.parser.c.z.s)) {
                if (!G60.f.d(strK2, org.jsoup.parser.c.z.E)) {
                    return anythingElse(iVar, bVar);
                }
                bVar.C(this);
                return false;
            }
            if (!bVar.Y(strK2) || !bVar.Y("tr")) {
                bVar.C(this);
                return false;
            }
            bVar.z();
            bVar.z0();
            bVar.Y0(org.jsoup.parser.c.InTableBody);
            return true;
        }
    };
    public static final org.jsoup.parser.c InCell = new org.jsoup.parser.c("InCell", 14) { // from class: org.jsoup.parser.c.f
        {
            org.jsoup.parser.c.k kVar = null;
        }

        private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            return bVar.F0(iVar, org.jsoup.parser.c.InBody);
        }

        private void closeCell(org.jsoup.parser.b bVar) {
            if (bVar.Y("td")) {
                bVar.n("td");
            } else {
                bVar.n("th");
            }
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (!iVar.m()) {
                if (!iVar.n() || !G60.f.d(iVar.e().K(), org.jsoup.parser.c.z.y)) {
                    return anythingElse(iVar, bVar);
                }
                if (bVar.Y("td") || bVar.Y("th")) {
                    closeCell(bVar);
                    return bVar.m(iVar);
                }
                bVar.C(this);
                return false;
            }
            java.lang.String strK = iVar.d().K();
            if (!G60.f.d(strK, org.jsoup.parser.c.z.v)) {
                if (G60.f.d(strK, org.jsoup.parser.c.z.w)) {
                    bVar.C(this);
                    return false;
                }
                if (!G60.f.d(strK, org.jsoup.parser.c.z.x)) {
                    return anythingElse(iVar, bVar);
                }
                if (bVar.Y(strK)) {
                    closeCell(bVar);
                    return bVar.m(iVar);
                }
                bVar.C(this);
                return false;
            }
            if (!bVar.Y(strK)) {
                bVar.C(this);
                bVar.Y0(org.jsoup.parser.c.InRow);
                return false;
            }
            bVar.F();
            if (!bVar.b(strK)) {
                bVar.C(this);
            }
            bVar.B0(strK);
            bVar.v();
            bVar.Y0(org.jsoup.parser.c.InRow);
            return true;
        }
    };
    public static final org.jsoup.parser.c InSelect = new org.jsoup.parser.c("InSelect", 15) { // from class: org.jsoup.parser.c.g
        {
            org.jsoup.parser.c.k kVar = null;
        }

        private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            bVar.C(this);
            return false;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            java.lang.String strK;
            switch (org.jsoup.parser.c.q.a[iVar.a.ordinal()]) {
                case 1:
                    bVar.d0(iVar.b());
                    return true;
                case 2:
                    bVar.C(this);
                    return false;
                case 3:
                    org.jsoup.parser.i.h hVarE = iVar.e();
                    java.lang.String strK2 = hVarE.K();
                    if (strK2.equals("html")) {
                        return bVar.F0(hVarE, org.jsoup.parser.c.InBody);
                    }
                    if (strK2.equals("option")) {
                        if (bVar.b("option")) {
                            bVar.n("option");
                        }
                        bVar.Z(hVarE);
                    } else {
                        if (!strK2.equals("optgroup")) {
                            if (strK2.equals("select")) {
                                bVar.C(this);
                                return bVar.n("select");
                            }
                            if (!G60.f.d(strK2, org.jsoup.parser.c.z.F)) {
                                return (strK2.equals("script") || strK2.equals("template")) ? bVar.F0(iVar, org.jsoup.parser.c.InHead) : anythingElse(iVar, bVar);
                            }
                            bVar.C(this);
                            if (!bVar.V("select")) {
                                return false;
                            }
                            bVar.n("select");
                            return bVar.m(hVarE);
                        }
                        if (bVar.b("option")) {
                            bVar.n("option");
                        }
                        if (bVar.b("optgroup")) {
                            bVar.n("optgroup");
                        }
                        bVar.Z(hVarE);
                    }
                    return true;
                case 4:
                    strK = iVar.d().K();
                    strK.hashCode();
                    switch (strK) {
                        case "template":
                            return bVar.F0(iVar, org.jsoup.parser.c.InHead);
                        case "option":
                            if (bVar.b("option")) {
                                bVar.z0();
                            } else {
                                bVar.C(this);
                            }
                            return true;
                        case "select":
                            if (!bVar.V(strK)) {
                                bVar.C(this);
                                return false;
                            }
                            bVar.B0(strK);
                            bVar.S0();
                            return true;
                        case "optgroup":
                            if (bVar.b("option") && bVar.t(bVar.a()) != null && bVar.t(bVar.a()).d2().equals("optgroup")) {
                                bVar.n("option");
                            }
                            if (bVar.b("optgroup")) {
                                bVar.z0();
                            } else {
                                bVar.C(this);
                            }
                            return true;
                        default:
                            return anythingElse(iVar, bVar);
                    }
                case 5:
                    org.jsoup.parser.i.c cVarA = iVar.a();
                    if (cVarA.u().equals(org.jsoup.parser.c.nullString)) {
                        bVar.C(this);
                        return false;
                    }
                    bVar.c0(cVarA);
                    return true;
                case 6:
                    if (!bVar.b("html")) {
                        bVar.C(this);
                    }
                    return true;
                default:
                    return anythingElse(iVar, bVar);
            }
        }
    };
    public static final org.jsoup.parser.c InSelectInTable = new org.jsoup.parser.c("InSelectInTable", 16) { // from class: org.jsoup.parser.c.h
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (iVar.n() && G60.f.d(iVar.e().K(), org.jsoup.parser.c.z.G)) {
                bVar.C(this);
                bVar.B0("select");
                bVar.S0();
                return bVar.m(iVar);
            }
            if (!iVar.m() || !G60.f.d(iVar.d().K(), org.jsoup.parser.c.z.G)) {
                return bVar.F0(iVar, org.jsoup.parser.c.InSelect);
            }
            bVar.C(this);
            if (!bVar.Y(iVar.d().K())) {
                return false;
            }
            bVar.B0("select");
            bVar.S0();
            return bVar.m(iVar);
        }
    };
    public static final org.jsoup.parser.c InTemplate = new org.jsoup.parser.c("InTemplate", 17) { // from class: org.jsoup.parser.c.i
        {
            org.jsoup.parser.c.k kVar = null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            switch (org.jsoup.parser.c.q.a[iVar.a.ordinal()]) {
                case 1:
                case 2:
                case 5:
                    bVar.F0(iVar, org.jsoup.parser.c.InBody);
                    return true;
                case 3:
                    java.lang.String strK = iVar.e().K();
                    if (G60.f.d(strK, org.jsoup.parser.c.z.K)) {
                        bVar.F0(iVar, org.jsoup.parser.c.InHead);
                        return true;
                    }
                    if (G60.f.d(strK, org.jsoup.parser.c.z.L)) {
                        bVar.D0();
                        org.jsoup.parser.c cVar = org.jsoup.parser.c.InTable;
                        bVar.I0(cVar);
                        bVar.Y0(cVar);
                        return bVar.m(iVar);
                    }
                    if (strK.equals("col")) {
                        bVar.D0();
                        org.jsoup.parser.c cVar2 = org.jsoup.parser.c.InColumnGroup;
                        bVar.I0(cVar2);
                        bVar.Y0(cVar2);
                        return bVar.m(iVar);
                    }
                    if (strK.equals("tr")) {
                        bVar.D0();
                        org.jsoup.parser.c cVar3 = org.jsoup.parser.c.InTableBody;
                        bVar.I0(cVar3);
                        bVar.Y0(cVar3);
                        return bVar.m(iVar);
                    }
                    if (strK.equals("td") || strK.equals("th")) {
                        bVar.D0();
                        org.jsoup.parser.c cVar4 = org.jsoup.parser.c.InRow;
                        bVar.I0(cVar4);
                        bVar.Y0(cVar4);
                        return bVar.m(iVar);
                    }
                    bVar.D0();
                    org.jsoup.parser.c cVar5 = org.jsoup.parser.c.InBody;
                    bVar.I0(cVar5);
                    bVar.Y0(cVar5);
                    return bVar.m(iVar);
                case 4:
                    if (iVar.d().K().equals("template")) {
                        bVar.F0(iVar, org.jsoup.parser.c.InHead);
                        return true;
                    }
                    bVar.C(this);
                    return false;
                case 6:
                    if (!bVar.w0("template")) {
                        return true;
                    }
                    bVar.C(this);
                    bVar.B0("template");
                    bVar.v();
                    bVar.D0();
                    bVar.S0();
                    if (bVar.W0() == org.jsoup.parser.c.InTemplate || bVar.X0() >= 12) {
                        return true;
                    }
                    return bVar.m(iVar);
                default:
                    return true;
            }
        }
    };
    public static final org.jsoup.parser.c AfterBody = new org.jsoup.parser.c("AfterBody", 18) { // from class: org.jsoup.parser.c.j
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (org.jsoup.parser.c.isWhitespace(iVar)) {
                bVar.c0(iVar.a());
                return true;
            }
            if (iVar.j()) {
                bVar.d0(iVar.b());
                return true;
            }
            if (iVar.k()) {
                bVar.C(this);
                return false;
            }
            if (iVar.n() && iVar.e().K().equals("html")) {
                return bVar.F0(iVar, org.jsoup.parser.c.InBody);
            }
            if (!iVar.m() || !iVar.d().K().equals("html")) {
                if (iVar.l()) {
                    return true;
                }
                bVar.C(this);
                bVar.R0();
                return bVar.m(iVar);
            }
            if (bVar.m0()) {
                bVar.C(this);
                return false;
            }
            if (bVar.w0("html")) {
                bVar.B0("html");
            }
            bVar.Y0(org.jsoup.parser.c.AfterAfterBody);
            return true;
        }
    };
    public static final org.jsoup.parser.c InFrameset = new org.jsoup.parser.c("InFrameset", 19) { // from class: org.jsoup.parser.c.l
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            org.jsoup.parser.i.h hVarE;
            if (org.jsoup.parser.c.isWhitespace(iVar)) {
                bVar.c0(iVar.a());
            } else if (iVar.j()) {
                bVar.d0(iVar.b());
            } else {
                if (iVar.k()) {
                    bVar.C(this);
                    return false;
                }
                if (iVar.n()) {
                    hVarE = iVar.e();
                    java.lang.String strK = hVarE.K();
                    strK.hashCode();
                    switch (strK) {
                        case "frameset":
                            bVar.Z(hVarE);
                            break;
                        case "html":
                            return bVar.F0(hVarE, org.jsoup.parser.c.InBody);
                        case "frame":
                            bVar.e0(hVarE);
                            break;
                        case "noframes":
                            return bVar.F0(hVarE, org.jsoup.parser.c.InHead);
                        default:
                            bVar.C(this);
                            return false;
                    }
                } else if (iVar.m() && iVar.d().K().equals("frameset")) {
                    if (bVar.b("html")) {
                        bVar.C(this);
                        return false;
                    }
                    bVar.z0();
                    if (!bVar.m0() && !bVar.b("frameset")) {
                        bVar.Y0(org.jsoup.parser.c.AfterFrameset);
                    }
                } else {
                    if (!iVar.l()) {
                        bVar.C(this);
                        return false;
                    }
                    if (!bVar.b("html")) {
                        bVar.C(this);
                    }
                }
            }
            return true;
        }
    };
    public static final org.jsoup.parser.c AfterFrameset = new org.jsoup.parser.c("AfterFrameset", 20) { // from class: org.jsoup.parser.c.m
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (org.jsoup.parser.c.isWhitespace(iVar)) {
                bVar.c0(iVar.a());
                return true;
            }
            if (iVar.j()) {
                bVar.d0(iVar.b());
                return true;
            }
            if (iVar.k()) {
                bVar.C(this);
                return false;
            }
            if (iVar.n() && iVar.e().K().equals("html")) {
                return bVar.F0(iVar, org.jsoup.parser.c.InBody);
            }
            if (iVar.m() && iVar.d().K().equals("html")) {
                bVar.Y0(org.jsoup.parser.c.AfterAfterFrameset);
                return true;
            }
            if (iVar.n() && iVar.e().K().equals("noframes")) {
                return bVar.F0(iVar, org.jsoup.parser.c.InHead);
            }
            if (iVar.l()) {
                return true;
            }
            bVar.C(this);
            return false;
        }
    };
    public static final org.jsoup.parser.c AfterAfterBody = new org.jsoup.parser.c("AfterAfterBody", 21) { // from class: org.jsoup.parser.c.n
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (iVar.j()) {
                bVar.d0(iVar.b());
                return true;
            }
            if (iVar.k() || (iVar.n() && iVar.e().K().equals("html"))) {
                return bVar.F0(iVar, org.jsoup.parser.c.InBody);
            }
            if (org.jsoup.parser.c.isWhitespace(iVar)) {
                bVar.c0(iVar.a());
                return true;
            }
            if (iVar.l()) {
                return true;
            }
            bVar.C(this);
            bVar.R0();
            return bVar.m(iVar);
        }
    };
    public static final org.jsoup.parser.c AfterAfterFrameset = new org.jsoup.parser.c("AfterAfterFrameset", 22) { // from class: org.jsoup.parser.c.o
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (iVar.j()) {
                bVar.d0(iVar.b());
                return true;
            }
            if (iVar.k() || org.jsoup.parser.c.isWhitespace(iVar) || (iVar.n() && iVar.e().K().equals("html"))) {
                return bVar.F0(iVar, org.jsoup.parser.c.InBody);
            }
            if (iVar.l()) {
                return true;
            }
            if (iVar.n() && iVar.e().K().equals("noframes")) {
                return bVar.F0(iVar, org.jsoup.parser.c.InHead);
            }
            bVar.C(this);
            return false;
        }
    };
    public static final org.jsoup.parser.c ForeignContent = new org.jsoup.parser.c("ForeignContent", 23) { // from class: org.jsoup.parser.c.p
        {
            org.jsoup.parser.c.k kVar = null;
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            return true;
        }
    };
    private static final /* synthetic */ org.jsoup.parser.c[] $VALUES = $values();
    private static final java.lang.String nullString = java.lang.String.valueOf((char) 0);

    public enum k extends org.jsoup.parser.c {
        public k(java.lang.String str, int i) {
            super(str, i, null);
        }

        @Override // org.jsoup.parser.c
        public boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (org.jsoup.parser.c.isWhitespace(iVar)) {
                return true;
            }
            if (iVar.j()) {
                bVar.d0(iVar.b());
            } else {
                if (!iVar.k()) {
                    bVar.Y0(org.jsoup.parser.c.BeforeHtml);
                    return bVar.m(iVar);
                }
                org.jsoup.parser.i.e eVarC = iVar.c();
                H60.g gVar = new H60.g(bVar.h.d(eVarC.t()), eVarC.v(), eVarC.w());
                gVar.v0(eVarC.u());
                bVar.K().x0(gVar);
                bVar.j(gVar, iVar);
                if (eVarC.x()) {
                    bVar.K().l3(H60.f.b.quirks);
                }
                bVar.Y0(org.jsoup.parser.c.BeforeHtml);
            }
            return true;
        }
    }

    public static /* synthetic */ class q {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[org.jsoup.parser.i.j.values().length];
            a = iArr;
            try {
                iArr[org.jsoup.parser.i.j.Comment.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[org.jsoup.parser.i.j.Doctype.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[org.jsoup.parser.i.j.StartTag.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[org.jsoup.parser.i.j.EndTag.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                a[org.jsoup.parser.i.j.Character.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                a[org.jsoup.parser.i.j.EOF.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
        }
    }

    public static final class z {
        public static final java.lang.String[] a = {"base", "basefont", "bgsound", "command", "link"};
        public static final java.lang.String[] b = {"noframes", "style"};
        public static final java.lang.String[] c = {"body", C20.f.g, "html"};
        public static final java.lang.String[] d = {"body", C20.f.g, "html"};
        public static final java.lang.String[] e = {"body", C20.f.g, B50.S.F, "html"};
        public static final java.lang.String[] f = {"basefont", "bgsound", "link", "meta", "noframes", "style"};
        public static final java.lang.String[] g = {"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "template", "title"};
        public static final java.lang.String[] h = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};
        public static final java.lang.String[] i = {"h1", "h2", "h3", "h4", "h5", "h6"};
        public static final java.lang.String[] j = {"address", "div", "p"};
        public static final java.lang.String[] k = {"dd", "dt"};
        public static final java.lang.String[] l = {"applet", "marquee", "object"};
        public static final java.lang.String[] m = {"param", "source", "track"};
        public static final java.lang.String[] n = {"action", "name", "prompt"};
        public static final java.lang.String[] o = {"caption", "col", "colgroup", "frame", B50.S.F, "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final java.lang.String[] p = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};
        public static final java.lang.String[] q = {"a", "b", "big", Mt.a.e, "em", "font", "i", "nobr", org.chromium.net.AbstractC1305s.a, "small", "strike", "strong", "tt", "u"};
        public static final java.lang.String[] r = {"table", "tbody", "tfoot", "thead", "tr"};
        public static final java.lang.String[] s = {"tbody", "tfoot", "thead"};
        public static final java.lang.String[] t = {"td", "th", "tr"};
        public static final java.lang.String[] u = {"script", "style", "template"};
        public static final java.lang.String[] v = {"td", "th"};
        public static final java.lang.String[] w = {"body", "caption", "col", "colgroup", "html"};
        public static final java.lang.String[] x = {"table", "tbody", "tfoot", "thead", "tr"};
        public static final java.lang.String[] y = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final java.lang.String[] z = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final java.lang.String[] A = {"table", "tbody", "tfoot", "thead", "tr"};
        public static final java.lang.String[] B = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
        public static final java.lang.String[] C = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};
        public static final java.lang.String[] D = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};
        public static final java.lang.String[] E = {"body", "caption", "col", "colgroup", "html", "td", "th"};
        public static final java.lang.String[] F = {"input", "keygen", "textarea"};
        public static final java.lang.String[] G = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final java.lang.String[] H = {"tbody", "tfoot", "thead"};
        public static final java.lang.String[] I = {B50.S.F, "noscript"};
        public static final java.lang.String[] J = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final java.lang.String[] K = {"base", "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "template", "title"};
        public static final java.lang.String[] L = {"caption", "colgroup", "tbody", "tfoot", "thead"};
    }

    private static /* synthetic */ org.jsoup.parser.c[] $values() {
        return new org.jsoup.parser.c[]{Initial, BeforeHtml, BeforeHead, InHead, InHeadNoscript, AfterHead, InBody, Text, InTable, InTableText, InCaption, InColumnGroup, InTableBody, InRow, InCell, InSelect, InSelectInTable, InTemplate, AfterBody, InFrameset, AfterFrameset, AfterAfterBody, AfterAfterFrameset, ForeignContent};
    }

    private c(java.lang.String str, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleRawtext(org.jsoup.parser.i.h hVar, org.jsoup.parser.b bVar) {
        bVar.c.B(org.jsoup.parser.l.Rawtext);
        bVar.r0();
        bVar.Y0(Text);
        bVar.Z(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleRcData(org.jsoup.parser.i.h hVar, org.jsoup.parser.b bVar) {
        bVar.c.B(org.jsoup.parser.l.Rcdata);
        bVar.r0();
        bVar.Y0(Text);
        bVar.Z(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWhitespace(org.jsoup.parser.i iVar) {
        if (iVar.i()) {
            return G60.f.g(iVar.a().u());
        }
        return false;
    }

    public static org.jsoup.parser.c valueOf(java.lang.String str) {
        return (org.jsoup.parser.c) java.lang.Enum.valueOf(org.jsoup.parser.c.class, str);
    }

    public static org.jsoup.parser.c[] values() {
        return (org.jsoup.parser.c[]) $VALUES.clone();
    }

    public abstract boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar);

    public /* synthetic */ c(java.lang.String str, int i2, org.jsoup.parser.c.k kVar) {
        this(str, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWhitespace(java.lang.String str) {
        return G60.f.g(str);
    }
}
