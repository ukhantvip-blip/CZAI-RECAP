package a;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.cy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0962cy extends AbstractC0621Vx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1687a;
    public final int b;
    public boolean c;
    public int d;

    public C0962cy(int i, int i2, int i3) {
        this.f1687a = i3;
        this.b = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.c = z;
        this.d = z ? i : i2;
    }

    @Override // a.AbstractC0621Vx
    public final int a() {
        int i = this.d;
        if (i != this.b) {
            this.d = this.f1687a + i;
        } else {
            if (!this.c) {
                throw new NoSuchElementException();
            }
            this.c = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }
}
