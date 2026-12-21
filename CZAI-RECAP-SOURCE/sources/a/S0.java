package a;

import android.app.Person;
import android.os.Parcelable;
import android.text.PrecomputedText;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class S0 {
    public static /* bridge */ /* synthetic */ Person c(Parcelable parcelable) {
        return (Person) parcelable;
    }

    public static /* bridge */ /* synthetic */ boolean s(Object obj) {
        return obj instanceof PrecomputedText;
    }
}
