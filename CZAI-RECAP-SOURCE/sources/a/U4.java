package a;

import androidx.media3.common.Format;
import androidx.media3.datasource.cache.CacheSpan;
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor;
import androidx.media3.exoplayer.trackselection.BaseTrackSelection;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.extractor.metadata.mp4.SlowMotionData;
import com.recapai.app.ui.theme.CrownDrawing;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U4 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1205a;

    public /* synthetic */ U4(int i) {
        this.f1205a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1205a) {
            case 0:
                XZ xz = (XZ) obj2;
                SZ szH = ((XZ) obj).h();
                C1043e00 c1043e00 = C0809b00.n;
                Object objValueOf = szH.f1114a.get(c1043e00);
                if (objValueOf == null) {
                    objValueOf = Float.valueOf(CrownDrawing.CENTER_Y_DP);
                }
                float fFloatValue = ((Number) objValueOf).floatValue();
                Object objValueOf2 = xz.h().f1114a.get(c1043e00);
                if (objValueOf2 == null) {
                    objValueOf2 = Float.valueOf(CrownDrawing.CENTER_Y_DP);
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf2).floatValue())).intValue();
            case 1:
                return BaseTrackSelection.lambda$new$0((Format) obj, (Format) obj2);
            case 2:
                return AbstractC0155Dy.x(((C0466Py) obj).b, ((C0466Py) obj2).b);
            case 3:
                return DefaultTrackSelector.lambda$static$0((Integer) obj, (Integer) obj2);
            case 4:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                int i = 0;
                while (true) {
                    if (i >= bArr.length) {
                        return 0;
                    }
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                    i++;
                }
                break;
            case 5:
                TO to = (TO) obj;
                TO to2 = (TO) obj2;
                return (((Number) to.b).intValue() - ((Number) to.f1166a).intValue()) - (((Number) to2.b).intValue() - ((Number) to2.f1166a).intValue());
            case 6:
                androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) obj;
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) obj2;
                float f = aVar.B.o.C;
                float f2 = aVar2.B.o.C;
                return f == f2 ? AbstractC0155Dy.x(aVar.r(), aVar2.r()) : Float.compare(f, f2);
            case 7:
                return LeastRecentlyUsedCacheEvictor.compare((CacheSpan) obj, (CacheSpan) obj2);
            default:
                return SlowMotionData.Segment.lambda$static$0((SlowMotionData.Segment) obj, (SlowMotionData.Segment) obj2);
        }
    }
}
