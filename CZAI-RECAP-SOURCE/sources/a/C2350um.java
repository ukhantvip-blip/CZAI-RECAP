package a;

import com.recapai.app.nara.engine.NaraEngine;
import com.recapai.app.util.DiagnosticsLogger;
import java.util.function.Supplier;

/* JADX INFO: renamed from: a.um, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2350um implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2629a;

    public /* synthetic */ C2350um(int i) {
        this.f2629a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f2629a) {
            case 0:
                return DiagnosticsLogger.timeFormat$lambda$0();
            case 1:
                return NaraEngine.Session.synthesizePiece$lambda$3();
            case 2:
                return NaraEngine.Session.synthesizePiece$lambda$4();
            default:
                return NaraEngine.Session.synthesizePiece$lambda$5();
        }
    }
}
