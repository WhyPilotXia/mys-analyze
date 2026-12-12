package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j0 extends Y20.v {
    public static final int e = 4;
    public final java.nio.ByteBuffer d;

    public static class b implements java.util.Comparator<java.io.File>, java.io.Serializable {
        public static final long a = 20200123;

        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(java.io.File file, java.io.File file2) {
            java.lang.String strB = Y20.o.b(file.getPath());
            java.lang.String strB2 = Y20.o.b(file2.getPath());
            if (!strB.startsWith(C20.f.o)) {
                return -1;
            }
            if (strB2.startsWith(C20.f.o)) {
                return java.lang.Integer.valueOf(java.lang.Integer.parseInt(strB.substring(1))).compareTo(java.lang.Integer.valueOf(java.lang.Integer.parseInt(strB2.substring(1))));
            }
            return 1;
        }
    }

    public j0(java.util.List<java.nio.channels.SeekableByteChannel> list) throws java.io.IOException {
        super(list);
        this.d = java.nio.ByteBuffer.allocate(4);
        d(list);
    }

    public static java.nio.channels.SeekableByteChannel a(java.io.File... fileArr) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Objects.requireNonNull(fileArr, "files must not be null");
        for (java.io.File file : fileArr) {
            arrayList.add(java.nio.file.Files.newByteChannel(file.toPath(), java.nio.file.StandardOpenOption.READ));
        }
        return arrayList.size() == 1 ? (java.nio.channels.SeekableByteChannel) arrayList.get(0) : new org.apache.commons.compress.archivers.zip.j0(arrayList);
    }

    public static java.nio.channels.SeekableByteChannel e(java.io.File file) throws java.io.IOException {
        if (!Y20.o.b(file.getCanonicalPath()).equalsIgnoreCase(t20.C1582g.o)) {
            throw new java.lang.IllegalArgumentException("The extension of last zip split segment should be .zip");
        }
        java.io.File parentFile = file.getParentFile();
        java.lang.String strA = Y20.o.a(file.getCanonicalPath());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.regex.Pattern patternCompile = java.util.regex.Pattern.compile(java.util.regex.Pattern.quote(strA) + ".[zZ][0-9]+");
        java.io.File[] fileArrListFiles = parentFile.listFiles();
        if (fileArrListFiles != null) {
            for (java.io.File file2 : fileArrListFiles) {
                if (patternCompile.matcher(file2.getName()).matches()) {
                    arrayList.add(file2);
                }
            }
        }
        arrayList.sort(new org.apache.commons.compress.archivers.zip.j0.b());
        return f(file, arrayList);
    }

    public static java.nio.channels.SeekableByteChannel f(java.io.File file, java.lang.Iterable<java.io.File> iterable) throws java.io.IOException {
        java.util.Objects.requireNonNull(iterable, "files");
        java.util.Objects.requireNonNull(file, "lastSegmentFile");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<java.io.File> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add(file);
        return a((java.io.File[]) arrayList.toArray(new java.io.File[0]));
    }

    public static java.nio.channels.SeekableByteChannel g(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.Iterable<java.nio.channels.SeekableByteChannel> iterable) throws java.io.IOException {
        java.util.Objects.requireNonNull(iterable, "channels");
        java.util.Objects.requireNonNull(seekableByteChannel, "lastSegmentChannel");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<java.nio.channels.SeekableByteChannel> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add(seekableByteChannel);
        return j((java.nio.channels.SeekableByteChannel[]) arrayList.toArray(new java.nio.channels.SeekableByteChannel[0]));
    }

    public static java.nio.channels.SeekableByteChannel j(java.nio.channels.SeekableByteChannel... seekableByteChannelArr) throws java.io.IOException {
        java.util.Objects.requireNonNull(seekableByteChannelArr, "channels must not be null");
        return seekableByteChannelArr.length == 1 ? seekableByteChannelArr[0] : new org.apache.commons.compress.archivers.zip.j0(java.util.Arrays.asList(seekableByteChannelArr));
    }

    public final void d(java.util.List<java.nio.channels.SeekableByteChannel> list) throws java.io.IOException {
        java.nio.channels.SeekableByteChannel seekableByteChannel = list.get(0);
        seekableByteChannel.position(0L);
        this.d.rewind();
        seekableByteChannel.read(this.d);
        if (new org.apache.commons.compress.archivers.zip.f0(this.d.array()).equals(org.apache.commons.compress.archivers.zip.f0.e)) {
            seekableByteChannel.position(0L);
        } else {
            seekableByteChannel.position(0L);
            throw new java.io.IOException("The first zip split segment does not begin with split zip file signature");
        }
    }
}
