package com.recapai.app.data.local;

import a.AbstractC0155Dy;
import a.AbstractC0992dH;
import a.T50;

/* JADX INFO: loaded from: classes.dex */
public final class DatabaseKt {
    private static final AbstractC0992dH MIGRATION_1_2 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_1_2$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("ALTER TABLE projects ADD COLUMN transcriptionStatus TEXT NOT NULL DEFAULT 'WAITING'");
            t50.g("ALTER TABLE projects ADD COLUMN transcriptionError TEXT");
        }
    };
    private static final AbstractC0992dH MIGRATION_2_3 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_2_3$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("CREATE TABLE IF NOT EXISTS transcript_segments (\n    id TEXT NOT NULL PRIMARY KEY,\n    projectId TEXT NOT NULL,\n    text TEXT NOT NULL,\n    startMs INTEGER NOT NULL,\n    endMs INTEGER NOT NULL,\n    confidence REAL NOT NULL,\n    FOREIGN KEY(projectId) REFERENCES projects(id) ON DELETE CASCADE\n)");
            t50.g("CREATE INDEX IF NOT EXISTS index_transcript_segments_projectId ON transcript_segments(projectId)");
        }
    };
    private static final AbstractC0992dH MIGRATION_12_13 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_12_13$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("ALTER TABLE projects ADD COLUMN subtitleMode INTEGER NOT NULL DEFAULT 0");
        }
    };
    private static final AbstractC0992dH MIGRATION_11_12 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_11_12$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("ALTER TABLE projects ADD COLUMN betterMode INTEGER NOT NULL DEFAULT 0");
            t50.g("CREATE TABLE IF NOT EXISTS pipeline_states (\n    projectId TEXT NOT NULL PRIMARY KEY,\n    state TEXT NOT NULL,\n    currentStep INTEGER NOT NULL,\n    stepStatesJson TEXT NOT NULL,\n    stepElapsedMsJson TEXT NOT NULL,\n    failedCode TEXT,\n    failedMessage TEXT,\n    failedRefIds TEXT NOT NULL,\n    startedAtMs INTEGER NOT NULL,\n    updatedAtMs INTEGER NOT NULL,\n    queuePosition INTEGER NOT NULL DEFAULT 0\n)");
        }
    };
    private static final AbstractC0992dH MIGRATION_6_7 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_6_7$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("CREATE TABLE IF NOT EXISTS render_jobs (\n    projectId TEXT NOT NULL PRIMARY KEY,\n    status TEXT NOT NULL,\n    progress REAL NOT NULL,\n    stageLabel TEXT NOT NULL,\n    completedParts INTEGER NOT NULL,\n    totalParts INTEGER NOT NULL,\n    outputPath TEXT,\n    srtPath TEXT,\n    errorMessage TEXT,\n    settingsJson TEXT NOT NULL,\n    updatedAt INTEGER NOT NULL,\n    FOREIGN KEY(projectId) REFERENCES projects(id) ON DELETE CASCADE\n)");
            t50.g("CREATE TABLE IF NOT EXISTS render_parts (\n    id TEXT NOT NULL PRIMARY KEY,\n    projectId TEXT NOT NULL,\n    segmentIndex INTEGER NOT NULL,\n    fingerprint TEXT NOT NULL,\n    filePath TEXT NOT NULL,\n    frameCount INTEGER NOT NULL,\n    FOREIGN KEY(projectId) REFERENCES projects(id) ON DELETE CASCADE\n)");
            t50.g("CREATE INDEX IF NOT EXISTS index_render_parts_projectId ON render_parts(projectId)");
        }
    };
    private static final AbstractC0992dH MIGRATION_7_8 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_7_8$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("ALTER TABLE projects ADD COLUMN sourceLanguage TEXT");
        }
    };
    private static final AbstractC0992dH MIGRATION_8_9 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_8_9$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("ALTER TABLE voiceover_jobs ADD COLUMN failedSegmentIds TEXT NOT NULL DEFAULT ''");
        }
    };
    private static final AbstractC0992dH MIGRATION_3_4 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_3_4$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("CREATE TABLE IF NOT EXISTS translations (\n    id TEXT NOT NULL PRIMARY KEY,\n    segmentId TEXT NOT NULL,\n    projectId TEXT NOT NULL,\n    targetLanguage TEXT NOT NULL,\n    text TEXT NOT NULL,\n    startMs INTEGER NOT NULL,\n    endMs INTEGER NOT NULL,\n    model TEXT NOT NULL,\n    createdAt INTEGER NOT NULL,\n    FOREIGN KEY(segmentId) REFERENCES transcript_segments(id) ON DELETE CASCADE\n)");
            t50.g("CREATE INDEX IF NOT EXISTS index_translations_segmentId ON translations(segmentId)");
            t50.g("CREATE INDEX IF NOT EXISTS index_translations_projectId ON translations(projectId)");
        }
    };
    private static final AbstractC0992dH MIGRATION_4_5 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_4_5$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("CREATE TABLE IF NOT EXISTS voiceover_jobs (\n    projectId TEXT NOT NULL PRIMARY KEY,\n    voiceId TEXT NOT NULL,\n    personaName TEXT NOT NULL,\n    edgeVoiceId TEXT NOT NULL,\n    speed REAL NOT NULL,\n    status TEXT NOT NULL,\n    progress REAL NOT NULL,\n    stageLabel TEXT NOT NULL,\n    completedSegments INTEGER NOT NULL,\n    totalSegments INTEGER NOT NULL,\n    errorMessage TEXT,\n    masterAudioPath TEXT,\n    updatedAt INTEGER NOT NULL,\n    FOREIGN KEY(projectId) REFERENCES projects(id) ON DELETE CASCADE\n)");
            t50.g("CREATE TABLE IF NOT EXISTS voice_segments (\n    id TEXT NOT NULL PRIMARY KEY,\n    projectId TEXT NOT NULL,\n    translationId TEXT NOT NULL,\n    audioPath TEXT NOT NULL,\n    durationMs INTEGER NOT NULL,\n    FOREIGN KEY(projectId) REFERENCES projects(id) ON DELETE CASCADE,\n    FOREIGN KEY(translationId) REFERENCES translations(id) ON DELETE CASCADE\n)");
            t50.g("CREATE INDEX IF NOT EXISTS index_voice_segments_projectId ON voice_segments(projectId)");
        }
    };
    private static final AbstractC0992dH MIGRATION_10_11 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_10_11$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("ALTER TABLE announcements ADD COLUMN imageUrl TEXT");
            t50.g("ALTER TABLE announcements ADD COLUMN linkUrl TEXT");
            t50.g("ALTER TABLE announcements ADD COLUMN startsAt INTEGER");
            t50.g("ALTER TABLE announcements ADD COLUMN endsAt INTEGER");
        }
    };
    private static final AbstractC0992dH MIGRATION_9_10 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_9_10$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("ALTER TABLE voice_segments ADD COLUMN voice TEXT NOT NULL DEFAULT ''");
        }
    };
    private static final AbstractC0992dH MIGRATION_5_6 = new AbstractC0992dH() { // from class: com.recapai.app.data.local.DatabaseKt$MIGRATION_5_6$1
        @Override // a.AbstractC0992dH
        public void migrate(T50 t50) {
            AbstractC0155Dy.u(t50, "db");
            t50.g("ALTER TABLE voice_segments ADD COLUMN fingerprint TEXT NOT NULL DEFAULT ''");
        }
    };

    public static final AbstractC0992dH getMIGRATION_10_11() {
        return MIGRATION_10_11;
    }

    public static final AbstractC0992dH getMIGRATION_11_12() {
        return MIGRATION_11_12;
    }

    public static final AbstractC0992dH getMIGRATION_12_13() {
        return MIGRATION_12_13;
    }

    public static final AbstractC0992dH getMIGRATION_1_2() {
        return MIGRATION_1_2;
    }

    public static final AbstractC0992dH getMIGRATION_2_3() {
        return MIGRATION_2_3;
    }

    public static final AbstractC0992dH getMIGRATION_3_4() {
        return MIGRATION_3_4;
    }

    public static final AbstractC0992dH getMIGRATION_4_5() {
        return MIGRATION_4_5;
    }

    public static final AbstractC0992dH getMIGRATION_5_6() {
        return MIGRATION_5_6;
    }

    public static final AbstractC0992dH getMIGRATION_6_7() {
        return MIGRATION_6_7;
    }

    public static final AbstractC0992dH getMIGRATION_7_8() {
        return MIGRATION_7_8;
    }

    public static final AbstractC0992dH getMIGRATION_8_9() {
        return MIGRATION_8_9;
    }

    public static final AbstractC0992dH getMIGRATION_9_10() {
        return MIGRATION_9_10;
    }
}
