package com.kakao.kphotopicker.picker.permission;

import U7.p;
import android.app.Activity;
import com.kakao.kphotopicker.R.string;
import com.kakao.kphotopicker.loader.GalleryType;
import com.kakao.kphotopicker.util.PermissionUtil;
import kotlin.L;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import s0.l;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0080\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B7\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0002\u0012\u0018\u0010\t\u001A\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000BR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001A\u0004\b\r\u0010\u000ER\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000F\u001A\u0004\b\u0010\u0010\u0011R)\u0010\t\u001A\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/kakao/kphotopicker/picker/permission/MediaPermissionAction;", "", "", "titleRes", "descRes", "Lkotlin/Function2;", "Landroid/app/Activity;", "Lcom/kakao/kphotopicker/loader/GalleryType;", "Lkotlin/L;", "onClick", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;LU7/p;)V", "I", "getTitleRes", "()I", "Ljava/lang/Integer;", "getDescRes", "()Ljava/lang/Integer;", "LU7/p;", "getOnClick", "()LU7/p;", "Companion", "SELECT_MORE_MEDIA", "GO_TO_PERMISSION_SETTINGS", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MediaPermissionAction extends Enum {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/kphotopicker/picker/permission/MediaPermissionAction$Companion;", "", "()V", "from", "Lcom/kakao/kphotopicker/picker/permission/MediaPermissionAction;", "ordinal", "", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final MediaPermissionAction from(int v) {
            return MediaPermissionAction.values()[v];
        }
    }

    private static final a $ENTRIES;
    private static final MediaPermissionAction[] $VALUES;
    public static final Companion Companion;
    public static final enum MediaPermissionAction GO_TO_PERMISSION_SETTINGS;
    public static final enum MediaPermissionAction SELECT_MORE_MEDIA;
    private final Integer descRes;
    private final p onClick;
    private final int titleRes;

    private static final MediaPermissionAction[] $values() [...] // Inlined contents

    static {
        MediaPermissionAction.SELECT_MORE_MEDIA = new MediaPermissionAction("SELECT_MORE_MEDIA", 0, string.kphotopicker_item_media_permission_more, null, com.kakao.kphotopicker.picker.permission.MediaPermissionAction.1.INSTANCE, 2, null);
        MediaPermissionAction.GO_TO_PERMISSION_SETTINGS = new MediaPermissionAction("GO_TO_PERMISSION_SETTINGS", 1, string.kphotopicker_item_media_permission_setting_title, string.kphotopicker_item_media_permission_setting_desc, com.kakao.kphotopicker.picker.permission.MediaPermissionAction.2.INSTANCE);
        MediaPermissionAction[] arr_mediaPermissionAction = {MediaPermissionAction.SELECT_MORE_MEDIA, MediaPermissionAction.GO_TO_PERMISSION_SETTINGS};
        MediaPermissionAction.$VALUES = arr_mediaPermissionAction;
        A.checkNotNullParameter(arr_mediaPermissionAction, "entries");
        MediaPermissionAction.$ENTRIES = new EnumEntriesList(arr_mediaPermissionAction);
        MediaPermissionAction.Companion = new Companion(null);
    }

    private MediaPermissionAction(String s, int v, int v1, Integer integer0, p p0) {
        super(s, v);
        this.titleRes = v1;
        this.descRes = integer0;
        this.onClick = p0;
    }

    public MediaPermissionAction(String s, int v, int v1, Integer integer0, p p0, int v2, s s1) {
        if((v2 & 2) != 0) {
            integer0 = null;
        }
        this(s, v, v1, integer0, p0);
    }

    public final Integer getDescRes() {
        return this.descRes;
    }

    public static a getEntries() {
        return MediaPermissionAction.$ENTRIES;
    }

    public final p getOnClick() {
        return this.onClick;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    public static MediaPermissionAction valueOf(String s) {
        return (MediaPermissionAction)Enum.valueOf(MediaPermissionAction.class, s);
    }

    public static MediaPermissionAction[] values() {
        return (MediaPermissionAction[])MediaPermissionAction.$VALUES.clone();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/app/Activity;", "activity", "Lcom/kakao/kphotopicker/loader/GalleryType;", "galleryType", "Lkotlin/L;", "invoke", "(Landroid/app/Activity;Lcom/kakao/kphotopicker/loader/GalleryType;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    final class com.kakao.kphotopicker.picker.permission.MediaPermissionAction.1 extends Lambda implements p {
        public static final com.kakao.kphotopicker.picker.permission.MediaPermissionAction.1 INSTANCE;

        static {
            com.kakao.kphotopicker.picker.permission.MediaPermissionAction.1.INSTANCE = new com.kakao.kphotopicker.picker.permission.MediaPermissionAction.1();
        }

        public com.kakao.kphotopicker.picker.permission.MediaPermissionAction.1() {
            super(2);
        }

        @Override  // U7.p
        public Object invoke(Object object0, Object object1) {
            this.invoke(((Activity)object0), ((GalleryType)object1));
            return L.INSTANCE;
        }

        public final void invoke(Activity activity0, GalleryType galleryType0) {
            A.checkNotNullParameter(activity0, "activity");
            A.checkNotNullParameter(galleryType0, "galleryType");
            l.requestPermissions(activity0, PermissionUtil.INSTANCE.getMediaPermissions(galleryType0), 0x83F);
        }
    }


    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/app/Activity;", "activity", "Lcom/kakao/kphotopicker/loader/GalleryType;", "<anonymous parameter 1>", "Lkotlin/L;", "invoke", "(Landroid/app/Activity;Lcom/kakao/kphotopicker/loader/GalleryType;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    final class com.kakao.kphotopicker.picker.permission.MediaPermissionAction.2 extends Lambda implements p {
        public static final com.kakao.kphotopicker.picker.permission.MediaPermissionAction.2 INSTANCE;

        static {
            com.kakao.kphotopicker.picker.permission.MediaPermissionAction.2.INSTANCE = new com.kakao.kphotopicker.picker.permission.MediaPermissionAction.2();
        }

        public com.kakao.kphotopicker.picker.permission.MediaPermissionAction.2() {
            super(2);
        }

        @Override  // U7.p
        public Object invoke(Object object0, Object object1) {
            this.invoke(((Activity)object0), ((GalleryType)object1));
            return L.INSTANCE;
        }

        public final void invoke(Activity activity0, GalleryType galleryType0) {
            A.checkNotNullParameter(activity0, "activity");
            A.checkNotNullParameter(galleryType0, "<anonymous parameter 1>");
            PermissionUtil.INSTANCE.goToPermissionSettings(activity0);
        }
    }

}

