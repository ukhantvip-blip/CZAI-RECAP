package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC1645li;
import a.AbstractC2439vx;
import a.EnumC0684Yi;
import a.InterfaceC0695Yt;
import a.InterfaceC0721Zt;
import a.InterfaceC1567ki;
import a.InterfaceC2348uk;
import a.J7;
import a.LM;
import com.recapai.app.data.local.ProjectDao;
import com.recapai.app.data.local.ProjectEntity;
import com.recapai.app.data.local.RenderDao;
import com.recapai.app.data.local.RenderJobEntity;
import com.recapai.app.data.media.VideoMetadataReaderKt;
import com.recapai.app.domain.model.DurationSource;
import com.recapai.app.domain.model.VideoMetadata;
import com.recapai.app.domain.render.OverlayLimits;
import com.recapai.app.ui.theme.CrownDrawing;
import com.recapai.app.util.DiagnosticsLogger;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class RenderDurationGuard {
    public static final int $stable = 0;
    private final InterfaceC0695Yt getSettingsJson;
    private final InterfaceC0721Zt probe;
    private final ProjectDao projectDao;
    private final RenderDao renderDao;

    public interface Outcome {

        public static final class Blocked implements Outcome {
            public static final int $stable = 0;
            private final String reason;

            public Blocked(String str) {
                AbstractC0155Dy.u(str, "reason");
                this.reason = str;
            }

            public static /* synthetic */ Blocked copy$default(Blocked blocked, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = blocked.reason;
                }
                return blocked.copy(str);
            }

            public final String component1() {
                return this.reason;
            }

            public final Blocked copy(String str) {
                AbstractC0155Dy.u(str, "reason");
                return new Blocked(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Blocked) && AbstractC0155Dy.n(this.reason, ((Blocked) obj).reason);
            }

            public final String getReason() {
                return this.reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return LM.o("Blocked(reason=", this.reason, ")");
            }
        }

        public static final class Ok implements Outcome {
            public static final int $stable = 0;
            public static final Ok INSTANCE = new Ok();

            private Ok() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Ok);
            }

            public int hashCode() {
                return -261785618;
            }

            public String toString() {
                return "Ok";
            }
        }
    }

    /* JADX INFO: renamed from: com.recapai.app.data.RenderDurationGuard$ensureDuration$1, reason: invalid class name */
    @InterfaceC2348uk(c = "com.recapai.app.data.RenderDurationGuard", f = "RenderDurationGuard.kt", l = {64, 78, 86, OverlayLimits.THUMB_PX}, m = "ensureDuration")
    public static final class AnonymousClass1 extends AbstractC1645li {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(InterfaceC1567ki<? super AnonymousClass1> interfaceC1567ki) {
            super(interfaceC1567ki);
        }

        @Override // a.AbstractC1632la
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RenderDurationGuard.this.ensureDuration(null, this);
        }
    }

    /* JADX INFO: renamed from: com.recapai.app.data.RenderDurationGuard$failEarly$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC2348uk(c = "com.recapai.app.data.RenderDurationGuard", f = "RenderDurationGuard.kt", l = {110, 119}, m = "failEarly")
    public static final class C28221 extends AbstractC1645li {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C28221(InterfaceC1567ki<? super C28221> interfaceC1567ki) {
            super(interfaceC1567ki);
        }

        @Override // a.AbstractC1632la
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RenderDurationGuard.this.failEarly(null, this);
        }
    }

    public RenderDurationGuard(ProjectDao projectDao, RenderDao renderDao, InterfaceC0721Zt interfaceC0721Zt, InterfaceC0695Yt interfaceC0695Yt) {
        AbstractC0155Dy.u(projectDao, "projectDao");
        AbstractC0155Dy.u(renderDao, "renderDao");
        AbstractC0155Dy.u(interfaceC0721Zt, "probe");
        AbstractC0155Dy.u(interfaceC0695Yt, "getSettingsJson");
        this.projectDao = projectDao;
        this.renderDao = renderDao;
        this.probe = interfaceC0721Zt;
        this.getSettingsJson = interfaceC0695Yt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0 A[Catch: all -> 0x00e7, TryCatch #1 {all -> 0x00e7, blocks: (B:31:0x007f, B:38:0x0095, B:40:0x00a0, B:43:0x00a9, B:46:0x00b1, B:49:0x00bc, B:51:0x00c2), top: B:62:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a9 A[Catch: all -> 0x00e7, TryCatch #1 {all -> 0x00e7, blocks: (B:31:0x007f, B:38:0x0095, B:40:0x00a0, B:43:0x00a9, B:46:0x00b1, B:49:0x00bc, B:51:0x00c2), top: B:62:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1 A[Catch: all -> 0x00e7, TryCatch #1 {all -> 0x00e7, blocks: (B:31:0x007f, B:38:0x0095, B:40:0x00a0, B:43:0x00a9, B:46:0x00b1, B:49:0x00bc, B:51:0x00c2), top: B:62:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bc A[Catch: all -> 0x00e7, TryCatch #1 {all -> 0x00e7, blocks: (B:31:0x007f, B:38:0x0095, B:40:0x00a0, B:43:0x00a9, B:46:0x00b1, B:49:0x00bc, B:51:0x00c2), top: B:62:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object failEarly(String str, InterfaceC1567ki<? super Outcome.Blocked> interfaceC1567ki) {
        C28221 c28221;
        String str2;
        RenderDurationGuard renderDurationGuard;
        Object job;
        RenderJobEntity renderJobEntity;
        String str3;
        String str4;
        String settingsJson;
        String str5;
        RenderDao renderDao;
        RenderJobEntity renderJobEntity2;
        int completedParts;
        String outputPath;
        String srtPath;
        String str6 = str;
        if (interfaceC1567ki instanceof C28221) {
            c28221 = (C28221) interfaceC1567ki;
            int i = c28221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28221.label = i - Integer.MIN_VALUE;
            } else {
                c28221 = new C28221(interfaceC1567ki);
            }
        } else {
            c28221 = new C28221(interfaceC1567ki);
        }
        Object obj = c28221.result;
        EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
        int i2 = c28221.label;
        if (i2 == 0) {
            AbstractC2439vx.F(obj);
            str2 = VideoMetadataReaderKt.VIDEO_DURATION_UNKNOWN_MESSAGE;
            try {
                RenderDao renderDao2 = this.renderDao;
                c28221.L$0 = this;
                c28221.L$1 = str6;
                c28221.L$2 = VideoMetadataReaderKt.VIDEO_DURATION_UNKNOWN_MESSAGE;
                c28221.label = 1;
                job = renderDao2.getJob(str6, c28221);
                if (job == enumC0684Yi) {
                    return enumC0684Yi;
                }
                renderDurationGuard = this;
                renderJobEntity = (RenderJobEntity) job;
                String str7 = str2;
                str3 = str6;
                str4 = str7;
                if (renderJobEntity != null) {
                    settingsJson = renderJobEntity.getSettingsJson();
                    if (settingsJson == null) {
                        settingsJson = (String) renderDurationGuard.getSettingsJson.invoke();
                    }
                    String str8 = settingsJson;
                    renderDao = renderDurationGuard.renderDao;
                    if (renderJobEntity != null) {
                        completedParts = renderJobEntity.getCompletedParts();
                    } else {
                        completedParts = 0;
                    }
                    int totalParts = renderJobEntity != null ? renderJobEntity.getTotalParts() : 0;
                    if (renderJobEntity != null) {
                        outputPath = renderJobEntity.getOutputPath();
                    } else {
                        outputPath = null;
                    }
                    if (renderJobEntity != null) {
                        srtPath = renderJobEntity.getSrtPath();
                    } else {
                        srtPath = null;
                    }
                    renderJobEntity2 = new RenderJobEntity(str3, "FAILED", CrownDrawing.CENTER_Y_DP, "Error", completedParts, totalParts, outputPath, srtPath, str4, str8, System.currentTimeMillis());
                    c28221.L$0 = str3;
                    c28221.L$1 = str4;
                    c28221.L$2 = null;
                    c28221.label = 2;
                    if (renderDao.upsertJob(renderJobEntity2, c28221) == enumC0684Yi) {
                        return enumC0684Yi;
                    }
                    str5 = str3;
                } else {
                    settingsJson = (String) renderDurationGuard.getSettingsJson.invoke();
                    String str9 = settingsJson;
                    renderDao = renderDurationGuard.renderDao;
                    if (renderJobEntity != null) {
                        completedParts = renderJobEntity.getCompletedParts();
                    } else {
                        completedParts = 0;
                    }
                    int totalParts2 = renderJobEntity != null ? renderJobEntity.getTotalParts() : 0;
                    if (renderJobEntity != null) {
                        outputPath = renderJobEntity.getOutputPath();
                    } else {
                        outputPath = null;
                    }
                    if (renderJobEntity != null) {
                        srtPath = renderJobEntity.getSrtPath();
                    } else {
                        srtPath = null;
                    }
                    renderJobEntity2 = new RenderJobEntity(str3, "FAILED", CrownDrawing.CENTER_Y_DP, "Error", completedParts, totalParts2, outputPath, srtPath, str4, str9, System.currentTimeMillis());
                    c28221.L$0 = str3;
                    c28221.L$1 = str4;
                    c28221.L$2 = null;
                    c28221.label = 2;
                    if (renderDao.upsertJob(renderJobEntity2, c28221) == enumC0684Yi) {
                        return enumC0684Yi;
                    }
                    str5 = str3;
                }
            } catch (Throwable unused) {
                renderDurationGuard = this;
                renderJobEntity = null;
                String str10 = str2;
                str3 = str6;
                str4 = str10;
                if (renderJobEntity != null) {
                    settingsJson = renderJobEntity.getSettingsJson();
                    if (settingsJson == null) {
                        settingsJson = (String) renderDurationGuard.getSettingsJson.invoke();
                    }
                    String str11 = settingsJson;
                    renderDao = renderDurationGuard.renderDao;
                    if (renderJobEntity != null) {
                        completedParts = renderJobEntity.getCompletedParts();
                    } else {
                        completedParts = 0;
                    }
                    int totalParts3 = renderJobEntity != null ? renderJobEntity.getTotalParts() : 0;
                    if (renderJobEntity != null) {
                        outputPath = renderJobEntity.getOutputPath();
                    } else {
                        outputPath = null;
                    }
                    if (renderJobEntity != null) {
                        srtPath = renderJobEntity.getSrtPath();
                    } else {
                        srtPath = null;
                    }
                    renderJobEntity2 = new RenderJobEntity(str3, "FAILED", CrownDrawing.CENTER_Y_DP, "Error", completedParts, totalParts3, outputPath, srtPath, str4, str11, System.currentTimeMillis());
                    c28221.L$0 = str3;
                    c28221.L$1 = str4;
                    c28221.L$2 = null;
                    c28221.label = 2;
                    if (renderDao.upsertJob(renderJobEntity2, c28221) == enumC0684Yi) {
                        return enumC0684Yi;
                    }
                    str5 = str3;
                } else {
                    settingsJson = (String) renderDurationGuard.getSettingsJson.invoke();
                    String str12 = settingsJson;
                    renderDao = renderDurationGuard.renderDao;
                    if (renderJobEntity != null) {
                        completedParts = renderJobEntity.getCompletedParts();
                    } else {
                        completedParts = 0;
                    }
                    int totalParts4 = renderJobEntity != null ? renderJobEntity.getTotalParts() : 0;
                    if (renderJobEntity != null) {
                        outputPath = renderJobEntity.getOutputPath();
                    } else {
                        outputPath = null;
                    }
                    if (renderJobEntity != null) {
                        srtPath = renderJobEntity.getSrtPath();
                    } else {
                        srtPath = null;
                    }
                    renderJobEntity2 = new RenderJobEntity(str3, "FAILED", CrownDrawing.CENTER_Y_DP, "Error", completedParts, totalParts4, outputPath, srtPath, str4, str12, System.currentTimeMillis());
                    c28221.L$0 = str3;
                    c28221.L$1 = str4;
                    c28221.L$2 = null;
                    c28221.label = 2;
                    if (renderDao.upsertJob(renderJobEntity2, c28221) == enumC0684Yi) {
                        return enumC0684Yi;
                    }
                    str5 = str3;
                }
                DiagnosticsLogger.INSTANCE.log("RENDER", "duration unknown, early fail project=" + str5);
                return new Outcome.Blocked(str4);
            }
        } else if (i2 == 1) {
            String str13 = (String) c28221.L$2;
            String str14 = (String) c28221.L$1;
            renderDurationGuard = (RenderDurationGuard) c28221.L$0;
            try {
                AbstractC2439vx.F(obj);
                str2 = str13;
                str6 = str14;
                job = obj;
                try {
                    renderJobEntity = (RenderJobEntity) job;
                } catch (Throwable unused2) {
                    renderJobEntity = null;
                }
            } catch (Throwable unused3) {
                str2 = str13;
                str6 = str14;
                renderJobEntity = null;
                String str15 = str2;
                str3 = str6;
                str4 = str15;
                if (renderJobEntity != null) {
                    try {
                        settingsJson = renderJobEntity.getSettingsJson();
                        if (settingsJson == null) {
                            try {
                                settingsJson = (String) renderDurationGuard.getSettingsJson.invoke();
                            } catch (Throwable unused4) {
                                settingsJson = "";
                            }
                        }
                        String str16 = settingsJson;
                        renderDao = renderDurationGuard.renderDao;
                        if (renderJobEntity != null) {
                            completedParts = renderJobEntity.getCompletedParts();
                        } else {
                            completedParts = 0;
                        }
                        int totalParts5 = renderJobEntity != null ? renderJobEntity.getTotalParts() : 0;
                        if (renderJobEntity != null) {
                            outputPath = renderJobEntity.getOutputPath();
                        } else {
                            outputPath = null;
                        }
                        if (renderJobEntity != null) {
                            srtPath = renderJobEntity.getSrtPath();
                        } else {
                            srtPath = null;
                        }
                        renderJobEntity2 = new RenderJobEntity(str3, "FAILED", CrownDrawing.CENTER_Y_DP, "Error", completedParts, totalParts5, outputPath, srtPath, str4, str16, System.currentTimeMillis());
                        c28221.L$0 = str3;
                        c28221.L$1 = str4;
                        c28221.L$2 = null;
                        c28221.label = 2;
                        if (renderDao.upsertJob(renderJobEntity2, c28221) == enumC0684Yi) {
                            return enumC0684Yi;
                        }
                    } catch (Throwable unused5) {
                    }
                    str5 = str3;
                } else {
                    settingsJson = (String) renderDurationGuard.getSettingsJson.invoke();
                    String str17 = settingsJson;
                    renderDao = renderDurationGuard.renderDao;
                    if (renderJobEntity != null) {
                        completedParts = renderJobEntity.getCompletedParts();
                    } else {
                        completedParts = 0;
                    }
                    int totalParts6 = renderJobEntity != null ? renderJobEntity.getTotalParts() : 0;
                    if (renderJobEntity != null) {
                        outputPath = renderJobEntity.getOutputPath();
                    } else {
                        outputPath = null;
                    }
                    if (renderJobEntity != null) {
                        srtPath = renderJobEntity.getSrtPath();
                    } else {
                        srtPath = null;
                    }
                    renderJobEntity2 = new RenderJobEntity(str3, "FAILED", CrownDrawing.CENTER_Y_DP, "Error", completedParts, totalParts6, outputPath, srtPath, str4, str17, System.currentTimeMillis());
                    c28221.L$0 = str3;
                    c28221.L$1 = str4;
                    c28221.L$2 = null;
                    c28221.label = 2;
                    if (renderDao.upsertJob(renderJobEntity2, c28221) == enumC0684Yi) {
                        return enumC0684Yi;
                    }
                    str5 = str3;
                }
                DiagnosticsLogger.INSTANCE.log("RENDER", "duration unknown, early fail project=" + str5);
                return new Outcome.Blocked(str4);
            }
            String str18 = str2;
            str3 = str6;
            str4 = str18;
            if (renderJobEntity != null) {
                settingsJson = renderJobEntity.getSettingsJson();
                if (settingsJson == null) {
                    settingsJson = (String) renderDurationGuard.getSettingsJson.invoke();
                }
                String str19 = settingsJson;
                renderDao = renderDurationGuard.renderDao;
                if (renderJobEntity != null) {
                    completedParts = renderJobEntity.getCompletedParts();
                } else {
                    completedParts = 0;
                }
                int totalParts7 = renderJobEntity != null ? renderJobEntity.getTotalParts() : 0;
                if (renderJobEntity != null) {
                    outputPath = renderJobEntity.getOutputPath();
                } else {
                    outputPath = null;
                }
                if (renderJobEntity != null) {
                    srtPath = renderJobEntity.getSrtPath();
                } else {
                    srtPath = null;
                }
                renderJobEntity2 = new RenderJobEntity(str3, "FAILED", CrownDrawing.CENTER_Y_DP, "Error", completedParts, totalParts7, outputPath, srtPath, str4, str19, System.currentTimeMillis());
                c28221.L$0 = str3;
                c28221.L$1 = str4;
                c28221.L$2 = null;
                c28221.label = 2;
                if (renderDao.upsertJob(renderJobEntity2, c28221) == enumC0684Yi) {
                    return enumC0684Yi;
                }
                str5 = str3;
            } else {
                settingsJson = (String) renderDurationGuard.getSettingsJson.invoke();
                String str110 = settingsJson;
                renderDao = renderDurationGuard.renderDao;
                if (renderJobEntity != null) {
                    completedParts = renderJobEntity.getCompletedParts();
                } else {
                    completedParts = 0;
                }
                int totalParts8 = renderJobEntity != null ? renderJobEntity.getTotalParts() : 0;
                if (renderJobEntity != null) {
                    outputPath = renderJobEntity.getOutputPath();
                } else {
                    outputPath = null;
                }
                if (renderJobEntity != null) {
                    srtPath = renderJobEntity.getSrtPath();
                } else {
                    srtPath = null;
                }
                renderJobEntity2 = new RenderJobEntity(str3, "FAILED", CrownDrawing.CENTER_Y_DP, "Error", completedParts, totalParts8, outputPath, srtPath, str4, str110, System.currentTimeMillis());
                c28221.L$0 = str3;
                c28221.L$1 = str4;
                c28221.L$2 = null;
                c28221.label = 2;
                if (renderDao.upsertJob(renderJobEntity2, c28221) == enumC0684Yi) {
                    return enumC0684Yi;
                }
                str5 = str3;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) c28221.L$1;
            str5 = (String) c28221.L$0;
            try {
                AbstractC2439vx.F(obj);
            } catch (Throwable unused6) {
            }
        }
        DiagnosticsLogger.INSTANCE.log("RENDER", "duration unknown, early fail project=" + str5);
        return new Outcome.Blocked(str4);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:68:0x0102  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object ensureDuration(String str, InterfaceC1567ki<? super Outcome> interfaceC1567ki) {
        AnonymousClass1 anonymousClass1;
        RenderDurationGuard renderDurationGuard;
        ProjectEntity projectEntity;
        String str2;
        VideoMetadata videoMetadata;
        long durationMs;
        RenderDurationGuard renderDurationGuard2;
        VideoMetadata videoMetadata2;
        String lowerCase;
        DurationSource durationSource;
        String strName;
        String str3 = str;
        if (interfaceC1567ki instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1567ki;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(interfaceC1567ki);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(interfaceC1567ki);
        }
        Object byId = anonymousClass1.result;
        EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
        int i2 = anonymousClass1.label;
        boolean z = false;
        if (i2 == 0) {
            AbstractC2439vx.F(byId);
            try {
                ProjectDao projectDao = this.projectDao;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = str3;
                anonymousClass1.label = 1;
                byId = projectDao.getById(str3, anonymousClass1);
                if (byId == enumC0684Yi) {
                    return enumC0684Yi;
                }
                renderDurationGuard = this;
            } catch (Throwable unused) {
                renderDurationGuard = this;
                projectEntity = null;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    durationMs = anonymousClass1.J$0;
                    videoMetadata2 = (VideoMetadata) anonymousClass1.L$2;
                    str2 = (String) anonymousClass1.L$1;
                    renderDurationGuard2 = (RenderDurationGuard) anonymousClass1.L$0;
                    try {
                        AbstractC2439vx.F(byId);
                        if (((Number) byId).intValue() > 0) {
                            z = true;
                        }
                    } catch (Throwable unused2) {
                    }
                    if (z) {
                        DiagnosticsLogger diagnosticsLogger = DiagnosticsLogger.INSTANCE;
                        if (videoMetadata2 != null || (durationSource = videoMetadata2.getDurationSource()) == null || (strName = durationSource.name()) == null) {
                            lowerCase = "?";
                        } else {
                            lowerCase = strName.toLowerCase(Locale.ROOT);
                            AbstractC0155Dy.t(lowerCase, "toLowerCase(...)");
                        }
                        StringBuilder sbR = J7.r("duration re-probe source=", lowerCase, " ms=", durationMs);
                        sbR.append(" project=");
                        sbR.append(str2);
                        diagnosticsLogger.log("RENDER", sbR.toString());
                        return Outcome.Ok.INSTANCE;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 3;
                    byId = renderDurationGuard2.failEarly(str2, anonymousClass1);
                    if (byId == enumC0684Yi) {
                        return enumC0684Yi;
                    }
                } else {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            AbstractC2439vx.F(byId);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2439vx.F(byId);
                }
                return byId;
            }
            str3 = (String) anonymousClass1.L$1;
            renderDurationGuard = (RenderDurationGuard) anonymousClass1.L$0;
            try {
                AbstractC2439vx.F(byId);
            } catch (Throwable unused3) {
                projectEntity = null;
            }
        }
        projectEntity = (ProjectEntity) byId;
        RenderDurationGuard renderDurationGuard3 = renderDurationGuard;
        str2 = str3;
        if (projectEntity != null && projectEntity.getDurationMs() <= 0) {
            try {
                videoMetadata = (VideoMetadata) renderDurationGuard3.probe.invoke(projectEntity.getOriginalUri());
            } catch (Throwable unused4) {
                videoMetadata = null;
            }
            durationMs = videoMetadata != null ? videoMetadata.getDurationMs() : 0L;
            if (durationMs <= 0) {
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 4;
                byId = renderDurationGuard3.failEarly(str2, anonymousClass1);
                return byId == enumC0684Yi ? enumC0684Yi : byId;
            }
            try {
                ProjectDao projectDao2 = renderDurationGuard3.projectDao;
                anonymousClass1.L$0 = renderDurationGuard3;
                anonymousClass1.L$1 = str2;
                anonymousClass1.L$2 = videoMetadata;
                anonymousClass1.J$0 = durationMs;
                anonymousClass1.label = 2;
                Object objUpdateDurationMs = projectDao2.updateDurationMs(str2, durationMs, anonymousClass1);
                if (objUpdateDurationMs == enumC0684Yi) {
                    return enumC0684Yi;
                }
                renderDurationGuard2 = renderDurationGuard3;
                videoMetadata2 = videoMetadata;
                byId = objUpdateDurationMs;
                if (((Number) byId).intValue() > 0) {
                    z = true;
                }
                if (z) {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 3;
                    byId = renderDurationGuard2.failEarly(str2, anonymousClass1);
                    if (byId == enumC0684Yi) {
                        return enumC0684Yi;
                    }
                    return byId;
                }
                DiagnosticsLogger diagnosticsLogger2 = DiagnosticsLogger.INSTANCE;
                if (videoMetadata2 != null) {
                    lowerCase = "?";
                } else {
                    lowerCase = "?";
                }
                StringBuilder sbR2 = J7.r("duration re-probe source=", lowerCase, " ms=", durationMs);
                sbR2.append(" project=");
                sbR2.append(str2);
                diagnosticsLogger2.log("RENDER", sbR2.toString());
                return Outcome.Ok.INSTANCE;
            } catch (Throwable unused5) {
                renderDurationGuard2 = renderDurationGuard3;
                videoMetadata2 = videoMetadata;
            }
        }
        return Outcome.Ok.INSTANCE;
    }
}
