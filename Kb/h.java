package Kb;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import java.util.Date;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryItem;

public final class h implements Parcelable.Creator {
    public h() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public final ArticleHistoryItem createFromParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        return new ArticleHistoryItem(parcel0.readLong(), parcel0.readString(), ((Date)parcel0.readSerializable()), parcel0.readString(), parcel0.readString(), parcel0.readInt(), parcel0.readString(), parcel0.readString(), parcel0.readString(), parcel0.readString(), parcel0.readLong(), parcel0.readString());
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }

    public final ArticleHistoryItem[] newArray(int v) {
        return new ArticleHistoryItem[v];
    }
}

