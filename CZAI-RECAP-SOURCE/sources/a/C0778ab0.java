package a;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: a.ab0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0778ab0 {
    public static final ThreadLocal d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1562a;
    public final U2 b;
    public volatile int c = 0;

    public C0778ab0(U2 u2, int i) {
        this.b = u2;
        this.f1562a = i;
    }

    public final int a(int i) {
        C0756aH c0756aHC = c();
        int iA = c0756aHC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) c0756aHC.d;
        int i2 = iA + c0756aHC.f470a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final int b() {
        C0756aH c0756aHC = c();
        int iA = c0756aHC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i = iA + c0756aHC.f470a;
        return ((ByteBuffer) c0756aHC.d).getInt(((ByteBuffer) c0756aHC.d).getInt(i) + i);
    }

    public final C0756aH c() {
        ThreadLocal threadLocal = d;
        C0756aH c0756aH = (C0756aH) threadLocal.get();
        if (c0756aH == null) {
            c0756aH = new C0756aH();
            threadLocal.set(c0756aH);
        }
        C0835bH c0835bH = (C0835bH) this.b.f1201a;
        int iA = c0835bH.a(6);
        if (iA != 0) {
            int i = iA + c0835bH.f470a;
            int i2 = (this.f1562a * 4) + ((ByteBuffer) c0835bH.d).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) c0835bH.d).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) c0835bH.d;
            c0756aH.d = byteBuffer;
            if (byteBuffer != null) {
                c0756aH.f470a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                c0756aH.b = i4;
                c0756aH.c = ((ByteBuffer) c0756aH.d).getShort(i4);
            } else {
                c0756aH.f470a = 0;
                c0756aH.b = 0;
                c0756aH.c = 0;
            }
        }
        return c0756aH;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C0756aH c0756aHC = c();
        int iA = c0756aHC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) c0756aHC.d).getInt(iA + c0756aHC.f470a) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i = 0; i < iB; i++) {
            sb.append(Integer.toHexString(a(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
