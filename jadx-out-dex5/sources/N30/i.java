package N30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class i {
    public static final java.lang.String a = "priority";
    public static final java.lang.String b = "use_tccl";
    public static final java.lang.String c = "org.apache.commons.logging.LogFactory";
    public static final java.lang.String d = "org.apache.commons.logging.impl.LogFactoryImpl";
    public static final java.lang.String e = "commons-logging.properties";
    public static final java.lang.String f = "META-INF/services/org.apache.commons.logging.LogFactory";
    public static final java.lang.String g = "org.apache.commons.logging.diagnostics.dest";
    public static java.io.PrintStream h = null;
    public static java.lang.String i = null;
    public static final java.lang.String j = "org.apache.commons.logging.LogFactory.HashtableImpl";
    public static final java.lang.String k = "org.apache.commons.logging.impl.WeakHashtable";
    public static java.lang.ClassLoader l;
    public static java.util.Hashtable m;
    public static N30.i n;
    public static /* synthetic */ java.lang.Class o;
    public static /* synthetic */ java.lang.Class p;

    static {
        java.lang.Class clsC = p;
        if (clsC == null) {
            clsC = c(c);
            p = clsC;
        }
        l = j(clsC);
        x();
        java.lang.Class clsC2 = p;
        if (clsC2 == null) {
            clsC2 = c(c);
            p = clsC2;
        }
        z(clsC2);
        m = e();
        if (y()) {
            A("BOOTSTRAP COMPLETED");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(java.lang.String str) {
        java.io.PrintStream printStream = h;
        if (printStream != null) {
            printStream.print(i);
            h.println(str);
            h.flush();
        }
    }

    public static void B(java.lang.String str, java.lang.ClassLoader classLoader) {
        if (y()) {
            if (classLoader != null) {
                java.lang.String string = classLoader.toString();
                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append(F(classLoader));
                stringBuffer.append(" == '");
                stringBuffer.append(string);
                stringBuffer.append("'");
                A(stringBuffer.toString());
            }
            try {
                java.lang.ClassLoader systemClassLoader = java.lang.ClassLoader.getSystemClassLoader();
                if (classLoader != null) {
                    java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                    stringBuffer2.append(str);
                    stringBuffer2.append("ClassLoader tree:");
                    java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer(stringBuffer2.toString());
                    do {
                        stringBuffer3.append(F(classLoader));
                        if (classLoader == systemClassLoader) {
                            stringBuffer3.append(" (SYSTEM) ");
                        }
                        try {
                            classLoader = classLoader.getParent();
                            stringBuffer3.append(" --> ");
                        } catch (java.lang.SecurityException unused) {
                            stringBuffer3.append(" --> SECRET");
                        }
                    } while (classLoader != null);
                    stringBuffer3.append("BOOT");
                    A(stringBuffer3.toString());
                }
            } catch (java.lang.SecurityException unused2) {
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append(str);
                stringBuffer4.append("Security forbids determining the system classloader.");
                A(stringBuffer4.toString());
            }
        }
    }

    public static final void C(java.lang.String str) {
        java.io.PrintStream printStream = h;
        if (printStream != null) {
            printStream.println(str);
            h.flush();
        }
    }

    public static N30.i D(java.lang.String str, java.lang.ClassLoader classLoader) {
        return E(str, classLoader, null);
    }

    public static N30.i E(java.lang.String str, java.lang.ClassLoader classLoader, java.lang.ClassLoader classLoader2) throws N30.b {
        java.lang.Object objDoPrivileged = java.security.AccessController.doPrivileged(new N30.d(str, classLoader));
        if (objDoPrivileged instanceof N30.b) {
            N30.b bVar = (N30.b) objDoPrivileged;
            if (!y()) {
                throw bVar;
            }
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("An error occurred while loading the factory class:");
            stringBuffer.append(bVar.getMessage());
            A(stringBuffer.toString());
            throw bVar;
        }
        if (y()) {
            java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
            stringBuffer2.append("Created object ");
            stringBuffer2.append(F(objDoPrivileged));
            stringBuffer2.append(" to manage classloader ");
            stringBuffer2.append(F(classLoader2));
            A(stringBuffer2.toString());
        }
        return (N30.i) objDoPrivileged;
    }

    public static java.lang.String F(java.lang.Object obj) {
        if (obj == null) {
            return "null";
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append("@");
        stringBuffer.append(java.lang.System.identityHashCode(obj));
        return stringBuffer.toString();
    }

    public static void H(java.lang.ClassLoader classLoader) {
        if (y()) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("Releasing factory for classloader ");
            stringBuffer.append(F(classLoader));
            A(stringBuffer.toString());
        }
        synchronized (m) {
            try {
                if (classLoader == null) {
                    N30.i iVar = n;
                    if (iVar != null) {
                        iVar.G();
                        n = null;
                    }
                } else {
                    N30.i iVar2 = (N30.i) m.get(classLoader);
                    if (iVar2 != null) {
                        iVar2.G();
                        m.remove(classLoader);
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static void I() {
        if (y()) {
            A("Releasing factory for all classloaders.");
        }
        synchronized (m) {
            try {
                java.util.Enumeration enumerationElements = m.elements();
                while (enumerationElements.hasMoreElements()) {
                    ((N30.i) enumerationElements.nextElement()).G();
                }
                m.clear();
                N30.i iVar = n;
                if (iVar != null) {
                    iVar.G();
                    n = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static java.lang.String L(java.lang.String str) {
        if (str == null) {
            return null;
        }
        return str.trim();
    }

    public static void b(java.lang.ClassLoader classLoader, N30.i iVar) {
        if (iVar != null) {
            if (classLoader == null) {
                n = iVar;
            } else {
                m.put(classLoader, iVar);
            }
        }
    }

    public static /* synthetic */ java.lang.Class c(java.lang.String str) {
        try {
            return java.lang.Class.forName(str);
        } catch (java.lang.ClassNotFoundException e2) {
            throw new java.lang.NoClassDefFoundError(e2.getMessage());
        }
    }

    public static java.lang.Object d(java.lang.String str, java.lang.ClassLoader classLoader) throws java.lang.ClassNotFoundException {
        java.lang.String string;
        java.lang.Class<?> clsLoadClass = null;
        try {
            if (classLoader != null) {
                try {
                    try {
                        clsLoadClass = classLoader.loadClass(str);
                        java.lang.Class clsC = p;
                        if (clsC == null) {
                            clsC = c(c);
                            p = clsC;
                        }
                        if (clsC.isAssignableFrom(clsLoadClass)) {
                            if (y()) {
                                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                                stringBuffer.append("Loaded class ");
                                stringBuffer.append(clsLoadClass.getName());
                                stringBuffer.append(" from classloader ");
                                stringBuffer.append(F(classLoader));
                                A(stringBuffer.toString());
                            }
                        } else if (y()) {
                            java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                            stringBuffer2.append("Factory class ");
                            stringBuffer2.append(clsLoadClass.getName());
                            stringBuffer2.append(" loaded from classloader ");
                            stringBuffer2.append(F(clsLoadClass.getClassLoader()));
                            stringBuffer2.append(" does not extend '");
                            java.lang.Class clsC2 = p;
                            if (clsC2 == null) {
                                clsC2 = c(c);
                                p = clsC2;
                            }
                            stringBuffer2.append(clsC2.getName());
                            stringBuffer2.append("' as loaded by this classloader.");
                            A(stringBuffer2.toString());
                            B("[BAD CL TREE] ", classLoader);
                        }
                        return (N30.i) clsLoadClass.newInstance();
                    } catch (java.lang.NoClassDefFoundError e2) {
                        if (classLoader == l) {
                            if (y()) {
                                java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                                stringBuffer3.append("Class '");
                                stringBuffer3.append(str);
                                stringBuffer3.append("' cannot be loaded");
                                stringBuffer3.append(" via classloader ");
                                stringBuffer3.append(F(classLoader));
                                stringBuffer3.append(" - it depends on some other class that cannot");
                                stringBuffer3.append(" be found.");
                                A(stringBuffer3.toString());
                            }
                            throw e2;
                        }
                    }
                } catch (java.lang.ClassCastException unused) {
                    if (classLoader == l) {
                        boolean zW = w(clsLoadClass);
                        java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                        stringBuffer4.append("The application has specified that a custom LogFactory implementation should be used but Class '");
                        stringBuffer4.append(str);
                        stringBuffer4.append("' cannot be converted to '");
                        java.lang.Class clsC3 = p;
                        if (clsC3 == null) {
                            clsC3 = c(c);
                            p = clsC3;
                        }
                        stringBuffer4.append(clsC3.getName());
                        stringBuffer4.append("'. ");
                        java.lang.String string2 = stringBuffer4.toString();
                        if (zW) {
                            java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
                            stringBuffer5.append(string2);
                            stringBuffer5.append("The conflict is caused by the presence of multiple LogFactory classes in incompatible classloaders. ");
                            stringBuffer5.append("Background can be found in http://commons.apache.org/logging/tech.html. ");
                            stringBuffer5.append("If you have not explicitly specified a custom LogFactory then it is likely that ");
                            stringBuffer5.append("the container has set one without your knowledge. ");
                            stringBuffer5.append("In this case, consider using the commons-logging-adapters.jar file or ");
                            stringBuffer5.append("specifying the standard LogFactory from the command line. ");
                            string = stringBuffer5.toString();
                        } else {
                            java.lang.StringBuffer stringBuffer6 = new java.lang.StringBuffer();
                            stringBuffer6.append(string2);
                            stringBuffer6.append("Please check the custom implementation. ");
                            string = stringBuffer6.toString();
                        }
                        java.lang.StringBuffer stringBuffer7 = new java.lang.StringBuffer();
                        stringBuffer7.append(string);
                        stringBuffer7.append("Help can be found @http://commons.apache.org/logging/troubleshooting.html.");
                        java.lang.String string3 = stringBuffer7.toString();
                        if (y()) {
                            A(string3);
                        }
                        throw new java.lang.ClassCastException(string3);
                    }
                } catch (java.lang.ClassNotFoundException e3) {
                    if (classLoader == l) {
                        if (y()) {
                            java.lang.StringBuffer stringBuffer8 = new java.lang.StringBuffer();
                            stringBuffer8.append("Unable to locate any class called '");
                            stringBuffer8.append(str);
                            stringBuffer8.append("' via classloader ");
                            stringBuffer8.append(F(classLoader));
                            A(stringBuffer8.toString());
                        }
                        throw e3;
                    }
                }
            }
            if (y()) {
                java.lang.StringBuffer stringBuffer9 = new java.lang.StringBuffer();
                stringBuffer9.append("Unable to load factory class via classloader ");
                stringBuffer9.append(F(classLoader));
                stringBuffer9.append(" - trying the classloader associated with this LogFactory.");
                A(stringBuffer9.toString());
            }
            return (N30.i) java.lang.Class.forName(str).newInstance();
        } catch (java.lang.Exception e4) {
            if (y()) {
                A("Unable to create LogFactory instance.");
            }
            if (clsLoadClass != null) {
                java.lang.Class clsC4 = p;
                if (clsC4 == null) {
                    clsC4 = c(c);
                    p = clsC4;
                }
                if (!clsC4.isAssignableFrom(clsLoadClass)) {
                    return new N30.b("The chosen LogFactory implementation does not extend LogFactory. Please check your configuration.", e4);
                }
            }
            return new N30.b(e4);
        }
    }

    public static final java.util.Hashtable e() {
        java.lang.String strV;
        java.util.Hashtable hashtable = null;
        try {
            strV = v(j, null);
        } catch (java.lang.SecurityException unused) {
            strV = null;
        }
        if (strV == null) {
            strV = k;
        }
        try {
            hashtable = (java.util.Hashtable) java.lang.Class.forName(strV).newInstance();
        } catch (java.lang.Throwable unused2) {
            if (!k.equals(strV)) {
                if (y()) {
                    A("[ERROR] LogFactory: Load of custom hashtable failed");
                } else {
                    java.lang.System.err.println("[ERROR] LogFactory: Load of custom hashtable failed");
                }
            }
        }
        return hashtable == null ? new java.util.Hashtable() : hashtable;
    }

    public static java.lang.ClassLoader f() throws java.lang.NoSuchMethodException, java.lang.SecurityException, N30.b {
        try {
            java.lang.Class clsC = o;
            if (clsC == null) {
                clsC = c("java.lang.Thread");
                o = clsC;
            }
            try {
                return (java.lang.ClassLoader) clsC.getMethod("getContextClassLoader", null).invoke(java.lang.Thread.currentThread(), null);
            } catch (java.lang.IllegalAccessException e2) {
                throw new N30.b("Unexpected IllegalAccessException", e2);
            } catch (java.lang.reflect.InvocationTargetException e3) {
                if (e3.getTargetException() instanceof java.lang.SecurityException) {
                    return null;
                }
                throw new N30.b("Unexpected InvocationTargetException", e3.getTargetException());
            }
        } catch (java.lang.NoSuchMethodException unused) {
            java.lang.Class clsC2 = p;
            if (clsC2 == null) {
                clsC2 = c(c);
                p = clsC2;
            }
            return j(clsC2);
        }
    }

    public static N30.i i(java.lang.ClassLoader classLoader) {
        return classLoader == null ? n : (N30.i) m.get(classLoader);
    }

    public static java.lang.ClassLoader j(java.lang.Class cls) {
        try {
            return cls.getClassLoader();
        } catch (java.lang.SecurityException e2) {
            if (y()) {
                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                stringBuffer.append("Unable to get classloader for class '");
                stringBuffer.append(cls);
                stringBuffer.append("' due to security restrictions - ");
                stringBuffer.append(e2.getMessage());
                A(stringBuffer.toString());
            }
            throw e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.util.Properties k(java.lang.ClassLoader classLoader, java.lang.String str) {
        java.net.URL url;
        java.util.Enumeration enumerationU;
        java.util.Properties properties = null;
        try {
            enumerationU = u(classLoader, str);
        } catch (java.lang.SecurityException unused) {
            url = null;
        }
        if (enumerationU == null) {
            return null;
        }
        url = null;
        double d2 = 0.0d;
        while (enumerationU.hasMoreElements()) {
            try {
                java.net.URL url2 = (java.net.URL) enumerationU.nextElement();
                java.util.Properties propertiesS = s(url2);
                if (propertiesS != null) {
                    if (properties == null) {
                        try {
                            java.lang.String property = propertiesS.getProperty(a);
                            d2 = property != null ? java.lang.Double.parseDouble(property) : 0.0d;
                            if (y()) {
                                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                                stringBuffer.append("[LOOKUP] Properties file found at '");
                                stringBuffer.append(url2);
                                stringBuffer.append("'");
                                stringBuffer.append(" with priority ");
                                stringBuffer.append(d2);
                                A(stringBuffer.toString());
                            }
                            url = url2;
                            properties = propertiesS;
                        } catch (java.lang.SecurityException unused2) {
                            url = url2;
                            properties = propertiesS;
                            if (y()) {
                                A("SecurityException thrown while trying to find/read config files.");
                            }
                            if (y()) {
                            }
                            return properties;
                        }
                    } else {
                        java.lang.String property2 = propertiesS.getProperty(a);
                        double d3 = property2 != null ? java.lang.Double.parseDouble(property2) : 0.0d;
                        if (d3 > d2) {
                            if (y()) {
                                java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                                stringBuffer2.append("[LOOKUP] Properties file at '");
                                stringBuffer2.append(url2);
                                stringBuffer2.append("'");
                                stringBuffer2.append(" with priority ");
                                stringBuffer2.append(d3);
                                stringBuffer2.append(" overrides file at '");
                                stringBuffer2.append(url);
                                stringBuffer2.append("'");
                                stringBuffer2.append(" with priority ");
                                stringBuffer2.append(d2);
                                A(stringBuffer2.toString());
                            }
                            url = url2;
                            properties = propertiesS;
                            d2 = d3;
                        } else if (y()) {
                            java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                            stringBuffer3.append("[LOOKUP] Properties file at '");
                            stringBuffer3.append(url2);
                            stringBuffer3.append("'");
                            stringBuffer3.append(" with priority ");
                            stringBuffer3.append(d3);
                            stringBuffer3.append(" does not override file at '");
                            stringBuffer3.append(url);
                            stringBuffer3.append("'");
                            stringBuffer3.append(" with priority ");
                            stringBuffer3.append(d2);
                            A(stringBuffer3.toString());
                        }
                    }
                }
            } catch (java.lang.SecurityException unused3) {
            }
        }
        if (y()) {
            if (properties == null) {
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append("[LOOKUP] No properties file of name '");
                stringBuffer4.append(str);
                stringBuffer4.append("' found.");
                A(stringBuffer4.toString());
            } else {
                java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
                stringBuffer5.append("[LOOKUP] Properties file of name '");
                stringBuffer5.append(str);
                stringBuffer5.append("' found at '");
                stringBuffer5.append(url);
                stringBuffer5.append('\"');
                A(stringBuffer5.toString());
            }
        }
        return properties;
    }

    public static java.lang.ClassLoader l() throws N30.b {
        return f();
    }

    private static java.lang.ClassLoader m() throws N30.b {
        return (java.lang.ClassLoader) java.security.AccessController.doPrivileged(new N30.c());
    }

    public static N30.i n() throws java.io.IOException, N30.b {
        java.io.BufferedReader bufferedReader;
        java.lang.String property;
        java.lang.ClassLoader classLoaderM = m();
        if (classLoaderM == null && y()) {
            A("Context classloader is null.");
        }
        N30.i iVarI = i(classLoaderM);
        if (iVarI != null) {
            return iVarI;
        }
        if (y()) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("[LOOKUP] LogFactory implementation requested for the first time for context classloader ");
            stringBuffer.append(F(classLoaderM));
            A(stringBuffer.toString());
            B("[LOOKUP] ", classLoaderM);
        }
        java.util.Properties propertiesK = k(classLoaderM, e);
        java.lang.ClassLoader classLoader = (propertiesK == null || (property = propertiesK.getProperty(b)) == null || java.lang.Boolean.valueOf(property).booleanValue()) ? classLoaderM : l;
        if (y()) {
            A("[LOOKUP] Looking for system property [org.apache.commons.logging.LogFactory] to define the LogFactory subclass to use...");
        }
        try {
            java.lang.String strV = v(c, null);
            if (strV != null) {
                if (y()) {
                    java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                    stringBuffer2.append("[LOOKUP] Creating an instance of LogFactory class '");
                    stringBuffer2.append(strV);
                    stringBuffer2.append("' as specified by system property ");
                    stringBuffer2.append(c);
                    A(stringBuffer2.toString());
                }
                iVarI = E(strV, classLoader, classLoaderM);
            } else if (y()) {
                A("[LOOKUP] No system property [org.apache.commons.logging.LogFactory] defined.");
            }
        } catch (java.lang.SecurityException e2) {
            if (y()) {
                java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                stringBuffer3.append("[LOOKUP] A security exception occurred while trying to create an instance of the custom factory class: [");
                stringBuffer3.append(L(e2.getMessage()));
                stringBuffer3.append("]. Trying alternative implementations...");
                A(stringBuffer3.toString());
            }
        } catch (java.lang.RuntimeException e3) {
            if (y()) {
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append("[LOOKUP] An exception occurred while trying to create an instance of the custom factory class: [");
                stringBuffer4.append(L(e3.getMessage()));
                stringBuffer4.append("] as specified by a system property.");
                A(stringBuffer4.toString());
            }
            throw e3;
        }
        if (iVarI == null) {
            if (y()) {
                A("[LOOKUP] Looking for a resource file of name [META-INF/services/org.apache.commons.logging.LogFactory] to define the LogFactory subclass to use...");
            }
            try {
                java.io.InputStream inputStreamT = t(classLoaderM, f);
                if (inputStreamT != null) {
                    try {
                        bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(inputStreamT, "UTF-8"));
                    } catch (java.io.UnsupportedEncodingException unused) {
                        bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(inputStreamT));
                    }
                    java.lang.String line = bufferedReader.readLine();
                    bufferedReader.close();
                    if (line != null && !"".equals(line)) {
                        if (y()) {
                            java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
                            stringBuffer5.append("[LOOKUP]  Creating an instance of LogFactory class ");
                            stringBuffer5.append(line);
                            stringBuffer5.append(" as specified by file '");
                            stringBuffer5.append(f);
                            stringBuffer5.append("' which was present in the path of the context");
                            stringBuffer5.append(" classloader.");
                            A(stringBuffer5.toString());
                        }
                        iVarI = E(line, classLoader, classLoaderM);
                    }
                } else if (y()) {
                    A("[LOOKUP] No resource file with name 'META-INF/services/org.apache.commons.logging.LogFactory' found.");
                }
            } catch (java.lang.Exception e4) {
                if (y()) {
                    java.lang.StringBuffer stringBuffer6 = new java.lang.StringBuffer();
                    stringBuffer6.append("[LOOKUP] A security exception occurred while trying to create an instance of the custom factory class: [");
                    stringBuffer6.append(L(e4.getMessage()));
                    stringBuffer6.append("]. Trying alternative implementations...");
                    A(stringBuffer6.toString());
                }
            }
        }
        if (iVarI == null) {
            if (propertiesK != null) {
                if (y()) {
                    A("[LOOKUP] Looking in properties file for entry with key 'org.apache.commons.logging.LogFactory' to define the LogFactory subclass to use...");
                }
                java.lang.String property2 = propertiesK.getProperty(c);
                if (property2 != null) {
                    if (y()) {
                        java.lang.StringBuffer stringBuffer7 = new java.lang.StringBuffer();
                        stringBuffer7.append("[LOOKUP] Properties file specifies LogFactory subclass '");
                        stringBuffer7.append(property2);
                        stringBuffer7.append("'");
                        A(stringBuffer7.toString());
                    }
                    iVarI = E(property2, classLoader, classLoaderM);
                } else if (y()) {
                    A("[LOOKUP] Properties file has no entry specifying LogFactory subclass.");
                }
            } else if (y()) {
                A("[LOOKUP] No properties file available to determine LogFactory subclass from..");
            }
        }
        if (iVarI == null) {
            if (y()) {
                A("[LOOKUP] Loading the default LogFactory implementation 'org.apache.commons.logging.impl.LogFactoryImpl' via the same classloader that loaded this LogFactory class (ie not looking in the context classloader).");
            }
            iVarI = E(d, l, classLoaderM);
        }
        if (iVarI != null) {
            b(classLoaderM, iVarI);
            if (propertiesK != null) {
                java.util.Enumeration<?> enumerationPropertyNames = propertiesK.propertyNames();
                while (enumerationPropertyNames.hasMoreElements()) {
                    java.lang.String str = (java.lang.String) enumerationPropertyNames.nextElement();
                    iVarI.K(str, propertiesK.getProperty(str));
                }
            }
        }
        return iVarI;
    }

    public static N30.a q(java.lang.Class cls) throws N30.b {
        return n().o(cls);
    }

    public static N30.a r(java.lang.String str) throws N30.b {
        return n().p(str);
    }

    public static java.util.Properties s(java.net.URL url) {
        return (java.util.Properties) java.security.AccessController.doPrivileged(new N30.g(url));
    }

    public static java.io.InputStream t(java.lang.ClassLoader classLoader, java.lang.String str) {
        return (java.io.InputStream) java.security.AccessController.doPrivileged(new N30.e(classLoader, str));
    }

    public static java.util.Enumeration u(java.lang.ClassLoader classLoader, java.lang.String str) {
        return (java.util.Enumeration) java.security.AccessController.doPrivileged(new N30.f(classLoader, str));
    }

    private static java.lang.String v(java.lang.String str, java.lang.String str2) throws java.lang.SecurityException {
        return (java.lang.String) java.security.AccessController.doPrivileged(new N30.h(str, str2));
    }

    public static boolean w(java.lang.Class cls) {
        boolean zIsAssignableFrom = false;
        if (cls != null) {
            try {
                java.lang.ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    A("[CUSTOM LOG FACTORY] was loaded by the boot classloader");
                } else {
                    B("[CUSTOM LOG FACTORY] ", classLoader);
                    zIsAssignableFrom = java.lang.Class.forName("N30.i", false, classLoader).isAssignableFrom(cls);
                    if (zIsAssignableFrom) {
                        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                        stringBuffer.append("[CUSTOM LOG FACTORY] ");
                        stringBuffer.append(cls.getName());
                        stringBuffer.append(" implements LogFactory but was loaded by an incompatible classloader.");
                        A(stringBuffer.toString());
                    } else {
                        java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                        stringBuffer2.append("[CUSTOM LOG FACTORY] ");
                        stringBuffer2.append(cls.getName());
                        stringBuffer2.append(" does not implement LogFactory.");
                        A(stringBuffer2.toString());
                    }
                }
            } catch (java.lang.ClassNotFoundException unused) {
                A("[CUSTOM LOG FACTORY] LogFactory class cannot be loaded by classloader which loaded the custom LogFactory implementation. Is the custom factory in the right classloader?");
            } catch (java.lang.LinkageError e2) {
                java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                stringBuffer3.append("[CUSTOM LOG FACTORY] LinkageError thrown whilst trying to determine whether the compatibility was caused by a classloader conflict: ");
                stringBuffer3.append(e2.getMessage());
                A(stringBuffer3.toString());
            } catch (java.lang.SecurityException e3) {
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append("[CUSTOM LOG FACTORY] SecurityException thrown whilst trying to determine whether the compatibility was caused by a classloader conflict: ");
                stringBuffer4.append(e3.getMessage());
                A(stringBuffer4.toString());
            }
        }
        return zIsAssignableFrom;
    }

    private static void x() {
        java.lang.String strF;
        try {
            java.lang.String strV = v(g, null);
            if (strV == null) {
                return;
            }
            if (strV.equals("STDOUT")) {
                h = java.lang.System.out;
            } else if (strV.equals("STDERR")) {
                h = java.lang.System.err;
            } else {
                h = new java.io.PrintStream(new java.io.FileOutputStream(strV, true));
            }
            try {
                java.lang.ClassLoader classLoader = l;
                strF = classLoader == null ? "BOOTLOADER" : F(classLoader);
            } catch (java.lang.SecurityException unused) {
                strF = "UNKNOWN";
            }
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("[LogFactory from ");
            stringBuffer.append(strF);
            stringBuffer.append("] ");
            i = stringBuffer.toString();
        } catch (java.io.IOException | java.lang.SecurityException unused2) {
        }
    }

    public static boolean y() {
        return h != null;
    }

    public static void z(java.lang.Class cls) {
        if (y()) {
            try {
                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                stringBuffer.append("[ENV] Extension directories (java.ext.dir): ");
                stringBuffer.append(java.lang.System.getProperty("java.ext.dir"));
                A(stringBuffer.toString());
                java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                stringBuffer2.append("[ENV] Application classpath (java.class.path): ");
                stringBuffer2.append(java.lang.System.getProperty("java.class.path"));
                A(stringBuffer2.toString());
            } catch (java.lang.SecurityException unused) {
                A("[ENV] Security setting prevent interrogation of system classpaths.");
            }
            java.lang.String name = cls.getName();
            try {
                java.lang.ClassLoader classLoaderJ = j(cls);
                java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                stringBuffer3.append("[ENV] Class ");
                stringBuffer3.append(name);
                stringBuffer3.append(" was loaded via classloader ");
                stringBuffer3.append(F(classLoaderJ));
                A(stringBuffer3.toString());
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append("[ENV] Ancestry of classloader which loaded ");
                stringBuffer4.append(name);
                stringBuffer4.append(" is ");
                B(stringBuffer4.toString(), classLoaderJ);
            } catch (java.lang.SecurityException unused2) {
                java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
                stringBuffer5.append("[ENV] Security forbids determining the classloader for ");
                stringBuffer5.append(name);
                A(stringBuffer5.toString());
            }
        }
    }

    public abstract void G();

    public abstract void J(java.lang.String str);

    public abstract void K(java.lang.String str, java.lang.Object obj);

    public abstract java.lang.Object g(java.lang.String str);

    public abstract java.lang.String[] h();

    public abstract N30.a o(java.lang.Class cls) throws N30.b;

    public abstract N30.a p(java.lang.String str) throws N30.b;
}
