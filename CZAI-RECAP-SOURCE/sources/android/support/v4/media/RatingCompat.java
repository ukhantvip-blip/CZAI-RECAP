package android.support.v4.media;

import a.C2289u1;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C2289u1(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2926a;
    public final float b;

    public RatingCompat(int i, float f) {
        this.f2926a = i;
        this.b = f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f2926a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f2926a);
        sb.append(" rating=");
        float f = this.b;
        sb.append(f < CrownDrawing.CENTER_Y_DP ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2926a);
        parcel.writeFloat(this.b);
    }
}
