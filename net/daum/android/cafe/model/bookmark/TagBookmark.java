package net.daum.android.cafe.model.bookmark;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import net.daum.android.cafe.Z0;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000E\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\'\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000E\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0007\u001A\u00020\bJ\u0013\u0010\u0018\u001A\u00020\b2\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0096\u0002J\b\u0010\u001B\u001A\u00020\u0004H\u0016J\u0006\u0010\u001C\u001A\u00020\u0004J\u0016\u0010\u001D\u001A\u00020\u00172\u0006\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u0004R\u001A\u0010\u0003\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001C\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001A\u0010\u0007\u001A\u00020\bX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/model/bookmark/TagBookmark;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "id", "", "tagString", "", "isAdded", "", "<init>", "(ILjava/lang/String;Z)V", "getId", "()I", "setId", "(I)V", "getTagString", "()Ljava/lang/String;", "setTagString", "(Ljava/lang/String;)V", "()Z", "setAdded", "(Z)V", "setIsAdded", "", "equals", "other", "", "hashCode", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TagBookmark implements Parcelable, Serializable {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\tH\u0007J\u0010\u0010\n\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\fH\u0007R\u000E\u0010\u0004\u001A\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/model/bookmark/TagBookmark$Companion;", "", "<init>", "()V", "NoTagId", "", "getNoTagInstance", "Lnet/daum/android/cafe/model/bookmark/TagBookmark;", "context", "Landroid/content/Context;", "getNewInstance", "tag", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final TagBookmark getNewInstance(String s) {
            A.checkNotNullParameter(s, "tag");
            TagBookmark tagBookmark0 = new TagBookmark(0, null, false, 7, null);
            tagBookmark0.setTagString(N.replace$default(s, " +", " ", false, 4, null));
            tagBookmark0.setAdded(true);
            return tagBookmark0;
        }

        public final TagBookmark getNoTagInstance(Context context0) {
            A.checkNotNullParameter(context0, "context");
            TagBookmark tagBookmark0 = new TagBookmark(0, null, false, 7, null);
            tagBookmark0.setId(-1);
            tagBookmark0.setTagString(context0.getString(Z0.bookmark_no_tag));
            tagBookmark0.setAdded(true);
            return tagBookmark0;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final TagBookmark createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            int v = parcel0.readInt();
            String s = parcel0.readString();
            return parcel0.readInt() == 0 ? new TagBookmark(v, s, false) : new TagBookmark(v, s, true);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final TagBookmark[] newArray(int v) {
            return new TagBookmark[v];
        }
    }

    public static final int $stable = 0;
    public static final Parcelable.Creator CREATOR = null;
    public static final Companion Companion = null;
    public static final int NoTagId = -1;
    private int id;
    private boolean isAdded;
    private String tagString;

    static {
        TagBookmark.Companion = new Companion(null);
        TagBookmark.CREATOR = new Creator();
        TagBookmark.$stable = 8;
    }

    public TagBookmark() {
        this(0, null, false, 7, null);
    }

    public TagBookmark(int v, String s, boolean z) {
        super();
        this.id = v;
        this.tagString = s;
        this.isAdded = z;
    }

    public TagBookmark(int v, String s, boolean z, int v1, s s1) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            s = null;
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        this(v, s, z);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof TagBookmark && ((TagBookmark)object0).id == this.id && A.areEqual(((TagBookmark)object0).tagString, this.tagString);
    }

    public final int getId() {
        return this.id;
    }

    public static final TagBookmark getNewInstance(String s) {
        return TagBookmark.Companion.getNewInstance(s);
    }

    public static final TagBookmark getNoTagInstance(Context context0) {
        return TagBookmark.Companion.getNoTagInstance(context0);
    }

    public final String getTagString() {
        return this.tagString;
    }

    @Override
    public int hashCode() {
        int v = this.id * 0x1F;
        return this.tagString == null ? v : v + this.tagString.hashCode();
    }

    public final boolean isAdded() {
        return this.isAdded;
    }

    public final void setAdded(boolean z) {
        this.isAdded = z;
    }

    public final void setId(int v) {
        this.id = v;
    }

    public final void setIsAdded(boolean z) {
        this.isAdded = z;
    }

    public final void setTagString(String s) {
        this.tagString = s;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeInt(this.id);
        parcel0.writeString(this.tagString);
        parcel0.writeInt(((int)this.isAdded));
    }
}

