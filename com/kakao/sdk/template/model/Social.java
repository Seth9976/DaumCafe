package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000F\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0002\u00A2\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\n\u0010\u000BJ\u0012\u0010\f\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\f\u0010\u000BJ\u0012\u0010\r\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\r\u0010\u000BJ\u0012\u0010\u000E\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000BJ\u0012\u0010\u000F\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u000F\u0010\u000BJL\u0010\u0010\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0002H\u00C6\u0001\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001A\u00020\u0012H\u00D6\u0001\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u001A\u0010\u001A\u001A\u00020\u00192\b\u0010\u0018\u001A\u0004\u0018\u00010\u0017H\u00D6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u001C\u0010\u0016J \u0010!\u001A\u00020 2\u0006\u0010\u001E\u001A\u00020\u001D2\u0006\u0010\u001F\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010#\u001A\u0004\b$\u0010\u000BR\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010#\u001A\u0004\b%\u0010\u000BR\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010#\u001A\u0004\b&\u0010\u000BR\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010#\u001A\u0004\b\'\u0010\u000BR\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010#\u001A\u0004\b(\u0010\u000B\u00A8\u0006)"}, d2 = {"Lcom/kakao/sdk/template/model/Social;", "Landroid/os/Parcelable;", "", "likeCount", "commentCount", "sharedCount", "viewCount", "subscriberCount", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/kakao/sdk/template/model/Social;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Integer;", "getLikeCount", "getCommentCount", "getSharedCount", "getViewCount", "getSubscriberCount", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class Social implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final Social createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            Integer integer0 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            Integer integer1 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            Integer integer2 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            Integer integer3 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            return parcel0.readInt() == 0 ? new Social(integer0, integer1, integer2, integer3, null) : new Social(integer0, integer1, integer2, integer3, parcel0.readInt());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final Social[] newArray(int v) {
            return new Social[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final Integer commentCount;
    private final Integer likeCount;
    private final Integer sharedCount;
    private final Integer subscriberCount;
    private final Integer viewCount;

    static {
        Social.CREATOR = new Creator();
    }

    public Social() {
        this(null, null, null, null, null, 0x1F, null);
    }

    public Social(Integer integer0) {
        this(integer0, null, null, null, null, 30, null);
    }

    public Social(Integer integer0, Integer integer1) {
        this(integer0, integer1, null, null, null, 28, null);
    }

    public Social(Integer integer0, Integer integer1, Integer integer2) {
        this(integer0, integer1, integer2, null, null, 24, null);
    }

    public Social(Integer integer0, Integer integer1, Integer integer2, Integer integer3) {
        this(integer0, integer1, integer2, integer3, null, 16, null);
    }

    public Social(Integer integer0, Integer integer1, Integer integer2, Integer integer3, Integer integer4) {
        super();
        this.likeCount = integer0;
        this.commentCount = integer1;
        this.sharedCount = integer2;
        this.viewCount = integer3;
        this.subscriberCount = integer4;
    }

    public Social(Integer integer0, Integer integer1, Integer integer2, Integer integer3, Integer integer4, int v, s s0) {
        this(((v & 1) == 0 ? integer0 : null), ((v & 2) == 0 ? integer1 : null), ((v & 4) == 0 ? integer2 : null), ((v & 8) == 0 ? integer3 : null), ((v & 16) == 0 ? integer4 : null));
    }

    public final Integer component1() {
        return this.likeCount;
    }

    public final Integer component2() {
        return this.commentCount;
    }

    public final Integer component3() {
        return this.sharedCount;
    }

    public final Integer component4() {
        return this.viewCount;
    }

    public final Integer component5() {
        return this.subscriberCount;
    }

    public final Social copy(Integer integer0, Integer integer1, Integer integer2, Integer integer3, Integer integer4) {
        return new Social(integer0, integer1, integer2, integer3, integer4);
    }

    public static Social copy$default(Social social0, Integer integer0, Integer integer1, Integer integer2, Integer integer3, Integer integer4, int v, Object object0) {
        if((v & 1) != 0) {
            integer0 = social0.likeCount;
        }
        if((v & 2) != 0) {
            integer1 = social0.commentCount;
        }
        if((v & 4) != 0) {
            integer2 = social0.sharedCount;
        }
        if((v & 8) != 0) {
            integer3 = social0.viewCount;
        }
        if((v & 16) != 0) {
            integer4 = social0.subscriberCount;
        }
        return social0.copy(integer0, integer1, integer2, integer3, integer4);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Social)) {
            return false;
        }
        if(!A.areEqual(this.likeCount, ((Social)object0).likeCount)) {
            return false;
        }
        if(!A.areEqual(this.commentCount, ((Social)object0).commentCount)) {
            return false;
        }
        if(!A.areEqual(this.sharedCount, ((Social)object0).sharedCount)) {
            return false;
        }
        return A.areEqual(this.viewCount, ((Social)object0).viewCount) ? A.areEqual(this.subscriberCount, ((Social)object0).subscriberCount) : false;
    }

    public final Integer getCommentCount() {
        return this.commentCount;
    }

    public final Integer getLikeCount() {
        return this.likeCount;
    }

    public final Integer getSharedCount() {
        return this.sharedCount;
    }

    public final Integer getSubscriberCount() {
        return this.subscriberCount;
    }

    public final Integer getViewCount() {
        return this.viewCount;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.likeCount == null ? 0 : this.likeCount.hashCode();
        int v2 = this.commentCount == null ? 0 : this.commentCount.hashCode();
        int v3 = this.sharedCount == null ? 0 : this.sharedCount.hashCode();
        int v4 = this.viewCount == null ? 0 : this.viewCount.hashCode();
        Integer integer0 = this.subscriberCount;
        if(integer0 != null) {
            v = integer0.hashCode();
        }
        return (((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "Social(likeCount=" + this.likeCount + ", commentCount=" + this.commentCount + ", sharedCount=" + this.sharedCount + ", viewCount=" + this.viewCount + ", subscriberCount=" + this.subscriberCount + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        Integer integer0 = this.likeCount;
        if(integer0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer0));
        }
        Integer integer1 = this.commentCount;
        if(integer1 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer1));
        }
        Integer integer2 = this.sharedCount;
        if(integer2 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer2));
        }
        Integer integer3 = this.viewCount;
        if(integer3 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer3));
        }
        Integer integer4 = this.subscriberCount;
        if(integer4 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        parcel0.writeInt(((int)integer4));
    }
}

