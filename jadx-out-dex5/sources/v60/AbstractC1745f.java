package v60;

/* renamed from: v60.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1745f {
    public static final R60.c d = R60.e.l(v60.AbstractC1745f.class);
    public static final t60.AbstractC1603i.a[] e = new t60.AbstractC1603i.a[0];
    public static final v60.AbstractC1745f f = i();
    public static volatile v60.AbstractC1745f.c g;
    public static final /* synthetic */ boolean h = false;
    public volatile java.lang.Boolean a;
    public volatile v60.AbstractC1745f.C0179f<java.io.File> b;
    public volatile v60.AbstractC1745f.C0179f<java.io.File> c;

    /* renamed from: v60.f$b */
    public static class b {
        public v60.h0 a;
        public v60.h0 b;
        public int c;

        public b(v60.h0 h0Var, v60.h0 h0Var2, int i) {
            this.a = h0Var;
            this.b = h0Var2;
            this.c = i;
        }

        public int a() {
            return this.c;
        }

        public v60.h0 b() {
            return this.b;
        }

        public v60.h0 c() {
            return this.a;
        }
    }

    /* renamed from: v60.f$c */
    public static class c {
        public v60.AbstractC1745f a(java.lang.Boolean bool) {
            if (!v60.g0.i().w()) {
                return new v60.C1754o();
            }
            if (bool == null) {
                bool = java.lang.Boolean.valueOf(v60.C1757s.p0());
            }
            return bool.booleanValue() ? new v60.C1757s() : new v60.C1755p();
        }
    }

    /* renamed from: v60.f$d */
    public static final class d {
        public static final java.time.Duration c = java.time.Duration.ofNanos(Long.MAX_VALUE);
        public static final java.time.Duration d;
        public static final v60.AbstractC1745f.d e;
        public static final long f;
        public static final long g;
        public static final long h;
        public static final long i;
        public static final java.lang.String j;
        public static final java.time.Duration k;
        public static final java.util.Map<java.nio.file.FileStore, v60.AbstractC1745f.d> l;
        public static final v60.b0<java.nio.file.Path, v60.AbstractC1745f.d> m;
        public static final java.util.concurrent.atomic.AtomicBoolean n;
        public static final java.util.Map<java.nio.file.FileStore, java.util.concurrent.locks.Lock> o;
        public static final java.util.concurrent.atomic.AtomicInteger p;
        public static final java.util.concurrent.Executor q;
        public static final java.util.concurrent.Executor r;

        @A50.a
        public final java.time.Duration a;
        public java.time.Duration b = java.time.Duration.ZERO;

        static {
            java.time.Duration durationOfMillis = java.time.Duration.ofMillis(2000L);
            d = durationOfMillis;
            e = new v60.AbstractC1745f.d(durationOfMillis);
            long nanos = java.util.concurrent.TimeUnit.MICROSECONDS.toNanos(1L);
            f = nanos;
            java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
            g = timeUnit.toNanos(1L);
            java.util.concurrent.TimeUnit timeUnit2 = java.util.concurrent.TimeUnit.SECONDS;
            h = timeUnit2.toNanos(1L);
            i = nanos;
            j = java.lang.String.valueOf(java.lang.System.getProperty("java.vendor")) + '|' + java.lang.System.getProperty("java.version") + '|';
            k = java.time.Duration.ofMillis(10L);
            l = new java.util.concurrent.ConcurrentHashMap();
            m = new v60.b0<>(100, 0.2f);
            n = new java.util.concurrent.atomic.AtomicBoolean();
            o = new java.util.concurrent.ConcurrentHashMap();
            p = new java.util.concurrent.atomic.AtomicInteger(1);
            q = new java.util.concurrent.ThreadPoolExecutor(0, 5, 30L, timeUnit2, new java.util.concurrent.LinkedBlockingQueue(), new java.util.concurrent.ThreadFactory() { // from class: v60.k
                @Override // java.util.concurrent.ThreadFactory
                public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                    return v60.AbstractC1745f.d.p(runnable);
                }
            });
            r = new java.util.concurrent.ThreadPoolExecutor(0, 1, 1L, timeUnit, new java.util.concurrent.LinkedBlockingQueue(), new java.util.concurrent.ThreadFactory() { // from class: v60.l
                @Override // java.util.concurrent.ThreadFactory
                public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                    return v60.AbstractC1745f.d.q(runnable);
                }
            });
        }

        public d(@A50.a java.time.Duration duration) {
            this.a = duration;
        }

        public static void A(java.nio.file.FileStore fileStore, v60.AbstractC1745f.d dVar) throws java.lang.InterruptedException, java.io.IOException {
            try {
                e60.u0 u0VarJ = v60.g0.i().j();
                long nanos = dVar.m().toNanos();
                java.util.concurrent.TimeUnit timeUnitO = o(nanos);
                java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.NANOSECONDS;
                long jConvert = timeUnitO.convert(nanos, timeUnit);
                long nanos2 = dVar.n().toNanos();
                java.util.concurrent.TimeUnit timeUnitO2 = o(nanos2);
                long jConvert2 = timeUnitO2.convert(nanos2, timeUnit);
                java.lang.String strJ = j(fileStore);
                boolean z = false;
                int i2 = 0;
                while (!z && i2 < 5) {
                    try {
                        u0VarJ.Z(e60.C0802s.W0, strJ, e60.C0802s.X0, java.lang.String.format("%d %s", java.lang.Long.valueOf(jConvert), timeUnitO.name().toLowerCase()));
                        u0VarJ.Z(e60.C0802s.W0, strJ, e60.C0802s.Y0, java.lang.String.format("%d %s", java.lang.Long.valueOf(jConvert2), timeUnitO2.name().toLowerCase()));
                        u0VarJ.j0();
                        z = true;
                    } catch (H50.C0258t unused) {
                        i2++;
                        if (i2 < 5) {
                            try {
                                java.lang.Thread.sleep(100L);
                                v60.AbstractC1745f.d.debug("locking {} failed, retries {}/{}", u0VarJ, java.lang.Integer.valueOf(i2), 5);
                            } catch (java.lang.InterruptedException unused2) {
                                java.lang.Thread.currentThread().interrupt();
                                return;
                            }
                        } else {
                            v60.AbstractC1745f.d.i(java.text.MessageFormat.format(P50.a.d().U6, u0VarJ, java.lang.Integer.valueOf(i2)));
                        }
                    } catch (java.io.IOException e2) {
                        v60.AbstractC1745f.d.b(java.text.MessageFormat.format(P50.a.d().X0, u0VarJ), e2);
                        return;
                    }
                }
            } catch (H50.C0246g | java.io.IOException e3) {
                v60.AbstractC1745f.d.b(P50.a.d().Ea, e3);
            }
        }

        public static void B(boolean z) {
            n.set(z);
        }

        public static void C(java.nio.file.Path path, java.lang.String str) throws java.io.IOException {
            v60.C1758t.z(path.getParent().toFile(), true);
            try {
                java.io.OutputStreamWriter outputStreamWriter = new java.io.OutputStreamWriter(java.nio.file.Files.newOutputStream(path, new java.nio.file.OpenOption[0]), java.nio.charset.StandardCharsets.UTF_8);
                try {
                    outputStreamWriter.write(str);
                } finally {
                    outputStreamWriter.close();
                }
            } finally {
            }
        }

        public static void g(int i2, float f2) {
            m.c(i2, f2);
        }

        public static void h(java.nio.file.Path path) {
            try {
                v60.C1758t.h(path.toFile(), 6);
            } catch (java.io.IOException e2) {
                v60.AbstractC1745f.d.b(e2.getMessage(), e2);
            }
        }

        public static v60.AbstractC1745f.d i(java.nio.file.Path path) throws java.io.IOException {
            try {
                java.nio.file.Path absolutePath = path.toAbsolutePath();
                if (!java.nio.file.Files.isDirectory(absolutePath, new java.nio.file.LinkOption[0])) {
                    absolutePath = absolutePath.getParent();
                }
                v60.b0<java.nio.file.Path, v60.AbstractC1745f.d> b0Var = m;
                v60.AbstractC1745f.d dVarD = b0Var.d(absolutePath);
                if (dVarD != null) {
                    return dVarD;
                }
                v60.AbstractC1745f.d dVarK = k(absolutePath);
                if (dVarK == null) {
                    return e;
                }
                b0Var.h(absolutePath, dVarK);
                return dVarK;
            } catch (java.lang.SecurityException unused) {
                return e;
            }
        }

        public static java.lang.String j(java.nio.file.FileStore fileStore) throws java.io.IOException {
            java.lang.Object attribute;
            java.lang.String string;
            if (v60.g0.i().w()) {
                try {
                    attribute = fileStore.getAttribute("volume:vsn");
                } catch (java.io.IOException unused) {
                    attribute = null;
                }
                string = attribute instanceof java.lang.Integer ? attribute.toString() : fileStore.name();
            } else {
                string = fileStore.name();
            }
            return java.lang.String.valueOf(j) + string;
        }

        public static v60.AbstractC1745f.d k(final java.nio.file.Path path) throws java.io.IOException {
            try {
            } catch (java.io.IOException e2) {
                e = e2;
                v60.AbstractC1745f.d.b(e.getMessage(), e);
            } catch (java.lang.InterruptedException e3) {
                e = e3;
                v60.AbstractC1745f.d.b(e.getMessage(), e);
            } catch (java.lang.SecurityException | java.util.concurrent.TimeoutException unused) {
            } catch (java.util.concurrent.CancellationException e4) {
                e = e4;
                v60.AbstractC1745f.d.b(e.getMessage(), e);
            } catch (java.util.concurrent.ExecutionException e5) {
                e = e5;
                v60.AbstractC1745f.d.b(e.getMessage(), e);
            }
            if (!java.nio.file.Files.exists(path, new java.nio.file.LinkOption[0])) {
                v60.AbstractC1745f.d.k("{}: cannot measure timestamp resolution of unborn directory {}", java.lang.Thread.currentThread(), path);
                return e;
            }
            final java.nio.file.FileStore fileStore = java.nio.file.Files.getFileStore(path);
            v60.AbstractC1745f.d dVar = l.get(fileStore);
            if (dVar != null) {
                return dVar;
            }
            if (!java.nio.file.Files.isWritable(path)) {
                v60.AbstractC1745f.d.k("{}: cannot measure timestamp resolution in read-only directory {}", java.lang.Thread.currentThread(), path);
                return e;
            }
            java.util.concurrent.CompletableFuture completableFutureExceptionally = java.util.concurrent.CompletableFuture.supplyAsync(new java.util.function.Supplier() { // from class: v60.i
                @Override // java.util.function.Supplier
                public final java.lang.Object get() {
                    return v60.AbstractC1745f.d.r(fileStore, path);
                }
            }, q).exceptionally(new java.util.function.Function() { // from class: v60.j
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return v60.AbstractC1745f.d.u((java.lang.Throwable) obj);
                }
            });
            boolean z = n.get();
            java.util.Optional optional = z ? (java.util.Optional) completableFutureExceptionally.get(100L, java.util.concurrent.TimeUnit.MILLISECONDS) : (java.util.Optional) completableFutureExceptionally.get();
            if (optional.isPresent()) {
                return (v60.AbstractC1745f.d) optional.get();
            }
            if (z) {
                return null;
            }
            v60.AbstractC1745f.d.k("{}: use fallback timestamp resolution for directory {}", java.lang.Thread.currentThread(), path);
            return e;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x012c, code lost:
        
            v60.AbstractC1745f.d.warn(P50.a.d().X6, java.lang.Thread.currentThread(), r28, r29, r13, r9, r14, r3);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static java.time.Duration l(java.nio.file.FileStore fileStore, java.nio.file.Path path, java.nio.file.Path path2) throws java.io.IOException {
            java.time.Instant instant;
            java.time.Duration durationBetween;
            long j2;
            java.nio.file.attribute.FileTime fileTime;
            long j3;
            long j4;
            long j5;
            int i2;
            boolean z;
            java.io.File file = path2.toFile();
            java.nio.file.attribute.FileTime lastModifiedTime = java.nio.file.Files.getLastModifiedTime(path2, new java.nio.file.LinkOption[0]);
            java.time.Instant instant2 = lastModifiedTime.toInstant();
            java.time.Duration duration = d;
            long jMax = i;
            long j6 = h;
            long seconds = java.util.concurrent.TimeUnit.MILLISECONDS.toSeconds(duration.toMillis());
            int i3 = 2;
            long[] jArr = {f, g};
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    instant = instant2;
                    durationBetween = duration;
                    j2 = 0;
                    long j7 = j6;
                    fileTime = lastModifiedTime;
                    j3 = j7;
                    break;
                }
                java.nio.file.attribute.FileTime fileTime2 = lastModifiedTime;
                j3 = jArr[i4];
                if (j3 >= g) {
                    file.setLastModified(instant2.plusNanos(j3).toEpochMilli());
                    instant = instant2;
                    i2 = 0;
                    j5 = j6;
                } else {
                    instant = instant2;
                    java.nio.file.Files.setLastModifiedTime(path2, java.nio.file.attribute.FileTime.from(instant.plusNanos(j3)));
                    j5 = j6;
                    i2 = 0;
                }
                java.nio.file.attribute.FileTime lastModifiedTime2 = java.nio.file.Files.getLastModifiedTime(path2, new java.nio.file.LinkOption[i2]);
                fileTime = fileTime2;
                if (lastModifiedTime2.compareTo(fileTime) > 0) {
                    durationBetween = java.time.Duration.between(instant, lastModifiedTime2.toInstant());
                    if (!durationBetween.isZero() && !durationBetween.isNegative() && durationBetween.compareTo(duration) < 0) {
                        seconds = 1;
                        j2 = 0;
                        break;
                    }
                    z = false;
                } else {
                    z = false;
                    jMax = java.lang.Math.max(jMax, j3);
                }
                i4++;
                instant2 = instant;
                lastModifiedTime = fileTime;
                j6 = j5;
                i3 = 2;
            }
            while (true) {
                if (seconds <= j2) {
                    break;
                }
                long j8 = (seconds + j2) / 2;
                if (j8 == 0) {
                    long j9 = j3 / 10;
                    if (j9 < jMax) {
                        break;
                    }
                    long j10 = j3 / j9;
                    long j11 = seconds * j10;
                    j2 *= j10;
                    j4 = j11;
                    seconds = (j11 + j2) / 2;
                    j3 = j9;
                } else {
                    j4 = seconds;
                    seconds = j8;
                }
                long j12 = j2;
                long j13 = seconds * j3;
                if (j3 >= g) {
                    file.setLastModified(instant.plusNanos(j13).toEpochMilli());
                } else {
                    java.nio.file.Files.setLastModifiedTime(path2, java.nio.file.attribute.FileTime.from(instant.plusNanos(j13)));
                }
                java.nio.file.attribute.FileTime lastModifiedTime3 = java.nio.file.Files.getLastModifiedTime(path2, new java.nio.file.LinkOption[0]);
                int iCompareTo = lastModifiedTime3.compareTo(fileTime);
                if (iCompareTo > 0) {
                    java.time.Duration durationBetween2 = java.time.Duration.between(instant, lastModifiedTime3.toInstant());
                    if (durationBetween2.isZero() || durationBetween2.isNegative()) {
                        break;
                    }
                    if (durationBetween2.compareTo(durationBetween) > 0) {
                        v60.AbstractC1745f.d.warn(P50.a.d().Y6, java.lang.Thread.currentThread(), fileStore, path, durationBetween2, durationBetween);
                        break;
                    }
                    durationBetween = durationBetween2;
                    j2 = j12;
                } else {
                    if (iCompareTo < 0) {
                        v60.AbstractC1745f.d.warn(P50.a.d().Z6, java.lang.Thread.currentThread(), fileStore, path, lastModifiedTime3, fileTime, durationBetween);
                        break;
                    }
                    j2 = seconds + 1;
                    seconds = j4;
                }
            }
            return durationBetween;
        }

        public static java.util.concurrent.TimeUnit o(long j2) {
            return j2 < 200000 ? java.util.concurrent.TimeUnit.NANOSECONDS : j2 < 200000000 ? java.util.concurrent.TimeUnit.MICROSECONDS : java.util.concurrent.TimeUnit.MILLISECONDS;
        }

        public static /* synthetic */ java.lang.Thread p(java.lang.Runnable runnable) {
            java.lang.Thread thread = new java.lang.Thread(runnable, "JGit-FileStoreAttributeReader-" + p.getAndIncrement());
            thread.setDaemon(true);
            return thread;
        }

        public static /* synthetic */ java.lang.Thread q(java.lang.Runnable runnable) {
            java.lang.Thread thread = new java.lang.Thread(runnable, "JGit-FileStoreAttributeWriter-" + p.getAndIncrement());
            thread.setDaemon(false);
            return thread;
        }

        public static /* synthetic */ java.util.Optional r(final java.nio.file.FileStore fileStore, java.nio.file.Path path) {
            java.util.Optional optionalOf;
            java.util.Map<java.nio.file.FileStore, java.util.concurrent.locks.Lock> map = o;
            java.util.concurrent.locks.Lock lockComputeIfAbsent = map.computeIfAbsent(fileStore, new java.util.function.Function() { // from class: v60.g
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return v60.AbstractC1745f.d.s((java.nio.file.FileStore) obj);
                }
            });
            if (!lockComputeIfAbsent.tryLock()) {
                v60.AbstractC1745f.d.k("{}: couldn't get lock to measure timestamp resolution in {}", java.lang.Thread.currentThread(), path);
                return java.util.Optional.empty();
            }
            java.util.Optional.empty();
            try {
                java.util.Map<java.nio.file.FileStore, v60.AbstractC1745f.d> map2 = l;
                final v60.AbstractC1745f.d dVar = map2.get(fileStore);
                if (dVar != null) {
                    optionalOf = java.util.Optional.of(dVar);
                } else {
                    java.util.Optional<v60.AbstractC1745f.d> optionalZ = z(fileStore);
                    if (optionalZ.isPresent()) {
                        map2.put(fileStore, optionalZ.get());
                        lockComputeIfAbsent.unlock();
                        map.remove(fileStore);
                        return optionalZ;
                    }
                    java.util.Optional<java.time.Duration> optionalW = w(fileStore, path);
                    if (optionalW.isPresent()) {
                        dVar = new v60.AbstractC1745f.d(optionalW.get());
                        map2.put(fileStore, dVar);
                        if (dVar.a.toNanos() < 100000000) {
                            dVar.b = x(path);
                        }
                        if (v60.AbstractC1745f.d.f()) {
                            v60.AbstractC1745f.d.h(dVar.toString());
                        }
                        r.execute(new java.lang.Runnable() { // from class: v60.h
                            @Override // java.lang.Runnable
                            public final void run() throws java.lang.InterruptedException, java.io.IOException {
                                v60.AbstractC1745f.d.A(fileStore, dVar);
                            }
                        });
                    }
                    optionalOf = java.util.Optional.of(dVar);
                }
                lockComputeIfAbsent.unlock();
                map.remove(fileStore);
                return optionalOf;
            } catch (java.lang.Throwable th) {
                lockComputeIfAbsent.unlock();
                o.remove(fileStore);
                throw th;
            }
        }

        public static /* synthetic */ java.util.concurrent.locks.Lock s(java.nio.file.FileStore fileStore) {
            return new java.util.concurrent.locks.ReentrantLock();
        }

        public static /* synthetic */ java.util.Optional u(java.lang.Throwable th) {
            v60.AbstractC1745f.d.b(th.getLocalizedMessage(), th);
            return java.util.Optional.empty();
        }

        public static java.time.Duration v() {
            java.time.Duration duration = java.time.Duration.ZERO;
            for (int i2 = 0; i2 < 10; i2++) {
                java.time.Instant instantNow = java.time.Instant.now();
                java.time.Instant instantNow2 = instantNow;
                while (instantNow2.compareTo(instantNow) <= 0) {
                    instantNow2 = java.time.Instant.now();
                }
                java.time.Duration durationBetween = java.time.Duration.between(instantNow, instantNow2);
                if (durationBetween.compareTo(duration) > 0) {
                    duration = durationBetween;
                }
            }
            return duration;
        }

        public static java.util.Optional<java.time.Duration> w(java.nio.file.FileStore fileStore, java.nio.file.Path path) {
            if (v60.AbstractC1745f.d.f()) {
                v60.AbstractC1745f.d.debug("{}: start measure timestamp resolution {} in {}", java.lang.Thread.currentThread(), fileStore, path);
            }
            java.nio.file.Path pathResolve = path.resolve(".probe-" + java.util.UUID.randomUUID());
            try {
                try {
                    java.nio.file.Files.createFile(pathResolve, new java.nio.file.attribute.FileAttribute[0]);
                    java.time.Duration durationPlus = l(fileStore, path, pathResolve).plus(v());
                    if (v60.AbstractC1745f.d.f()) {
                        v60.AbstractC1745f.d.debug("{}: end measure timestamp resolution {} in {}; got {}", java.lang.Thread.currentThread(), fileStore, path, durationPlus);
                    }
                    java.util.Optional<java.time.Duration> optionalOf = java.util.Optional.of(durationPlus);
                    h(pathResolve);
                    return optionalOf;
                } catch (java.lang.SecurityException e2) {
                    v60.AbstractC1745f.d.s(e2.getLocalizedMessage(), e2);
                    h(pathResolve);
                    return java.util.Optional.empty();
                } catch (java.nio.file.AccessDeniedException e3) {
                    v60.AbstractC1745f.d.s(e3.getLocalizedMessage(), e3);
                    h(pathResolve);
                    return java.util.Optional.empty();
                } catch (java.io.IOException e4) {
                    v60.AbstractC1745f.d.b(e4.getLocalizedMessage(), e4);
                    h(pathResolve);
                    return java.util.Optional.empty();
                }
            } catch (java.lang.Throwable th) {
                h(pathResolve);
                throw th;
            }
        }

        public static java.time.Duration x(java.nio.file.Path path) {
            v60.AbstractC1745f.d.k("{}: start measure minimal racy interval in {}", java.lang.Thread.currentThread(), path);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.nio.file.Path pathResolve = path.resolve(".probe-" + java.util.UUID.randomUUID());
            java.time.Instant instantPlusSeconds = java.time.Instant.now().plusSeconds(3L);
            int i2 = 0;
            try {
                try {
                    java.nio.file.Files.createFile(pathResolve, new java.nio.file.attribute.FileAttribute[0]);
                    long jL = 0;
                    int i3 = 0;
                    do {
                        i2++;
                        C(pathResolve, "a");
                        U50.G gN = U50.G.n(pathResolve.toFile());
                        y(pathResolve);
                        C(pathResolve, "b");
                        if (!gN.e(pathResolve.toFile())) {
                            arrayList.add(java.lang.Long.valueOf(gN.i()));
                            jL = gN.l();
                            i3++;
                        }
                    } while (java.time.Instant.now().compareTo(instantPlusSeconds) < 0);
                    h(pathResolve);
                    if (i3 <= 0) {
                        v60.AbstractC1745f.d.G("{}: no failures when measuring minimal racy interval", java.lang.Thread.currentThread());
                        return java.time.Duration.ZERO;
                    }
                    v60.d0 d0Var = new v60.d0();
                    java.util.Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        d0Var.a(((java.lang.Long) it.next()).longValue());
                    }
                    v60.AbstractC1745f.d.debug("delta [ns] since modification FileSnapshot failed to detect\ncount, failures, racy limit [ns], delta min [ns], delta max [ns], delta avg [ns], delta stddev [ns]\n{}, {}, {}, {}, {}, {}, {}", java.lang.Integer.valueOf(i2), java.lang.Integer.valueOf(i3), java.lang.Long.valueOf(jL), java.lang.Double.valueOf(d0Var.e()), java.lang.Double.valueOf(d0Var.d()), java.lang.Double.valueOf(d0Var.b()), java.lang.Double.valueOf(d0Var.f()));
                    return java.time.Duration.ofNanos(java.lang.Double.valueOf(d0Var.d()).longValue());
                } catch (java.io.IOException e2) {
                    v60.AbstractC1745f.d.b(e2.getMessage(), e2);
                    java.time.Duration duration = k;
                    h(pathResolve);
                    return duration;
                }
            } catch (java.lang.Throwable th) {
                h(pathResolve);
                throw th;
            }
        }

        public static java.lang.String y(java.nio.file.Path path) throws java.io.IOException {
            byte[] bArrD = v60.A.d(path.toFile());
            return new java.lang.String(bArrD, 0, bArrD.length, java.nio.charset.StandardCharsets.UTF_8);
        }

        public static java.util.Optional<v60.AbstractC1745f.d> z(java.nio.file.FileStore fileStore) throws java.io.IOException {
            try {
                e60.u0 u0VarS = v60.g0.i().s();
                java.lang.String strJ = j(fileStore);
                java.time.Duration duration = c;
                long nanos = duration.toNanos();
                java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.NANOSECONDS;
                java.time.Duration durationOfNanos = java.time.Duration.ofNanos(u0VarS.J(e60.C0802s.W0, strJ, e60.C0802s.X0, nanos, timeUnit));
                if (duration.equals(durationOfNanos)) {
                    return java.util.Optional.empty();
                }
                java.time.Duration durationOfNanos2 = java.time.Duration.ofNanos(u0VarS.J(e60.C0802s.W0, strJ, e60.C0802s.Y0, duration.toNanos(), timeUnit));
                v60.AbstractC1745f.d dVar = new v60.AbstractC1745f.d(durationOfNanos);
                if (!duration.equals(durationOfNanos2)) {
                    dVar.b = durationOfNanos2;
                }
                return java.util.Optional.of(dVar);
            } catch (H50.C0246g | java.io.IOException e2) {
                v60.AbstractC1745f.d.b(P50.a.d().u9, e2);
                return java.util.Optional.empty();
            }
        }

        @A50.a
        public java.time.Duration m() {
            return this.a;
        }

        public java.time.Duration n() {
            return this.b;
        }

        public java.lang.String toString() {
            return java.lang.String.format("FileStoreAttributes[fsTimestampResolution=%,d µs, minimalRacyInterval=%,d µs]", java.lang.Long.valueOf(this.a.toNanos() / 1000), java.lang.Long.valueOf(this.b.toNanos() / 1000));
        }
    }

    /* renamed from: v60.f$e */
    public static class e extends java.lang.Thread {
        public static final int g = 5;
        public final java.lang.Process a;
        public final java.lang.String b;
        public final java.lang.String c;
        public final java.util.concurrent.atomic.AtomicBoolean d = new java.util.concurrent.atomic.AtomicBoolean();
        public final java.util.concurrent.atomic.AtomicReference<java.lang.String> e = new java.util.concurrent.atomic.AtomicReference<>();
        public final java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> f = new java.util.concurrent.atomic.AtomicReference<>();

        public e(java.lang.Process process, java.lang.String[] strArr, java.io.File file) {
            this.a = process;
            this.b = java.util.Arrays.toString(strArr);
            this.c = java.util.Objects.toString(file);
        }

        public final void a(java.io.IOException iOException, java.lang.String str, int i) {
            this.f.set(iOException);
            this.e.set(java.text.MessageFormat.format(P50.a.d().X3, this.b, this.c, java.lang.Integer.valueOf(i), str));
        }

        public final boolean b(java.io.IOException iOException) {
            try {
                if (this.a.waitFor(5L, java.util.concurrent.TimeUnit.SECONDS)) {
                    return true;
                }
                a(iOException, java.text.MessageFormat.format(P50.a.d().s1, this.b, 5), -1);
                this.d.set(true);
                return false;
            } catch (java.lang.InterruptedException unused) {
                a(iOException, java.text.MessageFormat.format(P50.a.d().Tb, this.b), -1);
                this.d.set(true);
                return false;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws java.lang.Throwable {
            java.lang.Throwable th;
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            try {
                java.io.InputStream errorStream = this.a.getErrorStream();
                while (true) {
                    try {
                        int i = errorStream.read();
                        if (i == -1) {
                            break;
                        } else {
                            sb.append((char) i);
                        }
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        if (errorStream != null) {
                            try {
                                errorStream.close();
                            } catch (java.lang.Throwable th3) {
                                th = th3;
                                try {
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (th != th) {
                                        try {
                                            th.addSuppressed(th);
                                        } catch (java.io.IOException e) {
                                            if (b(e) && this.a.exitValue() != 0) {
                                                a(e, e.getMessage(), this.a.exitValue());
                                                this.d.set(true);
                                            }
                                            if (!b(null) || sb.length() <= 0) {
                                                return;
                                            }
                                            a(null, sb.toString(), this.a.exitValue());
                                            if (this.a.exitValue() == 0) {
                                                return;
                                            }
                                        }
                                    }
                                    throw th;
                                } catch (java.lang.Throwable th4) {
                                    if (b(null) && sb.length() > 0) {
                                        a(null, sb.toString(), this.a.exitValue());
                                        if (this.a.exitValue() != 0) {
                                            this.d.set(true);
                                        }
                                    }
                                    throw th4;
                                }
                            }
                        }
                        throw th;
                    }
                }
                errorStream.close();
                if (!b(null) || sb.length() <= 0) {
                    return;
                }
                a(null, sb.toString(), this.a.exitValue());
                if (this.a.exitValue() == 0) {
                    return;
                }
                this.d.set(true);
            } catch (java.lang.Throwable th5) {
                th = th5;
                th = null;
            }
        }
    }

    /* renamed from: v60.f$f, reason: collision with other inner class name */
    public static class C0179f<V> {
        public final V a;

        public C0179f(V v) {
            this.a = v;
        }
    }

    /* renamed from: v60.f$g */
    public static class g implements java.io.Closeable {
        public boolean a;
        public java.util.Optional<java.nio.file.Path> b;

        public g(boolean z, java.util.Optional<java.nio.file.Path> optional) {
            this.a = z;
            this.b = optional;
        }

        public boolean a() {
            return this.a;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            if (this.b.isPresent()) {
                java.nio.file.Path path = this.b.get();
                if (java.nio.file.Files.exists(path, new java.nio.file.LinkOption[0])) {
                    try {
                        java.nio.file.Files.delete(path);
                    } catch (java.io.IOException e) {
                        v60.AbstractC1745f.d.b(java.text.MessageFormat.format(P50.a.d().p1, this), e);
                    }
                }
            }
        }

        public java.lang.String toString() {
            java.lang.String str;
            java.lang.StringBuilder sb = new java.lang.StringBuilder("LockToken [lockCreated=");
            sb.append(this.a);
            sb.append(", link=");
            if (this.b.isPresent()) {
                str = this.b.get().getFileName() + "]";
            } else {
                str = "<null>]";
            }
            sb.append(str);
            return sb.toString();
        }
    }

    /* renamed from: v60.f$h */
    public static class h implements java.lang.Runnable {
        public java.io.InputStream a;
        public java.io.OutputStream b;

        public h(java.io.InputStream inputStream, java.io.OutputStream outputStream) {
            this.a = inputStream;
            this.b = outputStream;
        }

        public void c() throws java.io.IOException {
            java.io.OutputStream outputStream;
            byte[] bArr = new byte[4096];
            boolean z = false;
            while (true) {
                int i = this.a.read(bArr);
                if (i == -1) {
                    return;
                }
                if (!z && (outputStream = this.b) != null) {
                    try {
                        outputStream.write(bArr, 0, i);
                        this.b.flush();
                    } catch (java.io.IOException unused) {
                        z = true;
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c();
            } catch (java.io.IOException unused) {
            }
        }
    }

    public AbstractC1745f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ java.lang.String C() {
        return java.lang.System.getProperty("user.home");
    }

    @A50.b
    public static java.lang.String L(java.io.File file, java.lang.String[] strArr, java.lang.String str) throws H50.C0244e {
        return M(file, strArr, str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0124  */
    @A50.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String M(java.io.File file, java.lang.String[] strArr, java.lang.String str, java.util.Map<java.lang.String, java.lang.String> map) throws java.lang.Throwable {
        java.lang.Throwable th;
        R60.c cVar = d;
        boolean zF = cVar.f();
        if (zF) {
            try {
                try {
                    cVar.h("readpipe " + java.util.Arrays.asList(strArr) + "," + file);
                } catch (java.io.IOException e2) {
                    d.b("Caught exception in FS.readPipe()", e2);
                    if (zF) {
                        d.h("readpipe returns null");
                    }
                    return null;
                }
            } catch (java.security.AccessControlException e3) {
                d.i(java.text.MessageFormat.format(P50.a.d().z9, strArr, file, e3.getPermission()));
                if (zF) {
                }
                return null;
            } catch (java.lang.SecurityException unused) {
                d.i(java.text.MessageFormat.format(P50.a.d().y9, strArr, file));
                if (zF) {
                }
                return null;
            }
        }
        java.lang.ProcessBuilder processBuilder = new java.lang.ProcessBuilder(strArr);
        processBuilder.directory(file);
        if (map != null) {
            processBuilder.environment().putAll(map);
        }
        try {
            java.lang.Process processStart = processBuilder.start();
            processStart.getOutputStream().close();
            v60.AbstractC1745f.e eVar = new v60.AbstractC1745f.e(processStart, strArr, file);
            eVar.start();
            try {
                java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(processStart.getInputStream(), str));
                try {
                    java.lang.String line = bufferedReader.readLine();
                    if (zF) {
                        cVar.h("readpipe may return '" + line + "'");
                        cVar.h("remaining output:\n");
                        while (true) {
                            java.lang.String line2 = bufferedReader.readLine();
                            if (line2 == null) {
                                break;
                            }
                            d.h(line2);
                        }
                    }
                    bufferedReader.close();
                    while (true) {
                        try {
                            int iWaitFor = processStart.waitFor();
                            eVar.join();
                            if (iWaitFor == 0 && !eVar.d.get()) {
                                return line;
                            }
                            if (zF) {
                                d.h("readpipe rc=" + iWaitFor);
                            }
                            throw new H50.C0244e(iWaitFor, eVar.e.get(), eVar.f.get());
                        } catch (java.lang.InterruptedException unused2) {
                        }
                    }
                } catch (java.lang.Throwable th2) {
                    try {
                        bufferedReader.close();
                        throw th2;
                    } catch (java.lang.Throwable th3) {
                        th = th2;
                        th = th3;
                        if (th == null) {
                            throw th;
                        }
                        if (th != th) {
                            th.addSuppressed(th);
                        }
                        throw th;
                    }
                }
            } catch (java.lang.Throwable th4) {
                th = th4;
                th = null;
            }
        } catch (java.io.IOException e4) {
            throw new H50.C0244e(-1, e4.getMessage(), e4);
        }
    }

    public static java.io.File Q(java.io.File file) {
        java.io.File parentFile;
        if (file == null || (parentFile = file.getParentFile()) == null) {
            return null;
        }
        return parentFile.getParentFile();
    }

    public static java.io.File Y(java.lang.String str, java.lang.String... strArr) {
        if (str == null) {
            return null;
        }
        java.lang.String[] strArrSplit = str.split(java.io.File.pathSeparator);
        int length = strArrSplit.length;
        for (int i = 0; i < length; i++) {
            java.lang.String str2 = strArrSplit[i];
            for (java.lang.String str3 : strArr) {
                java.io.File file = new java.io.File(str2, str3);
                try {
                } catch (java.lang.SecurityException unused) {
                    d.i(java.text.MessageFormat.format(P50.a.d().Ya, file.getPath()));
                }
                if (file.isFile()) {
                    return file.getAbsoluteFile();
                }
                continue;
            }
        }
        return null;
    }

    @java.lang.Deprecated
    public static void Z(boolean z) {
        v60.AbstractC1745f.d.B(z);
    }

    public static boolean h0(java.util.concurrent.ExecutorService executorService) {
        executorService.shutdown();
        try {
            java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
            if (!executorService.awaitTermination(60L, timeUnit)) {
                executorService.shutdownNow();
                if (!executorService.awaitTermination(60L, timeUnit)) {
                    return false;
                }
            }
            return true;
        } catch (java.lang.InterruptedException unused) {
            executorService.shutdownNow();
            java.lang.Thread.currentThread().interrupt();
            return false;
        }
    }

    public static v60.AbstractC1745f i() {
        return j(null);
    }

    public static v60.AbstractC1745f j(java.lang.Boolean bool) {
        if (g == null) {
            g = new v60.AbstractC1745f.c();
        }
        return g.a(bool);
    }

    public static v60.AbstractC1745f.d s(@A50.a java.nio.file.Path path) {
        return v60.AbstractC1745f.d.i(path);
    }

    public boolean A(java.io.File file) throws java.io.IOException {
        return v60.C1758t.q(file);
    }

    public boolean B(java.io.File file) throws java.io.IOException {
        return v60.C1758t.t(file);
    }

    @java.lang.Deprecated
    public long D(java.io.File file) throws java.io.IOException {
        return v60.C1758t.u(file);
    }

    public java.time.Instant E(java.io.File file) {
        return v60.C1758t.v(file.toPath());
    }

    public java.time.Instant F(java.nio.file.Path path) {
        return v60.C1758t.v(path);
    }

    public long G(java.io.File file) throws java.io.IOException {
        return v60.C1758t.m(file);
    }

    public t60.AbstractC1603i.a[] H(java.io.File file, t60.C1598d.c cVar) {
        java.io.File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return e;
        }
        int length = fileArrListFiles.length;
        t60.AbstractC1603i.a[] aVarArr = new t60.AbstractC1603i.a[length];
        for (int i = 0; i < length; i++) {
            aVarArr[i] = new t60.C1598d.b(fileArrListFiles[i], this, cVar);
        }
        return aVarArr;
    }

    public abstract v60.AbstractC1745f I();

    public java.io.File J(java.io.File file) {
        return file;
    }

    public java.lang.String K(java.lang.String str) {
        return str;
    }

    public java.lang.String N(java.io.File file) throws java.io.IOException {
        return v60.C1758t.D(file);
    }

    public java.lang.String O(java.lang.String str, java.lang.String str2) {
        return v60.C1758t.G(str, str2, java.io.File.separator, x());
    }

    public java.io.File P(java.io.File file, java.lang.String str) {
        java.io.File file2 = new java.io.File(str);
        return file2.isAbsolute() ? file2 : new java.io.File(file, str);
    }

    public abstract boolean R();

    public v60.K S(e60.n0 n0Var, java.lang.String str, java.lang.String[] strArr) throws C50.p {
        return T(n0Var, str, strArr, java.lang.System.out, java.lang.System.err, null);
    }

    public v60.K T(e60.n0 n0Var, java.lang.String str, java.lang.String[] strArr, java.io.PrintStream printStream, java.io.PrintStream printStream2, java.lang.String str2) throws C50.p {
        return new v60.K(v60.K.a.NOT_SUPPORTED);
    }

    public abstract java.lang.ProcessBuilder U(java.lang.String str, java.lang.String[] strArr);

    public int V(java.lang.ProcessBuilder processBuilder, java.io.OutputStream outputStream, java.io.OutputStream outputStream2, java.io.InputStream inputStream) throws java.lang.InterruptedException, java.io.IOException {
        java.util.concurrent.ExecutorService executorServiceNewFixedThreadPool = java.util.concurrent.Executors.newFixedThreadPool(2);
        java.lang.Process process = null;
        try {
            try {
                java.lang.Process processStart = processBuilder.start();
                executorServiceNewFixedThreadPool.execute(new v60.AbstractC1745f.h(processStart.getErrorStream(), outputStream2));
                executorServiceNewFixedThreadPool.execute(new v60.AbstractC1745f.h(processStart.getInputStream(), outputStream));
                java.io.OutputStream outputStream3 = processStart.getOutputStream();
                if (inputStream != null) {
                    try {
                        new v60.AbstractC1745f.h(inputStream, outputStream3).c();
                    } finally {
                        try {
                            outputStream3.close();
                        } catch (java.io.IOException unused) {
                        }
                    }
                }
                int iWaitFor = processStart.waitFor();
                h0(executorServiceNewFixedThreadPool);
                try {
                    processStart.waitFor();
                } catch (java.lang.InterruptedException unused2) {
                    java.lang.Thread.interrupted();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                try {
                    processStart.getErrorStream().close();
                } catch (java.io.IOException unused3) {
                }
                try {
                    processStart.getInputStream().close();
                } catch (java.io.IOException unused4) {
                }
                try {
                    processStart.getOutputStream().close();
                } catch (java.io.IOException unused5) {
                }
                processStart.destroy();
                return iWaitFor;
            } catch (java.io.IOException e2) {
                throw e2;
            }
        } finally {
            h0(executorServiceNewFixedThreadPool);
            if (0 != 0) {
                try {
                    process.waitFor();
                } catch (java.lang.InterruptedException unused6) {
                    java.lang.Thread.interrupted();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                try {
                    process.getErrorStream().close();
                } catch (java.io.IOException unused7) {
                }
                try {
                    process.getInputStream().close();
                } catch (java.io.IOException unused8) {
                }
                try {
                    process.getOutputStream().close();
                } catch (java.io.IOException unused9) {
                }
                process.destroy();
            }
        }
    }

    public int W(java.lang.ProcessBuilder processBuilder, java.io.OutputStream outputStream, java.io.OutputStream outputStream2, java.lang.String str) throws java.lang.InterruptedException, java.io.IOException {
        return V(processBuilder, outputStream, outputStream2, str == null ? null : new java.io.ByteArrayInputStream(str.getBytes(java.nio.charset.StandardCharsets.UTF_8)));
    }

    public final java.io.File X() {
        try {
            java.io.File fileM0 = m0();
            if (fileM0 != null) {
                fileM0.toPath();
                return fileM0;
            }
        } catch (java.lang.RuntimeException e2) {
            d.b(P50.a.d().l4, e2);
        }
        java.io.File fileG = g();
        if (fileG == null) {
            return null;
        }
        try {
            fileG.toPath();
            return fileG;
        } catch (java.nio.file.InvalidPathException e3) {
            d.b(java.text.MessageFormat.format(P50.a.d().P5, fileG), e3);
            return null;
        }
    }

    public abstract boolean a0(java.io.File file, boolean z);

    public v60.AbstractC1745f b0(java.io.File file) {
        this.c = new v60.AbstractC1745f.C0179f<>(file);
        return this;
    }

    public abstract boolean c(java.io.File file);

    public void c0(java.io.File file, boolean z) throws java.io.IOException {
        v60.C1758t.J(file, z);
    }

    @java.lang.Deprecated
    public boolean d(java.io.File file) throws java.io.IOException {
        return file.createNewFile();
    }

    @java.lang.Deprecated
    public void d0(java.io.File file, long j) throws java.io.IOException {
        v60.C1758t.K(file, j);
    }

    public v60.AbstractC1745f.g e(java.io.File file) throws java.io.IOException {
        return new v60.AbstractC1745f.g(file.createNewFile(), java.util.Optional.empty());
    }

    public void e0(java.nio.file.Path path, java.time.Instant instant) throws java.io.IOException {
        v60.C1758t.L(path, instant);
    }

    public void f(java.io.File file, java.lang.String str) throws java.io.IOException {
        v60.C1758t.d(file, str);
    }

    public v60.AbstractC1745f f0(java.io.File file) {
        this.b = new v60.AbstractC1745f.C0179f<>(file);
        return this;
    }

    public final java.io.File g() {
        java.lang.String str = (java.lang.String) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: v60.e
            @Override // java.security.PrivilegedAction
            public final java.lang.Object run() {
                return v60.AbstractC1745f.C();
            }
        });
        if (str == null || str.length() == 0) {
            return null;
        }
        return new java.io.File(str).getAbsoluteFile();
    }

    public java.lang.String g0(java.lang.String str) {
        return str;
    }

    public void h(java.io.File file) throws java.io.IOException {
        v60.C1758t.g(file);
    }

    public boolean i0() {
        return true;
    }

    public abstract boolean j0();

    public final void k() {
        java.io.File fileCreateTempFile = null;
        try {
            try {
                fileCreateTempFile = java.io.File.createTempFile("tempsymlinktarget", "");
                java.io.File file = new java.io.File(fileCreateTempFile.getParentFile(), "tempsymlink");
                f(file, fileCreateTempFile.getPath());
                this.a = java.lang.Boolean.TRUE;
                file.delete();
            } catch (java.lang.Throwable th) {
                if (fileCreateTempFile != null) {
                    try {
                        v60.C1758t.g(fileCreateTempFile);
                    } catch (java.io.IOException unused) {
                        d.H(P50.a.d().p0, fileCreateTempFile);
                    }
                }
                throw th;
            }
        } catch (java.io.IOException | java.lang.InternalError | java.lang.SecurityException | java.lang.UnsupportedOperationException unused2) {
            this.a = java.lang.Boolean.FALSE;
            if (fileCreateTempFile == null) {
                return;
            }
        }
        try {
            v60.C1758t.g(fileCreateTempFile);
        } catch (java.io.IOException unused3) {
            d.H(P50.a.d().p0, fileCreateTempFile);
        }
    }

    public boolean k0() {
        if (this.a == null) {
            k();
        }
        return java.lang.Boolean.TRUE.equals(this.a);
    }

    public abstract java.io.File l();

    public java.io.File l0() {
        v60.AbstractC1745f.C0179f<java.io.File> c0179f = this.b;
        if (c0179f == null) {
            c0179f = new v60.AbstractC1745f.C0179f<>(X());
            this.b = c0179f;
        }
        return c0179f.a;
    }

    public java.io.File m() throws java.lang.Throwable {
        java.io.File fileL = l();
        if (fileL == null) {
            return null;
        }
        try {
            java.lang.String strL = L(fileL.getParentFile(), new java.lang.String[]{fileL.getPath(), "--version"}, java.nio.charset.Charset.defaultCharset().name());
            if (!v60.e0.e(strL) && (strL == null || !strL.startsWith("jgit"))) {
                java.util.HashMap map = new java.util.HashMap();
                map.put("GIT_EDITOR", "echo");
                try {
                    java.lang.String strM = M(fileL.getParentFile(), new java.lang.String[]{fileL.getPath(), "config", "--system", "--edit"}, java.nio.charset.Charset.defaultCharset().name(), map);
                    if (v60.e0.e(strM)) {
                        return null;
                    }
                    return new java.io.File(strM);
                } catch (H50.C0244e e2) {
                    d.i(e2.getMessage());
                }
            }
            return null;
        } catch (H50.C0244e e3) {
            d.i(e3.getMessage());
            return null;
        }
    }

    public java.io.File m0() {
        return g();
    }

    public v60.AbstractC1745f.b n(java.lang.ProcessBuilder processBuilder, java.io.InputStream inputStream) throws java.lang.InterruptedException, java.io.IOException {
        java.lang.Throwable th = null;
        try {
            v60.h0.e eVar = new v60.h0.e(null);
            try {
                v60.h0.d dVar = new v60.h0.d(1024, 1048576);
                try {
                    v60.AbstractC1745f.b bVar = new v60.AbstractC1745f.b(eVar, dVar, V(processBuilder, eVar, dVar, inputStream));
                    dVar.close();
                    eVar.close();
                    return bVar;
                } catch (java.lang.Throwable th2) {
                    dVar.close();
                    throw th2;
                }
            } catch (java.lang.Throwable th3) {
                if (0 == 0) {
                    th = th3;
                } else if (null != th3) {
                    th.addSuppressed(th3);
                }
                eVar.close();
                throw th;
            }
        } catch (java.lang.Throwable th4) {
            if (0 == 0) {
                throw th4;
            }
            if (null != th4) {
                th.addSuppressed(th4);
            }
            throw null;
        }
    }

    public boolean o(java.io.File file) {
        return v60.C1758t.i(file);
    }

    public java.nio.file.attribute.BasicFileAttributes p(java.io.File file) throws java.io.IOException {
        return v60.C1758t.j(file);
    }

    public java.io.File q(e60.n0 n0Var, java.lang.String str) {
        java.io.File fileU;
        if (str == null || (fileU = u(n0Var)) == null) {
            return null;
        }
        java.io.File file = new java.io.File(fileU, str);
        if (file.isAbsolute()) {
            if (file.exists()) {
                v60.AbstractC1745f abstractC1745f = f;
                if (!abstractC1745f.j0() || abstractC1745f.c(file)) {
                    return file;
                }
            }
            return null;
        }
        try {
            java.io.File fileV = v(n0Var, str);
            if (fileV == null) {
                return null;
            }
            java.nio.file.Path pathResolve = fileV.getAbsoluteFile().toPath().resolve(file.toPath());
            v60.AbstractC1745f abstractC1745fP = n0Var.P();
            if (abstractC1745fP == null) {
                abstractC1745fP = f;
            }
            if (java.nio.file.Files.exists(pathResolve, new java.nio.file.LinkOption[0]) && (!abstractC1745fP.j0() || abstractC1745fP.c(pathResolve.toFile()))) {
                return pathResolve.toFile();
            }
            return null;
        } catch (java.nio.file.InvalidPathException unused) {
            d.i(java.text.MessageFormat.format(P50.a.d().Q5, file));
            return null;
        }
    }

    public v60.AbstractC1745f.a r(java.io.File file) {
        boolean zY = y(file);
        boolean z = !zY && file.isFile();
        boolean z2 = zY || z;
        return new v60.AbstractC1745f.a(this, file, z2, zY, z2 && !zY && c(file), false, z, 0L, z2 ? E(file) : java.time.Instant.EPOCH, -1L);
    }

    public java.io.File t() {
        if (this.c == null) {
            this.c = new v60.AbstractC1745f.C0179f<>(m());
        }
        return this.c.a;
    }

    public final java.io.File u(e60.n0 n0Var) {
        java.lang.String strG = n0Var.z().G(e60.C0802s.a, null, e60.C0802s.x);
        if (strG != null) {
            return new java.io.File(strG);
        }
        java.io.File fileB = n0Var.B();
        if (fileB == null) {
            return null;
        }
        return new java.io.File(fileB, e60.C0805v.y0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r3.equals("post-receive") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r3.equals("push-to-checkout") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r3.equals("pre-receive") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        if (r3.equals("post-update") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        if (r3.equals(e60.C0802s.o0) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        return r2.B();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.io.File v(e60.n0 n0Var, @A50.a java.lang.String str) {
        if (n0Var.W0()) {
            return n0Var.B();
        }
        switch (str.hashCode()) {
            case -838846263:
                break;
            case -685435242:
                break;
            case -287722055:
                break;
            case 1179305509:
                break;
            case 1543065270:
                break;
            default:
                return n0Var.I0();
        }
    }

    public v60.K w(e60.n0 n0Var, java.lang.String str, java.lang.String[] strArr, java.io.PrintStream printStream, java.io.PrintStream printStream2, java.lang.String str2) throws C50.p {
        java.io.File fileQ = q(n0Var, str);
        if (fileQ == null || str == null) {
            return new v60.K(v60.K.a.NOT_PRESENT);
        }
        java.io.File fileV = v(n0Var, str);
        if (fileV == null) {
            return new v60.K(v60.K.a.NOT_PRESENT);
        }
        java.lang.ProcessBuilder processBuilderU = U(g0(fileQ.getAbsolutePath()), strArr);
        processBuilderU.directory(fileV.getAbsoluteFile());
        java.util.Map<java.lang.String, java.lang.String> mapEnvironment = processBuilderU.environment();
        mapEnvironment.put(e60.C0805v.b0, n0Var.B().getAbsolutePath());
        if (!n0Var.W0()) {
            mapEnvironment.put(e60.C0805v.c0, n0Var.I0().getAbsolutePath());
        }
        try {
            return new v60.K(W(processBuilderU, printStream, printStream2, str2), v60.K.a.OK);
        } catch (java.io.IOException e2) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().T3, str), e2);
        } catch (java.lang.InterruptedException e3) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().i4, str), e3);
        }
    }

    public abstract boolean x();

    public boolean y(java.io.File file) {
        return v60.C1758t.o(file);
    }

    public boolean z(java.io.File file) {
        return v60.C1758t.p(file);
    }

    public AbstractC1745f(v60.AbstractC1745f abstractC1745f) {
        this.b = abstractC1745f.b;
        this.c = abstractC1745f.c;
    }

    /* renamed from: v60.f$a */
    public static class a {
        public final boolean a;
        public final boolean b;
        public final boolean c;
        public final long d;
        public final java.time.Instant e;
        public final boolean f;
        public final java.io.File g;
        public final boolean h;
        public long i;
        public final v60.AbstractC1745f j;

        public a(v60.AbstractC1745f abstractC1745f, java.io.File file, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j, java.time.Instant instant, long j2) {
            this.j = abstractC1745f;
            this.g = file;
            this.h = z;
            this.a = z2;
            this.f = z3;
            this.b = z4;
            this.c = z5;
            this.d = j;
            this.e = instant;
            this.i = j2;
        }

        public boolean a() {
            return this.h;
        }

        public long b() {
            return this.d;
        }

        public java.io.File c() {
            return this.g;
        }

        public java.time.Instant d() {
            return this.e;
        }

        @java.lang.Deprecated
        public long e() {
            return this.e.toEpochMilli();
        }

        public long f() {
            long j = this.i;
            if (j != -1) {
                return j;
            }
            long length = this.g.length();
            this.i = length;
            return length;
        }

        public java.lang.String g() {
            return this.g.getName();
        }

        public boolean h() {
            return this.a;
        }

        public boolean i() {
            return this.f;
        }

        public boolean j() {
            return this.c;
        }

        public boolean k() {
            return this.b;
        }

        public a(java.io.File file, v60.AbstractC1745f abstractC1745f) {
            this(abstractC1745f, file, false, false, false, false, false, 0L, java.time.Instant.EPOCH, 0L);
        }
    }
}
