package android.support.v4.media.session;

import B.e;
import android.annotation.SuppressLint;
import android.media.MediaDescription;
import android.media.session.MediaSession.QueueItem;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"BanParcelableUsage"})
public final class MediaSessionCompat.QueueItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = null;
    public static final int UNKNOWN_ID = -1;
    public final MediaDescriptionCompat b;
    public final long c;
    public MediaSession.QueueItem d;

    static {
        MediaSessionCompat.QueueItem.CREATOR = new B();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public MediaSessionCompat.QueueItem(MediaSession.QueueItem mediaSession$QueueItem0, MediaDescriptionCompat mediaDescriptionCompat0, long v) {
        super();
        if(mediaDescriptionCompat0 == null) {
            throw new IllegalArgumentException("Description cannot be null");
        }
        if(v == -1L) {
            throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
        }
        this.b = mediaDescriptionCompat0;
        this.c = v;
        this.d = mediaSession$QueueItem0;
    }

    public MediaSessionCompat.QueueItem(Parcel parcel0) {
        super();
        this.b = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(parcel0);
        this.c = parcel0.readLong();
    }

    public MediaSessionCompat.QueueItem(MediaDescriptionCompat mediaDescriptionCompat0, long v) {
        this(null, mediaDescriptionCompat0, v);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static MediaSessionCompat.QueueItem fromQueueItem(Object object0) {
        return object0 == null ? null : new MediaSessionCompat.QueueItem(((MediaSession.QueueItem)object0), MediaDescriptionCompat.fromMediaDescription(((MediaSession.QueueItem)object0).getDescription()), ((MediaSession.QueueItem)object0).getQueueId());
    }

    public static List fromQueueItemList(List list0) {
        if(list0 != null) {
            List list1 = new ArrayList();
            for(Object object0: list0) {
                ((ArrayList)list1).add(MediaSessionCompat.QueueItem.fromQueueItem(object0));
            }
            return list1;
        }
        return null;
    }

    public MediaDescriptionCompat getDescription() {
        return this.b;
    }

    public long getQueueId() {
        return this.c;
    }

    public Object getQueueItem() {
        MediaSession.QueueItem mediaSession$QueueItem0 = this.d;
        if(mediaSession$QueueItem0 == null) {
            mediaSession$QueueItem0 = new MediaSession.QueueItem(((MediaDescription)this.b.getMediaDescription()), this.c);
            this.d = mediaSession$QueueItem0;
        }
        return mediaSession$QueueItem0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("MediaSession.QueueItem {Description=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", Id=");
        return e.n(this.c, " }", stringBuilder0);
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        this.b.writeToParcel(parcel0, v);
        parcel0.writeLong(this.c);
    }
}

