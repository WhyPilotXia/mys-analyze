package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c0 {
    public static int a(java.lang.String str, int i, long j) throws H50.C0244e {
        int seconds = i - ((int) java.util.concurrent.TimeUnit.NANOSECONDS.toSeconds(java.lang.System.nanoTime() - j));
        if (seconds > 0) {
            return seconds;
        }
        throw new H50.C0244e(0, java.text.MessageFormat.format(P50.a.d().gb, str, java.lang.Integer.valueOf(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String b(org.eclipse.jgit.transport.G1 g1, @A50.b org.eclipse.jgit.transport.AbstractC1369t abstractC1369t, v60.AbstractC1745f abstractC1745f, java.lang.String str, int i) throws java.lang.Throwable {
        org.eclipse.jgit.transport.Y0 y0D;
        java.lang.Process processB;
        w60.r rVar;
        int iA;
        w60.r rVar2;
        w60.r rVar3;
        H50.C0244e c0244e;
        boolean zWaitFor;
        w60.o oVar = new w60.o();
        w60.o oVar2 = new w60.o();
        w60.r rVar4 = null;
        rVar4 = null;
        try {
            long jNanoTime = java.lang.System.nanoTime();
            y0D = org.eclipse.jgit.transport.AbstractC1342j1.b().d(g1, abstractC1369t, abstractC1745f, i * 1000);
            if (i > 0) {
                try {
                    iA = a(str, i, jNanoTime);
                } catch (java.lang.Throwable th) {
                    th = th;
                    processB = null;
                    rVar = processB;
                    if (rVar4 != null) {
                        try {
                            rVar4.c();
                        } catch (java.lang.InterruptedException unused) {
                        }
                    }
                    if (rVar != 0) {
                        try {
                            rVar.c();
                        } catch (java.lang.InterruptedException unused2) {
                        }
                    }
                    if (processB != null) {
                        try {
                            if (processB.exitValue() != 0) {
                                new H50.C0244e(processB.exitValue(), java.text.MessageFormat.format(P50.a.d().fb, str, oVar.toString()));
                            }
                            oVar2.toString();
                        } catch (java.lang.IllegalThreadStateException unused3) {
                            new H50.C0244e(0, java.text.MessageFormat.format(P50.a.d().gb, str, java.lang.Integer.valueOf(i)));
                        }
                        processB.destroy();
                    }
                    oVar.close();
                    oVar2.close();
                    if (y0D == null) {
                        throw th;
                    }
                    org.eclipse.jgit.transport.AbstractC1342j1.b().h(y0D);
                    throw th;
                }
            } else {
                iA = i;
            }
            processB = y0D.b(str, iA);
            if (i > 0) {
                try {
                    iA = a(str, i, jNanoTime);
                } catch (java.lang.Throwable th2) {
                    th = th2;
                    rVar = 0;
                    if (rVar4 != null) {
                    }
                    if (rVar != 0) {
                    }
                    if (processB != null) {
                    }
                    oVar.close();
                    oVar2.close();
                    if (y0D == null) {
                    }
                }
            }
            rVar2 = new w60.r(processB.getErrorStream(), oVar.a());
            try {
                rVar2.start();
                rVar3 = new w60.r(processB.getInputStream(), oVar2.a());
            } catch (java.lang.Throwable th3) {
                th = th3;
                rVar3 = null;
            }
        } catch (java.lang.Throwable th4) {
            th = th4;
            y0D = null;
            processB = null;
        }
        try {
            rVar3.start();
            try {
                if (i <= 0) {
                    processB.waitFor();
                    zWaitFor = true;
                } else {
                    zWaitFor = processB.waitFor(iA, java.util.concurrent.TimeUnit.SECONDS);
                }
            } catch (java.lang.InterruptedException unused4) {
            }
            java.lang.String string = zWaitFor ? oVar2.toString() : null;
            try {
                rVar2.c();
            } catch (java.lang.InterruptedException unused5) {
            }
            try {
                rVar3.c();
            } catch (java.lang.InterruptedException unused6) {
            }
            try {
                c0244e = processB.exitValue() != 0 ? new H50.C0244e(processB.exitValue(), java.text.MessageFormat.format(P50.a.d().fb, str, oVar.toString())) : null;
                string = oVar2.toString();
            } catch (java.lang.IllegalThreadStateException unused7) {
                c0244e = new H50.C0244e(0, java.text.MessageFormat.format(P50.a.d().gb, str, java.lang.Integer.valueOf(i)));
            }
            processB.destroy();
            oVar.close();
            oVar2.close();
            org.eclipse.jgit.transport.AbstractC1342j1.b().h(y0D);
            if (c0244e == null) {
                return string;
            }
            throw c0244e;
        } catch (java.lang.Throwable th5) {
            th = th5;
            rVar4 = rVar2;
            rVar = rVar3;
            if (rVar4 != null) {
            }
            if (rVar != 0) {
            }
            if (processB != null) {
            }
            oVar.close();
            oVar2.close();
            if (y0D == null) {
            }
        }
    }
}
