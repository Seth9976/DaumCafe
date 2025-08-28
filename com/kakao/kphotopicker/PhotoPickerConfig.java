package com.kakao.kphotopicker;

import B.e;
import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import com.kakao.kphotopicker.loader.GalleryType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\'\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b2\b\u0087\b\u0018\u0000 \u0081\u00012\u00020\u0001:\u0002\u0081\u0001B\u00C3\u0001\b\u0000\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u0012\b\b\u0002\u0010\n\u001A\u00020\b\u0012\b\b\u0002\u0010\f\u001A\u00020\u000B\u0012\b\b\u0002\u0010\r\u001A\u00020\u000B\u0012\u000E\b\u0002\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E\u0012\b\b\u0003\u0010\u0011\u001A\u00020\u0002\u0012\b\b\u0003\u0010\u0012\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001A\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001A\u00020\u000F\u0012\b\b\u0002\u0010\u0016\u001A\u00020\u000F\u0012\b\b\u0002\u0010\u0017\u001A\u00020\u000F\u0012\b\b\u0002\u0010\u0018\u001A\u00020\u000F\u0012\b\b\u0002\u0010\u0019\u001A\u00020\u000B\u0012\b\b\u0002\u0010\u001A\u001A\u00020\u000B\u00A2\u0006\u0004\b\u001B\u0010\u001CJ?\u0010\u001F\u001A\u00020\u001E2\b\b\u0002\u0010\u0015\u001A\u00020\u000F2\b\b\u0002\u0010\u0016\u001A\u00020\u000F2\b\b\u0002\u0010\u0017\u001A\u00020\u000F2\b\b\u0002\u0010\u0018\u001A\u00020\u000F2\b\b\u0002\u0010\u001D\u001A\u00020\u000B\u00A2\u0006\u0004\b\u001F\u0010 J\u0015\u0010$\u001A\u00020#2\u0006\u0010\"\u001A\u00020!\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010(\u001A\u00020\u0002H\u00C0\u0003\u00A2\u0006\u0004\b&\u0010\'J\u0010\u0010*\u001A\u00020\u0002H\u00C0\u0003\u00A2\u0006\u0004\b)\u0010\'J\u0010\u0010,\u001A\u00020\u0002H\u00C0\u0003\u00A2\u0006\u0004\b+\u0010\'J\u0010\u0010-\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b-\u0010.J\u0010\u0010/\u001A\u00020\bH\u00C6\u0003\u00A2\u0006\u0004\b/\u00100J\u0010\u00101\u001A\u00020\bH\u00C6\u0003\u00A2\u0006\u0004\b1\u00100J\u0010\u00102\u001A\u00020\u000BH\u00C6\u0003\u00A2\u0006\u0004\b2\u00103J\u0010\u00104\u001A\u00020\u000BH\u00C6\u0003\u00A2\u0006\u0004\b4\u00103J\u0016\u00105\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000EH\u00C6\u0003\u00A2\u0006\u0004\b5\u00106J\u0010\u00107\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b7\u0010\'J\u0010\u00108\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b8\u0010\'J\u0010\u00109\u001A\u00020\u0013H\u00C6\u0003\u00A2\u0006\u0004\b9\u0010:J\u0010\u0010=\u001A\u00020\u000FH\u00C0\u0003\u00A2\u0006\u0004\b;\u0010<J\u0010\u0010?\u001A\u00020\u000FH\u00C0\u0003\u00A2\u0006\u0004\b>\u0010<J\u0010\u0010A\u001A\u00020\u000FH\u00C0\u0003\u00A2\u0006\u0004\b@\u0010<J\u0010\u0010C\u001A\u00020\u000FH\u00C0\u0003\u00A2\u0006\u0004\bB\u0010<J\u0010\u0010E\u001A\u00020\u000BH\u00C0\u0003\u00A2\u0006\u0004\bD\u00103J\u0010\u0010F\u001A\u00020\u000BH\u00C6\u0003\u00A2\u0006\u0004\bF\u00103J\u00CA\u0001\u0010G\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00022\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\b2\b\b\u0002\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\r\u001A\u00020\u000B2\u000E\b\u0002\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E2\b\b\u0003\u0010\u0011\u001A\u00020\u00022\b\b\u0003\u0010\u0012\u001A\u00020\u00022\b\b\u0002\u0010\u0014\u001A\u00020\u00132\b\b\u0002\u0010\u0015\u001A\u00020\u000F2\b\b\u0002\u0010\u0016\u001A\u00020\u000F2\b\b\u0002\u0010\u0017\u001A\u00020\u000F2\b\b\u0002\u0010\u0018\u001A\u00020\u000F2\b\b\u0002\u0010\u0019\u001A\u00020\u000B2\b\b\u0002\u0010\u001A\u001A\u00020\u000BH\u00C6\u0001\u00A2\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001A\u00020\u000FH\u00D6\u0001\u00A2\u0006\u0004\bI\u0010<J\u0010\u0010J\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\bJ\u0010\'J\u001A\u0010M\u001A\u00020\u000B2\b\u0010L\u001A\u0004\u0018\u00010KH\u00D6\u0003\u00A2\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\bO\u0010\'J \u0010S\u001A\u00020\u001E2\u0006\u0010Q\u001A\u00020P2\u0006\u0010R\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\bS\u0010TR\u001A\u0010\u0003\u001A\u00020\u00028\u0000X\u0080\u0004\u00A2\u0006\f\n\u0004\b\u0003\u0010U\u001A\u0004\bV\u0010\'R\u001A\u0010\u0004\u001A\u00020\u00028\u0000X\u0080\u0004\u00A2\u0006\f\n\u0004\b\u0004\u0010U\u001A\u0004\bW\u0010\'R\u001A\u0010\u0005\u001A\u00020\u00028\u0000X\u0080\u0004\u00A2\u0006\f\n\u0004\b\u0005\u0010U\u001A\u0004\bX\u0010\'R\"\u0010\u0007\u001A\u00020\u00068\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0007\u0010Y\u001A\u0004\bZ\u0010.\"\u0004\b[\u0010\\R\"\u0010\t\u001A\u00020\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\t\u0010]\u001A\u0004\b^\u00100\"\u0004\b_\u0010`R\"\u0010\n\u001A\u00020\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\n\u0010]\u001A\u0004\ba\u00100\"\u0004\bb\u0010`R\"\u0010\f\u001A\u00020\u000B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\f\u0010c\u001A\u0004\b\f\u00103\"\u0004\bd\u0010eR\"\u0010\r\u001A\u00020\u000B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\r\u0010c\u001A\u0004\b\r\u00103\"\u0004\bf\u0010eR(\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0010\u0010g\u001A\u0004\bh\u00106\"\u0004\bi\u0010jR\"\u0010\u0011\u001A\u00020\u00028\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0011\u0010U\u001A\u0004\bk\u0010\'\"\u0004\bl\u0010mR\"\u0010\u0012\u001A\u00020\u00028\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0012\u0010U\u001A\u0004\bn\u0010\'\"\u0004\bo\u0010mR\"\u0010\u0014\u001A\u00020\u00138\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0014\u0010p\u001A\u0004\bq\u0010:\"\u0004\br\u0010sR\"\u0010\u0015\u001A\u00020\u000F8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\b\u0015\u0010t\u001A\u0004\bu\u0010<\"\u0004\bv\u0010wR\"\u0010\u0016\u001A\u00020\u000F8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\b\u0016\u0010t\u001A\u0004\bx\u0010<\"\u0004\by\u0010wR\"\u0010\u0017\u001A\u00020\u000F8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\b\u0017\u0010t\u001A\u0004\bz\u0010<\"\u0004\b{\u0010wR\"\u0010\u0018\u001A\u00020\u000F8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\b\u0018\u0010t\u001A\u0004\b|\u0010<\"\u0004\b}\u0010wR\"\u0010\u0019\u001A\u00020\u000B8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\b\u0019\u0010c\u001A\u0004\b~\u00103\"\u0004\b\u007F\u0010eR#\u0010\u001A\u001A\u00020\u000B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0013\n\u0004\b\u001A\u0010c\u001A\u0004\b\u001A\u00103\"\u0005\b\u0080\u0001\u0010e\u00A8\u0006\u0082\u0001"}, d2 = {"Lcom/kakao/kphotopicker/PhotoPickerConfig;", "Landroid/os/Parcelable;", "", "maxCount", "remainCount", "totalCount", "Lcom/kakao/kphotopicker/loader/GalleryType;", "pickerType", "", "limitPhotoFileSize", "limitVideoFileSize", "", "isEnableImageGrid", "isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid", "", "", "excludeMimeTypes", "totalImageCountLimitRes", "totalVideoCountLimitRes", "Lcom/kakao/kphotopicker/FileSizeToastType;", "videoFileSizeToastType", "serviceKey", "serviceDomain", "serviceReferrer", "serviceVersionName", "isEditorTrackerEnabled", "isDebugMode", "<init>", "(IIILcom/kakao/kphotopicker/loader/GalleryType;JJZZLjava/util/List;IILcom/kakao/kphotopicker/FileSizeToastType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "isEnabled", "Lkotlin/L;", "editorTracker", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "buildIntent", "(Landroid/content/Context;)Landroid/content/Intent;", "component1$kphotopicker_release", "()I", "component1", "component2$kphotopicker_release", "component2", "component3$kphotopicker_release", "component3", "component4", "()Lcom/kakao/kphotopicker/loader/GalleryType;", "component5", "()J", "component6", "component7", "()Z", "component8", "component9", "()Ljava/util/List;", "component10", "component11", "component12", "()Lcom/kakao/kphotopicker/FileSizeToastType;", "component13$kphotopicker_release", "()Ljava/lang/String;", "component13", "component14$kphotopicker_release", "component14", "component15$kphotopicker_release", "component15", "component16$kphotopicker_release", "component16", "component17$kphotopicker_release", "component17", "component18", "copy", "(IIILcom/kakao/kphotopicker/loader/GalleryType;JJZZLjava/util/List;IILcom/kakao/kphotopicker/FileSizeToastType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/kakao/kphotopicker/PhotoPickerConfig;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getMaxCount$kphotopicker_release", "getRemainCount$kphotopicker_release", "getTotalCount$kphotopicker_release", "Lcom/kakao/kphotopicker/loader/GalleryType;", "getPickerType", "setPickerType", "(Lcom/kakao/kphotopicker/loader/GalleryType;)V", "J", "getLimitPhotoFileSize", "setLimitPhotoFileSize", "(J)V", "getLimitVideoFileSize", "setLimitVideoFileSize", "Z", "setEnableImageGrid", "(Z)V", "setOpeningThisKPhotoPickerToAddMoreImagesInImageGrid", "Ljava/util/List;", "getExcludeMimeTypes", "setExcludeMimeTypes", "(Ljava/util/List;)V", "getTotalImageCountLimitRes", "setTotalImageCountLimitRes", "(I)V", "getTotalVideoCountLimitRes", "setTotalVideoCountLimitRes", "Lcom/kakao/kphotopicker/FileSizeToastType;", "getVideoFileSizeToastType", "setVideoFileSizeToastType", "(Lcom/kakao/kphotopicker/FileSizeToastType;)V", "Ljava/lang/String;", "getServiceKey$kphotopicker_release", "setServiceKey$kphotopicker_release", "(Ljava/lang/String;)V", "getServiceDomain$kphotopicker_release", "setServiceDomain$kphotopicker_release", "getServiceReferrer$kphotopicker_release", "setServiceReferrer$kphotopicker_release", "getServiceVersionName$kphotopicker_release", "setServiceVersionName$kphotopicker_release", "isEditorTrackerEnabled$kphotopicker_release", "setEditorTrackerEnabled$kphotopicker_release", "setDebugMode", "Companion", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PhotoPickerConfig implements Parcelable {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006J\u0016\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/kakao/kphotopicker/PhotoPickerConfig$Companion;", "", "()V", "create", "Lcom/kakao/kphotopicker/PhotoPickerConfig;", "maxCount", "", "remainCount", "totalCount", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final PhotoPickerConfig create(int v) {
            return v <= 0 ? new PhotoPickerConfig(1, 0, 0, null, 0L, 0L, false, false, null, 0, 0, null, null, null, null, null, false, false, 0x3FFFE, null) : new PhotoPickerConfig(v, 0, 0, null, 0L, 0L, false, false, null, 0, 0, null, null, null, null, null, false, false, 0x3FFFE, null);
        }

        public final PhotoPickerConfig create(int v, int v1) {
            return v <= 0 || v1 <= 0 ? new PhotoPickerConfig(1, 0, 0, null, 0L, 0L, false, false, null, 0, 0, null, null, null, null, null, false, false, 0x3FFF8, null) : new PhotoPickerConfig(1, v, v1, null, 0L, 0L, false, false, null, 0, 0, null, null, null, null, null, false, false, 0x3FFF8, null);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final PhotoPickerConfig createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            int v = parcel0.readInt();
            int v1 = parcel0.readInt();
            int v2 = parcel0.readInt();
            GalleryType galleryType0 = GalleryType.valueOf(parcel0.readString());
            long v3 = parcel0.readLong();
            long v4 = parcel0.readLong();
            boolean z = parcel0.readInt() != 0;
            boolean z1 = parcel0.readInt() != 0;
            ArrayList arrayList0 = parcel0.createStringArrayList();
            int v5 = parcel0.readInt();
            int v6 = parcel0.readInt();
            FileSizeToastType fileSizeToastType0 = FileSizeToastType.valueOf(parcel0.readString());
            String s = parcel0.readString();
            String s1 = parcel0.readString();
            String s2 = parcel0.readString();
            String s3 = parcel0.readString();
            boolean z2 = parcel0.readInt() != 0;
            return parcel0.readInt() == 0 ? new PhotoPickerConfig(v, v1, v2, galleryType0, v3, v4, z, z1, arrayList0, v5, v6, fileSizeToastType0, s, s1, s2, s3, z2, false) : new PhotoPickerConfig(v, v1, v2, galleryType0, v3, v4, z, z1, arrayList0, v5, v6, fileSizeToastType0, s, s1, s2, s3, z2, true);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final PhotoPickerConfig[] newArray(int v) {
            return new PhotoPickerConfig[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private List excludeMimeTypes;
    private boolean isDebugMode;
    private boolean isEditorTrackerEnabled;
    private boolean isEnableImageGrid;
    private boolean isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid;
    private long limitPhotoFileSize;
    private long limitVideoFileSize;
    private final int maxCount;
    private GalleryType pickerType;
    private final int remainCount;
    private String serviceDomain;
    private String serviceKey;
    private String serviceReferrer;
    private String serviceVersionName;
    private final int totalCount;
    private int totalImageCountLimitRes;
    private int totalVideoCountLimitRes;
    private FileSizeToastType videoFileSizeToastType;

    static {
        PhotoPickerConfig.Companion = new Companion(null);
        PhotoPickerConfig.CREATOR = new Creator();
    }

    public PhotoPickerConfig() {
        this(0, 0, 0, null, 0L, 0L, false, false, null, 0, 0, null, null, null, null, null, false, false, 0x3FFFF, null);
    }

    public PhotoPickerConfig(int v, int v1, int v2, GalleryType galleryType0, long v3, long v4, boolean z, boolean z1, List list0, int v5, int v6, FileSizeToastType fileSizeToastType0, String s, String s1, String s2, String s3, boolean z2, boolean z3) {
        A.checkNotNullParameter(galleryType0, "pickerType");
        A.checkNotNullParameter(list0, "excludeMimeTypes");
        A.checkNotNullParameter(fileSizeToastType0, "videoFileSizeToastType");
        A.checkNotNullParameter(s, "serviceKey");
        A.checkNotNullParameter(s1, "serviceDomain");
        A.checkNotNullParameter(s2, "serviceReferrer");
        A.checkNotNullParameter(s3, "serviceVersionName");
        super();
        this.maxCount = v;
        this.remainCount = v1;
        this.totalCount = v2;
        this.pickerType = galleryType0;
        this.limitPhotoFileSize = v3;
        this.limitVideoFileSize = v4;
        this.isEnableImageGrid = z;
        this.isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid = z1;
        this.excludeMimeTypes = list0;
        this.totalImageCountLimitRes = v5;
        this.totalVideoCountLimitRes = v6;
        this.videoFileSizeToastType = fileSizeToastType0;
        this.serviceKey = s;
        this.serviceDomain = s1;
        this.serviceReferrer = s2;
        this.serviceVersionName = s3;
        this.isEditorTrackerEnabled = z2;
        this.isDebugMode = z3;
    }

    public PhotoPickerConfig(int v, int v1, int v2, GalleryType galleryType0, long v3, long v4, boolean z, boolean z1, List list0, int v5, int v6, FileSizeToastType fileSizeToastType0, String s, String s1, String s2, String s3, boolean z2, boolean z3, int v7, s s4) {
        this(((v7 & 1) == 0 ? v : 1), ((v7 & 2) == 0 ? v1 : 0), ((v7 & 4) == 0 ? v2 : 0), ((v7 & 8) == 0 ? galleryType0 : GalleryType.AllMedia), ((v7 & 16) == 0 ? v3 : -1L), ((v7 & 0x20) == 0 ? v4 : -1L), ((v7 & 0x40) == 0 ? z : false), ((v7 & 0x80) == 0 ? z1 : false), ((v7 & 0x100) == 0 ? list0 : h0.emptyList()), ((v7 & 0x200) == 0 ? v5 : string.toast_image_limit_selection_once), ((v7 & 0x400) == 0 ? v6 : string.toast_video_limit_selection_total), ((v7 & 0x800) == 0 ? fileSizeToastType0 : FileSizeToastType.MB), ((v7 & 0x1000) == 0 ? s : ""), ((v7 & 0x2000) == 0 ? s1 : ""), ((v7 & 0x4000) == 0 ? s2 : ""), ((v7 & 0x8000) == 0 ? s3 : ""), ((v7 & 0x10000) == 0 ? z2 : true), ((v7 & 0x20000) == 0 ? z3 : false));
    }

    public final Intent buildIntent(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = new Intent(context0, PhotoPickerActivity.class);
        intent0.putExtra("CONFIG", this);
        return intent0;
    }

    public final int component1$kphotopicker_release() {
        return this.maxCount;
    }

    public final int component10() {
        return this.totalImageCountLimitRes;
    }

    public final int component11() {
        return this.totalVideoCountLimitRes;
    }

    public final FileSizeToastType component12() {
        return this.videoFileSizeToastType;
    }

    public final String component13$kphotopicker_release() {
        return this.serviceKey;
    }

    public final String component14$kphotopicker_release() {
        return this.serviceDomain;
    }

    public final String component15$kphotopicker_release() {
        return this.serviceReferrer;
    }

    public final String component16$kphotopicker_release() {
        return this.serviceVersionName;
    }

    public final boolean component17$kphotopicker_release() {
        return this.isEditorTrackerEnabled;
    }

    public final boolean component18() {
        return this.isDebugMode;
    }

    public final int component2$kphotopicker_release() {
        return this.remainCount;
    }

    public final int component3$kphotopicker_release() {
        return this.totalCount;
    }

    public final GalleryType component4() {
        return this.pickerType;
    }

    public final long component5() {
        return this.limitPhotoFileSize;
    }

    public final long component6() {
        return this.limitVideoFileSize;
    }

    public final boolean component7() {
        return this.isEnableImageGrid;
    }

    public final boolean component8() {
        return this.isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid;
    }

    public final List component9() {
        return this.excludeMimeTypes;
    }

    public final PhotoPickerConfig copy(int v, int v1, int v2, GalleryType galleryType0, long v3, long v4, boolean z, boolean z1, List list0, int v5, int v6, FileSizeToastType fileSizeToastType0, String s, String s1, String s2, String s3, boolean z2, boolean z3) {
        A.checkNotNullParameter(galleryType0, "pickerType");
        A.checkNotNullParameter(list0, "excludeMimeTypes");
        A.checkNotNullParameter(fileSizeToastType0, "videoFileSizeToastType");
        A.checkNotNullParameter(s, "serviceKey");
        A.checkNotNullParameter(s1, "serviceDomain");
        A.checkNotNullParameter(s2, "serviceReferrer");
        A.checkNotNullParameter(s3, "serviceVersionName");
        return new PhotoPickerConfig(v, v1, v2, galleryType0, v3, v4, z, z1, list0, v5, v6, fileSizeToastType0, s, s1, s2, s3, z2, z3);
    }

    public static PhotoPickerConfig copy$default(PhotoPickerConfig photoPickerConfig0, int v, int v1, int v2, GalleryType galleryType0, long v3, long v4, boolean z, boolean z1, List list0, int v5, int v6, FileSizeToastType fileSizeToastType0, String s, String s1, String s2, String s3, boolean z2, boolean z3, int v7, Object object0) {
        int v8 = (v7 & 1) == 0 ? v : photoPickerConfig0.maxCount;
        int v9 = (v7 & 2) == 0 ? v1 : photoPickerConfig0.remainCount;
        int v10 = (v7 & 4) == 0 ? v2 : photoPickerConfig0.totalCount;
        GalleryType galleryType1 = (v7 & 8) == 0 ? galleryType0 : photoPickerConfig0.pickerType;
        long v11 = (v7 & 16) == 0 ? v3 : photoPickerConfig0.limitPhotoFileSize;
        long v12 = (v7 & 0x20) == 0 ? v4 : photoPickerConfig0.limitVideoFileSize;
        boolean z4 = (v7 & 0x40) == 0 ? z : photoPickerConfig0.isEnableImageGrid;
        boolean z5 = (v7 & 0x80) == 0 ? z1 : photoPickerConfig0.isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid;
        List list1 = (v7 & 0x100) == 0 ? list0 : photoPickerConfig0.excludeMimeTypes;
        int v13 = (v7 & 0x200) == 0 ? v5 : photoPickerConfig0.totalImageCountLimitRes;
        int v14 = (v7 & 0x400) == 0 ? v6 : photoPickerConfig0.totalVideoCountLimitRes;
        FileSizeToastType fileSizeToastType1 = (v7 & 0x800) == 0 ? fileSizeToastType0 : photoPickerConfig0.videoFileSizeToastType;
        String s4 = (v7 & 0x1000) == 0 ? s : photoPickerConfig0.serviceKey;
        String s5 = (v7 & 0x2000) == 0 ? s1 : photoPickerConfig0.serviceDomain;
        String s6 = (v7 & 0x4000) == 0 ? s2 : photoPickerConfig0.serviceReferrer;
        String s7 = (v7 & 0x8000) == 0 ? s3 : photoPickerConfig0.serviceVersionName;
        boolean z6 = (v7 & 0x10000) == 0 ? z2 : photoPickerConfig0.isEditorTrackerEnabled;
        return (v7 & 0x20000) == 0 ? photoPickerConfig0.copy(v8, v9, v10, galleryType1, v11, v12, z4, z5, list1, v13, v14, fileSizeToastType1, s4, s5, s6, s7, z6, z3) : photoPickerConfig0.copy(v8, v9, v10, galleryType1, v11, v12, z4, z5, list1, v13, v14, fileSizeToastType1, s4, s5, s6, s7, z6, photoPickerConfig0.isDebugMode);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void editorTracker(String s, String s1, String s2, String s3, boolean z) {
        A.checkNotNullParameter(s, "serviceKey");
        A.checkNotNullParameter(s1, "serviceDomain");
        A.checkNotNullParameter(s2, "serviceReferrer");
        A.checkNotNullParameter(s3, "serviceVersionName");
        this.serviceKey = s;
        this.serviceDomain = s1;
        this.serviceReferrer = s2;
        this.serviceVersionName = s3;
        this.isEditorTrackerEnabled = z;
    }

    public static void editorTracker$default(PhotoPickerConfig photoPickerConfig0, String s, String s1, String s2, String s3, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = "";
        }
        if((v & 2) != 0) {
            s1 = "";
        }
        if((v & 4) != 0) {
            s2 = "";
        }
        if((v & 8) != 0) {
            s3 = "";
        }
        if((v & 16) != 0) {
            z = true;
        }
        photoPickerConfig0.editorTracker(s, s1, s2, s3, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PhotoPickerConfig)) {
            return false;
        }
        if(this.maxCount != ((PhotoPickerConfig)object0).maxCount) {
            return false;
        }
        if(this.remainCount != ((PhotoPickerConfig)object0).remainCount) {
            return false;
        }
        if(this.totalCount != ((PhotoPickerConfig)object0).totalCount) {
            return false;
        }
        if(this.pickerType != ((PhotoPickerConfig)object0).pickerType) {
            return false;
        }
        if(this.limitPhotoFileSize != ((PhotoPickerConfig)object0).limitPhotoFileSize) {
            return false;
        }
        if(this.limitVideoFileSize != ((PhotoPickerConfig)object0).limitVideoFileSize) {
            return false;
        }
        if(this.isEnableImageGrid != ((PhotoPickerConfig)object0).isEnableImageGrid) {
            return false;
        }
        if(this.isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid != ((PhotoPickerConfig)object0).isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid) {
            return false;
        }
        if(!A.areEqual(this.excludeMimeTypes, ((PhotoPickerConfig)object0).excludeMimeTypes)) {
            return false;
        }
        if(this.totalImageCountLimitRes != ((PhotoPickerConfig)object0).totalImageCountLimitRes) {
            return false;
        }
        if(this.totalVideoCountLimitRes != ((PhotoPickerConfig)object0).totalVideoCountLimitRes) {
            return false;
        }
        if(this.videoFileSizeToastType != ((PhotoPickerConfig)object0).videoFileSizeToastType) {
            return false;
        }
        if(!A.areEqual(this.serviceKey, ((PhotoPickerConfig)object0).serviceKey)) {
            return false;
        }
        if(!A.areEqual(this.serviceDomain, ((PhotoPickerConfig)object0).serviceDomain)) {
            return false;
        }
        if(!A.areEqual(this.serviceReferrer, ((PhotoPickerConfig)object0).serviceReferrer)) {
            return false;
        }
        if(!A.areEqual(this.serviceVersionName, ((PhotoPickerConfig)object0).serviceVersionName)) {
            return false;
        }
        return this.isEditorTrackerEnabled == ((PhotoPickerConfig)object0).isEditorTrackerEnabled ? this.isDebugMode == ((PhotoPickerConfig)object0).isDebugMode : false;
    }

    public final List getExcludeMimeTypes() {
        return this.excludeMimeTypes;
    }

    public final long getLimitPhotoFileSize() {
        return this.limitPhotoFileSize;
    }

    public final long getLimitVideoFileSize() {
        return this.limitVideoFileSize;
    }

    public final int getMaxCount$kphotopicker_release() {
        return this.maxCount;
    }

    public final GalleryType getPickerType() {
        return this.pickerType;
    }

    public final int getRemainCount$kphotopicker_release() {
        return this.remainCount;
    }

    public final String getServiceDomain$kphotopicker_release() {
        return this.serviceDomain;
    }

    public final String getServiceKey$kphotopicker_release() {
        return this.serviceKey;
    }

    public final String getServiceReferrer$kphotopicker_release() {
        return this.serviceReferrer;
    }

    public final String getServiceVersionName$kphotopicker_release() {
        return this.serviceVersionName;
    }

    public final int getTotalCount$kphotopicker_release() {
        return this.totalCount;
    }

    public final int getTotalImageCountLimitRes() {
        return this.totalImageCountLimitRes;
    }

    public final int getTotalVideoCountLimitRes() {
        return this.totalVideoCountLimitRes;
    }

    public final FileSizeToastType getVideoFileSizeToastType() {
        return this.videoFileSizeToastType;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isDebugMode) + j0.f(j0.e(j0.e(j0.e(j0.e((this.videoFileSizeToastType.hashCode() + j0.c(this.totalVideoCountLimitRes, j0.c(this.totalImageCountLimitRes, j0.i(this.excludeMimeTypes, j0.f(j0.f(a.c(a.c((this.pickerType.hashCode() + j0.c(this.totalCount, j0.c(this.remainCount, this.maxCount * 0x1F, 0x1F), 0x1F)) * 0x1F, 0x1F, this.limitPhotoFileSize), 0x1F, this.limitVideoFileSize), 0x1F, this.isEnableImageGrid), 0x1F, this.isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid), 0x1F), 0x1F), 0x1F)) * 0x1F, 0x1F, this.serviceKey), 0x1F, this.serviceDomain), 0x1F, this.serviceReferrer), 0x1F, this.serviceVersionName), 0x1F, this.isEditorTrackerEnabled);
    }

    public final boolean isDebugMode() {
        return this.isDebugMode;
    }

    public final boolean isEditorTrackerEnabled$kphotopicker_release() {
        return this.isEditorTrackerEnabled;
    }

    public final boolean isEnableImageGrid() {
        return this.isEnableImageGrid;
    }

    public final boolean isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid() {
        return this.isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid;
    }

    public final void setDebugMode(boolean z) {
        this.isDebugMode = z;
    }

    public final void setEditorTrackerEnabled$kphotopicker_release(boolean z) {
        this.isEditorTrackerEnabled = z;
    }

    public final void setEnableImageGrid(boolean z) {
        this.isEnableImageGrid = z;
    }

    public final void setExcludeMimeTypes(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.excludeMimeTypes = list0;
    }

    public final void setLimitPhotoFileSize(long v) {
        this.limitPhotoFileSize = v;
    }

    public final void setLimitVideoFileSize(long v) {
        this.limitVideoFileSize = v;
    }

    public final void setOpeningThisKPhotoPickerToAddMoreImagesInImageGrid(boolean z) {
        this.isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid = z;
    }

    public final void setPickerType(GalleryType galleryType0) {
        A.checkNotNullParameter(galleryType0, "<set-?>");
        this.pickerType = galleryType0;
    }

    public final void setServiceDomain$kphotopicker_release(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.serviceDomain = s;
    }

    public final void setServiceKey$kphotopicker_release(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.serviceKey = s;
    }

    public final void setServiceReferrer$kphotopicker_release(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.serviceReferrer = s;
    }

    public final void setServiceVersionName$kphotopicker_release(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.serviceVersionName = s;
    }

    public final void setTotalImageCountLimitRes(int v) {
        this.totalImageCountLimitRes = v;
    }

    public final void setTotalVideoCountLimitRes(int v) {
        this.totalVideoCountLimitRes = v;
    }

    public final void setVideoFileSizeToastType(FileSizeToastType fileSizeToastType0) {
        A.checkNotNullParameter(fileSizeToastType0, "<set-?>");
        this.videoFileSizeToastType = fileSizeToastType0;
    }

    @Override
    public String toString() {
        GalleryType galleryType0 = this.pickerType;
        long v = this.limitPhotoFileSize;
        long v1 = this.limitVideoFileSize;
        boolean z = this.isEnableImageGrid;
        boolean z1 = this.isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid;
        List list0 = this.excludeMimeTypes;
        int v2 = this.totalImageCountLimitRes;
        int v3 = this.totalVideoCountLimitRes;
        String s = this.serviceKey;
        String s1 = this.serviceDomain;
        String s2 = this.serviceReferrer;
        String s3 = this.serviceVersionName;
        boolean z2 = this.isEditorTrackerEnabled;
        boolean z3 = this.isDebugMode;
        FileSizeToastType fileSizeToastType0 = this.videoFileSizeToastType;
        StringBuilder stringBuilder0 = e.t(this.maxCount, this.remainCount, "PhotoPickerConfig(maxCount=", ", remainCount=", ", totalCount=");
        stringBuilder0.append(this.totalCount);
        stringBuilder0.append(", pickerType=");
        stringBuilder0.append(galleryType0);
        stringBuilder0.append(", limitPhotoFileSize=");
        stringBuilder0.append(v);
        stringBuilder0.append(", limitVideoFileSize=");
        stringBuilder0.append(v1);
        stringBuilder0.append(", isEnableImageGrid=");
        stringBuilder0.append(z);
        stringBuilder0.append(", isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid=");
        stringBuilder0.append(z1);
        stringBuilder0.append(", excludeMimeTypes=");
        stringBuilder0.append(list0);
        stringBuilder0.append(", totalImageCountLimitRes=");
        stringBuilder0.append(v2);
        stringBuilder0.append(", totalVideoCountLimitRes=");
        stringBuilder0.append(v3);
        stringBuilder0.append(", videoFileSizeToastType=");
        stringBuilder0.append(fileSizeToastType0);
        stringBuilder0.append(", serviceKey=");
        z.z(stringBuilder0, s, ", serviceDomain=", s1, ", serviceReferrer=");
        z.z(stringBuilder0, s2, ", serviceVersionName=", s3, ", isEditorTrackerEnabled=");
        stringBuilder0.append(z2);
        stringBuilder0.append(", isDebugMode=");
        stringBuilder0.append(z3);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeInt(this.maxCount);
        parcel0.writeInt(this.remainCount);
        parcel0.writeInt(this.totalCount);
        parcel0.writeString(this.pickerType.name());
        parcel0.writeLong(this.limitPhotoFileSize);
        parcel0.writeLong(this.limitVideoFileSize);
        parcel0.writeInt(((int)this.isEnableImageGrid));
        parcel0.writeInt(((int)this.isOpeningThisKPhotoPickerToAddMoreImagesInImageGrid));
        parcel0.writeStringList(this.excludeMimeTypes);
        parcel0.writeInt(this.totalImageCountLimitRes);
        parcel0.writeInt(this.totalVideoCountLimitRes);
        parcel0.writeString(this.videoFileSizeToastType.name());
        parcel0.writeString(this.serviceKey);
        parcel0.writeString(this.serviceDomain);
        parcel0.writeString(this.serviceReferrer);
        parcel0.writeString(this.serviceVersionName);
        parcel0.writeInt(((int)this.isEditorTrackerEnabled));
        parcel0.writeInt(((int)this.isDebugMode));
    }
}

