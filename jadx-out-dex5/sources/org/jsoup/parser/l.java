package org.jsoup.parser;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class l {
    private static final char eof = 65535;
    private static final char replacementChar = 65533;
    public static final org.jsoup.parser.l Data = new org.jsoup.parser.l.C1400k("Data", 0);
    public static final org.jsoup.parser.l CharacterReferenceInData = new org.jsoup.parser.l("CharacterReferenceInData", 1) { // from class: org.jsoup.parser.l.v
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            org.jsoup.parser.l.readCharRef(kVar, org.jsoup.parser.l.Data);
        }
    };
    public static final org.jsoup.parser.l Rcdata = new org.jsoup.parser.l("Rcdata", 2) { // from class: org.jsoup.parser.l.G
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cV = aVar.v();
            if (cV == 0) {
                kVar.x(this);
                aVar.a();
                kVar.l((char) 65533);
            } else {
                if (cV == '&') {
                    kVar.a(org.jsoup.parser.l.CharacterReferenceInRcdata);
                    return;
                }
                if (cV == '<') {
                    kVar.a(org.jsoup.parser.l.RcdataLessthanSign);
                } else if (cV != 65535) {
                    kVar.m(aVar.i());
                } else {
                    kVar.o(new org.jsoup.parser.i.f());
                }
            }
        }
    };
    public static final org.jsoup.parser.l CharacterReferenceInRcdata = new org.jsoup.parser.l("CharacterReferenceInRcdata", 3) { // from class: org.jsoup.parser.l.R
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            org.jsoup.parser.l.readCharRef(kVar, org.jsoup.parser.l.Rcdata);
        }
    };
    public static final org.jsoup.parser.l Rawtext = new org.jsoup.parser.l("Rawtext", 4) { // from class: org.jsoup.parser.l.c0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            org.jsoup.parser.l.readRawData(kVar, aVar, this, org.jsoup.parser.l.RawtextLessthanSign);
        }
    };
    public static final org.jsoup.parser.l ScriptData = new org.jsoup.parser.l("ScriptData", 5) { // from class: org.jsoup.parser.l.l0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            org.jsoup.parser.l.readRawData(kVar, aVar, this, org.jsoup.parser.l.ScriptDataLessthanSign);
        }
    };
    public static final org.jsoup.parser.l PLAINTEXT = new org.jsoup.parser.l("PLAINTEXT", 6) { // from class: org.jsoup.parser.l.m0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cV = aVar.v();
            if (cV == 0) {
                kVar.x(this);
                aVar.a();
                kVar.l((char) 65533);
            } else if (cV != 65535) {
                kVar.m(aVar.p(org.jsoup.parser.l.nullChar));
            } else {
                kVar.o(new org.jsoup.parser.i.f());
            }
        }
    };
    public static final org.jsoup.parser.l TagOpen = new org.jsoup.parser.l("TagOpen", 7) { // from class: org.jsoup.parser.l.n0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cV = aVar.v();
            if (cV == '!') {
                kVar.a(org.jsoup.parser.l.MarkupDeclarationOpen);
                return;
            }
            if (cV == '/') {
                kVar.a(org.jsoup.parser.l.EndTagOpen);
                return;
            }
            if (cV == '?') {
                kVar.f();
                kVar.B(org.jsoup.parser.l.BogusComment);
            } else if (aVar.K()) {
                kVar.i(true);
                kVar.B(org.jsoup.parser.l.TagName);
            } else {
                kVar.x(this);
                kVar.l('<');
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l EndTagOpen = new org.jsoup.parser.l("EndTagOpen", 8) { // from class: org.jsoup.parser.l.o0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (aVar.x()) {
                kVar.u(this);
                kVar.m("</");
                kVar.B(org.jsoup.parser.l.Data);
            } else if (aVar.K()) {
                kVar.i(false);
                kVar.B(org.jsoup.parser.l.TagName);
            } else if (aVar.G('>')) {
                kVar.x(this);
                kVar.a(org.jsoup.parser.l.Data);
            } else {
                kVar.x(this);
                kVar.f();
                kVar.n.t('/');
                kVar.B(org.jsoup.parser.l.BogusComment);
            }
        }
    };
    public static final org.jsoup.parser.l TagName = new org.jsoup.parser.l("TagName", 9) { // from class: org.jsoup.parser.l.a
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            kVar.k.A(aVar.o());
            char cG = aVar.g();
            if (cG == 0) {
                kVar.k.A(org.jsoup.parser.l.replacementStr);
                return;
            }
            if (cG != ' ') {
                if (cG == '/') {
                    kVar.B(org.jsoup.parser.l.SelfClosingStartTag);
                    return;
                }
                if (cG == '<') {
                    aVar.W();
                    kVar.x(this);
                } else if (cG != '>') {
                    if (cG == 65535) {
                        kVar.u(this);
                        kVar.B(org.jsoup.parser.l.Data);
                        return;
                    } else if (cG != '\t' && cG != '\n' && cG != '\f' && cG != '\r') {
                        kVar.k.z(cG);
                        return;
                    }
                }
                kVar.t();
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            kVar.B(org.jsoup.parser.l.BeforeAttributeName);
        }
    };
    public static final org.jsoup.parser.l RcdataLessthanSign = new org.jsoup.parser.l("RcdataLessthanSign", 10) { // from class: org.jsoup.parser.l.b
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (aVar.G('/')) {
                kVar.j();
                kVar.a(org.jsoup.parser.l.RCDATAEndTagOpen);
            } else if (!aVar.K() || kVar.b() == null || aVar.u(kVar.c())) {
                kVar.m("<");
                kVar.B(org.jsoup.parser.l.Rcdata);
            } else {
                kVar.k = kVar.i(false).I(kVar.b());
                kVar.t();
                kVar.B(org.jsoup.parser.l.TagOpen);
            }
        }
    };
    public static final org.jsoup.parser.l RCDATAEndTagOpen = new org.jsoup.parser.l("RCDATAEndTagOpen", 11) { // from class: org.jsoup.parser.l.c
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (!aVar.K()) {
                kVar.m("</");
                kVar.B(org.jsoup.parser.l.Rcdata);
            } else {
                kVar.i(false);
                kVar.k.z(aVar.v());
                kVar.h.append(aVar.v());
                kVar.a(org.jsoup.parser.l.RCDATAEndTagName);
            }
        }
    };
    public static final org.jsoup.parser.l RCDATAEndTagName = new org.jsoup.parser.l("RCDATAEndTagName", 12) { // from class: org.jsoup.parser.l.d
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        private void anythingElse(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            kVar.m("</");
            kVar.n(kVar.h);
            aVar.W();
            kVar.B(org.jsoup.parser.l.Rcdata);
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            if (aVar.K()) {
                java.lang.String strL = aVar.l();
                kVar.k.A(strL);
                kVar.h.append(strL);
                return;
            }
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                if (kVar.z()) {
                    kVar.B(org.jsoup.parser.l.BeforeAttributeName);
                    return;
                } else {
                    anythingElse(kVar, aVar);
                    return;
                }
            }
            if (cG == '/') {
                if (kVar.z()) {
                    kVar.B(org.jsoup.parser.l.SelfClosingStartTag);
                    return;
                } else {
                    anythingElse(kVar, aVar);
                    return;
                }
            }
            if (cG != '>') {
                anythingElse(kVar, aVar);
            } else if (!kVar.z()) {
                anythingElse(kVar, aVar);
            } else {
                kVar.t();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l RawtextLessthanSign = new org.jsoup.parser.l("RawtextLessthanSign", 13) { // from class: org.jsoup.parser.l.e
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (aVar.G('/')) {
                kVar.j();
                kVar.a(org.jsoup.parser.l.RawtextEndTagOpen);
            } else {
                kVar.l('<');
                kVar.B(org.jsoup.parser.l.Rawtext);
            }
        }
    };
    public static final org.jsoup.parser.l RawtextEndTagOpen = new org.jsoup.parser.l("RawtextEndTagOpen", 14) { // from class: org.jsoup.parser.l.f
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            org.jsoup.parser.l.readEndTag(kVar, aVar, org.jsoup.parser.l.RawtextEndTagName, org.jsoup.parser.l.Rawtext);
        }
    };
    public static final org.jsoup.parser.l RawtextEndTagName = new org.jsoup.parser.l("RawtextEndTagName", 15) { // from class: org.jsoup.parser.l.g
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            org.jsoup.parser.l.handleDataEndTag(kVar, aVar, org.jsoup.parser.l.Rawtext);
        }
    };
    public static final org.jsoup.parser.l ScriptDataLessthanSign = new org.jsoup.parser.l("ScriptDataLessthanSign", 16) { // from class: org.jsoup.parser.l.h
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '!') {
                kVar.m("<!");
                kVar.B(org.jsoup.parser.l.ScriptDataEscapeStart);
                return;
            }
            if (cG == '/') {
                kVar.j();
                kVar.B(org.jsoup.parser.l.ScriptDataEndTagOpen);
            } else if (cG != 65535) {
                kVar.m("<");
                aVar.W();
                kVar.B(org.jsoup.parser.l.ScriptData);
            } else {
                kVar.m("<");
                kVar.u(this);
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataEndTagOpen = new org.jsoup.parser.l("ScriptDataEndTagOpen", 17) { // from class: org.jsoup.parser.l.i
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            org.jsoup.parser.l.readEndTag(kVar, aVar, org.jsoup.parser.l.ScriptDataEndTagName, org.jsoup.parser.l.ScriptData);
        }
    };
    public static final org.jsoup.parser.l ScriptDataEndTagName = new org.jsoup.parser.l("ScriptDataEndTagName", 18) { // from class: org.jsoup.parser.l.j
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            org.jsoup.parser.l.handleDataEndTag(kVar, aVar, org.jsoup.parser.l.ScriptData);
        }
    };
    public static final org.jsoup.parser.l ScriptDataEscapeStart = new org.jsoup.parser.l("ScriptDataEscapeStart", 19) { // from class: org.jsoup.parser.l.l
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (!aVar.G(Y30.f.h)) {
                kVar.B(org.jsoup.parser.l.ScriptData);
            } else {
                kVar.l(Y30.f.h);
                kVar.a(org.jsoup.parser.l.ScriptDataEscapeStartDash);
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataEscapeStartDash = new org.jsoup.parser.l("ScriptDataEscapeStartDash", 20) { // from class: org.jsoup.parser.l.m
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (!aVar.G(Y30.f.h)) {
                kVar.B(org.jsoup.parser.l.ScriptData);
            } else {
                kVar.l(Y30.f.h);
                kVar.a(org.jsoup.parser.l.ScriptDataEscapedDashDash);
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataEscaped = new org.jsoup.parser.l("ScriptDataEscaped", 21) { // from class: org.jsoup.parser.l.n
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            if (aVar.x()) {
                kVar.u(this);
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            char cV = aVar.v();
            if (cV == 0) {
                kVar.x(this);
                aVar.a();
                kVar.l((char) 65533);
            } else if (cV == '-') {
                kVar.l(Y30.f.h);
                kVar.a(org.jsoup.parser.l.ScriptDataEscapedDash);
            } else if (cV != '<') {
                kVar.m(aVar.r(Y30.f.h, '<', org.jsoup.parser.l.nullChar));
            } else {
                kVar.a(org.jsoup.parser.l.ScriptDataEscapedLessthanSign);
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataEscapedDash = new org.jsoup.parser.l("ScriptDataEscapedDash", 22) { // from class: org.jsoup.parser.l.o
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            if (aVar.x()) {
                kVar.u(this);
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.l((char) 65533);
                kVar.B(org.jsoup.parser.l.ScriptDataEscaped);
            } else if (cG == '-') {
                kVar.l(cG);
                kVar.B(org.jsoup.parser.l.ScriptDataEscapedDashDash);
            } else if (cG == '<') {
                kVar.B(org.jsoup.parser.l.ScriptDataEscapedLessthanSign);
            } else {
                kVar.l(cG);
                kVar.B(org.jsoup.parser.l.ScriptDataEscaped);
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataEscapedDashDash = new org.jsoup.parser.l("ScriptDataEscapedDashDash", 23) { // from class: org.jsoup.parser.l.p
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            if (aVar.x()) {
                kVar.u(this);
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.l((char) 65533);
                kVar.B(org.jsoup.parser.l.ScriptDataEscaped);
            } else {
                if (cG == '-') {
                    kVar.l(cG);
                    return;
                }
                if (cG == '<') {
                    kVar.B(org.jsoup.parser.l.ScriptDataEscapedLessthanSign);
                } else if (cG != '>') {
                    kVar.l(cG);
                    kVar.B(org.jsoup.parser.l.ScriptDataEscaped);
                } else {
                    kVar.l(cG);
                    kVar.B(org.jsoup.parser.l.ScriptData);
                }
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataEscapedLessthanSign = new org.jsoup.parser.l("ScriptDataEscapedLessthanSign", 24) { // from class: org.jsoup.parser.l.q
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (aVar.K()) {
                kVar.j();
                kVar.h.append(aVar.v());
                kVar.m("<");
                kVar.l(aVar.v());
                kVar.a(org.jsoup.parser.l.ScriptDataDoubleEscapeStart);
                return;
            }
            if (aVar.G('/')) {
                kVar.j();
                kVar.a(org.jsoup.parser.l.ScriptDataEscapedEndTagOpen);
            } else {
                kVar.l('<');
                kVar.B(org.jsoup.parser.l.ScriptDataEscaped);
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataEscapedEndTagOpen = new org.jsoup.parser.l("ScriptDataEscapedEndTagOpen", 25) { // from class: org.jsoup.parser.l.r
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (!aVar.K()) {
                kVar.m("</");
                kVar.B(org.jsoup.parser.l.ScriptDataEscaped);
            } else {
                kVar.i(false);
                kVar.k.z(aVar.v());
                kVar.h.append(aVar.v());
                kVar.a(org.jsoup.parser.l.ScriptDataEscapedEndTagName);
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataEscapedEndTagName = new org.jsoup.parser.l("ScriptDataEscapedEndTagName", 26) { // from class: org.jsoup.parser.l.s
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            org.jsoup.parser.l.handleDataEndTag(kVar, aVar, org.jsoup.parser.l.ScriptDataEscaped);
        }
    };
    public static final org.jsoup.parser.l ScriptDataDoubleEscapeStart = new org.jsoup.parser.l("ScriptDataDoubleEscapeStart", 27) { // from class: org.jsoup.parser.l.t
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            org.jsoup.parser.l.handleDataDoubleEscapeTag(kVar, aVar, org.jsoup.parser.l.ScriptDataDoubleEscaped, org.jsoup.parser.l.ScriptDataEscaped);
        }
    };
    public static final org.jsoup.parser.l ScriptDataDoubleEscaped = new org.jsoup.parser.l("ScriptDataDoubleEscaped", 28) { // from class: org.jsoup.parser.l.u
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cV = aVar.v();
            if (cV == 0) {
                kVar.x(this);
                aVar.a();
                kVar.l((char) 65533);
            } else if (cV == '-') {
                kVar.l(cV);
                kVar.a(org.jsoup.parser.l.ScriptDataDoubleEscapedDash);
            } else if (cV == '<') {
                kVar.l(cV);
                kVar.a(org.jsoup.parser.l.ScriptDataDoubleEscapedLessthanSign);
            } else if (cV != 65535) {
                kVar.m(aVar.r(Y30.f.h, '<', org.jsoup.parser.l.nullChar));
            } else {
                kVar.u(this);
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataDoubleEscapedDash = new org.jsoup.parser.l("ScriptDataDoubleEscapedDash", 29) { // from class: org.jsoup.parser.l.w
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.l((char) 65533);
                kVar.B(org.jsoup.parser.l.ScriptDataDoubleEscaped);
            } else if (cG == '-') {
                kVar.l(cG);
                kVar.B(org.jsoup.parser.l.ScriptDataDoubleEscapedDashDash);
            } else if (cG == '<') {
                kVar.l(cG);
                kVar.B(org.jsoup.parser.l.ScriptDataDoubleEscapedLessthanSign);
            } else if (cG != 65535) {
                kVar.l(cG);
                kVar.B(org.jsoup.parser.l.ScriptDataDoubleEscaped);
            } else {
                kVar.u(this);
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataDoubleEscapedDashDash = new org.jsoup.parser.l("ScriptDataDoubleEscapedDashDash", 30) { // from class: org.jsoup.parser.l.x
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.l((char) 65533);
                kVar.B(org.jsoup.parser.l.ScriptDataDoubleEscaped);
                return;
            }
            if (cG == '-') {
                kVar.l(cG);
                return;
            }
            if (cG == '<') {
                kVar.l(cG);
                kVar.B(org.jsoup.parser.l.ScriptDataDoubleEscapedLessthanSign);
            } else if (cG == '>') {
                kVar.l(cG);
                kVar.B(org.jsoup.parser.l.ScriptData);
            } else if (cG != 65535) {
                kVar.l(cG);
                kVar.B(org.jsoup.parser.l.ScriptDataDoubleEscaped);
            } else {
                kVar.u(this);
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l ScriptDataDoubleEscapedLessthanSign = new org.jsoup.parser.l("ScriptDataDoubleEscapedLessthanSign", 31) { // from class: org.jsoup.parser.l.y
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (!aVar.G('/')) {
                kVar.B(org.jsoup.parser.l.ScriptDataDoubleEscaped);
                return;
            }
            kVar.l('/');
            kVar.j();
            kVar.a(org.jsoup.parser.l.ScriptDataDoubleEscapeEnd);
        }
    };
    public static final org.jsoup.parser.l ScriptDataDoubleEscapeEnd = new org.jsoup.parser.l("ScriptDataDoubleEscapeEnd", 32) { // from class: org.jsoup.parser.l.z
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            org.jsoup.parser.l.handleDataDoubleEscapeTag(kVar, aVar, org.jsoup.parser.l.ScriptDataEscaped, org.jsoup.parser.l.ScriptDataDoubleEscaped);
        }
    };
    public static final org.jsoup.parser.l BeforeAttributeName = new org.jsoup.parser.l("BeforeAttributeName", 33) { // from class: org.jsoup.parser.l.A
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                aVar.W();
                kVar.x(this);
                kVar.k.J();
                kVar.B(org.jsoup.parser.l.AttributeName);
                return;
            }
            if (cG != ' ') {
                if (cG != '\"' && cG != '\'') {
                    if (cG == '/') {
                        kVar.B(org.jsoup.parser.l.SelfClosingStartTag);
                        return;
                    }
                    if (cG == 65535) {
                        kVar.u(this);
                        kVar.B(org.jsoup.parser.l.Data);
                        return;
                    }
                    if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r') {
                        return;
                    }
                    switch (cG) {
                        case '<':
                            aVar.W();
                            kVar.x(this);
                            break;
                        case '=':
                            break;
                        case '>':
                            break;
                        default:
                            kVar.k.J();
                            aVar.W();
                            kVar.B(org.jsoup.parser.l.AttributeName);
                            return;
                    }
                    kVar.t();
                    kVar.B(org.jsoup.parser.l.Data);
                    return;
                }
                kVar.x(this);
                kVar.k.J();
                kVar.k.t(cG);
                kVar.B(org.jsoup.parser.l.AttributeName);
            }
        }
    };
    public static final org.jsoup.parser.l AttributeName = new org.jsoup.parser.l("AttributeName", 34) { // from class: org.jsoup.parser.l.B
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            kVar.k.u(aVar.s(org.jsoup.parser.l.attributeNameCharsSorted));
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                kVar.B(org.jsoup.parser.l.AfterAttributeName);
                return;
            }
            if (cG != '\"' && cG != '\'') {
                if (cG == '/') {
                    kVar.B(org.jsoup.parser.l.SelfClosingStartTag);
                    return;
                }
                if (cG == 65535) {
                    kVar.u(this);
                    kVar.B(org.jsoup.parser.l.Data);
                    return;
                }
                switch (cG) {
                    case '<':
                        break;
                    case '=':
                        kVar.B(org.jsoup.parser.l.BeforeAttributeValue);
                        break;
                    case '>':
                        kVar.t();
                        kVar.B(org.jsoup.parser.l.Data);
                        break;
                    default:
                        kVar.k.t(cG);
                        break;
                }
                return;
            }
            kVar.x(this);
            kVar.k.t(cG);
        }
    };
    public static final org.jsoup.parser.l AfterAttributeName = new org.jsoup.parser.l("AfterAttributeName", 35) { // from class: org.jsoup.parser.l.C
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.k.t((char) 65533);
                kVar.B(org.jsoup.parser.l.AttributeName);
                return;
            }
            if (cG != ' ') {
                if (cG != '\"' && cG != '\'') {
                    if (cG == '/') {
                        kVar.B(org.jsoup.parser.l.SelfClosingStartTag);
                        return;
                    }
                    if (cG == 65535) {
                        kVar.u(this);
                        kVar.B(org.jsoup.parser.l.Data);
                        return;
                    }
                    if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r') {
                        return;
                    }
                    switch (cG) {
                        case '<':
                            break;
                        case '=':
                            kVar.B(org.jsoup.parser.l.BeforeAttributeValue);
                            break;
                        case '>':
                            kVar.t();
                            kVar.B(org.jsoup.parser.l.Data);
                            break;
                        default:
                            kVar.k.J();
                            aVar.W();
                            kVar.B(org.jsoup.parser.l.AttributeName);
                            break;
                    }
                    return;
                }
                kVar.x(this);
                kVar.k.J();
                kVar.k.t(cG);
                kVar.B(org.jsoup.parser.l.AttributeName);
            }
        }
    };
    public static final org.jsoup.parser.l BeforeAttributeValue = new org.jsoup.parser.l("BeforeAttributeValue", 36) { // from class: org.jsoup.parser.l.D
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.k.v((char) 65533);
                kVar.B(org.jsoup.parser.l.AttributeValue_unquoted);
                return;
            }
            if (cG != ' ') {
                if (cG == '\"') {
                    kVar.B(org.jsoup.parser.l.AttributeValue_doubleQuoted);
                    return;
                }
                if (cG != '`') {
                    if (cG == 65535) {
                        kVar.u(this);
                        kVar.t();
                        kVar.B(org.jsoup.parser.l.Data);
                        return;
                    }
                    if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r') {
                        return;
                    }
                    if (cG == '&') {
                        aVar.W();
                        kVar.B(org.jsoup.parser.l.AttributeValue_unquoted);
                        return;
                    }
                    if (cG == '\'') {
                        kVar.B(org.jsoup.parser.l.AttributeValue_singleQuoted);
                        return;
                    }
                    switch (cG) {
                        case '<':
                        case '=':
                            break;
                        case '>':
                            kVar.x(this);
                            kVar.t();
                            kVar.B(org.jsoup.parser.l.Data);
                            break;
                        default:
                            aVar.W();
                            kVar.B(org.jsoup.parser.l.AttributeValue_unquoted);
                            break;
                    }
                    return;
                }
                kVar.x(this);
                kVar.k.v(cG);
                kVar.B(org.jsoup.parser.l.AttributeValue_unquoted);
            }
        }
    };
    public static final org.jsoup.parser.l AttributeValue_doubleQuoted = new org.jsoup.parser.l("AttributeValue_doubleQuoted", 37) { // from class: org.jsoup.parser.l.E
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            java.lang.String strH = aVar.h(false);
            if (strH.length() > 0) {
                kVar.k.w(strH);
            } else {
                kVar.k.M();
            }
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.k.v((char) 65533);
                return;
            }
            if (cG == '\"') {
                kVar.B(org.jsoup.parser.l.AfterAttributeValue_quoted);
                return;
            }
            if (cG != '&') {
                if (cG != 65535) {
                    kVar.k.v(cG);
                    return;
                } else {
                    kVar.u(this);
                    kVar.B(org.jsoup.parser.l.Data);
                    return;
                }
            }
            int[] iArrE = kVar.e('\"', true);
            if (iArrE != null) {
                kVar.k.y(iArrE);
            } else {
                kVar.k.v('&');
            }
        }
    };
    public static final org.jsoup.parser.l AttributeValue_singleQuoted = new org.jsoup.parser.l("AttributeValue_singleQuoted", 38) { // from class: org.jsoup.parser.l.F
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            java.lang.String strH = aVar.h(true);
            if (strH.length() > 0) {
                kVar.k.w(strH);
            } else {
                kVar.k.M();
            }
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.k.v((char) 65533);
                return;
            }
            if (cG == 65535) {
                kVar.u(this);
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            if (cG != '&') {
                if (cG != '\'') {
                    kVar.k.v(cG);
                    return;
                } else {
                    kVar.B(org.jsoup.parser.l.AfterAttributeValue_quoted);
                    return;
                }
            }
            int[] iArrE = kVar.e('\'', true);
            if (iArrE != null) {
                kVar.k.y(iArrE);
            } else {
                kVar.k.v('&');
            }
        }
    };
    public static final org.jsoup.parser.l AttributeValue_unquoted = new org.jsoup.parser.l("AttributeValue_unquoted", 39) { // from class: org.jsoup.parser.l.H
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            java.lang.String strS = aVar.s(org.jsoup.parser.l.attributeValueUnquoted);
            if (strS.length() > 0) {
                kVar.k.w(strS);
            }
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.k.v((char) 65533);
                return;
            }
            if (cG != ' ') {
                if (cG != '\"' && cG != '`') {
                    if (cG == 65535) {
                        kVar.u(this);
                        kVar.B(org.jsoup.parser.l.Data);
                        return;
                    }
                    if (cG != '\t' && cG != '\n' && cG != '\f' && cG != '\r') {
                        if (cG == '&') {
                            int[] iArrE = kVar.e('>', true);
                            if (iArrE != null) {
                                kVar.k.y(iArrE);
                                return;
                            } else {
                                kVar.k.v('&');
                                return;
                            }
                        }
                        if (cG != '\'') {
                            switch (cG) {
                                case '<':
                                case '=':
                                    break;
                                case '>':
                                    kVar.t();
                                    kVar.B(org.jsoup.parser.l.Data);
                                    break;
                                default:
                                    kVar.k.v(cG);
                                    break;
                            }
                            return;
                        }
                    }
                }
                kVar.x(this);
                kVar.k.v(cG);
                return;
            }
            kVar.B(org.jsoup.parser.l.BeforeAttributeName);
        }
    };
    public static final org.jsoup.parser.l AfterAttributeValue_quoted = new org.jsoup.parser.l("AfterAttributeValue_quoted", 40) { // from class: org.jsoup.parser.l.I
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                kVar.B(org.jsoup.parser.l.BeforeAttributeName);
                return;
            }
            if (cG == '/') {
                kVar.B(org.jsoup.parser.l.SelfClosingStartTag);
                return;
            }
            if (cG == '>') {
                kVar.t();
                kVar.B(org.jsoup.parser.l.Data);
            } else if (cG == 65535) {
                kVar.u(this);
                kVar.B(org.jsoup.parser.l.Data);
            } else {
                aVar.W();
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.BeforeAttributeName);
            }
        }
    };
    public static final org.jsoup.parser.l SelfClosingStartTag = new org.jsoup.parser.l("SelfClosingStartTag", 41) { // from class: org.jsoup.parser.l.J
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '>') {
                kVar.k.n = true;
                kVar.t();
                kVar.B(org.jsoup.parser.l.Data);
            } else if (cG == 65535) {
                kVar.u(this);
                kVar.B(org.jsoup.parser.l.Data);
            } else {
                aVar.W();
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.BeforeAttributeName);
            }
        }
    };
    public static final org.jsoup.parser.l BogusComment = new org.jsoup.parser.l("BogusComment", 42) { // from class: org.jsoup.parser.l.K
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            kVar.n.u(aVar.p('>'));
            char cV = aVar.v();
            if (cV == '>' || cV == 65535) {
                aVar.g();
                kVar.r();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l MarkupDeclarationOpen = new org.jsoup.parser.l("MarkupDeclarationOpen", 43) { // from class: org.jsoup.parser.l.L
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (aVar.E("--")) {
                kVar.g();
                kVar.B(org.jsoup.parser.l.CommentStart);
            } else {
                if (aVar.F("DOCTYPE")) {
                    kVar.B(org.jsoup.parser.l.Doctype);
                    return;
                }
                if (aVar.E("[CDATA[")) {
                    kVar.j();
                    kVar.B(org.jsoup.parser.l.CdataSection);
                } else {
                    kVar.x(this);
                    kVar.f();
                    kVar.B(org.jsoup.parser.l.BogusComment);
                }
            }
        }
    };
    public static final org.jsoup.parser.l CommentStart = new org.jsoup.parser.l("CommentStart", 44) { // from class: org.jsoup.parser.l.M
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.n.t((char) 65533);
                kVar.B(org.jsoup.parser.l.Comment);
                return;
            }
            if (cG == '-') {
                kVar.B(org.jsoup.parser.l.CommentStartDash);
                return;
            }
            if (cG == '>') {
                kVar.x(this);
                kVar.r();
                kVar.B(org.jsoup.parser.l.Data);
            } else if (cG != 65535) {
                aVar.W();
                kVar.B(org.jsoup.parser.l.Comment);
            } else {
                kVar.u(this);
                kVar.r();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l CommentStartDash = new org.jsoup.parser.l("CommentStartDash", 45) { // from class: org.jsoup.parser.l.N
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.n.t((char) 65533);
                kVar.B(org.jsoup.parser.l.Comment);
                return;
            }
            if (cG == '-') {
                kVar.B(org.jsoup.parser.l.CommentEnd);
                return;
            }
            if (cG == '>') {
                kVar.x(this);
                kVar.r();
                kVar.B(org.jsoup.parser.l.Data);
            } else if (cG != 65535) {
                kVar.n.t(cG);
                kVar.B(org.jsoup.parser.l.Comment);
            } else {
                kVar.u(this);
                kVar.r();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l Comment = new org.jsoup.parser.l("Comment", 46) { // from class: org.jsoup.parser.l.O
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cV = aVar.v();
            if (cV == 0) {
                kVar.x(this);
                aVar.a();
                kVar.n.t((char) 65533);
            } else if (cV == '-') {
                kVar.a(org.jsoup.parser.l.CommentEndDash);
            } else {
                if (cV != 65535) {
                    kVar.n.u(aVar.r(Y30.f.h, org.jsoup.parser.l.nullChar));
                    return;
                }
                kVar.u(this);
                kVar.r();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l CommentEndDash = new org.jsoup.parser.l("CommentEndDash", 47) { // from class: org.jsoup.parser.l.P
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.n.t(Y30.f.h).t((char) 65533);
                kVar.B(org.jsoup.parser.l.Comment);
            } else {
                if (cG == '-') {
                    kVar.B(org.jsoup.parser.l.CommentEnd);
                    return;
                }
                if (cG != 65535) {
                    kVar.n.t(Y30.f.h).t(cG);
                    kVar.B(org.jsoup.parser.l.Comment);
                } else {
                    kVar.u(this);
                    kVar.r();
                    kVar.B(org.jsoup.parser.l.Data);
                }
            }
        }
    };
    public static final org.jsoup.parser.l CommentEnd = new org.jsoup.parser.l("CommentEnd", 48) { // from class: org.jsoup.parser.l.Q
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.n.u("--").t((char) 65533);
                kVar.B(org.jsoup.parser.l.Comment);
                return;
            }
            if (cG == '!') {
                kVar.B(org.jsoup.parser.l.CommentEndBang);
                return;
            }
            if (cG == '-') {
                kVar.n.t(Y30.f.h);
                return;
            }
            if (cG == '>') {
                kVar.r();
                kVar.B(org.jsoup.parser.l.Data);
            } else if (cG != 65535) {
                kVar.n.u("--").t(cG);
                kVar.B(org.jsoup.parser.l.Comment);
            } else {
                kVar.u(this);
                kVar.r();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l CommentEndBang = new org.jsoup.parser.l("CommentEndBang", 49) { // from class: org.jsoup.parser.l.S
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.n.u("--!").t((char) 65533);
                kVar.B(org.jsoup.parser.l.Comment);
                return;
            }
            if (cG == '-') {
                kVar.n.u("--!");
                kVar.B(org.jsoup.parser.l.CommentEndDash);
                return;
            }
            if (cG == '>') {
                kVar.r();
                kVar.B(org.jsoup.parser.l.Data);
            } else if (cG != 65535) {
                kVar.n.u("--!").t(cG);
                kVar.B(org.jsoup.parser.l.Comment);
            } else {
                kVar.u(this);
                kVar.r();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l Doctype = new org.jsoup.parser.l("Doctype", 50) { // from class: org.jsoup.parser.l.T
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                kVar.B(org.jsoup.parser.l.BeforeDoctypeName);
                return;
            }
            if (cG != '>') {
                if (cG != 65535) {
                    kVar.x(this);
                    kVar.B(org.jsoup.parser.l.BeforeDoctypeName);
                    return;
                }
                kVar.u(this);
            }
            kVar.x(this);
            kVar.h();
            kVar.m.i = true;
            kVar.s();
            kVar.B(org.jsoup.parser.l.Data);
        }
    };
    public static final org.jsoup.parser.l BeforeDoctypeName = new org.jsoup.parser.l("BeforeDoctypeName", 51) { // from class: org.jsoup.parser.l.U
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            if (aVar.K()) {
                kVar.h();
                kVar.B(org.jsoup.parser.l.DoctypeName);
                return;
            }
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.h();
                kVar.m.e.append((char) 65533);
                kVar.B(org.jsoup.parser.l.DoctypeName);
                return;
            }
            if (cG != ' ') {
                if (cG == 65535) {
                    kVar.u(this);
                    kVar.h();
                    kVar.m.i = true;
                    kVar.s();
                    kVar.B(org.jsoup.parser.l.Data);
                    return;
                }
                if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r') {
                    return;
                }
                kVar.h();
                kVar.m.e.append(cG);
                kVar.B(org.jsoup.parser.l.DoctypeName);
            }
        }
    };
    public static final org.jsoup.parser.l DoctypeName = new org.jsoup.parser.l("DoctypeName", 52) { // from class: org.jsoup.parser.l.V
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            if (aVar.N()) {
                kVar.m.e.append(aVar.l());
                return;
            }
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.m.e.append((char) 65533);
                return;
            }
            if (cG != ' ') {
                if (cG == '>') {
                    kVar.s();
                    kVar.B(org.jsoup.parser.l.Data);
                    return;
                }
                if (cG == 65535) {
                    kVar.u(this);
                    kVar.m.i = true;
                    kVar.s();
                    kVar.B(org.jsoup.parser.l.Data);
                    return;
                }
                if (cG != '\t' && cG != '\n' && cG != '\f' && cG != '\r') {
                    kVar.m.e.append(cG);
                    return;
                }
            }
            kVar.B(org.jsoup.parser.l.AfterDoctypeName);
        }
    };
    public static final org.jsoup.parser.l AfterDoctypeName = new org.jsoup.parser.l("AfterDoctypeName", 53) { // from class: org.jsoup.parser.l.W
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) {
            if (aVar.x()) {
                kVar.u(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            if (aVar.I('\t', '\n', '\r', '\f', ' ')) {
                aVar.a();
                return;
            }
            if (aVar.G('>')) {
                kVar.s();
                kVar.a(org.jsoup.parser.l.Data);
                return;
            }
            if (aVar.F(H60.g.f)) {
                kVar.m.f = H60.g.f;
                kVar.B(org.jsoup.parser.l.AfterDoctypePublicKeyword);
            } else if (aVar.F(H60.g.g)) {
                kVar.m.f = H60.g.g;
                kVar.B(org.jsoup.parser.l.AfterDoctypeSystemKeyword);
            } else {
                kVar.x(this);
                kVar.m.i = true;
                kVar.a(org.jsoup.parser.l.BogusDoctype);
            }
        }
    };
    public static final org.jsoup.parser.l AfterDoctypePublicKeyword = new org.jsoup.parser.l("AfterDoctypePublicKeyword", 54) { // from class: org.jsoup.parser.l.X
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                kVar.B(org.jsoup.parser.l.BeforeDoctypePublicIdentifier);
                return;
            }
            if (cG == '\"') {
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            if (cG == '\'') {
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.DoctypePublicIdentifier_singleQuoted);
                return;
            }
            if (cG == '>') {
                kVar.x(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            if (cG != 65535) {
                kVar.x(this);
                kVar.m.i = true;
                kVar.B(org.jsoup.parser.l.BogusDoctype);
            } else {
                kVar.u(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l BeforeDoctypePublicIdentifier = new org.jsoup.parser.l("BeforeDoctypePublicIdentifier", 55) { // from class: org.jsoup.parser.l.Y
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                return;
            }
            if (cG == '\"') {
                kVar.B(org.jsoup.parser.l.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            if (cG == '\'') {
                kVar.B(org.jsoup.parser.l.DoctypePublicIdentifier_singleQuoted);
                return;
            }
            if (cG == '>') {
                kVar.x(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            if (cG != 65535) {
                kVar.x(this);
                kVar.m.i = true;
                kVar.B(org.jsoup.parser.l.BogusDoctype);
            } else {
                kVar.u(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l DoctypePublicIdentifier_doubleQuoted = new org.jsoup.parser.l("DoctypePublicIdentifier_doubleQuoted", 56) { // from class: org.jsoup.parser.l.Z
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.m.g.append((char) 65533);
                return;
            }
            if (cG == '\"') {
                kVar.B(org.jsoup.parser.l.AfterDoctypePublicIdentifier);
                return;
            }
            if (cG == '>') {
                kVar.x(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            if (cG != 65535) {
                kVar.m.g.append(cG);
                return;
            }
            kVar.u(this);
            kVar.m.i = true;
            kVar.s();
            kVar.B(org.jsoup.parser.l.Data);
        }
    };
    public static final org.jsoup.parser.l DoctypePublicIdentifier_singleQuoted = new org.jsoup.parser.l("DoctypePublicIdentifier_singleQuoted", 57) { // from class: org.jsoup.parser.l.a0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.m.g.append((char) 65533);
                return;
            }
            if (cG == '\'') {
                kVar.B(org.jsoup.parser.l.AfterDoctypePublicIdentifier);
                return;
            }
            if (cG == '>') {
                kVar.x(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            if (cG != 65535) {
                kVar.m.g.append(cG);
                return;
            }
            kVar.u(this);
            kVar.m.i = true;
            kVar.s();
            kVar.B(org.jsoup.parser.l.Data);
        }
    };
    public static final org.jsoup.parser.l AfterDoctypePublicIdentifier = new org.jsoup.parser.l("AfterDoctypePublicIdentifier", 58) { // from class: org.jsoup.parser.l.b0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                kVar.B(org.jsoup.parser.l.BetweenDoctypePublicAndSystemIdentifiers);
                return;
            }
            if (cG == '\"') {
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cG == '\'') {
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cG == '>') {
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            } else if (cG != 65535) {
                kVar.x(this);
                kVar.m.i = true;
                kVar.B(org.jsoup.parser.l.BogusDoctype);
            } else {
                kVar.u(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l BetweenDoctypePublicAndSystemIdentifiers = new org.jsoup.parser.l("BetweenDoctypePublicAndSystemIdentifiers", 59) { // from class: org.jsoup.parser.l.d0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                return;
            }
            if (cG == '\"') {
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cG == '\'') {
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cG == '>') {
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            } else if (cG != 65535) {
                kVar.x(this);
                kVar.m.i = true;
                kVar.B(org.jsoup.parser.l.BogusDoctype);
            } else {
                kVar.u(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l AfterDoctypeSystemKeyword = new org.jsoup.parser.l("AfterDoctypeSystemKeyword", 60) { // from class: org.jsoup.parser.l.e0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                kVar.B(org.jsoup.parser.l.BeforeDoctypeSystemIdentifier);
                return;
            }
            if (cG == '\"') {
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cG == '\'') {
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cG == '>') {
                kVar.x(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            if (cG != 65535) {
                kVar.x(this);
                kVar.m.i = true;
                kVar.s();
            } else {
                kVar.u(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l BeforeDoctypeSystemIdentifier = new org.jsoup.parser.l("BeforeDoctypeSystemIdentifier", 61) { // from class: org.jsoup.parser.l.f0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                return;
            }
            if (cG == '\"') {
                kVar.B(org.jsoup.parser.l.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cG == '\'') {
                kVar.B(org.jsoup.parser.l.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cG == '>') {
                kVar.x(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            if (cG != 65535) {
                kVar.x(this);
                kVar.m.i = true;
                kVar.B(org.jsoup.parser.l.BogusDoctype);
            } else {
                kVar.u(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l DoctypeSystemIdentifier_doubleQuoted = new org.jsoup.parser.l("DoctypeSystemIdentifier_doubleQuoted", 62) { // from class: org.jsoup.parser.l.g0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.m.h.append((char) 65533);
                return;
            }
            if (cG == '\"') {
                kVar.B(org.jsoup.parser.l.AfterDoctypeSystemIdentifier);
                return;
            }
            if (cG == '>') {
                kVar.x(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            if (cG != 65535) {
                kVar.m.h.append(cG);
                return;
            }
            kVar.u(this);
            kVar.m.i = true;
            kVar.s();
            kVar.B(org.jsoup.parser.l.Data);
        }
    };
    public static final org.jsoup.parser.l DoctypeSystemIdentifier_singleQuoted = new org.jsoup.parser.l("DoctypeSystemIdentifier_singleQuoted", 63) { // from class: org.jsoup.parser.l.h0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == 0) {
                kVar.x(this);
                kVar.m.h.append((char) 65533);
                return;
            }
            if (cG == '\'') {
                kVar.B(org.jsoup.parser.l.AfterDoctypeSystemIdentifier);
                return;
            }
            if (cG == '>') {
                kVar.x(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
                return;
            }
            if (cG != 65535) {
                kVar.m.h.append(cG);
                return;
            }
            kVar.u(this);
            kVar.m.i = true;
            kVar.s();
            kVar.B(org.jsoup.parser.l.Data);
        }
    };
    public static final org.jsoup.parser.l AfterDoctypeSystemIdentifier = new org.jsoup.parser.l("AfterDoctypeSystemIdentifier", 64) { // from class: org.jsoup.parser.l.i0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                return;
            }
            if (cG == '>') {
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            } else if (cG != 65535) {
                kVar.x(this);
                kVar.B(org.jsoup.parser.l.BogusDoctype);
            } else {
                kVar.u(this);
                kVar.m.i = true;
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l BogusDoctype = new org.jsoup.parser.l("BogusDoctype", 65) { // from class: org.jsoup.parser.l.j0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cG = aVar.g();
            if (cG == '>') {
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            } else {
                if (cG != 65535) {
                    return;
                }
                kVar.s();
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    public static final org.jsoup.parser.l CdataSection = new org.jsoup.parser.l("CdataSection", 66) { // from class: org.jsoup.parser.l.k0
        {
            org.jsoup.parser.l.C1400k c1400k = null;
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            kVar.h.append(aVar.q("]]>"));
            if (aVar.E("]]>") || aVar.x()) {
                kVar.o(new org.jsoup.parser.i.b(kVar.h.toString()));
                kVar.B(org.jsoup.parser.l.Data);
            }
        }
    };
    private static final /* synthetic */ org.jsoup.parser.l[] $VALUES = $values();
    static final char[] attributeNameCharsSorted = {'\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', '=', '>'};
    static final char nullChar = 0;
    static final char[] attributeValueUnquoted = {nullChar, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', '=', '>', '`'};
    private static final java.lang.String replacementStr = java.lang.String.valueOf((char) 65533);

    /* renamed from: org.jsoup.parser.l$k, reason: case insensitive filesystem */
    public enum C1400k extends org.jsoup.parser.l {
        public C1400k(java.lang.String str, int i) {
            super(str, i, null);
        }

        @Override // org.jsoup.parser.l
        public void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar) throws java.io.IOException {
            char cV = aVar.v();
            if (cV == 0) {
                kVar.x(this);
                kVar.l(aVar.g());
            } else {
                if (cV == '&') {
                    kVar.a(org.jsoup.parser.l.CharacterReferenceInData);
                    return;
                }
                if (cV == '<') {
                    kVar.a(org.jsoup.parser.l.TagOpen);
                } else if (cV != 65535) {
                    kVar.m(aVar.i());
                } else {
                    kVar.o(new org.jsoup.parser.i.f());
                }
            }
        }
    }

    private static /* synthetic */ org.jsoup.parser.l[] $values() {
        return new org.jsoup.parser.l[]{Data, CharacterReferenceInData, Rcdata, CharacterReferenceInRcdata, Rawtext, ScriptData, PLAINTEXT, TagOpen, EndTagOpen, TagName, RcdataLessthanSign, RCDATAEndTagOpen, RCDATAEndTagName, RawtextLessthanSign, RawtextEndTagOpen, RawtextEndTagName, ScriptDataLessthanSign, ScriptDataEndTagOpen, ScriptDataEndTagName, ScriptDataEscapeStart, ScriptDataEscapeStartDash, ScriptDataEscaped, ScriptDataEscapedDash, ScriptDataEscapedDashDash, ScriptDataEscapedLessthanSign, ScriptDataEscapedEndTagOpen, ScriptDataEscapedEndTagName, ScriptDataDoubleEscapeStart, ScriptDataDoubleEscaped, ScriptDataDoubleEscapedDash, ScriptDataDoubleEscapedDashDash, ScriptDataDoubleEscapedLessthanSign, ScriptDataDoubleEscapeEnd, BeforeAttributeName, AttributeName, AfterAttributeName, BeforeAttributeValue, AttributeValue_doubleQuoted, AttributeValue_singleQuoted, AttributeValue_unquoted, AfterAttributeValue_quoted, SelfClosingStartTag, BogusComment, MarkupDeclarationOpen, CommentStart, CommentStartDash, Comment, CommentEndDash, CommentEnd, CommentEndBang, Doctype, BeforeDoctypeName, DoctypeName, AfterDoctypeName, AfterDoctypePublicKeyword, BeforeDoctypePublicIdentifier, DoctypePublicIdentifier_doubleQuoted, DoctypePublicIdentifier_singleQuoted, AfterDoctypePublicIdentifier, BetweenDoctypePublicAndSystemIdentifiers, AfterDoctypeSystemKeyword, BeforeDoctypeSystemIdentifier, DoctypeSystemIdentifier_doubleQuoted, DoctypeSystemIdentifier_singleQuoted, AfterDoctypeSystemIdentifier, BogusDoctype, CdataSection};
    }

    private l(java.lang.String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataDoubleEscapeTag(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar, org.jsoup.parser.l lVar, org.jsoup.parser.l lVar2) throws java.io.IOException {
        if (aVar.N()) {
            java.lang.String strL = aVar.l();
            kVar.h.append(strL);
            kVar.m(strL);
            return;
        }
        char cG = aVar.g();
        if (cG != '\t' && cG != '\n' && cG != '\f' && cG != '\r' && cG != ' ' && cG != '/' && cG != '>') {
            aVar.W();
            kVar.B(lVar2);
        } else {
            if (kVar.h.toString().equals("script")) {
                kVar.B(lVar);
            } else {
                kVar.B(lVar2);
            }
            kVar.l(cG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataEndTag(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar, org.jsoup.parser.l lVar) throws java.io.IOException {
        if (aVar.N()) {
            java.lang.String strL = aVar.l();
            kVar.k.A(strL);
            kVar.h.append(strL);
            return;
        }
        if (kVar.z() && !aVar.x()) {
            char cG = aVar.g();
            if (cG == '\t' || cG == '\n' || cG == '\f' || cG == '\r' || cG == ' ') {
                kVar.B(BeforeAttributeName);
                return;
            }
            if (cG == '/') {
                kVar.B(SelfClosingStartTag);
                return;
            } else {
                if (cG == '>') {
                    kVar.t();
                    kVar.B(Data);
                    return;
                }
                kVar.h.append(cG);
            }
        }
        kVar.m("</");
        kVar.n(kVar.h);
        kVar.B(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readCharRef(org.jsoup.parser.k kVar, org.jsoup.parser.l lVar) {
        int[] iArrE = kVar.e(null, false);
        if (iArrE == null) {
            kVar.l('&');
        } else {
            kVar.q(iArrE);
        }
        kVar.B(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readEndTag(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar, org.jsoup.parser.l lVar, org.jsoup.parser.l lVar2) {
        if (aVar.K()) {
            kVar.i(false);
            kVar.B(lVar);
        } else {
            kVar.m("</");
            kVar.B(lVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readRawData(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar, org.jsoup.parser.l lVar, org.jsoup.parser.l lVar2) throws java.io.IOException {
        char cV = aVar.v();
        if (cV == 0) {
            kVar.x(lVar);
            aVar.a();
            kVar.l((char) 65533);
        } else if (cV == '<') {
            kVar.a(lVar2);
        } else if (cV != 65535) {
            kVar.m(aVar.n());
        } else {
            kVar.o(new org.jsoup.parser.i.f());
        }
    }

    public static org.jsoup.parser.l valueOf(java.lang.String str) {
        return (org.jsoup.parser.l) java.lang.Enum.valueOf(org.jsoup.parser.l.class, str);
    }

    public static org.jsoup.parser.l[] values() {
        return (org.jsoup.parser.l[]) $VALUES.clone();
    }

    public abstract void read(org.jsoup.parser.k kVar, org.jsoup.parser.a aVar);

    public /* synthetic */ l(java.lang.String str, int i, org.jsoup.parser.l.C1400k c1400k) {
        this(str, i);
    }
}
