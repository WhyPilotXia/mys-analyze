package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C {
    public e60.M a;
    public boolean b;
    public java.lang.String c;
    public org.eclipse.jgit.transport.G1 d;

    public void a(java.io.Writer writer) throws java.io.IOException {
        java.lang.String strSubstring;
        java.lang.String str;
        if (this.c.startsWith(e60.C0805v.B)) {
            strSubstring = this.c.substring(11);
            str = e60.C0802s.b;
        } else if (this.c.startsWith(e60.C0805v.D)) {
            strSubstring = this.c.substring(10);
            str = e60.C0805v.i;
        } else if (this.c.startsWith(e60.C0805v.C)) {
            strSubstring = this.c.substring(13);
            str = "remote branch";
        } else {
            strSubstring = this.c;
            str = "";
        }
        writer.write(this.a.Q());
        writer.write(9);
        if (this.b) {
            writer.write("not-for-merge");
        }
        writer.write(9);
        writer.write(str);
        writer.write(" '");
        writer.write(strSubstring);
        writer.write("' of ");
        writer.write(this.d.toString());
        writer.write(b60.C0535b.h);
    }
}
