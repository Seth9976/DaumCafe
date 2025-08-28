package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.ResultReceiver;

@SuppressLint({"BanParcelableUsage"})
final class MediaSessionCompat.ResultReceiverWrapper implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public ResultReceiver b;

    static {
        MediaSessionCompat.ResultReceiverWrapper.CREATOR = new C();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public MediaSessionCompat.ResultReceiverWrapper(ResultReceiver resultReceiver0) {
        super();
        this.b = resultReceiver0;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        this.b.writeToParcel(parcel0, v);
    }
}

