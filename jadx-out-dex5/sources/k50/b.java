package K50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends org.xml.sax.helpers.DefaultHandler {
    public final java.lang.String a;
    public final java.net.URI b;
    public final java.lang.String c;
    public final e60.n0 d;
    public final java.util.Map<java.lang.String, K50.b.C0044b> e;
    public final java.util.Set<java.lang.String> f = new java.util.HashSet();
    public final java.util.Set<java.lang.String> g;
    public final java.util.List<K50.d> h;
    public final java.util.List<K50.d> i;
    public final K50.b.a j;
    public java.lang.String k;
    public java.lang.String l;
    public int m;
    public K50.d n;

    public interface a {
        java.io.InputStream a(java.lang.String str) throws C50.AbstractC0228i, java.io.IOException;
    }

    /* renamed from: K50.b$b, reason: collision with other inner class name */
    public static class C0044b {
        public final java.lang.String a;
        public final java.lang.String b;

        public C0044b(java.lang.String str, java.lang.String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public b(K50.b.a aVar, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, e60.n0 n0Var) {
        this.j = aVar;
        this.a = str;
        this.c = str2;
        this.d = n0Var;
        this.b = g(java.net.URI.create(str3));
        java.util.HashSet hashSet = new java.util.HashSet();
        this.g = hashSet;
        if (str4 == null || str4.length() == 0 || str4.equals("default")) {
            hashSet.add("notdefault");
        } else {
            for (java.lang.String str5 : str4.split(",")) {
                if (str5.startsWith("-")) {
                    this.g.add(str5.substring(1));
                } else {
                    this.f.add(str5);
                }
            }
        }
        this.e = new java.util.HashMap();
        this.h = new java.util.ArrayList();
        this.i = new java.util.ArrayList();
    }

    public static /* synthetic */ boolean f(java.lang.String str, K50.d dVar) {
        return dVar.getName().equals(str);
    }

    public static java.net.URI g(java.net.URI uri) {
        if (uri.getHost() == null || uri.getHost().isEmpty() || !(uri.getPath() == null || uri.getPath().isEmpty())) {
            return uri;
        }
        try {
            return new java.net.URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort(), K50.c.r, uri.getQuery(), uri.getFragment());
        } catch (java.net.URISyntaxException e) {
            throw new java.lang.IllegalArgumentException(e.getMessage(), e);
        }
    }

    @A50.a
    public java.util.List<K50.d> b() {
        return this.i;
    }

    public java.util.List<K50.d> c() {
        return this.h;
    }

    public boolean d(K50.d dVar) {
        java.util.Iterator<java.lang.String> it = this.g.iterator();
        while (it.hasNext()) {
            if (dVar.w(it.next())) {
                return false;
            }
        }
        if (!this.f.isEmpty() && !this.f.contains("all")) {
            java.util.Iterator<java.lang.String> it2 = this.f.iterator();
            while (it2.hasNext()) {
                if (dVar.w(it2.next())) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean e(K50.d.c cVar) {
        if (cVar.d.indexOf(47) == -1) {
            return false;
        }
        for (K50.d dVar : this.i) {
            if (dVar.getPath().compareTo(cVar.d) > 0) {
                return false;
            }
            if (dVar.y(cVar.d)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws org.xml.sax.SAXException {
        java.lang.String str;
        java.lang.String str2;
        int i = this.m - 1;
        this.m = i;
        if (i != 0) {
            return;
        }
        java.util.HashMap map = new java.util.HashMap();
        if (this.l == null && (str2 = this.k) != null) {
            K50.b.C0044b c0044b = this.e.get(str2);
            if (c0044b != null) {
                this.l = c0044b.b;
            }
            if (this.l == null) {
                this.l = this.c;
            }
        }
        for (K50.d dVar : this.h) {
            java.lang.String strS = dVar.s();
            java.lang.String str3 = this.l;
            if (strS == null) {
                strS = this.k;
                if (strS == null) {
                    if (this.a == null) {
                        throw new org.xml.sax.SAXException(L50.a.d().e);
                    }
                    throw new org.xml.sax.SAXException(java.text.MessageFormat.format(L50.a.d().f, this.a));
                }
            } else {
                K50.b.C0044b c0044b2 = this.e.get(strS);
                if (c0044b2 != null && (str = c0044b2.b) != null) {
                    str3 = str;
                }
            }
            java.net.URI uriG = (java.net.URI) map.get(strS);
            if (uriG == null) {
                java.lang.String str4 = this.e.get(strS).a;
                if (str4 == null) {
                    throw new org.xml.sax.SAXException(java.text.MessageFormat.format(L50.a.d().g, strS));
                }
                uriG = g(this.b.resolve(str4));
                map.put(strS, uriG);
            }
            dVar.C(uriG.resolve(dVar.getName()).toString()).z(str3);
        }
        this.i.addAll(this.h);
        j();
        k();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(java.lang.String str, java.lang.String str2, java.lang.String str3) throws org.xml.sax.SAXException {
        if ("project".equals(str3)) {
            this.h.add(this.n);
            this.n = null;
        }
    }

    public void h(java.io.InputStream inputStream) throws org.xml.sax.SAXException, java.io.IOException {
        this.m++;
        try {
            org.xml.sax.XMLReader xMLReaderCreateXMLReader = org.xml.sax.helpers.XMLReaderFactory.createXMLReader();
            xMLReaderCreateXMLReader.setContentHandler(this);
            try {
                xMLReaderCreateXMLReader.parse(new org.xml.sax.InputSource(inputStream));
            } catch (org.xml.sax.SAXException e) {
                throw new java.io.IOException(L50.a.d().h, e);
            }
        } catch (org.xml.sax.SAXException e2) {
            throw new java.io.IOException(P50.a.d().j8, e2);
        }
    }

    public final void i() {
        for (K50.d dVar : this.i) {
            java.util.ArrayList<K50.d.a> arrayList = new java.util.ArrayList(dVar.n());
            dVar.e();
            for (K50.d.a aVar : arrayList) {
                if (!e(aVar)) {
                    dVar.a(aVar);
                }
            }
            java.util.ArrayList<K50.d.b> arrayList2 = new java.util.ArrayList(dVar.p());
            dVar.f();
            for (K50.d.b bVar : arrayList2) {
                if (!e(bVar)) {
                    dVar.c(bVar);
                }
            }
        }
    }

    public void j() {
        java.util.Iterator<K50.d> it = this.i.iterator();
        while (it.hasNext()) {
            if (!d(it.next())) {
                it.remove();
            }
        }
    }

    public void k() {
        java.util.Collections.sort(this.i);
        java.util.Iterator<K50.d> it = this.i.iterator();
        if (it.hasNext()) {
            K50.d next = it.next();
            while (it.hasNext()) {
                K50.d next2 = it.next();
                if (next.x(next2)) {
                    it.remove();
                } else {
                    next = next2;
                }
            }
            i();
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(java.lang.String str, java.lang.String str2, java.lang.String str3, org.xml.sax.Attributes attributes) throws org.xml.sax.SAXException {
        if (str3 == null) {
            return;
        }
        switch (str3.hashCode()) {
            case -934610874:
                if (str3.equals("remote")) {
                    java.lang.String value = attributes.getValue("alias");
                    K50.b.C0044b c0044b = new K50.b.C0044b(attributes.getValue("fetch"), attributes.getValue("revision"));
                    this.e.put(attributes.getValue("name"), c0044b);
                    if (value != null) {
                        this.e.put(value, c0044b);
                        return;
                    }
                    return;
                }
                return;
            case -851352880:
                if (str3.equals("remove-project")) {
                    final java.lang.String value2 = attributes.getValue("name");
                    this.h.removeIf(new java.util.function.Predicate() { // from class: K50.a
                        @Override // java.util.function.Predicate
                        public final boolean test(java.lang.Object obj) {
                            return K50.b.f(value2, (K50.d) obj);
                        }
                    });
                    return;
                }
                return;
            case -505421199:
                if (str3.equals("copyfile")) {
                    K50.d dVar = this.n;
                    if (dVar == null) {
                        throw new org.xml.sax.SAXException(L50.a.d().j);
                    }
                    dVar.a(new K50.d.a(this.d, dVar.getPath(), attributes.getValue("src"), attributes.getValue("dest")));
                    return;
                }
                return;
            case -309310695:
                if (str3.equals("project")) {
                    if (attributes.getValue("name") == null) {
                        throw new org.xml.sax.SAXException(L50.a.d().j);
                    }
                    K50.d dVar2 = new K50.d(attributes.getValue("name"), attributes.getValue("path"), attributes.getValue("revision"), attributes.getValue("remote"), attributes.getValue("groups"));
                    this.n = dVar2;
                    dVar2.B(attributes.getValue("clone-depth"));
                    return;
                }
                return;
            case 1194727542:
                if (str3.equals("linkfile")) {
                    K50.d dVar3 = this.n;
                    if (dVar3 == null) {
                        throw new org.xml.sax.SAXException(L50.a.d().j);
                    }
                    dVar3.c(new K50.d.b(this.d, dVar3.getPath(), attributes.getValue("src"), attributes.getValue("dest")));
                    return;
                }
                return;
            case 1544803905:
                if (str3.equals("default")) {
                    this.k = attributes.getValue("remote");
                    this.l = attributes.getValue("revision");
                    return;
                }
                return;
            case 1942574248:
                if (!str3.equals("include")) {
                    return;
                }
                java.lang.String value3 = attributes.getValue("name");
                K50.b.a aVar = this.j;
                if (aVar != null) {
                    try {
                        java.io.InputStream inputStreamA = aVar.a(value3);
                        try {
                            if (inputStreamA == null) {
                                throw new org.xml.sax.SAXException(L50.a.d().d);
                            }
                            h(inputStreamA);
                            inputStreamA.close();
                            return;
                        } catch (java.lang.Throwable th) {
                            if (inputStreamA != null) {
                                inputStreamA.close();
                            }
                            throw th;
                        }
                    } finally {
                    }
                } else {
                    java.lang.String str4 = this.a;
                    if (str4 == null) {
                        return;
                    }
                    try {
                        java.io.FileInputStream fileInputStream = new java.io.FileInputStream(java.lang.String.valueOf(this.a.substring(0, str4.lastIndexOf(47) + 1)) + value3);
                        try {
                            h(fileInputStream);
                            fileInputStream.close();
                            return;
                        } catch (java.lang.Throwable th2) {
                            fileInputStream.close();
                            throw th2;
                        }
                    } finally {
                    }
                }
            default:
                return;
        }
    }
}
