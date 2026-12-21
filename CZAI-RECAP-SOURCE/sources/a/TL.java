package a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class TL implements Handler.Callback, ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1164a;
    public final Handler b;
    public final HashMap c = new HashMap();
    public HashSet d = new HashSet();

    public TL(Context context) {
        this.f1164a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(SL sl) {
        boolean z;
        ArrayDeque arrayDeque;
        boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = sl.f1102a;
        if (zIsLoggable) {
            Objects.toString(componentName);
            sl.d.size();
        }
        if (sl.d.isEmpty()) {
            return;
        }
        if (sl.b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f1164a;
            boolean zBindService = context.bindService(component, this, 33);
            sl.b = zBindService;
            if (zBindService) {
                sl.e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = sl.b;
        }
        if (!z || sl.c == null) {
            b(sl);
            return;
        }
        while (true) {
            arrayDeque = sl.d;
            QL ql = (QL) arrayDeque.peek();
            if (ql == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    ql.toString();
                }
                ql.a(sl.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Objects.toString(componentName);
                }
            } catch (RemoteException e) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(sl);
    }

    public final void b(SL sl) {
        Handler handler = this.b;
        ComponentName componentName = sl.f1102a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = sl.e;
        int i2 = i + 1;
        sl.e = i2;
        if (i2 <= 6) {
            Log.isLoggable("NotifManCompat", 3);
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << i) * 1000);
            return;
        }
        StringBuilder sb = new StringBuilder("Giving up on delivering ");
        ArrayDeque arrayDeque = sl.d;
        sb.append(arrayDeque.size());
        sb.append(" tasks to ");
        sb.append(componentName);
        sb.append(" after ");
        sb.append(sl.e);
        sb.append(" retries");
        Log.w("NotifManCompat", sb.toString());
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        InterfaceC1193fw interfaceC1193fw = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return false;
                    }
                    SL sl = (SL) this.c.get((ComponentName) message.obj);
                    if (sl != null) {
                        a(sl);
                    }
                    return true;
                }
                SL sl2 = (SL) this.c.get((ComponentName) message.obj);
                if (sl2 != null) {
                    if (sl2.b) {
                        this.f1164a.unbindService(this);
                        sl2.b = false;
                    }
                    sl2.c = null;
                }
                return true;
            }
            RL rl = (RL) message.obj;
            ComponentName componentName = rl.f1043a;
            IBinder iBinder = rl.b;
            SL sl3 = (SL) this.c.get(componentName);
            if (sl3 != null) {
                int i2 = AbstractBinderC1115ew.e;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC1193fw.c);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1193fw)) {
                        C1037dw c1037dw = new C1037dw();
                        c1037dw.e = iBinder;
                        interfaceC1193fw = c1037dw;
                    } else {
                        interfaceC1193fw = (InterfaceC1193fw) iInterfaceQueryLocalInterface;
                    }
                }
                sl3.c = interfaceC1193fw;
                sl3.e = 0;
                a(sl3);
            }
            return true;
        }
        QL ql = (QL) message.obj;
        String string = Settings.Secure.getString(this.f1164a.getContentResolver(), "enabled_notification_listeners");
        synchronized (UL.c) {
            if (string != null) {
                try {
                    if (!string.equals(UL.d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet2.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        UL.e = hashSet2;
                        UL.d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hashSet = UL.e;
        }
        if (!hashSet.equals(this.d)) {
            this.d = hashSet;
            List<ResolveInfo> listQueryIntentServices = this.f1164a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet3 = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName2 + ", not adding listener record.");
                    } else {
                        hashSet3.add(componentName2);
                    }
                }
            }
            for (ComponentName componentName3 : hashSet3) {
                if (!this.c.containsKey(componentName3)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName3);
                    }
                    this.c.put(componentName3, new SL(componentName3));
                }
            }
            Iterator it = this.c.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet3.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(entry.getKey());
                    }
                    SL sl4 = (SL) entry.getValue();
                    if (sl4.b) {
                        this.f1164a.unbindService(this);
                        sl4.b = false;
                    }
                    sl4.c = null;
                    it.remove();
                }
            }
        }
        for (SL sl5 : this.c.values()) {
            sl5.d.add(ql);
            a(sl5);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.b.obtainMessage(1, new RL(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.b.obtainMessage(2, componentName).sendToTarget();
    }
}
