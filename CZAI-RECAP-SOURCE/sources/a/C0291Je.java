package a;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: a.Je, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0291Je extends IOException {
    public /* synthetic */ C0291Je(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public C0291Je(File file, File file2, String str) {
        AbstractC0155Dy.u(file, "file");
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": ".concat(str));
        }
        String string = sb.toString();
        AbstractC0155Dy.t(string, "toString(...)");
        super(string);
    }

    public C0291Je(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
    }
}
