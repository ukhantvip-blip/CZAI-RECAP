package a;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: a.pL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1929pL extends FL {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2334a;
    public Object b;

    public /* synthetic */ C1929pL(int i) {
        this.f2334a = i;
    }

    @Override // a.FL
    public final void apply(InterfaceC1307hL interfaceC1307hL) {
        switch (this.f2334a) {
            case 0:
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(((OL) interfaceC1307hL).b).setBigContentTitle(this.mBigContentTitle).bigText((CharSequence) this.b);
                if (this.mSummaryTextSet) {
                    bigTextStyleBigText.setSummaryText(this.mSummaryText);
                }
                break;
            case 1:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(((OL) interfaceC1307hL).b).setBigContentTitle(this.mBigContentTitle);
                if (this.mSummaryTextSet) {
                    bigContentTitle.setSummaryText(this.mSummaryText);
                }
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine((CharSequence) it.next());
                }
                break;
            default:
                if (Build.VERSION.SDK_INT < 34) {
                    AbstractC1539kL.d(((OL) interfaceC1307hL).b, AbstractC1539kL.b(AbstractC1539kL.a(), (int[]) this.b, null));
                } else {
                    AbstractC1539kL.d(((OL) interfaceC1307hL).b, AbstractC1539kL.b(AbstractC1617lL.a(AbstractC1539kL.a(), null, 0, null, Boolean.FALSE), (int[]) this.b, null));
                }
                break;
        }
    }

    @Override // a.FL
    public void clearCompatExtraKeys(Bundle bundle) {
        switch (this.f2334a) {
            case 0:
                super.clearCompatExtraKeys(bundle);
                bundle.remove("android.bigText");
                break;
            case 1:
                super.clearCompatExtraKeys(bundle);
                bundle.remove("android.textLines");
                break;
            default:
                super.clearCompatExtraKeys(bundle);
                break;
        }
    }

    @Override // a.FL
    public String getClassName() {
        switch (this.f2334a) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            case 1:
                return "androidx.core.app.NotificationCompat$InboxStyle";
            default:
                return super.getClassName();
        }
    }

    @Override // a.FL
    public RemoteViews makeBigContentView(InterfaceC1307hL interfaceC1307hL) {
        switch (this.f2334a) {
            case 2:
                return null;
            default:
                return super.makeBigContentView(interfaceC1307hL);
        }
    }

    @Override // a.FL
    public RemoteViews makeContentView(InterfaceC1307hL interfaceC1307hL) {
        switch (this.f2334a) {
            case 2:
                return null;
            default:
                return super.makeContentView(interfaceC1307hL);
        }
    }

    @Override // a.FL
    public void restoreFromCompatExtras(Bundle bundle) {
        switch (this.f2334a) {
            case 0:
                super.restoreFromCompatExtras(bundle);
                this.b = bundle.getCharSequence("android.bigText");
                break;
            case 1:
                super.restoreFromCompatExtras(bundle);
                ArrayList arrayList = (ArrayList) this.b;
                arrayList.clear();
                if (bundle.containsKey("android.textLines")) {
                    Collections.addAll(arrayList, bundle.getCharSequenceArray("android.textLines"));
                }
                break;
            default:
                super.restoreFromCompatExtras(bundle);
                break;
        }
    }

    public C1929pL() {
        this.f2334a = 1;
        this.b = new ArrayList();
    }
}
