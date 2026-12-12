package F60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h {
    public static final java.lang.String c = "jsoupSource";
    public static final java.lang.String d = "jsoupContextSource";
    public static final java.lang.String e = "jsoupContextNode";
    public static final java.lang.String f = "javax.xml.xpath.XPathFactory:jsoup";
    public javax.xml.parsers.DocumentBuilderFactory a;
    public boolean b = true;

    public static class a implements J60.g {
        public static final java.lang.String g = "xmlns";
        public static final java.lang.String h = "xmlns:";
        public final org.w3c.dom.Document a;
        public boolean b = true;
        public final java.util.Stack<java.util.HashMap<java.lang.String, java.lang.String>> c;
        public org.w3c.dom.Node d;
        public H60.f.a.EnumC0028a e;

        @javax.annotation.Nullable
        public final H60.j f;

        public a(org.w3c.dom.Document document) {
            java.util.Stack<java.util.HashMap<java.lang.String, java.lang.String>> stack = new java.util.Stack<>();
            this.c = stack;
            this.e = H60.f.a.EnumC0028a.xml;
            this.a = document;
            stack.push(new java.util.HashMap<>());
            this.d = document;
            this.f = (H60.j) document.getUserData(F60.h.d);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0048 A[Catch: DOMException -> 0x0062, TryCatch #0 {DOMException -> 0x0062, blocks: (B:10:0x0037, B:12:0x003f, B:14:0x004e, B:16:0x0058, B:17:0x005f, B:13:0x0048), top: B:30:0x0037 }] */
        @Override // J60.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(H60.p pVar, int i) throws org.w3c.dom.DOMException {
            org.w3c.dom.Element elementCreateElementNS;
            this.c.push(new java.util.HashMap<>(this.c.peek()));
            if (!(pVar instanceof H60.j)) {
                if (pVar instanceof H60.t) {
                    H60.t tVar = (H60.t) pVar;
                    e(this.a.createTextNode(tVar.u0()), tVar);
                    return;
                } else if (pVar instanceof H60.d) {
                    H60.d dVar = (H60.d) pVar;
                    e(this.a.createComment(dVar.u0()), dVar);
                    return;
                } else {
                    if (pVar instanceof H60.e) {
                        H60.e eVar = (H60.e) pVar;
                        e(this.a.createTextNode(eVar.t0()), eVar);
                        return;
                    }
                    return;
                }
            }
            H60.j jVar = (H60.j) pVar;
            java.lang.String str = this.b ? this.c.peek().get(g(jVar)) : null;
            java.lang.String strF2 = jVar.F2();
            if (str == null) {
                try {
                    elementCreateElementNS = strF2.contains(":") ? this.a.createElementNS("", strF2) : this.a.createElementNS(str, strF2);
                } catch (org.w3c.dom.DOMException unused) {
                    e(this.a.createTextNode("<" + strF2 + ">"), jVar);
                    return;
                }
            }
            f(jVar, elementCreateElementNS);
            e(elementCreateElementNS, jVar);
            if (jVar == this.f) {
                this.a.setUserData(F60.h.e, elementCreateElementNS, null);
            }
            this.d = elementCreateElementNS;
        }

        @Override // J60.g
        public void b(H60.p pVar, int i) {
            if ((pVar instanceof H60.j) && (this.d.getParentNode() instanceof org.w3c.dom.Element)) {
                this.d = this.d.getParentNode();
            }
            this.c.pop();
        }

        public final void e(org.w3c.dom.Node node, H60.p pVar) throws org.w3c.dom.DOMException {
            node.setUserData(F60.h.c, pVar, null);
            this.d.appendChild(node);
        }

        public final void f(H60.p pVar, org.w3c.dom.Element element) throws org.w3c.dom.DOMException {
            java.util.Iterator<H60.a> it = pVar.j().iterator();
            while (it.hasNext()) {
                H60.a next = it.next();
                java.lang.String strD = H60.a.d(next.getKey(), this.e);
                if (strD != null) {
                    element.setAttribute(strD, next.getValue());
                }
            }
        }

        public final java.lang.String g(H60.j jVar) {
            java.util.Iterator<H60.a> it = jVar.j().iterator();
            while (true) {
                java.lang.String strSubstring = "";
                if (!it.hasNext()) {
                    break;
                }
                H60.a next = it.next();
                java.lang.String key = next.getKey();
                if (!key.equals(g)) {
                    if (key.startsWith(h)) {
                        strSubstring = key.substring(6);
                    }
                }
                this.c.peek().put(strSubstring, next.getValue());
            }
            int iIndexOf = jVar.F2().indexOf(58);
            return iIndexOf > 0 ? jVar.F2().substring(0, iIndexOf) : "";
        }
    }

    public h() {
        javax.xml.parsers.DocumentBuilderFactory documentBuilderFactoryNewInstance = javax.xml.parsers.DocumentBuilderFactory.newInstance();
        this.a = documentBuilderFactoryNewInstance;
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
    }

    public static java.util.HashMap<java.lang.String, java.lang.String> a() {
        return k("html");
    }

    public static java.util.HashMap<java.lang.String, java.lang.String> b() {
        return k("xml");
    }

    public static java.lang.String d(org.w3c.dom.Document document, @javax.annotation.Nullable java.util.Map<java.lang.String, java.lang.String> map) throws javax.xml.transform.TransformerException, java.lang.IllegalArgumentException {
        try {
            javax.xml.transform.dom.DOMSource dOMSource = new javax.xml.transform.dom.DOMSource(document);
            java.io.StringWriter stringWriter = new java.io.StringWriter();
            javax.xml.transform.stream.StreamResult streamResult = new javax.xml.transform.stream.StreamResult(stringWriter);
            javax.xml.transform.Transformer transformerNewTransformer = javax.xml.transform.TransformerFactory.newInstance().newTransformer();
            if (map != null) {
                transformerNewTransformer.setOutputProperties(n(map));
            }
            if (document.getDoctype() != null) {
                org.w3c.dom.DocumentType doctype = document.getDoctype();
                if (!G60.f.g(doctype.getPublicId())) {
                    transformerNewTransformer.setOutputProperty("doctype-public", doctype.getPublicId());
                }
                if (!G60.f.g(doctype.getSystemId())) {
                    transformerNewTransformer.setOutputProperty("doctype-system", doctype.getSystemId());
                } else if (doctype.getName().equalsIgnoreCase("html") && G60.f.g(doctype.getPublicId()) && G60.f.g(doctype.getSystemId())) {
                    transformerNewTransformer.setOutputProperty("doctype-system", "about:legacy-compat");
                }
            }
            transformerNewTransformer.transform(dOMSource, streamResult);
            return stringWriter.toString();
        } catch (javax.xml.transform.TransformerException e2) {
            throw new java.lang.IllegalStateException(e2);
        }
    }

    public static org.w3c.dom.Document f(H60.f fVar) {
        return new F60.h().i(fVar);
    }

    public static java.util.HashMap<java.lang.String, java.lang.String> k(java.lang.String str) {
        java.util.HashMap<java.lang.String, java.lang.String> map = new java.util.HashMap<>();
        map.put("method", str);
        return map;
    }

    public static java.util.Properties n(java.util.Map<java.lang.String, java.lang.String> map) {
        java.util.Properties properties = new java.util.Properties();
        properties.putAll(map);
        return properties;
    }

    public java.lang.String c(org.w3c.dom.Document document) {
        return d(document, null);
    }

    public org.w3c.dom.Node e(org.w3c.dom.Document document) {
        return (org.w3c.dom.Node) document.getUserData(e);
    }

    public void g(H60.f fVar, org.w3c.dom.Document document) {
        h(fVar, document);
    }

    public void h(H60.j jVar, org.w3c.dom.Document document) {
        F60.h.a aVar = new F60.h.a(document);
        aVar.b = this.b;
        H60.f fVarS = jVar.S();
        if (fVarS != null) {
            if (!G60.f.g(fVarS.c3())) {
                document.setDocumentURI(fVarS.c3());
            }
            aVar.e = fVarS.g3().q();
        }
        if (jVar instanceof H60.f) {
            jVar = jVar.K0(0);
        }
        J60.f.c(aVar, jVar);
    }

    public org.w3c.dom.Document i(H60.f fVar) {
        return j(fVar);
    }

    public org.w3c.dom.Document j(H60.j jVar) throws javax.xml.parsers.ParserConfigurationException, org.w3c.dom.DOMException {
        F60.f.m(jVar);
        try {
            javax.xml.parsers.DocumentBuilder documentBuilderNewDocumentBuilder = this.a.newDocumentBuilder();
            org.w3c.dom.DOMImplementation dOMImplementation = documentBuilderNewDocumentBuilder.getDOMImplementation();
            org.w3c.dom.Document documentNewDocument = documentBuilderNewDocumentBuilder.newDocument();
            H60.f fVarS = jVar.S();
            H60.g gVarY2 = fVarS != null ? fVarS.Y2() : null;
            if (gVarY2 != null) {
                documentNewDocument.appendChild(dOMImplementation.createDocumentType(gVarY2.t0(), gVarY2.u0(), gVarY2.w0()));
            }
            documentNewDocument.setXmlStandalone(true);
            documentNewDocument.setUserData(d, jVar instanceof H60.f ? jVar.K0(0) : jVar, null);
            if (fVarS != null) {
                jVar = fVarS;
            }
            h(jVar, documentNewDocument);
            return documentNewDocument;
        } catch (javax.xml.parsers.ParserConfigurationException e2) {
            throw new java.lang.IllegalStateException(e2);
        }
    }

    public F60.h l(boolean z) {
        this.b = z;
        this.a.setNamespaceAware(z);
        return this;
    }

    public boolean m() {
        return this.b;
    }

    public org.w3c.dom.NodeList o(java.lang.String str, org.w3c.dom.Document document) {
        return p(str, document);
    }

    public org.w3c.dom.NodeList p(java.lang.String str, org.w3c.dom.Node node) {
        F60.f.l(str, "xpath");
        F60.f.o(node, "contextNode");
        try {
            org.w3c.dom.NodeList nodeList = (org.w3c.dom.NodeList) (java.lang.System.getProperty(f) != null ? javax.xml.xpath.XPathFactory.newInstance("jsoup") : javax.xml.xpath.XPathFactory.newInstance()).newXPath().compile(str).evaluate(node, javax.xml.xpath.XPathConstants.NODESET);
            F60.f.m(nodeList);
            return nodeList;
        } catch (javax.xml.xpath.XPathExpressionException e2) {
            e = e2;
            throw new J60.i.a("Could not evaluate XPath query [%s]: %s", str, e.getMessage());
        } catch (javax.xml.xpath.XPathFactoryConfigurationException e3) {
            e = e3;
            throw new J60.i.a("Could not evaluate XPath query [%s]: %s", str, e.getMessage());
        }
    }

    public <T extends H60.p> java.util.List<T> q(org.w3c.dom.NodeList nodeList, java.lang.Class<T> cls) {
        F60.f.m(nodeList);
        F60.f.m(cls);
        java.util.ArrayList arrayList = new java.util.ArrayList(nodeList.getLength());
        for (int i = 0; i < nodeList.getLength(); i++) {
            java.lang.Object userData = nodeList.item(i).getUserData(c);
            if (cls.isInstance(userData)) {
                arrayList.add(cls.cast(userData));
            }
        }
        return arrayList;
    }
}
