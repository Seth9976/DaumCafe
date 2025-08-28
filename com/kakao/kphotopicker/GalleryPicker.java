package com.kakao.kphotopicker;

import U7.l;
import android.content.Context;
import android.content.Intent;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001A\u00020\u00102\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B2\u0014\b\u0002\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0011\u001A\u00020\u00102\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u0013\u001A\u00020\u000B2\u0006\u0010\u0014\u001A\u00020\u000B2\u0014\b\u0002\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u0011\u0010\u0015J\u001F\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\b\u0010\u0016\u001A\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0019\u0010\u001AR\u0014\u0010\u001B\u001A\u00020\u000B8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001B\u0010\u001CR\u0014\u0010\u001D\u001A\u00020\u000B8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001D\u0010\u001CR\u0014\u0010\u001F\u001A\u00020\u001E8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001F\u0010 R\u0014\u0010\"\u001A\u00020!8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000E¢\u0006\u0012\n\u0004\b\u0005\u0010$\u001A\u0004\b%\u0010&\"\u0004\b\'\u0010\b¨\u0006("}, d2 = {"Lcom/kakao/kphotopicker/GalleryPicker;", "", "<init>", "()V", "Lcom/kakao/kphotopicker/PhotoEditor;", "photoEditor", "Lkotlin/L;", "initialize", "(Lcom/kakao/kphotopicker/PhotoEditor;)V", "Landroid/content/Context;", "context", "", "maxCount", "Lkotlin/Function1;", "Lcom/kakao/kphotopicker/PhotoPickerConfig;", "configBuilder", "Landroid/content/Intent;", "newIntent", "(Landroid/content/Context;ILU7/l;)Landroid/content/Intent;", "remainCount", "totalCount", "(Landroid/content/Context;IILU7/l;)Landroid/content/Intent;", "data", "", "Lcom/kakao/kphotopicker/picker/MediaItem;", "getMediaList", "(Landroid/content/Intent;)Ljava/util/List;", "REQUEST_CODE", "I", "REQUEST_CODE_SINGLE_PICK", "", "EXTRA_MEDIA_LIST", "Ljava/lang/String;", "", "UNLIMITED_FILE_SIZE", "J", "Lcom/kakao/kphotopicker/PhotoEditor;", "getPhotoEditor$kphotopicker_release", "()Lcom/kakao/kphotopicker/PhotoEditor;", "setPhotoEditor$kphotopicker_release", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GalleryPicker {
    private static final String EXTRA_MEDIA_LIST = "RESULT_MEDIA_LIST";
    public static final GalleryPicker INSTANCE = null;
    public static final int REQUEST_CODE = 0x457;
    public static final int REQUEST_CODE_SINGLE_PICK = 0x45B;
    public static final long UNLIMITED_FILE_SIZE = -1L;
    private static PhotoEditor photoEditor;

    static {
        GalleryPicker.INSTANCE = new GalleryPicker();
    }

    private GalleryPicker() {
        super();
    }

    public final List getMediaList(Intent intent0) {
        return intent0 != null ? intent0.getParcelableArrayListExtra("RESULT_MEDIA_LIST") : null;
    }

    public final PhotoEditor getPhotoEditor$kphotopicker_release() {
        return GalleryPicker.photoEditor;
    }

    public final void initialize(PhotoEditor photoEditor0) {
        GalleryPicker.photoEditor = photoEditor0;
    }

    public static void initialize$default(GalleryPicker galleryPicker0, PhotoEditor photoEditor0, int v, Object object0) {
        if((v & 1) != 0) {
            photoEditor0 = null;
        }
        galleryPicker0.initialize(photoEditor0);
    }

    public final Intent newIntent(Context context0, int v, int v1, l l0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "configBuilder");
        PhotoPickerConfig photoPickerConfig0 = PhotoPickerConfig.Companion.create(v, v1);
        l0.invoke(photoPickerConfig0);
        return photoPickerConfig0.buildIntent(context0);
    }

    public final Intent newIntent(Context context0, int v, l l0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "configBuilder");
        PhotoPickerConfig photoPickerConfig0 = PhotoPickerConfig.Companion.create(v);
        l0.invoke(photoPickerConfig0);
        return photoPickerConfig0.buildIntent(context0);
    }

    public static Intent newIntent$default(GalleryPicker galleryPicker0, Context context0, int v, int v1, l l0, int v2, Object object0) {
        if((v2 & 8) != 0) {
            l0 = com.kakao.kphotopicker.GalleryPicker.newIntent.2.INSTANCE;
        }
        return galleryPicker0.newIntent(context0, v, v1, l0);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/kakao/kphotopicker/PhotoPickerConfig;", "Lkotlin/L;", "invoke", "(Lcom/kakao/kphotopicker/PhotoPickerConfig;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.GalleryPicker.newIntent.2 extends Lambda implements l {
            public static final com.kakao.kphotopicker.GalleryPicker.newIntent.2 INSTANCE;

            static {
                com.kakao.kphotopicker.GalleryPicker.newIntent.2.INSTANCE = new com.kakao.kphotopicker.GalleryPicker.newIntent.2();
            }

            public com.kakao.kphotopicker.GalleryPicker.newIntent.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((PhotoPickerConfig)object0));
                return L.INSTANCE;
            }

            public final void invoke(PhotoPickerConfig photoPickerConfig0) {
                A.checkNotNullParameter(photoPickerConfig0, "$this$null");
            }
        }

    }

    public static Intent newIntent$default(GalleryPicker galleryPicker0, Context context0, int v, l l0, int v1, Object object0) {
        if((v1 & 4) != 0) {
            l0 = com.kakao.kphotopicker.GalleryPicker.newIntent.1.INSTANCE;
        }
        return galleryPicker0.newIntent(context0, v, l0);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/kakao/kphotopicker/PhotoPickerConfig;", "Lkotlin/L;", "invoke", "(Lcom/kakao/kphotopicker/PhotoPickerConfig;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kphotopicker.GalleryPicker.newIntent.1 extends Lambda implements l {
            public static final com.kakao.kphotopicker.GalleryPicker.newIntent.1 INSTANCE;

            static {
                com.kakao.kphotopicker.GalleryPicker.newIntent.1.INSTANCE = new com.kakao.kphotopicker.GalleryPicker.newIntent.1();
            }

            public com.kakao.kphotopicker.GalleryPicker.newIntent.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((PhotoPickerConfig)object0));
                return L.INSTANCE;
            }

            public final void invoke(PhotoPickerConfig photoPickerConfig0) {
                A.checkNotNullParameter(photoPickerConfig0, "$this$null");
            }
        }

    }

    public final void setPhotoEditor$kphotopicker_release(PhotoEditor photoEditor0) {
        GalleryPicker.photoEditor = photoEditor0;
    }
}

