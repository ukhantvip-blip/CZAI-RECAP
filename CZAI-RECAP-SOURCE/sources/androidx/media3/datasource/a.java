package androidx.media3.datasource;

import a.InterfaceC2168sR;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements InterfaceC2168sR {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2950a;

    public /* synthetic */ a(int i) {
        this.f2950a = i;
    }

    @Override // a.InterfaceC2168sR
    public final boolean apply(Object obj) {
        switch (this.f2950a) {
            case 0:
                return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$entrySet$1((Map.Entry) obj);
            default:
                return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$keySet$0((String) obj);
        }
    }
}
