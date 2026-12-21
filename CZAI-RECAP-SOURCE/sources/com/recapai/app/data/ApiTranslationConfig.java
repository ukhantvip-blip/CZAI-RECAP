package com.recapai.app.data;

/* JADX INFO: loaded from: classes.dex */
public final class ApiTranslationConfig {
    public static final int $stable = 0;
    public static final long ALL_BUSY_MAX_WAIT_MS = 600000;
    public static final long ALL_BUSY_WAIT_MS = 30000;
    public static final int API_PART_SIZE = 300;
    public static final int BRIEF_MAX_CHARACTERS = 40;
    public static final int BRIEF_MAX_CHUNKS = 3;
    public static final int BRIEF_MAX_GLOSSARY = 120;
    public static final int BRIEF_SINGLE_MAX_CHARS = 100000;
    public static final long BUSY_HEDGE_DELAY_MS = 60000;
    public static final int BUSY_HEDGE_MIN_503 = 2;
    public static final int EXTRA_SCRIPT_FIX_ROUNDS = 2;
    public static final long FIX_BUSY_RETRY_BACKOFF_MS = 10000;
    public static final long FIX_CALL_TIMEOUT_MS = 120000;
    public static final int FIX_CHUNK_LINES = 40;
    public static final long FIX_HEDGE_DELAY_MS = 60000;
    public static final long HEARTBEAT_INTERVAL_MS = 60000;
    public static final long HEDGE_DELAY_MS = 90000;
    public static final long HEDGE_REARM_MS = 60000;
    public static final ApiTranslationConfig INSTANCE = new ApiTranslationConfig();
    public static final long LLM_CALL_SPACING_MS = 1200;
    public static final int MAX_FIX_CONCURRENCY = 3;
    public static final int MAX_IN_FLIGHT_PER_KEY = 2;
    public static final int MAX_PARALLEL_PARTS = 3;
    public static final int MAX_REFILL_TRIES = 2;
    public static final int MAX_SCRIPT_FIX_ROUNDS = 3;
    public static final long OPEN_ROUTER_SLOW_ANSWER_MS = 120000;
    public static final long OPEN_ROUTER_SLOW_MS = 60000;
    public static final boolean PARALLEL_PARTS_ENABLED = true;
    public static final long PART_CALL_TIMEOUT_MS = 360000;
    public static final long PAUSE_POLL_MS = 200;
    public static final int PREV_LINES = 5;
    public static final long QUICK_CALL_TIMEOUT_MS = 180000;
    public static final long REFILL_CALL_GAP_MS = 5000;
    public static final int REFILL_MAX_ONE_REQUEST = 60;

    private ApiTranslationConfig() {
    }
}
