package a;

import android.R;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: a.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2213t2 implements InterfaceC1209g50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2532a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public static void a(int i, Menu menu) {
        int i2;
        int iC = J7.C(i);
        int iC2 = J7.C(i);
        if (iC2 == 0) {
            i2 = R.string.copy;
        } else if (iC2 == 1) {
            i2 = R.string.paste;
        } else if (iC2 == 2) {
            i2 = R.string.cut;
        } else {
            if (iC2 != 3) {
                throw new C2033qg();
            }
            i2 = R.string.selectAll;
        }
        menu.add(0, iC, J7.C(i), i2).setShowAsAction(1);
    }

    public static void b(Menu menu, int i, InterfaceC0695Yt interfaceC0695Yt) {
        if (interfaceC0695Yt != null && menu.findItem(J7.C(i)) == null) {
            a(i, menu);
        } else {
            if (interfaceC0695Yt != null || menu.findItem(J7.C(i)) == null) {
                return;
            }
            menu.removeItem(J7.C(i));
        }
    }

    public boolean c(ActionMode actionMode, MenuItem menuItem) {
        AbstractC0155Dy.r(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            InterfaceC0695Yt interfaceC0695Yt = (InterfaceC0695Yt) this.c;
            if (interfaceC0695Yt != null) {
                interfaceC0695Yt.invoke();
            }
        } else if (itemId == 1) {
            InterfaceC0695Yt interfaceC0695Yt2 = (InterfaceC0695Yt) this.d;
            if (interfaceC0695Yt2 != null) {
                interfaceC0695Yt2.invoke();
            }
        } else if (itemId == 2) {
            InterfaceC0695Yt interfaceC0695Yt3 = (InterfaceC0695Yt) this.e;
            if (interfaceC0695Yt3 != null) {
                interfaceC0695Yt3.invoke();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            InterfaceC0695Yt interfaceC0695Yt4 = (InterfaceC0695Yt) this.f;
            if (interfaceC0695Yt4 != null) {
                interfaceC0695Yt4.invoke();
            }
        }
        if (actionMode != null) {
            actionMode.finish();
        }
        return true;
    }

    @Override // a.InterfaceC1209g50
    public synchronized void d(ByteBuffer byteBuffer, byte[] bArr) {
        if (byteBuffer.remaining() != ((C2369v2) this.f).e()) {
            throw new InvalidAlgorithmParameterException("Invalid header length");
        }
        if (byteBuffer.get() != ((C2369v2) this.f).e()) {
            throw new GeneralSecurityException("Invalid ciphertext");
        }
        this.e = new byte[7];
        byte[] bArr2 = new byte[((C2369v2) this.f).f2645a];
        byteBuffer.get(bArr2);
        byteBuffer.get((byte[]) this.e);
        C2369v2 c2369v2 = (C2369v2) this.f;
        int i = c2369v2.f2645a + 32;
        byte[] bArrR = AbstractC1768nG.r(c2369v2.h, bArr2, c2369v2.g, bArr, i);
        C2369v2 c2369v3 = (C2369v2) this.f;
        c2369v3.getClass();
        this.f2532a = new SecretKeySpec(bArrR, 0, c2369v3.f2645a, "AES");
        C2369v2 c2369v4 = (C2369v2) this.f;
        c2369v4.getClass();
        this.b = new SecretKeySpec(bArrR, c2369v4.f2645a, 32, c2369v4.b);
        this.c = (Cipher) C2042qp.b.f2414a.a("AES/CTR/NoPadding");
        C2369v2 c2369v5 = (C2369v2) this.f;
        c2369v5.getClass();
        this.d = (Mac) C2042qp.c.f2414a.a(c2369v5.b);
    }

    public void e(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu".toString());
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode".toString());
        }
        if (((InterfaceC0695Yt) this.c) != null) {
            a(1, menu);
        }
        if (((InterfaceC0695Yt) this.d) != null) {
            a(2, menu);
        }
        if (((InterfaceC0695Yt) this.e) != null) {
            a(3, menu);
        }
        if (((InterfaceC0695Yt) this.f) != null) {
            a(4, menu);
        }
    }

    @Override // a.InterfaceC1209g50
    public synchronized void h(ByteBuffer byteBuffer, int i, boolean z, ByteBuffer byteBuffer2) {
        int iPosition = byteBuffer.position();
        byte[] bArrI = C2369v2.i((C2369v2) this.f, (byte[]) this.e, i, z);
        int iRemaining = byteBuffer.remaining();
        int i2 = ((C2369v2) this.f).c;
        if (iRemaining < i2) {
            throw new GeneralSecurityException("Ciphertext too short");
        }
        int i3 = (iRemaining - i2) + iPosition;
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.limit(i3);
        ByteBuffer byteBufferDuplicate2 = byteBuffer.duplicate();
        byteBufferDuplicate2.position(i3);
        ((Mac) this.d).init((SecretKeySpec) this.b);
        ((Mac) this.d).update(bArrI);
        ((Mac) this.d).update(byteBufferDuplicate);
        byte[] bArrCopyOf = Arrays.copyOf(((Mac) this.d).doFinal(), ((C2369v2) this.f).c);
        byte[] bArr = new byte[((C2369v2) this.f).c];
        byteBufferDuplicate2.get(bArr);
        if (!MessageDigest.isEqual(bArr, bArrCopyOf)) {
            throw new GeneralSecurityException("Tag mismatch");
        }
        byteBuffer.limit(i3);
        ((Cipher) this.c).init(1, (SecretKeySpec) this.f2532a, new IvParameterSpec(bArrI));
        ((Cipher) this.c).doFinal(byteBuffer, byteBuffer2);
    }
}
