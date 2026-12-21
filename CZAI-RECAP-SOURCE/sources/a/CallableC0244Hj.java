package a;

import android.net.Uri;
import androidx.media3.datasource.DataSourceBitmapLoader;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: a.Hj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC0244Hj implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f524a;
    public final /* synthetic */ DataSourceBitmapLoader b;
    public final /* synthetic */ Object c;

    public /* synthetic */ CallableC0244Hj(DataSourceBitmapLoader dataSourceBitmapLoader, Object obj, int i) {
        this.f524a = i;
        this.b = dataSourceBitmapLoader;
        this.c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f524a) {
            case 0:
                return this.b.lambda$decodeBitmap$1((byte[]) this.c);
            default:
                return this.b.lambda$loadBitmap$2((Uri) this.c);
        }
    }
}
