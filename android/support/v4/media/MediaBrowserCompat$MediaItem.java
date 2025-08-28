package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.browse.MediaBrowser.MediaItem;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"BanParcelableUsage"})
public class MediaBrowserCompat.MediaItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = null;
    public static final int FLAG_BROWSABLE = 1;
    public static final int FLAG_PLAYABLE = 2;
    public final int b;
    public final MediaDescriptionCompat c;

    static {
        MediaBrowserCompat.MediaItem.CREATOR = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public MediaBrowserCompat.MediaItem(Parcel parcel0) {
        super();
        this.b = parcel0.readInt();
        this.c = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(parcel0);
    }

    public MediaBrowserCompat.MediaItem(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
        super();
        if(mediaDescriptionCompat0 == null) {
            throw new IllegalArgumentException("description cannot be null");
        }
        if(TextUtils.isEmpty(mediaDescriptionCompat0.getMediaId())) {
            throw new IllegalArgumentException("description must have a non-empty media id");
        }
        this.b = v;
        this.c = mediaDescriptionCompat0;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static MediaBrowserCompat.MediaItem fromMediaItem(Object object0) {
        if(object0 != null) {
            int v = ((MediaBrowser.MediaItem)object0).getFlags();
            return new MediaBrowserCompat.MediaItem(MediaDescriptionCompat.fromMediaDescription(((MediaBrowser.MediaItem)object0).getDescription()), v);
        }
        return null;
    }

    public static List fromMediaItemList(List list0) {
        if(list0 != null) {
            List list1 = new ArrayList(list0.size());
            for(Object object0: list0) {
                ((ArrayList)list1).add(MediaBrowserCompat.MediaItem.fromMediaItem(object0));
            }
            return list1;
        }
        return null;
    }

    public MediaDescriptionCompat getDescription() {
        return this.c;
    }

    public int getFlags() {
        return this.b;
    }

    public String getMediaId() {
        return this.c.getMediaId();
    }

    public boolean isBrowsable() {
        return (this.b & 1) != 0;
    }

    public boolean isPlayable() {
        return (this.b & 2) != 0;
    }

    @Override
    public String toString() {
        return "MediaItem{mFlags=" + this.b + ", mDescription=" + this.c + '}';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.b);
        this.c.writeToParcel(parcel0, v);
    }
}

