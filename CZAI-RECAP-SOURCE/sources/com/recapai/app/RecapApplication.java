package com.recapai.app;

import a.AbstractC0129Cy;
import a.AbstractC0155Dy;
import a.AbstractC0368Me;
import a.AbstractC0523Sd;
import a.AbstractC0673Xx;
import a.AbstractC1060e9;
import a.AbstractC1421ir;
import a.AbstractC1753n50;
import a.AbstractC2298u50;
import a.AbstractC2366v00;
import a.C0520Sa;
import a.C0953cp;
import a.C1758n8;
import a.C2033qg;
import a.EB;
import a.EG;
import a.FJ;
import a.IU;
import a.W0;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.C;
import androidx.media3.exoplayer.ExoPlayer;
import com.recapai.app.RecapApplication;
import com.recapai.app.data.ScreenshotCleanup;
import com.recapai.app.data.StorageScannerKt;
import com.recapai.app.data.media.KeptAudioKt;
import com.recapai.app.data.media.KeptAudioSweep;
import com.recapai.app.di.AppContainer;
import com.recapai.app.nara.NaraMemoryPressure;
import com.recapai.app.util.CrashCapture;
import com.recapai.app.util.DiagnosticsLogger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class RecapApplication extends Application {
    public static final int $stable = 8;
    private volatile int startedActivities;
    private final EB container$delegate = AbstractC0673Xx.L(new C1758n8(this, 8));
    private final AtomicLong watchdogLastResponse = new AtomicLong(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppContainer container_delegate$lambda$0(RecapApplication recapApplication) {
        return new AppContainer(recapApplication);
    }

    private final void installMainThreadWatchdog() {
        try {
            Handler handler = new Handler(Looper.getMainLooper());
            this.watchdogLastResponse.set(SystemClock.uptimeMillis());
            Thread thread = new Thread(new EG(handler, new Runnable() { // from class: com.recapai.app.RecapApplication$installMainThreadWatchdog$ping$1
                @Override // java.lang.Runnable
                public void run() {
                    this.this$0.watchdogLastResponse.set(SystemClock.uptimeMillis());
                }
            }, this, new IU(), 1), "MainThreadWatchdog");
            thread.setDaemon(true);
            thread.start();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installMainThreadWatchdog$lambda$15(Handler handler, RecapApplication$installMainThreadWatchdog$ping$1 recapApplication$installMainThreadWatchdog$ping$1, RecapApplication recapApplication, IU iu) {
        while (true) {
            try {
                Thread.sleep(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                handler.post(recapApplication$installMainThreadWatchdog$ping$1);
                Thread.sleep(300L);
                if (recapApplication.startedActivities == 0) {
                    recapApplication.watchdogLastResponse.set(SystemClock.uptimeMillis());
                } else {
                    long jUptimeMillis = SystemClock.uptimeMillis() - recapApplication.watchdogLastResponse.get();
                    if (jUptimeMillis > 8000 && !iu.f563a) {
                        iu.f563a = true;
                        try {
                            Thread thread = Looper.getMainLooper().getThread();
                            AbstractC0155Dy.t(thread, "getThread(...)");
                            StackTraceElement[] stackTrace = thread.getStackTrace();
                            AbstractC0155Dy.t(stackTrace, "getStackTrace(...)");
                            String strR1 = AbstractC1753n50.r1(6000, AbstractC0368Me.P0(AbstractC1060e9.T0(stackTrace, 40), "\n", null, null, new FJ(10), 30));
                            DiagnosticsLogger.INSTANCE.log("WATCHDOG", "main thread stuck " + jUptimeMillis + "ms, stack:\n" + strR1);
                        } catch (Throwable unused) {
                        }
                    } else if (jUptimeMillis <= 8000) {
                        iu.f563a = false;
                    }
                }
            } catch (Throwable unused2) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence installMainThreadWatchdog$lambda$15$lambda$14(StackTraceElement stackTraceElement) {
        return "    at " + stackTraceElement;
    }

    private final void installUncaughtExceptionCapture() {
        CrashCapture.INSTANCE.install();
    }

    private final void logPreviousExitReason() {
        String str;
        try {
            if (Build.VERSION.SDK_INT < 30) {
                return;
            }
            Object systemService = getSystemService("activity");
            byte[] bArr = null;
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null) {
                return;
            }
            List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(getPackageName(), 0, 5);
            AbstractC0155Dy.t(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
            ApplicationExitInfo applicationExitInfoE = W0.e(AbstractC0368Me.K0(historicalProcessExitReasons));
            if (applicationExitInfoE == null) {
                return;
            }
            int reason = applicationExitInfoE.getReason();
            if (reason != 13) {
                switch (reason) {
                    case 0:
                        str = "REASON_UNKNOWN";
                        break;
                    case 1:
                        str = "REASON_EXIT_SELF";
                        break;
                    case 2:
                        str = "REASON_SIGNALED";
                        break;
                    case 3:
                        str = "REASON_LOW_MEMORY";
                        break;
                    case 4:
                        str = "REASON_CRASH";
                        break;
                    case 5:
                        str = "REASON_CRASH_NATIVE";
                        break;
                    case 6:
                        str = "REASON_ANR";
                        break;
                    case 7:
                        str = "REASON_INITIALIZATION_FAILURE";
                        break;
                    case 8:
                        str = "REASON_PERMISSION_CHANGE";
                        break;
                    case 9:
                        str = "REASON_EXCESSIVE_RESOURCE_USAGE";
                        break;
                    default:
                        str = "REASON_(" + applicationExitInfoE.getReason() + ")";
                        break;
                }
            } else {
                str = "REASON_OTHER";
            }
            String description = applicationExitInfoE.getDescription();
            String strW0 = description != null ? AbstractC2298u50.w0(AbstractC1753n50.r1(500, description), '\n', ' ') : "-";
            DiagnosticsLogger.INSTANCE.log("EXIT", "prev reason=" + str + " ts=" + applicationExitInfoE.getTimestamp() + " desc=" + strW0);
            if (applicationExitInfoE.getReason() == 4 || applicationExitInfoE.getReason() == 5) {
                InputStream traceInputStream = applicationExitInfoE.getTraceInputStream();
                if (traceInputStream != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr2 = new byte[8192];
                        int i = 0;
                        while (true) {
                            int i2 = traceInputStream.read(bArr2);
                            if (i2 == -1 || i >= 65536) {
                                break;
                            }
                            int iMin = Math.min(i2, C.DEFAULT_BUFFER_SEGMENT_SIZE - i);
                            byteArrayOutputStream.write(bArr2, 0, iMin);
                            i += iMin;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        AbstractC0129Cy.m(traceInputStream, null);
                        bArr = byteArray;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC0129Cy.m(traceInputStream, th);
                            throw th2;
                        }
                    }
                }
                if (bArr != null) {
                    if (!(bArr.length == 0)) {
                        File file = new File(new File(getFilesDir(), "diagnostics"), "tombstone-" + applicationExitInfoE.getTimestamp() + ".bin");
                        File parentFile = file.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        AbstractC1421ir.g0(file, bArr);
                        String str2 = (String) AbstractC2366v00.d0(AbstractC1753n50.V0(new String(bArr, 0, Math.min(bArr.length, 2000), AbstractC0523Sd.f1121a)));
                        if (str2 == null) {
                            str2 = "";
                        }
                        String strR1 = AbstractC1753n50.r1(300, str2);
                        DiagnosticsLogger.INSTANCE.log("EXIT-TRACE", "tombstone saved: " + file.getName() + " bytes=" + bArr.length + " head=" + strR1);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(RecapApplication recapApplication) {
        try {
            recapApplication.logPreviousExitReason();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    public static final void onCreate$lambda$12(RecapApplication recapApplication) {
        boolean z;
        String str;
        try {
            File[] fileArrListFiles = recapApplication.getCacheDir().listFiles(new C0520Sa(1));
            boolean z2 = false;
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int length = fileArrListFiles.length;
            long j = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                File file = fileArrListFiles[i];
                String name = file.getName();
                AbstractC0155Dy.t(name, "getName(...)");
                if (!AbstractC2298u50.r0(name, ".meta", z2)) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - file.lastModified();
                    String name2 = file.getName();
                    AbstractC0155Dy.t(name2, "getName(...)");
                    String strProjectIdFromKeptAudioName = KeptAudioKt.projectIdFromKeptAudioName(name2);
                    if (strProjectIdFromKeptAudioName != null) {
                        String name3 = file.getName();
                        AbstractC0155Dy.t(name3, "getName(...)");
                        if (AbstractC2298u50.r0(name3, ".tmp", z2)) {
                            z = false;
                            str = null;
                        } else {
                            try {
                                try {
                                    RecapApplication$onCreate$11$1 recapApplication$onCreate$11$1 = new RecapApplication$onCreate$11$1(recapApplication, strProjectIdFromKeptAudioName, null);
                                    z = true;
                                    str = (String) AbstractC0129Cy.Q(C0953cp.f1684a, recapApplication$onCreate$11$1);
                                } catch (Throwable unused) {
                                    z = false;
                                    str = null;
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                    } else {
                        z = false;
                        str = null;
                    }
                    String name4 = file.getName();
                    AbstractC0155Dy.t(name4, "getName(...)");
                    KeptAudioSweep keptAudioSweepDecideKeptAudioSweep = KeptAudioKt.decideKeptAudioSweep(name4, jCurrentTimeMillis, str, z);
                    if (AbstractC0155Dy.n(keptAudioSweepDecideKeptAudioSweep, KeptAudioSweep.Keep.INSTANCE)) {
                        i3++;
                        String name5 = file.getName();
                        AbstractC0155Dy.t(name5, "getName(...)");
                        if (AbstractC2298u50.r0(name5, ".m4a", false)) {
                            linkedHashSet.add(file.getName());
                        }
                    } else {
                        if (!(keptAudioSweepDecideKeptAudioSweep instanceof KeptAudioSweep.Delete)) {
                            throw new C2033qg();
                        }
                        try {
                            long length2 = file.length();
                            if (file.delete()) {
                                i2++;
                                j += length2;
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                }
                i++;
                z2 = false;
            }
            for (File file2 : fileArrListFiles) {
                String name6 = file2.getName();
                AbstractC0155Dy.t(name6, "getName(...)");
                if (AbstractC2298u50.r0(name6, ".meta", false)) {
                    String name7 = file2.getName();
                    AbstractC0155Dy.t(name7, "getName(...)");
                    String strSiblingAudioName = KeptAudioKt.siblingAudioName(name7);
                    if (strSiblingAudioName == null || !linkedHashSet.contains(strSiblingAudioName)) {
                        try {
                            long length3 = file2.length();
                            if (file2.delete()) {
                                i2++;
                                j += length3;
                            }
                        } catch (Throwable unused4) {
                        }
                    } else {
                        i3++;
                    }
                }
            }
            if (i2 > 0 || i3 > 0) {
                DiagnosticsLogger.INSTANCE.log("STARTUP", "temp-audio sweep deleted=" + i2 + " bytes=" + j + " kept=" + i3);
            }
            File filesDir = recapApplication.getFilesDir();
            AbstractC0155Dy.t(filesDir, "getFilesDir(...)");
            int iPruneOldTombstones$default = StorageScannerKt.pruneOldTombstones$default(filesDir, 0, 2, null);
            if (iPruneOldTombstones$default > 0) {
                DiagnosticsLogger.INSTANCE.log("STARTUP", "tombstone sweep deleted=" + iPruneOldTombstones$default);
            }
        } catch (Throwable unused5) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$12$lambda$11(File file) {
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        AbstractC0155Dy.t(name, "getName(...)");
        return AbstractC2298u50.z0(name, "recap-audio-", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(RecapApplication recapApplication) {
        try {
            recapApplication.getContainer().getLicenseRepository();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(RecapApplication recapApplication) {
        try {
            recapApplication.getContainer().getJobEventReporter().flushQueueAsync();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(RecapApplication recapApplication) {
        try {
            ScreenshotCleanup.runIfDue$default(ScreenshotCleanup.INSTANCE, recapApplication, 0L, 2, null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$9(RecapApplication recapApplication) {
        try {
            recapApplication.getContainer().getPipelineOrchestrator().reattachAll();
        } catch (Throwable unused) {
        }
    }

    public final AppContainer getContainer() {
        return (AppContainer) this.container$delegate.getValue();
    }

    @Override // android.app.Application
    public void onCreate() {
        DiagnosticsLogger diagnosticsLogger = DiagnosticsLogger.INSTANCE;
        diagnosticsLogger.init(this);
        diagnosticsLogger.log("STARTUP", "app onCreate begin");
        super.onCreate();
        installUncaughtExceptionCapture();
        installMainThreadWatchdog();
        final int i = 0;
        Thread thread = new Thread(new Runnable(this) { // from class: a.QT
            public final /* synthetic */ RecapApplication b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        RecapApplication.onCreate$lambda$1(this.b);
                        break;
                    case 1:
                        RecapApplication.onCreate$lambda$3(this.b);
                        break;
                    case 2:
                        RecapApplication.onCreate$lambda$5(this.b);
                        break;
                    case 3:
                        RecapApplication.onCreate$lambda$7(this.b);
                        break;
                    case 4:
                        RecapApplication.onCreate$lambda$9(this.b);
                        break;
                    default:
                        RecapApplication.onCreate$lambda$12(this.b);
                        break;
                }
            }
        }, "ExitReasonReader");
        thread.setDaemon(true);
        thread.start();
        final int i2 = 1;
        Thread thread2 = new Thread(new Runnable(this) { // from class: a.QT
            public final /* synthetic */ RecapApplication b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        RecapApplication.onCreate$lambda$1(this.b);
                        break;
                    case 1:
                        RecapApplication.onCreate$lambda$3(this.b);
                        break;
                    case 2:
                        RecapApplication.onCreate$lambda$5(this.b);
                        break;
                    case 3:
                        RecapApplication.onCreate$lambda$7(this.b);
                        break;
                    case 4:
                        RecapApplication.onCreate$lambda$9(this.b);
                        break;
                    default:
                        RecapApplication.onCreate$lambda$12(this.b);
                        break;
                }
            }
        }, "LicenseWarmup");
        thread2.setDaemon(true);
        thread2.start();
        final int i3 = 2;
        Thread thread3 = new Thread(new Runnable(this) { // from class: a.QT
            public final /* synthetic */ RecapApplication b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        RecapApplication.onCreate$lambda$1(this.b);
                        break;
                    case 1:
                        RecapApplication.onCreate$lambda$3(this.b);
                        break;
                    case 2:
                        RecapApplication.onCreate$lambda$5(this.b);
                        break;
                    case 3:
                        RecapApplication.onCreate$lambda$7(this.b);
                        break;
                    case 4:
                        RecapApplication.onCreate$lambda$9(this.b);
                        break;
                    default:
                        RecapApplication.onCreate$lambda$12(this.b);
                        break;
                }
            }
        }, "JobEventFlush");
        thread3.setDaemon(true);
        thread3.start();
        final int i4 = 3;
        Thread thread4 = new Thread(new Runnable(this) { // from class: a.QT
            public final /* synthetic */ RecapApplication b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i4) {
                    case 0:
                        RecapApplication.onCreate$lambda$1(this.b);
                        break;
                    case 1:
                        RecapApplication.onCreate$lambda$3(this.b);
                        break;
                    case 2:
                        RecapApplication.onCreate$lambda$5(this.b);
                        break;
                    case 3:
                        RecapApplication.onCreate$lambda$7(this.b);
                        break;
                    case 4:
                        RecapApplication.onCreate$lambda$9(this.b);
                        break;
                    default:
                        RecapApplication.onCreate$lambda$12(this.b);
                        break;
                }
            }
        }, "ScreenshotCleanup");
        thread4.setDaemon(true);
        thread4.start();
        final int i5 = 4;
        Thread thread5 = new Thread(new Runnable(this) { // from class: a.QT
            public final /* synthetic */ RecapApplication b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i5) {
                    case 0:
                        RecapApplication.onCreate$lambda$1(this.b);
                        break;
                    case 1:
                        RecapApplication.onCreate$lambda$3(this.b);
                        break;
                    case 2:
                        RecapApplication.onCreate$lambda$5(this.b);
                        break;
                    case 3:
                        RecapApplication.onCreate$lambda$7(this.b);
                        break;
                    case 4:
                        RecapApplication.onCreate$lambda$9(this.b);
                        break;
                    default:
                        RecapApplication.onCreate$lambda$12(this.b);
                        break;
                }
            }
        }, "PipelineReattach");
        thread5.setDaemon(true);
        thread5.start();
        final int i6 = 5;
        Thread thread6 = new Thread(new Runnable(this) { // from class: a.QT
            public final /* synthetic */ RecapApplication b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i6) {
                    case 0:
                        RecapApplication.onCreate$lambda$1(this.b);
                        break;
                    case 1:
                        RecapApplication.onCreate$lambda$3(this.b);
                        break;
                    case 2:
                        RecapApplication.onCreate$lambda$5(this.b);
                        break;
                    case 3:
                        RecapApplication.onCreate$lambda$7(this.b);
                        break;
                    case 4:
                        RecapApplication.onCreate$lambda$9(this.b);
                        break;
                    default:
                        RecapApplication.onCreate$lambda$12(this.b);
                        break;
                }
            }
        }, "TempAudioSweep");
        thread6.setDaemon(true);
        thread6.start();
        registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.recapai.app.RecapApplication.onCreate.13
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                AbstractC0155Dy.u(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                AbstractC0155Dy.u(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                AbstractC0155Dy.u(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                AbstractC0155Dy.u(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                AbstractC0155Dy.u(activity, "activity");
                AbstractC0155Dy.u(bundle, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                AbstractC0155Dy.u(activity, "activity");
                RecapApplication.this.startedActivities++;
                if (RecapApplication.this.startedActivities == 1) {
                    RecapApplication.this.watchdogLastResponse.set(SystemClock.uptimeMillis());
                    try {
                        RecapApplication.this.getContainer().getJobEventReporter().flushQueueAsync();
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                AbstractC0155Dy.u(activity, "activity");
                if (RecapApplication.this.startedActivities > 0) {
                    RecapApplication.this.startedActivities--;
                }
            }
        });
        diagnosticsLogger.log("APP", "onCreate version=1.5.2");
        diagnosticsLogger.log("STARTUP", "app onCreate end");
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (i == 5 || i == 10 || i == 15) {
            try {
                NaraMemoryPressure.INSTANCE.signal();
                DiagnosticsLogger.INSTANCE.log("APP", "onTrimMemory level=" + i + " — Nara parallel downgrade signalled");
            } catch (Throwable unused) {
            }
        }
    }
}
