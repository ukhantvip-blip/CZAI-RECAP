package a;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;

/* JADX INFO: renamed from: a.Ze, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0706Ze {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0706Ze f1511a = new C0706Ze();

    public final float[] a(ColorMatrixColorFilter colorMatrixColorFilter) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrixColorFilter.getColorMatrix(colorMatrix);
        return colorMatrix.getArray();
    }
}
