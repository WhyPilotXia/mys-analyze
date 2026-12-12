package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h extends N30.i {
    public static final java.lang.String G = "org.apache.commons.logging.impl.";
    public static final int H = 32;
    public static final java.lang.String I = "org.apache.commons.logging.Log";
    public static final java.lang.String J = "org.apache.commons.logging.log";
    public static final java.lang.String K = "org.apache.commons.logging.Log.allowFlawedContext";
    public static final java.lang.String L = "org.apache.commons.logging.Log.allowFlawedDiscovery";
    public static final java.lang.String M = "org.apache.commons.logging.Log.allowFlawedHierarchy";
    public static /* synthetic */ java.lang.Class O;
    public static /* synthetic */ java.lang.Class P;
    public static /* synthetic */ java.lang.Class Q;
    public static /* synthetic */ java.lang.Class R;
    public boolean A;
    public boolean B;
    public java.lang.String r;
    public java.lang.String u;
    public java.lang.Class[] w;
    public java.lang.reflect.Method x;
    public java.lang.Class[] y;
    public boolean z;
    public static final java.lang.String C = "org.apache.commons.logging.impl.Log4JLogger";
    public static final java.lang.String D = "org.apache.commons.logging.impl.Jdk14Logger";
    public static final java.lang.String E = "org.apache.commons.logging.impl.Jdk13LumberjackLogger";
    public static final java.lang.String F = "org.apache.commons.logging.impl.SimpleLog";
    public static final java.lang.String[] N = {C, D, E, F};
    public boolean q = true;
    public java.util.Hashtable s = new java.util.Hashtable();
    public java.util.Hashtable t = new java.util.Hashtable();
    public java.lang.reflect.Constructor v = null;

    public h() {
        java.lang.Class clsC = O;
        if (clsC == null) {
            clsC = c("java.lang.String");
            O = clsC;
        }
        this.w = new java.lang.Class[]{clsC};
        this.x = null;
        java.lang.Class clsC2 = P;
        if (clsC2 == null) {
            clsC2 = c(N30.i.c);
            P = clsC2;
        }
        this.y = new java.lang.Class[]{clsC2};
        x();
        if (y()) {
            A("Instance created.");
        }
    }

    public static /* synthetic */ java.lang.Class c(java.lang.String str) {
        try {
            return java.lang.Class.forName(str);
        } catch (java.lang.ClassNotFoundException e) {
            throw new java.lang.NoClassDefFoundError(e.getMessage());
        }
    }

    public static java.lang.ClassLoader j(java.lang.Class cls) {
        return N30.i.j(cls);
    }

    public static java.lang.ClassLoader l() throws N30.b {
        return N30.i.l();
    }

    public static java.lang.ClassLoader m() throws N30.b {
        return (java.lang.ClassLoader) java.security.AccessController.doPrivileged(new O30.e());
    }

    public static java.lang.String v(java.lang.String str, java.lang.String str2) throws java.lang.SecurityException {
        return (java.lang.String) java.security.AccessController.doPrivileged(new O30.f(str, str2));
    }

    public static boolean y() {
        return N30.i.y();
    }

    public void A(java.lang.String str) {
        if (y()) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append(this.r);
            stringBuffer.append(str);
            N30.i.C(stringBuffer.toString());
        }
    }

    @Override // N30.i
    public void G() {
        A("Releasing all known loggers");
        this.t.clear();
    }

    @Override // N30.i
    public void J(java.lang.String str) {
        this.s.remove(str);
    }

    @Override // N30.i
    public void K(java.lang.String str, java.lang.Object obj) {
        if (this.v != null) {
            A("setAttribute: call too late; configuration already performed.");
        }
        if (obj == null) {
            this.s.remove(str);
        } else {
            this.s.put(str, obj);
        }
        if (str.equals(N30.i.b)) {
            this.q = java.lang.Boolean.valueOf(obj.toString()).booleanValue();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0181 A[LOOP:0: B:6:0x0037->B:50:0x0181, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0203 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0178 A[EDGE_INSN: B:74:0x0178->B:46:0x0178 BREAK  A[LOOP:0: B:6:0x0037->B:50:0x0181], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final N30.a N(java.lang.String str, java.lang.String str2, boolean z) throws N30.b {
        N30.a aVar;
        java.lang.Class<?> cls;
        java.lang.Class<?> cls2;
        java.lang.Object objNewInstance;
        java.net.URL systemResource;
        if (y()) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("Attempting to instantiate '");
            stringBuffer.append(str);
            stringBuffer.append("'");
            A(stringBuffer.toString());
        }
        java.lang.Object[] objArr = {str2};
        java.lang.ClassLoader classLoaderQ = Q();
        java.lang.reflect.Constructor<?> constructor = null;
        java.lang.Class<?> cls3 = null;
        while (true) {
            java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
            stringBuffer2.append("Trying to load '");
            stringBuffer2.append(str);
            stringBuffer2.append("' from classloader ");
            stringBuffer2.append(N30.i.F(classLoaderQ));
            A(stringBuffer2.toString());
            try {
                try {
                    if (y()) {
                        java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                        stringBuffer3.append(str.replace('.', '/'));
                        stringBuffer3.append(".class");
                        java.lang.String string = stringBuffer3.toString();
                        if (classLoaderQ != null) {
                            systemResource = classLoaderQ.getResource(string);
                        } else {
                            java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                            stringBuffer4.append(string);
                            stringBuffer4.append(".class");
                            systemResource = java.lang.ClassLoader.getSystemResource(stringBuffer4.toString());
                        }
                        if (systemResource == null) {
                            java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
                            stringBuffer5.append("Class '");
                            stringBuffer5.append(str);
                            stringBuffer5.append("' [");
                            stringBuffer5.append(string);
                            stringBuffer5.append("] cannot be found.");
                            A(stringBuffer5.toString());
                        } else {
                            java.lang.StringBuffer stringBuffer6 = new java.lang.StringBuffer();
                            stringBuffer6.append("Class '");
                            stringBuffer6.append(str);
                            stringBuffer6.append("' was found at '");
                            stringBuffer6.append(systemResource);
                            stringBuffer6.append("'");
                            A(stringBuffer6.toString());
                        }
                    }
                    try {
                        cls = java.lang.Class.forName(str, true, classLoaderQ);
                    } catch (java.lang.ClassNotFoundException e) {
                        java.lang.StringBuffer stringBuffer7 = new java.lang.StringBuffer();
                        stringBuffer7.append("");
                        stringBuffer7.append(e.getMessage());
                        java.lang.String string2 = stringBuffer7.toString();
                        java.lang.StringBuffer stringBuffer8 = new java.lang.StringBuffer();
                        stringBuffer8.append("The log adapter '");
                        stringBuffer8.append(str);
                        stringBuffer8.append("' is not available via classloader ");
                        stringBuffer8.append(N30.i.F(classLoaderQ));
                        stringBuffer8.append(": ");
                        stringBuffer8.append(string2.trim());
                        A(stringBuffer8.toString());
                        try {
                            cls = java.lang.Class.forName(str);
                        } catch (java.lang.ClassNotFoundException e2) {
                            java.lang.StringBuffer stringBuffer9 = new java.lang.StringBuffer();
                            stringBuffer9.append("");
                            stringBuffer9.append(e2.getMessage());
                            java.lang.String string3 = stringBuffer9.toString();
                            java.lang.StringBuffer stringBuffer10 = new java.lang.StringBuffer();
                            stringBuffer10.append("The log adapter '");
                            stringBuffer10.append(str);
                            stringBuffer10.append("' is not available via the LogFactoryImpl class classloader: ");
                            stringBuffer10.append(string3.trim());
                            A(stringBuffer10.toString());
                            break;
                        }
                    }
                    cls2 = cls;
                    constructor = cls2.getConstructor(this.w);
                    objNewInstance = constructor.newInstance(objArr);
                } catch (N30.b e3) {
                    throw e3;
                }
            } catch (java.lang.ExceptionInInitializerError e4) {
                e = e4;
            } catch (java.lang.NoClassDefFoundError e5) {
                e = e5;
            } catch (java.lang.Throwable th) {
                th = th;
            }
            if (objNewInstance instanceof N30.a) {
                try {
                    aVar = (N30.a) objNewInstance;
                    cls3 = cls2;
                    break;
                } catch (java.lang.ExceptionInInitializerError e6) {
                    e = e6;
                    cls3 = cls2;
                    java.lang.StringBuffer stringBuffer11 = new java.lang.StringBuffer();
                    stringBuffer11.append("");
                    stringBuffer11.append(e.getMessage());
                    java.lang.String string4 = stringBuffer11.toString();
                    java.lang.StringBuffer stringBuffer12 = new java.lang.StringBuffer();
                    stringBuffer12.append("The log adapter '");
                    stringBuffer12.append(str);
                    stringBuffer12.append("' is unable to initialize itself when loaded via classloader ");
                    stringBuffer12.append(N30.i.F(classLoaderQ));
                    stringBuffer12.append(": ");
                    stringBuffer12.append(string4.trim());
                    A(stringBuffer12.toString());
                    aVar = null;
                    if (aVar != null) {
                        this.u = str;
                        this.v = constructor;
                        try {
                            this.x = cls3.getMethod("setLogFactory", this.y);
                            java.lang.StringBuffer stringBuffer13 = new java.lang.StringBuffer();
                            stringBuffer13.append("Found method setLogFactory(LogFactory) in '");
                            stringBuffer13.append(str);
                            stringBuffer13.append("'");
                            A(stringBuffer13.toString());
                        } catch (java.lang.Throwable unused) {
                            this.x = null;
                            java.lang.StringBuffer stringBuffer14 = new java.lang.StringBuffer();
                            stringBuffer14.append("[INFO] '");
                            stringBuffer14.append(str);
                            stringBuffer14.append("' from classloader ");
                            stringBuffer14.append(N30.i.F(classLoaderQ));
                            stringBuffer14.append(" does not declare optional method ");
                            stringBuffer14.append("setLogFactory(LogFactory)");
                            A(stringBuffer14.toString());
                        }
                        java.lang.StringBuffer stringBuffer15 = new java.lang.StringBuffer();
                        stringBuffer15.append("Log adapter '");
                        stringBuffer15.append(str);
                        stringBuffer15.append("' from classloader ");
                        stringBuffer15.append(N30.i.F(cls3.getClassLoader()));
                        stringBuffer15.append(" has been selected for use.");
                        A(stringBuffer15.toString());
                    }
                    return aVar;
                } catch (java.lang.NoClassDefFoundError e7) {
                    e = e7;
                    cls3 = cls2;
                    java.lang.StringBuffer stringBuffer16 = new java.lang.StringBuffer();
                    stringBuffer16.append("");
                    stringBuffer16.append(e.getMessage());
                    java.lang.String string5 = stringBuffer16.toString();
                    java.lang.StringBuffer stringBuffer17 = new java.lang.StringBuffer();
                    stringBuffer17.append("The log adapter '");
                    stringBuffer17.append(str);
                    stringBuffer17.append("' is missing dependencies when loaded via classloader ");
                    stringBuffer17.append(N30.i.F(classLoaderQ));
                    stringBuffer17.append(": ");
                    stringBuffer17.append(string5.trim());
                    A(stringBuffer17.toString());
                    aVar = null;
                    if (aVar != null) {
                    }
                    return aVar;
                } catch (java.lang.Throwable th2) {
                    th = th2;
                    cls3 = cls2;
                    X(str, classLoaderQ, th);
                    if (classLoaderQ != null) {
                    }
                }
            } else {
                Y(classLoaderQ, cls2);
                if (classLoaderQ != null) {
                    break;
                }
                classLoaderQ = W(classLoaderQ);
            }
        }
        aVar = null;
        if (aVar != null && z) {
            this.u = str;
            this.v = constructor;
            this.x = cls3.getMethod("setLogFactory", this.y);
            java.lang.StringBuffer stringBuffer132 = new java.lang.StringBuffer();
            stringBuffer132.append("Found method setLogFactory(LogFactory) in '");
            stringBuffer132.append(str);
            stringBuffer132.append("'");
            A(stringBuffer132.toString());
            java.lang.StringBuffer stringBuffer152 = new java.lang.StringBuffer();
            stringBuffer152.append("Log adapter '");
            stringBuffer152.append(str);
            stringBuffer152.append("' from classloader ");
            stringBuffer152.append(N30.i.F(cls3.getClassLoader()));
            stringBuffer152.append(" has been selected for use.");
            A(stringBuffer152.toString());
        }
        return aVar;
    }

    public final N30.a O(java.lang.String str) throws N30.b {
        if (y()) {
            A("Discovering a Log implementation...");
        }
        a0();
        java.lang.String strP = P();
        if (strP == null) {
            if (y()) {
                A("No user-specified Log implementation; performing discovery using the standard supported logging implementations...");
            }
            N30.a aVarN = null;
            int i = 0;
            while (true) {
                java.lang.String[] strArr = N;
                if (i >= strArr.length || aVarN != null) {
                    break;
                }
                aVarN = N(strArr[i], str, true);
                i++;
            }
            if (aVarN != null) {
                return aVarN;
            }
            throw new N30.b("No suitable Log implementation");
        }
        if (y()) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("Attempting to load user-specified log class '");
            stringBuffer.append(strP);
            stringBuffer.append("'...");
            A(stringBuffer.toString());
        }
        N30.a aVarN2 = N(strP, str, true);
        if (aVarN2 != null) {
            return aVarN2;
        }
        java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer("User-specified log class '");
        stringBuffer2.append(strP);
        stringBuffer2.append("' cannot be found or is not useable.");
        Z(stringBuffer2, strP, C);
        Z(stringBuffer2, strP, D);
        Z(stringBuffer2, strP, E);
        Z(stringBuffer2, strP, F);
        throw new N30.b(stringBuffer2.toString());
    }

    public final java.lang.String P() {
        if (y()) {
            A("Trying to get log class from attribute 'org.apache.commons.logging.Log'");
        }
        java.lang.String strV = (java.lang.String) g(I);
        if (strV == null) {
            if (y()) {
                A("Trying to get log class from attribute 'org.apache.commons.logging.log'");
            }
            strV = (java.lang.String) g(J);
        }
        if (strV == null) {
            if (y()) {
                A("Trying to get log class from system property 'org.apache.commons.logging.Log'");
            }
            try {
                strV = v(I, null);
            } catch (java.lang.SecurityException e) {
                if (y()) {
                    java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                    stringBuffer.append("No access allowed to system property 'org.apache.commons.logging.Log' - ");
                    stringBuffer.append(e.getMessage());
                    A(stringBuffer.toString());
                }
            }
        }
        if (strV == null) {
            if (y()) {
                A("Trying to get log class from system property 'org.apache.commons.logging.log'");
            }
            try {
                strV = v(J, null);
            } catch (java.lang.SecurityException e2) {
                if (y()) {
                    java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                    stringBuffer2.append("No access allowed to system property 'org.apache.commons.logging.log' - ");
                    stringBuffer2.append(e2.getMessage());
                    A(stringBuffer2.toString());
                }
            }
        }
        return strV != null ? strV.trim() : strV;
    }

    public final java.lang.ClassLoader Q() throws N30.b {
        java.lang.Class clsC = Q;
        if (clsC == null) {
            clsC = c(N30.i.d);
            Q = clsC;
        }
        java.lang.ClassLoader classLoaderJ = j(clsC);
        if (!this.q) {
            return classLoaderJ;
        }
        java.lang.ClassLoader classLoaderM = m();
        java.lang.ClassLoader classLoaderV = V(classLoaderM, classLoaderJ);
        if (classLoaderV == null) {
            if (!this.z) {
                throw new N30.b("Bad classloader hierarchy; LogFactoryImpl was loaded via a classloader that is not related to the current context classloader.");
            }
            if (y()) {
                A("[WARNING] the context classloader is not part of a parent-child relationship with the classloader that loaded LogFactoryImpl.");
            }
            return classLoaderM;
        }
        if (classLoaderV != classLoaderM) {
            if (!this.z) {
                throw new N30.b("Bad classloader hierarchy; LogFactoryImpl was loaded via a classloader that is not related to the current context classloader.");
            }
            if (y()) {
                A("Warning: the context classloader is an ancestor of the classloader that loaded LogFactoryImpl; it should be the same or a descendant. The application using commons-logging should ensure the context classloader is used correctly.");
            }
        }
        return classLoaderV;
    }

    public final boolean R(java.lang.String str, boolean z) {
        java.lang.String strS = S(str);
        return strS == null ? z : java.lang.Boolean.valueOf(strS).booleanValue();
    }

    public final java.lang.String S(java.lang.String str) {
        java.lang.String strV;
        if (y()) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("[ENV] Trying to get configuration for item ");
            stringBuffer.append(str);
            A(stringBuffer.toString());
        }
        java.lang.Object objG = g(str);
        if (objG != null) {
            if (y()) {
                java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                stringBuffer2.append("[ENV] Found LogFactory attribute [");
                stringBuffer2.append(objG);
                stringBuffer2.append("] for ");
                stringBuffer2.append(str);
                A(stringBuffer2.toString());
            }
            return objG.toString();
        }
        if (y()) {
            java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
            stringBuffer3.append("[ENV] No LogFactory attribute found for ");
            stringBuffer3.append(str);
            A(stringBuffer3.toString());
        }
        try {
            strV = v(str, null);
        } catch (java.lang.SecurityException unused) {
            if (y()) {
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append("[ENV] Security prevented reading system property ");
                stringBuffer4.append(str);
                A(stringBuffer4.toString());
            }
        }
        if (strV != null) {
            if (y()) {
                java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
                stringBuffer5.append("[ENV] Found system property [");
                stringBuffer5.append(strV);
                stringBuffer5.append("] for ");
                stringBuffer5.append(str);
                A(stringBuffer5.toString());
            }
            return strV;
        }
        if (y()) {
            java.lang.StringBuffer stringBuffer6 = new java.lang.StringBuffer();
            stringBuffer6.append("[ENV] No system property found for property ");
            stringBuffer6.append(str);
            A(stringBuffer6.toString());
        }
        if (y()) {
            java.lang.StringBuffer stringBuffer7 = new java.lang.StringBuffer();
            stringBuffer7.append("[ENV] No configuration defined for item ");
            stringBuffer7.append(str);
            A(stringBuffer7.toString());
        }
        return null;
    }

    public java.lang.String T() throws N30.b {
        if (this.u == null) {
            O(getClass().getName());
        }
        return this.u;
    }

    public java.lang.reflect.Constructor U() throws N30.b {
        if (this.v == null) {
            O(getClass().getName());
        }
        return this.v;
    }

    public final java.lang.ClassLoader V(java.lang.ClassLoader classLoader, java.lang.ClassLoader classLoader2) {
        if (classLoader == null) {
            return classLoader2;
        }
        if (classLoader2 == null) {
            return classLoader;
        }
        for (java.lang.ClassLoader parent = classLoader; parent != null; parent = parent.getParent()) {
            if (parent == classLoader2) {
                return classLoader;
            }
        }
        for (java.lang.ClassLoader parent2 = classLoader2; parent2 != null; parent2 = parent2.getParent()) {
            if (parent2 == classLoader) {
                return classLoader2;
            }
        }
        return null;
    }

    public final java.lang.ClassLoader W(java.lang.ClassLoader classLoader) {
        try {
            return (java.lang.ClassLoader) java.security.AccessController.doPrivileged(new O30.g(this, classLoader));
        } catch (java.lang.SecurityException unused) {
            A("[SECURITY] Unable to obtain parent classloader");
            return null;
        }
    }

    public final void X(java.lang.String str, java.lang.ClassLoader classLoader, java.lang.Throwable th) {
        java.lang.Throwable targetException;
        java.lang.Throwable exception;
        if (y()) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("Could not instantiate Log '");
            stringBuffer.append(str);
            stringBuffer.append("' -- ");
            stringBuffer.append(th.getClass().getName());
            stringBuffer.append(": ");
            stringBuffer.append(th.getLocalizedMessage());
            A(stringBuffer.toString());
            if ((th instanceof java.lang.reflect.InvocationTargetException) && (targetException = ((java.lang.reflect.InvocationTargetException) th).getTargetException()) != null) {
                java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                stringBuffer2.append("... InvocationTargetException: ");
                stringBuffer2.append(targetException.getClass().getName());
                stringBuffer2.append(": ");
                stringBuffer2.append(targetException.getLocalizedMessage());
                A(stringBuffer2.toString());
                if ((targetException instanceof java.lang.ExceptionInInitializerError) && (exception = ((java.lang.ExceptionInInitializerError) targetException).getException()) != null) {
                    java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                    stringBuffer3.append("... ExceptionInInitializerError: ");
                    stringBuffer3.append(exception.getClass().getName());
                    stringBuffer3.append(": ");
                    stringBuffer3.append(exception.getLocalizedMessage());
                    A(stringBuffer3.toString());
                }
            }
        }
        if (!this.A) {
            throw new N30.b(th);
        }
    }

    public final void Y(java.lang.ClassLoader classLoader, java.lang.Class cls) throws N30.b {
        java.lang.Class clsC = R;
        if (clsC == null) {
            clsC = c(I);
            R = clsC;
        }
        java.lang.String name = clsC.getName();
        for (java.lang.Class<?> cls2 : cls.getInterfaces()) {
            if (name.equals(cls2.getName())) {
                if (y()) {
                    try {
                        java.lang.Class clsC2 = R;
                        if (clsC2 == null) {
                            clsC2 = c(I);
                            R = clsC2;
                        }
                        java.lang.ClassLoader classLoaderJ = j(clsC2);
                        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                        stringBuffer.append("Class '");
                        stringBuffer.append(cls.getName());
                        stringBuffer.append("' was found in classloader ");
                        stringBuffer.append(N30.i.F(classLoader));
                        stringBuffer.append(". It is bound to a Log interface which is not");
                        stringBuffer.append(" the one loaded from classloader ");
                        stringBuffer.append(N30.i.F(classLoaderJ));
                        A(stringBuffer.toString());
                    } catch (java.lang.Throwable unused) {
                        java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                        stringBuffer2.append("Error while trying to output diagnostics about bad class '");
                        stringBuffer2.append(cls);
                        stringBuffer2.append("'");
                        A(stringBuffer2.toString());
                    }
                }
                if (this.B) {
                    if (y()) {
                        java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                        stringBuffer3.append("Warning: bad log hierarchy. ");
                        stringBuffer3.append("You have more than one version of '");
                        java.lang.Class clsC3 = R;
                        if (clsC3 == null) {
                            clsC3 = c(I);
                            R = clsC3;
                        }
                        stringBuffer3.append(clsC3.getName());
                        stringBuffer3.append("' visible.");
                        A(stringBuffer3.toString());
                        return;
                    }
                    return;
                }
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append("Terminating logging for this context ");
                stringBuffer4.append("due to bad log hierarchy. ");
                stringBuffer4.append("You have more than one version of '");
                java.lang.Class clsC4 = R;
                if (clsC4 == null) {
                    clsC4 = c(I);
                    R = clsC4;
                }
                stringBuffer4.append(clsC4.getName());
                stringBuffer4.append("' visible.");
                if (y()) {
                    A(stringBuffer4.toString());
                }
                throw new N30.b(stringBuffer4.toString());
            }
        }
        if (this.A) {
            if (y()) {
                java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
                stringBuffer5.append("[WARNING] Log class '");
                stringBuffer5.append(cls.getName());
                stringBuffer5.append("' does not implement the Log interface.");
                A(stringBuffer5.toString());
                return;
            }
            return;
        }
        java.lang.StringBuffer stringBuffer6 = new java.lang.StringBuffer();
        stringBuffer6.append("Terminating logging for this context. ");
        stringBuffer6.append("Log class '");
        stringBuffer6.append(cls.getName());
        stringBuffer6.append("' does not implement the Log interface.");
        if (y()) {
            A(stringBuffer6.toString());
        }
        throw new N30.b(stringBuffer6.toString());
    }

    public final void Z(java.lang.StringBuffer stringBuffer, java.lang.String str, java.lang.String str2) {
        if (!str.equals(str2) && str.regionMatches(true, 0, str2, 0, H + 5)) {
            stringBuffer.append(" Did you mean '");
            stringBuffer.append(str2);
            stringBuffer.append("'?");
        }
    }

    public final void a0() {
        this.z = R(K, true);
        this.A = R(L, true);
        this.B = R(M, true);
    }

    public boolean b0() {
        return e0("Jdk13Lumberjack", E);
    }

    public boolean c0() {
        return e0("Jdk14", D);
    }

    public boolean d0() {
        return e0("Log4J", C);
    }

    public final boolean e0(java.lang.String str, java.lang.String str2) {
        if (y()) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("Checking for '");
            stringBuffer.append(str);
            stringBuffer.append("'.");
            A(stringBuffer.toString());
        }
        try {
            if (N(str2, getClass().getName(), false) == null) {
                if (y()) {
                    java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                    stringBuffer2.append("Did not find '");
                    stringBuffer2.append(str);
                    stringBuffer2.append("'.");
                    A(stringBuffer2.toString());
                }
                return false;
            }
            if (!y()) {
                return true;
            }
            java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
            stringBuffer3.append("Found '");
            stringBuffer3.append(str);
            stringBuffer3.append("'.");
            A(stringBuffer3.toString());
            return true;
        } catch (N30.b unused) {
            if (y()) {
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append("Logging system '");
                stringBuffer4.append(str);
                stringBuffer4.append("' is available but not useable.");
                A(stringBuffer4.toString());
            }
            return false;
        }
    }

    public N30.a f0(java.lang.String str) throws N30.b {
        try {
            java.lang.reflect.Constructor constructor = this.v;
            N30.a aVarO = constructor == null ? O(str) : (N30.a) constructor.newInstance(str);
            java.lang.reflect.Method method = this.x;
            if (method != null) {
                method.invoke(aVarO, this);
            }
            return aVarO;
        } catch (N30.b e) {
            throw e;
        } catch (java.lang.reflect.InvocationTargetException e2) {
            java.lang.Throwable targetException = e2.getTargetException();
            if (targetException != null) {
                throw new N30.b(targetException);
            }
            throw new N30.b(e2);
        } catch (java.lang.Throwable th) {
            throw new N30.b(th);
        }
    }

    @Override // N30.i
    public java.lang.Object g(java.lang.String str) {
        return this.s.get(str);
    }

    @Override // N30.i
    public java.lang.String[] h() {
        java.util.Vector vector = new java.util.Vector();
        java.util.Enumeration enumerationKeys = this.s.keys();
        while (enumerationKeys.hasMoreElements()) {
            vector.addElement((java.lang.String) enumerationKeys.nextElement());
        }
        int size = vector.size();
        java.lang.String[] strArr = new java.lang.String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = (java.lang.String) vector.elementAt(i);
        }
        return strArr;
    }

    @Override // N30.i
    public N30.a o(java.lang.Class cls) throws N30.b {
        return p(cls.getName());
    }

    @Override // N30.i
    public N30.a p(java.lang.String str) throws N30.b {
        N30.a aVar = (N30.a) this.t.get(str);
        if (aVar != null) {
            return aVar;
        }
        N30.a aVarF0 = f0(str);
        this.t.put(str, aVarF0);
        return aVarF0;
    }

    public final void x() {
        java.lang.String strF;
        java.lang.ClassLoader classLoaderJ = j(getClass());
        if (classLoaderJ == null) {
            strF = "BOOTLOADER";
        } else {
            try {
                strF = N30.i.F(classLoaderJ);
            } catch (java.lang.SecurityException unused) {
                strF = "UNKNOWN";
            }
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("[LogFactoryImpl@");
        stringBuffer.append(java.lang.System.identityHashCode(this));
        stringBuffer.append(" from ");
        stringBuffer.append(strF);
        stringBuffer.append("] ");
        this.r = stringBuffer.toString();
    }
}
