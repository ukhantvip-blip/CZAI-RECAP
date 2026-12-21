package com.recapai.app.util;

import a.AbstractC0155Dy;
import a.AbstractC0368Me;
import a.AbstractC1060e9;
import a.AbstractC1421ir;
import a.AbstractC1753n50;
import a.C2350um;
import a.RunnableC2428vm;
import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class DiagnosticsLogger {
    private static final String DIR_NAME = "diagnostics";
    private static final String FILE_NAME = "session.log";
    public static final int VERBOSE_KEEP_BYTES = 6291456;
    public static final long VERBOSE_MAX_BYTES = 8388608;
    private static volatile Context appContext;
    private static volatile boolean writerStarted;
    public static final DiagnosticsLogger INSTANCE = new DiagnosticsLogger();
    private static final long MAX_BYTES = 1048576;
    private static volatile long maxBytes = MAX_BYTES;
    private static final int KEEP_BYTES = 614400;
    private static volatile int keepBytes = KEEP_BYTES;
    private static final Object lock = new Object();
    private static final ConcurrentLinkedQueue<String> pending = new ConcurrentLinkedQueue<>();
    private static final ThreadLocal<SimpleDateFormat> timeFormat = ThreadLocal.withInitial(new C2350um(0));
    public static final int $stable = 8;

    private DiagnosticsLogger() {
    }

    private final void ensureWriterStarted() {
        if (writerStarted) {
            return;
        }
        synchronized (lock) {
            if (writerStarted) {
                return;
            }
            writerStarted = true;
            Thread thread = new Thread(new RunnableC2428vm(), "DiagnosticsWriter");
            thread.setDaemon(true);
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0030 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ensureWriterStarted$lambda$4() {
        /*
        L0:
            java.lang.Object r0 = com.recapai.app.util.DiagnosticsLogger.lock
            monitor-enter(r0)
        L3:
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.String> r1 = com.recapai.app.util.DiagnosticsLogger.pending     // Catch: java.lang.Throwable -> L30
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L16
            java.lang.Object r1 = com.recapai.app.util.DiagnosticsLogger.lock     // Catch: java.lang.Throwable -> L3
            java.lang.String r2 = "null cannot be cast to non-null type java.lang.Object"
            a.AbstractC0155Dy.s(r1, r2)     // Catch: java.lang.Throwable -> L3
            r1.wait()     // Catch: java.lang.Throwable -> L3
            goto L3
        L16:
            monitor-exit(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L1c:
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.String> r0 = com.recapai.app.util.DiagnosticsLogger.pending
            java.lang.Object r0 = r0.poll()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L2c
            com.recapai.app.util.DiagnosticsLogger r0 = com.recapai.app.util.DiagnosticsLogger.INSTANCE
            r0.writeBatch(r1)
            goto L0
        L2c:
            r1.add(r0)
            goto L1c
        L30:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.recapai.app.util.DiagnosticsLogger.ensureWriterStarted$lambda$4():void");
    }

    private final String formatLine(String str, String str2) {
        String str3;
        String str4 = "?";
        try {
            SimpleDateFormat simpleDateFormat = timeFormat.get();
            if (simpleDateFormat != null && (str3 = simpleDateFormat.format(new Date())) != null) {
                str4 = str3;
            }
        } catch (Throwable unused) {
        }
        try {
            return str4 + " " + str + ": " + str2 + "\n";
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static /* synthetic */ File logFile$default(DiagnosticsLogger diagnosticsLogger, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        return diagnosticsLogger.logFile(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleDateFormat timeFormat$lambda$0() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
    }

    private final void truncateOldest(File file) {
        try {
            byte[] bArrD0 = AbstractC1421ir.d0(file);
            if (bArrD0.length <= keepBytes) {
                return;
            }
            int length = bArrD0.length - keepBytes;
            while (length < bArrD0.length && bArrD0[length] != 10) {
                length++;
            }
            if (length < bArrD0.length) {
                length++;
            }
            AbstractC1421ir.g0(file, AbstractC1060e9.A0(bArrD0, length, bArrD0.length));
        } catch (Throwable unused) {
        }
    }

    private final void writeBatch(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        try {
            File fileLogFile$default = logFile$default(this, null, 1, null);
            if (fileLogFile$default == null) {
                return;
            }
            File parentFile = fileLogFile$default.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (fileLogFile$default.exists() && fileLogFile$default.length() > maxBytes) {
                truncateOldest(fileLogFile$default);
            }
            AbstractC1421ir.a0(fileLogFile$default, AbstractC0368Me.P0(list, "", null, null, null, 62));
        } catch (Throwable unused) {
        }
    }

    public final void flush() {
        try {
            Object obj = lock;
            synchronized (obj) {
                AbstractC0155Dy.s(obj, "null cannot be cast to non-null type java.lang.Object");
                obj.notify();
            }
            long jUptimeMillis = SystemClock.uptimeMillis() + ((long) 1000);
            while (SystemClock.uptimeMillis() < jUptimeMillis && !pending.isEmpty()) {
                try {
                    Thread.sleep(25L);
                } catch (Throwable unused) {
                    return;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public final void init(Context context) {
        AbstractC0155Dy.u(context, "context");
        try {
            appContext = context.getApplicationContext();
        } catch (Throwable unused) {
        }
        try {
            setVerboseTranslateLog(false);
            log("STARTUP", verboseTranslateLogStartupLine$app_userRelease(false, 50));
        } catch (Throwable unused2) {
        }
    }

    public final void log(String str, String str2) {
        AbstractC0155Dy.u(str, "tag");
        AbstractC0155Dy.u(str2, "message");
        try {
            String line = formatLine(str, str2);
            if (line == null) {
                return;
            }
            pending.offer(line);
            ensureWriterStarted();
            Object obj = lock;
            synchronized (obj) {
                AbstractC0155Dy.s(obj, "null cannot be cast to non-null type java.lang.Object");
                obj.notify();
            }
        } catch (Throwable unused) {
        }
    }

    public final File logFile(Context context) {
        if (context == null) {
            try {
                context = appContext;
                if (context == null) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return new File(new File(context.getFilesDir(), DIR_NAME), FILE_NAME);
    }

    public final void logThrowable(String str, Throwable th) {
        AbstractC0155Dy.u(str, "tag");
        AbstractC0155Dy.u(th, "t");
        try {
            StringWriter stringWriter = new StringWriter();
            try {
                th.printStackTrace(new PrintWriter(stringWriter));
            } catch (Throwable unused) {
            }
            String string = stringWriter.toString();
            AbstractC0155Dy.t(string, "toString(...)");
            String strR1 = AbstractC1753n50.r1(8000, string);
            String line = formatLine(str, "UNCAUGHT " + th.getClass().getName() + ": " + th.getMessage() + "\n" + strR1);
            if (line == null) {
                return;
            }
            pending.offer(line);
            ArrayList arrayList = new ArrayList();
            while (true) {
                String strPoll = pending.poll();
                if (strPoll == null) {
                    writeBatch(arrayList);
                    return;
                }
                arrayList.add(strPoll);
            }
        } catch (Throwable unused2) {
        }
    }

    public final void setVerboseTranslateLog(boolean z) {
        maxBytes = z ? 8388608L : MAX_BYTES;
        keepBytes = z ? VERBOSE_KEEP_BYTES : KEEP_BYTES;
    }

    public final String verboseTranslateLogStartupLine$app_userRelease(boolean z, int i) {
        return "verboseTranslateLog=" + (z ? "ON" : "OFF") + " build=" + i;
    }
}
