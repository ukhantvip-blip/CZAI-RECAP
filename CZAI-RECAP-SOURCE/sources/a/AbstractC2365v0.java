package a;

import java.util.Random;

/* JADX INFO: renamed from: a.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2365v0 extends HT {
    @Override // a.HT
    public final int a(int i) {
        return ((-i) >> 31) & (c().nextInt() >>> (32 - i));
    }

    @Override // a.HT
    public final float b() {
        return c().nextFloat();
    }

    public abstract Random c();
}
