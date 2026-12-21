package a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class OH {
    public static final OH b = new OH(Collections.unmodifiableMap(new HashMap()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f866a;

    public OH(Map map) {
        this.f866a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof OH) {
            return this.f866a.equals(((OH) obj).f866a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f866a.hashCode();
    }

    public final String toString() {
        return this.f866a.toString();
    }
}
