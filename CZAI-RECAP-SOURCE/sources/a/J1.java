package a;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class J1 extends D1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f586a;
    public final /* synthetic */ K1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ AbstractC2523x1 d;

    public /* synthetic */ J1(K1 k1, String str, AbstractC2523x1 abstractC2523x1, int i) {
        this.f586a = i;
        this.b = k1;
        this.c = str;
        this.d = abstractC2523x1;
    }

    @Override // a.D1
    public final void a(Object obj) throws Exception {
        switch (this.f586a) {
            case 0:
                K1 k1 = this.b;
                LinkedHashMap linkedHashMap = k1.b;
                String str = this.c;
                Object obj2 = linkedHashMap.get(str);
                AbstractC2523x1 abstractC2523x1 = this.d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC2523x1 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue = ((Number) obj2).intValue();
                ArrayList arrayList = k1.d;
                arrayList.add(str);
                try {
                    k1.b(iIntValue, abstractC2523x1, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                K1 k2 = this.b;
                LinkedHashMap linkedHashMap2 = k2.b;
                String str2 = this.c;
                Object obj3 = linkedHashMap2.get(str2);
                AbstractC2523x1 abstractC2523x2 = this.d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC2523x2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue2 = ((Number) obj3).intValue();
                ArrayList arrayList2 = k2.d;
                arrayList2.add(str2);
                try {
                    k2.b(iIntValue2, abstractC2523x2, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str2);
                    throw e2;
                }
        }
    }

    @Override // a.D1
    public final void b() {
        switch (this.f586a) {
            case 0:
                this.b.d(this.c);
                break;
            default:
                this.b.d(this.c);
                break;
        }
    }
}
