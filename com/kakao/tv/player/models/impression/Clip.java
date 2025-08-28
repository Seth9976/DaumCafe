package com.kakao.tv.player.models.impression;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import com.kakao.tv.common.model.AgeType;
import com.kakao.tv.player.models.Output;
import com.kakao.tv.player.models.enums.ClipStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001E\n\u0002\u0010\u0000\n\u0002\b\u001A\b\u0087\b\u0018\u0000 Y2\u00020\u0001:\u0001YB\u00CB\u0001\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001A\u00020\u0002\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\b\b\u0002\u0010\r\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u000E\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001A\u00020\u000F\u0012\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001A\u00020\u000F\u0012\u0010\b\u0002\u0010\u0015\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0016\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0019\u001A\u00020\u000F\u00A2\u0006\u0004\b\u001A\u0010\u001BB\u0011\b\u0016\u0012\u0006\u0010\u001D\u001A\u00020\u001C\u00A2\u0006\u0004\b\u001A\u0010\u001EJ\u001F\u0010\"\u001A\u00020!2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010 \u001A\u00020\u001FH\u0016\u00A2\u0006\u0004\b\"\u0010#J\u000F\u0010$\u001A\u00020\u001FH\u0016\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010&\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b&\u0010\'J\u0012\u0010(\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b(\u0010)J\u0012\u0010*\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0004\b*\u0010+J\u0010\u0010,\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b,\u0010\'J\u0012\u0010-\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b-\u0010)J\u0012\u0010.\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b.\u0010)J\u0012\u0010/\u001A\u0004\u0018\u00010\u000BH\u00C6\u0003\u00A2\u0006\u0004\b/\u00100J\u0010\u00101\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b1\u0010\'J\u0010\u00102\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b2\u0010\'J\u0010\u00103\u001A\u00020\u000FH\u00C6\u0003\u00A2\u0006\u0004\b3\u00104J\u0012\u00105\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b5\u0010)J\u0010\u00106\u001A\u00020\u000FH\u00C6\u0003\u00A2\u0006\u0004\b6\u00104J\u0018\u00107\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u00C6\u0003\u00A2\u0006\u0004\b7\u00108J\u0018\u00109\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0013H\u00C6\u0003\u00A2\u0006\u0004\b9\u00108J\u0018\u0010:\u001A\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013H\u00C6\u0003\u00A2\u0006\u0004\b:\u00108J\u0010\u0010;\u001A\u00020\u000FH\u00C6\u0003\u00A2\u0006\u0004\b;\u00104J\u00D4\u0001\u0010<\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001A\u00020\u00022\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000B2\b\b\u0002\u0010\r\u001A\u00020\u00022\b\b\u0002\u0010\u000E\u001A\u00020\u00022\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0012\u001A\u00020\u000F2\u0010\b\u0002\u0010\u0015\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0010\b\u0002\u0010\u0016\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\b\b\u0002\u0010\u0019\u001A\u00020\u000FH\u00C6\u0001\u00A2\u0006\u0004\b<\u0010=J\u0010\u0010>\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b>\u0010)J\u0010\u0010?\u001A\u00020\u001FH\u00D6\u0001\u00A2\u0006\u0004\b?\u0010%J\u001A\u0010B\u001A\u00020\u000F2\b\u0010A\u001A\u0004\u0018\u00010@H\u00D6\u0003\u00A2\u0006\u0004\bB\u0010CR\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010D\u001A\u0004\bE\u0010\'R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010F\u001A\u0004\bG\u0010)R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010H\u001A\u0004\bI\u0010+R\u0017\u0010\b\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\b\u0010D\u001A\u0004\bJ\u0010\'R\u0019\u0010\t\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\t\u0010F\u001A\u0004\bK\u0010)R\u0019\u0010\n\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\n\u0010F\u001A\u0004\bL\u0010)R\u0019\u0010\f\u001A\u0004\u0018\u00010\u000B8\u0006\u00A2\u0006\f\n\u0004\b\f\u0010M\u001A\u0004\bN\u00100R\u0017\u0010\r\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\r\u0010D\u001A\u0004\bO\u0010\'R\u0017\u0010\u000E\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010D\u001A\u0004\bP\u0010\'R\u0017\u0010\u0010\u001A\u00020\u000F8\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010Q\u001A\u0004\bR\u00104R\u0019\u0010\u0011\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010F\u001A\u0004\bS\u0010)R\u0017\u0010\u0012\u001A\u00020\u000F8\u0006\u00A2\u0006\f\n\u0004\b\u0012\u0010Q\u001A\u0004\b\u0012\u00104R\u001F\u0010\u0015\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0015\u0010T\u001A\u0004\bU\u00108R\u001F\u0010\u0016\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010T\u001A\u0004\bV\u00108R\u001F\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0018\u0010T\u001A\u0004\bW\u00108R\u0017\u0010\u0019\u001A\u00020\u000F8\u0006\u00A2\u0006\f\n\u0004\b\u0019\u0010Q\u001A\u0004\bX\u00104\u00A8\u0006Z"}, d2 = {"Lcom/kakao/tv/player/models/impression/Clip;", "Landroid/os/Parcelable;", "", "id", "", "description", "Lcom/kakao/tv/player/models/enums/ClipStatus;", "status", "duration", "thumbnailUrl", "coverThumbnailUrl", "Lcom/kakao/tv/common/model/AgeType;", "ageLimit", "playCount", "commentCount", "", "wasLive", "createTime", "isVertical", "", "Lcom/kakao/tv/player/models/impression/ClipChapterThumnail;", "clipChapterThumbnailList", "tagList", "Lcom/kakao/tv/player/models/Output;", "videoOutputList", "adultThumbnail", "<init>", "(JLjava/lang/String;Lcom/kakao/tv/player/models/enums/ClipStatus;JLjava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/AgeType;JJZLjava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Lcom/kakao/tv/player/models/enums/ClipStatus;", "component4", "component5", "component6", "component7", "()Lcom/kakao/tv/common/model/AgeType;", "component8", "component9", "component10", "()Z", "component11", "component12", "component13", "()Ljava/util/List;", "component14", "component15", "component16", "copy", "(JLjava/lang/String;Lcom/kakao/tv/player/models/enums/ClipStatus;JLjava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/AgeType;JJZLjava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Z)Lcom/kakao/tv/player/models/impression/Clip;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/String;", "getDescription", "Lcom/kakao/tv/player/models/enums/ClipStatus;", "getStatus", "getDuration", "getThumbnailUrl", "getCoverThumbnailUrl", "Lcom/kakao/tv/common/model/AgeType;", "getAgeLimit", "getPlayCount", "getCommentCount", "Z", "getWasLive", "getCreateTime", "Ljava/util/List;", "getClipChapterThumbnailList", "getTagList", "getVideoOutputList", "getAdultThumbnail", "CREATOR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class Clip implements Parcelable {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0006H\u0016J\u001D\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/impression/Clip$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/tv/player/models/impression/Clip;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/kakao/tv/player/models/impression/Clip;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class CREATOR implements Parcelable.Creator {
        private CREATOR() {
            super();
        }

        public CREATOR(s s0) {
            this();
        }

        public Clip createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new Clip(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public Clip[] newArray(int v) {
            return new Clip[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final CREATOR CREATOR;
    private final boolean adultThumbnail;
    private final AgeType ageLimit;
    private final List clipChapterThumbnailList;
    private final long commentCount;
    private final String coverThumbnailUrl;
    private final String createTime;
    private final String description;
    private final long duration;
    private final long id;
    private final boolean isVertical;
    private final long playCount;
    private final ClipStatus status;
    private final List tagList;
    private final String thumbnailUrl;
    private final List videoOutputList;
    private final boolean wasLive;

    static {
        Clip.CREATOR = new CREATOR(null);
    }

    public Clip() {
        this(0L, null, null, 0L, null, null, null, 0L, 0L, false, null, false, null, null, null, false, 0xFFFF, null);
    }

    public Clip(long v, String s, ClipStatus clipStatus0, long v1, String s1, String s2, AgeType ageType0, long v2, long v3, boolean z, String s3, boolean z1, List list0, List list1, List list2, boolean z2) {
        super();
        this.id = v;
        this.description = s;
        this.status = clipStatus0;
        this.duration = v1;
        this.thumbnailUrl = s1;
        this.coverThumbnailUrl = s2;
        this.ageLimit = ageType0;
        this.playCount = v2;
        this.commentCount = v3;
        this.wasLive = z;
        this.createTime = s3;
        this.isVertical = z1;
        this.clipChapterThumbnailList = list0;
        this.tagList = list1;
        this.videoOutputList = list2;
        this.adultThumbnail = z2;
    }

    public Clip(long v, String s, ClipStatus clipStatus0, long v1, String s1, String s2, AgeType ageType0, long v2, long v3, boolean z, String s3, boolean z1, List list0, List list1, List list2, boolean z2, int v4, s s4) {
        this(((v4 & 1) == 0 ? v : 0L), ((v4 & 2) == 0 ? s : null), ((v4 & 4) == 0 ? clipStatus0 : null), ((v4 & 8) == 0 ? v1 : 0L), ((v4 & 16) == 0 ? s1 : null), ((v4 & 0x20) == 0 ? s2 : null), ((v4 & 0x40) == 0 ? ageType0 : null), ((v4 & 0x80) == 0 ? v2 : 0L), ((v4 & 0x100) == 0 ? v3 : 0L), ((v4 & 0x200) == 0 ? z : false), ((v4 & 0x400) == 0 ? s3 : null), ((v4 & 0x800) == 0 ? z1 : false), ((v4 & 0x1000) == 0 ? list0 : null), ((v4 & 0x2000) == 0 ? list1 : null), ((v4 & 0x4000) == 0 ? list2 : null), ((v4 & 0x8000) == 0 ? z2 : false));
    }

    public Clip(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        this(parcel0.readLong(), parcel0.readString(), ((ClipStatus)b0.getOrNull(ClipStatus.values(), parcel0.readInt())), parcel0.readLong(), parcel0.readString(), parcel0.readString(), ((AgeType)b0.getOrNull(AgeType.values(), parcel0.readInt())), parcel0.readLong(), parcel0.readLong(), parcel0.readByte() != 0, parcel0.readString(), parcel0.readByte() != 0, parcel0.createTypedArrayList(ClipChapterThumnail.CREATOR), parcel0.createStringArrayList(), parcel0.createTypedArrayList(Output.CREATOR), parcel0.readByte() != 0);
    }

    public final long component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.wasLive;
    }

    public final String component11() {
        return this.createTime;
    }

    public final boolean component12() {
        return this.isVertical;
    }

    public final List component13() {
        return this.clipChapterThumbnailList;
    }

    public final List component14() {
        return this.tagList;
    }

    public final List component15() {
        return this.videoOutputList;
    }

    public final boolean component16() {
        return this.adultThumbnail;
    }

    public final String component2() {
        return this.description;
    }

    public final ClipStatus component3() {
        return this.status;
    }

    public final long component4() {
        return this.duration;
    }

    public final String component5() {
        return this.thumbnailUrl;
    }

    public final String component6() {
        return this.coverThumbnailUrl;
    }

    public final AgeType component7() {
        return this.ageLimit;
    }

    public final long component8() {
        return this.playCount;
    }

    public final long component9() {
        return this.commentCount;
    }

    public final Clip copy(long v, String s, ClipStatus clipStatus0, long v1, String s1, String s2, AgeType ageType0, long v2, long v3, boolean z, String s3, boolean z1, List list0, List list1, List list2, boolean z2) {
        return new Clip(v, s, clipStatus0, v1, s1, s2, ageType0, v2, v3, z, s3, z1, list0, list1, list2, z2);
    }

    public static Clip copy$default(Clip clip0, long v, String s, ClipStatus clipStatus0, long v1, String s1, String s2, AgeType ageType0, long v2, long v3, boolean z, String s3, boolean z1, List list0, List list1, List list2, boolean z2, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : clip0.id;
        String s4 = (v4 & 2) == 0 ? s : clip0.description;
        ClipStatus clipStatus1 = (v4 & 4) == 0 ? clipStatus0 : clip0.status;
        long v6 = (v4 & 8) == 0 ? v1 : clip0.duration;
        String s5 = (v4 & 16) == 0 ? s1 : clip0.thumbnailUrl;
        String s6 = (v4 & 0x20) == 0 ? s2 : clip0.coverThumbnailUrl;
        AgeType ageType1 = (v4 & 0x40) == 0 ? ageType0 : clip0.ageLimit;
        long v7 = (v4 & 0x80) == 0 ? v2 : clip0.playCount;
        long v8 = (v4 & 0x100) == 0 ? v3 : clip0.commentCount;
        boolean z3 = (v4 & 0x200) == 0 ? z : clip0.wasLive;
        String s7 = (v4 & 0x400) == 0 ? s3 : clip0.createTime;
        boolean z4 = (v4 & 0x800) == 0 ? z1 : clip0.isVertical;
        List list3 = (v4 & 0x1000) == 0 ? list0 : clip0.clipChapterThumbnailList;
        List list4 = (v4 & 0x2000) == 0 ? list1 : clip0.tagList;
        List list5 = (v4 & 0x4000) == 0 ? list2 : clip0.videoOutputList;
        return (v4 & 0x8000) == 0 ? clip0.copy(v5, s4, clipStatus1, v6, s5, s6, ageType1, v7, v8, z3, s7, z4, list3, list4, list5, z2) : clip0.copy(v5, s4, clipStatus1, v6, s5, s6, ageType1, v7, v8, z3, s7, z4, list3, list4, list5, clip0.adultThumbnail);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 中等(100)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof Clip && this.id == ((Clip)object0).id && A.areEqual(this.description, ((Clip)object0).description) && A.areEqual(this.status, ((Clip)object0).status) && this.duration == ((Clip)object0).duration && A.areEqual(this.thumbnailUrl, ((Clip)object0).thumbnailUrl) && A.areEqual(this.coverThumbnailUrl, ((Clip)object0).coverThumbnailUrl) && A.areEqual(this.ageLimit, ((Clip)object0).ageLimit) && this.playCount == ((Clip)object0).playCount && this.commentCount == ((Clip)object0).commentCount && this.wasLive == ((Clip)object0).wasLive && A.areEqual(this.createTime, ((Clip)object0).createTime) && this.isVertical == ((Clip)object0).isVertical && A.areEqual(this.clipChapterThumbnailList, ((Clip)object0).clipChapterThumbnailList) && A.areEqual(this.tagList, ((Clip)object0).tagList) && A.areEqual(this.videoOutputList, ((Clip)object0).videoOutputList) && this.adultThumbnail == ((Clip)object0).adultThumbnail;
    }

    public final boolean getAdultThumbnail() {
        return this.adultThumbnail;
    }

    public final AgeType getAgeLimit() {
        return this.ageLimit;
    }

    public final List getClipChapterThumbnailList() {
        return this.clipChapterThumbnailList;
    }

    public final long getCommentCount() {
        return this.commentCount;
    }

    public final String getCoverThumbnailUrl() {
        return this.coverThumbnailUrl;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getDescription() {
        return this.description;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getId() {
        return this.id;
    }

    public final long getPlayCount() {
        return this.playCount;
    }

    public final ClipStatus getStatus() {
        return this.status;
    }

    public final List getTagList() {
        return this.tagList;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final List getVideoOutputList() {
        return this.videoOutputList;
    }

    public final boolean getWasLive() {
        return this.wasLive;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = a.c(a.c((((a.c(((Long.hashCode(this.id) * 0x1F + (this.description == null ? 0 : this.description.hashCode())) * 0x1F + (this.status == null ? 0 : this.status.hashCode())) * 0x1F, 0x1F, this.duration) + (this.thumbnailUrl == null ? 0 : this.thumbnailUrl.hashCode())) * 0x1F + (this.coverThumbnailUrl == null ? 0 : this.coverThumbnailUrl.hashCode())) * 0x1F + (this.ageLimit == null ? 0 : this.ageLimit.hashCode())) * 0x1F, 0x1F, this.playCount), 0x1F, this.commentCount);
        int v2 = this.wasLive;
        int v3 = 1;
        if(v2) {
            v2 = 1;
        }
        int v4 = this.createTime == null ? 0 : this.createTime.hashCode();
        int v5 = this.isVertical;
        if(v5) {
            v5 = 1;
        }
        int v6 = this.clipChapterThumbnailList == null ? 0 : this.clipChapterThumbnailList.hashCode();
        int v7 = this.tagList == null ? 0 : this.tagList.hashCode();
        List list0 = this.videoOutputList;
        if(list0 != null) {
            v = list0.hashCode();
        }
        if(!this.adultThumbnail) {
            v3 = false;
        }
        return ((((((v1 + v2) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v) * 0x1F + v3;
    }

    public final boolean isVertical() {
        return this.isVertical;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Clip(id=");
        stringBuilder0.append(this.id);
        stringBuilder0.append(", description=");
        stringBuilder0.append(this.description);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", duration=");
        stringBuilder0.append(this.duration);
        stringBuilder0.append(", thumbnailUrl=");
        stringBuilder0.append(this.thumbnailUrl);
        stringBuilder0.append(", coverThumbnailUrl=");
        stringBuilder0.append(this.coverThumbnailUrl);
        stringBuilder0.append(", ageLimit=");
        stringBuilder0.append(this.ageLimit);
        stringBuilder0.append(", playCount=");
        stringBuilder0.append(this.playCount);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(", wasLive=");
        stringBuilder0.append(this.wasLive);
        stringBuilder0.append(", createTime=");
        stringBuilder0.append(this.createTime);
        stringBuilder0.append(", isVertical=");
        stringBuilder0.append(this.isVertical);
        stringBuilder0.append(", clipChapterThumbnailList=");
        stringBuilder0.append(this.clipChapterThumbnailList);
        stringBuilder0.append(", tagList=");
        stringBuilder0.append(this.tagList);
        stringBuilder0.append(", videoOutputList=");
        stringBuilder0.append(this.videoOutputList);
        stringBuilder0.append(", adultThumbnail=");
        return z.l(stringBuilder0, this.adultThumbnail, ")");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "parcel");
        parcel0.writeLong(this.id);
        parcel0.writeString(this.description);
        int v1 = -1;
        parcel0.writeInt((this.status == null ? -1 : this.status.ordinal()));
        parcel0.writeLong(this.duration);
        parcel0.writeString(this.thumbnailUrl);
        parcel0.writeString(this.coverThumbnailUrl);
        AgeType ageType0 = this.ageLimit;
        if(ageType0 != null) {
            v1 = ageType0.ordinal();
        }
        parcel0.writeInt(v1);
        parcel0.writeLong(this.playCount);
        parcel0.writeLong(this.commentCount);
        parcel0.writeByte(((byte)this.wasLive));
        parcel0.writeString(this.createTime);
        parcel0.writeByte(((byte)this.isVertical));
        parcel0.writeTypedList(this.clipChapterThumbnailList);
        parcel0.writeStringList(this.tagList);
        parcel0.writeTypedList(this.videoOutputList);
        parcel0.writeByte(((byte)this.adultThumbnail));
    }
}

