package z60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public final java.util.Set a;
    public final z60.c.b b;
    public final z60.c.a c;
    public boolean d;
    public boolean e;

    public class a implements java.lang.Runnable {
        public final /* synthetic */ android.content.Context a;
        public final /* synthetic */ java.lang.String b;
        public final /* synthetic */ java.lang.String c;

        public a(android.content.Context context, java.lang.String str, java.lang.String str2, z60.c.InterfaceC0194c interfaceC0194c) {
            this.a = context;
            this.b = str;
            this.c = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws java.lang.Throwable {
            try {
                z60.d.this.i(this.a, this.b, this.c);
                throw null;
            } catch (java.lang.UnsatisfiedLinkError unused) {
                throw null;
            } catch (z60.b unused2) {
                throw null;
            }
        }
    }

    public class b implements java.io.FilenameFilter {
        public final /* synthetic */ java.lang.String a;

        public b(java.lang.String str) {
            this.a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(java.io.File file, java.lang.String str) {
            return str.startsWith(this.a);
        }
    }

    public d() {
        this(new z60.e(), new z60.a());
    }

    public java.io.File a(android.content.Context context) {
        return context.getDir("lib", 0);
    }

    public void b(android.content.Context context, java.lang.String str) {
        d(context, str, null, null);
    }

    public void c(android.content.Context context, java.lang.String str, java.lang.String str2) {
        java.io.File fileA = a(context);
        java.io.File fileH = h(context, str, str2);
        java.io.File[] fileArrListFiles = fileA.listFiles(new z60.d.b(this.b.d(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (java.io.File file : fileArrListFiles) {
            if (this.d || !file.getAbsolutePath().equals(fileH.getAbsolutePath())) {
                try {
                    file.delete();
                } catch (java.lang.SecurityException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void d(android.content.Context context, java.lang.String str, java.lang.String str2, z60.c.InterfaceC0194c interfaceC0194c) {
        if (context == null) {
            throw new java.lang.IllegalArgumentException("Given context is null");
        }
        if (z60.f.a(str)) {
            throw new java.lang.IllegalArgumentException("Given library is either null or empty");
        }
        f("Beginning load of %s...", str);
        if (interfaceC0194c == null) {
            i(context, str, str2);
            return;
        }
        try {
            new java.lang.Thread(new z60.d.a(context, str, str2, interfaceC0194c)).start();
        } catch (java.lang.Error | java.lang.Exception e) {
            interfaceC0194c.a(e);
        }
    }

    public void e(java.lang.String str) {
    }

    public void f(java.lang.String str, java.lang.Object... objArr) {
        e(java.lang.String.format(java.util.Locale.US, str, objArr));
    }

    public java.io.File h(android.content.Context context, java.lang.String str, java.lang.String str2) {
        java.lang.String strD = this.b.d(str);
        if (z60.f.a(str2)) {
            return new java.io.File(a(context), strD);
        }
        return new java.io.File(a(context), strD + "." + str2);
    }

    public final void i(android.content.Context context, java.lang.String str, java.lang.String str2) throws java.lang.Throwable {
        A60.i iVar;
        if (this.a.contains(str) && !this.d) {
            f("%s already loaded previously!", str);
            return;
        }
        try {
            this.b.a(str);
            this.a.add(str);
            f("%s (%s) was loaded normally!", str, str2);
        } catch (java.lang.UnsatisfiedLinkError e) {
            f("Loading the library normally failed: %s", android.util.Log.getStackTraceString(e));
            f("%s (%s) was not loaded normally, re-linking...", str, str2);
            java.io.File fileH = h(context, str, str2);
            if (!fileH.exists() || this.d) {
                if (this.d) {
                    f("Forcing a re-link of %s (%s)...", str, str2);
                }
                c(context, str, str2);
                this.c.a(context, this.b.a(), this.b.d(str), fileH, this);
            }
            try {
                if (this.e) {
                    try {
                        iVar = new A60.i(fileH);
                        try {
                            java.util.List listF = iVar.f();
                            iVar.close();
                            java.util.Iterator it = listF.iterator();
                            while (it.hasNext()) {
                                b(context, this.b.b((java.lang.String) it.next()));
                            }
                        } catch (java.lang.Throwable th) {
                            th = th;
                            iVar.close();
                            throw th;
                        }
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        iVar = null;
                    }
                }
            } catch (java.io.IOException unused) {
            }
            this.b.c(fileH.getAbsolutePath());
            this.a.add(str);
            f("%s (%s) was re-linked!", str, str2);
        }
    }

    public d(z60.c.b bVar, z60.c.a aVar) {
        this.a = new java.util.HashSet();
        if (bVar == null) {
            throw new java.lang.IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new java.lang.IllegalArgumentException("Cannot pass null library installer");
        }
        this.b = bVar;
        this.c = aVar;
    }
}
