package com.kakao.kphotopicker.loader;

import V2.d;
import android.widget.ImageView;
import com.bumptech.glide.c;
import com.bumptech.glide.q;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import com.kakao.kphotopicker.picker.item.PhotoGalleryImageView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001D\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u000E\u001A\u00020\u00062\u0006\u0010\u0010\u001A\u00020\u000F¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0017\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u00132\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0016\u001A\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u001A\u0010\u0019\u001A\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C¨\u0006\u001D"}, d2 = {"Lcom/kakao/kphotopicker/loader/BitmapLoader;", "", "<init>", "()V", "Lcom/kakao/kphotopicker/picker/MediaItem;", "mediaItem", "", "getUrl", "(Lcom/kakao/kphotopicker/picker/MediaItem;)Ljava/lang/String;", "Lcom/kakao/kphotopicker/picker/item/PhotoGalleryImageView;", "imageView", "Lkotlin/L;", "loadGridImage", "(Lcom/kakao/kphotopicker/picker/item/PhotoGalleryImageView;Lcom/kakao/kphotopicker/picker/MediaItem;)V", "url", "", "dateModified", "loadImage", "(Lcom/kakao/kphotopicker/picker/item/PhotoGalleryImageView;Ljava/lang/String;J)V", "Landroid/widget/ImageView;", "", "viewWidth", "viewHeight", "loadPreviewImage", "(Landroid/widget/ImageView;Lcom/kakao/kphotopicker/picker/MediaItem;II)V", "THUMBNAIL_IMAGE_SIZE", "I", "getTHUMBNAIL_IMAGE_SIZE", "()I", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BitmapLoader {
    private final int THUMBNAIL_IMAGE_SIZE;

    public BitmapLoader() {
        super();
        this.THUMBNAIL_IMAGE_SIZE = 300;
    }

    public final int getTHUMBNAIL_IMAGE_SIZE() {
        return this.THUMBNAIL_IMAGE_SIZE;
    }

    private final String getUrl(MediaItem mediaItem0) {
        if(mediaItem0 instanceof Photo) {
            String s = ((Photo)mediaItem0).getEditedPath();
            return s == null ? ((Photo)mediaItem0).getUri() : s;
        }
        if(!(mediaItem0 instanceof Video)) {
            throw new NoWhenBranchMatchedException();
        }
        return ((Video)mediaItem0).getUri();
    }

    public final void loadGridImage(PhotoGalleryImageView photoGalleryImageView0, MediaItem mediaItem0) {
        A.checkNotNullParameter(photoGalleryImageView0, "imageView");
        A.checkNotNullParameter(mediaItem0, "mediaItem");
        ((q)((q)c.with(photoGalleryImageView0.getContext()).asBitmap().load(this.getUrl(mediaItem0)).signature(new d(mediaItem0.getDateModified()))).override(this.THUMBNAIL_IMAGE_SIZE, this.THUMBNAIL_IMAGE_SIZE)).into(photoGalleryImageView0);
    }

    public final void loadImage(PhotoGalleryImageView photoGalleryImageView0, String s, long v) {
        A.checkNotNullParameter(photoGalleryImageView0, "imageView");
        A.checkNotNullParameter(s, "url");
        ((q)((q)c.with(photoGalleryImageView0.getContext()).asBitmap().load(s).signature(new d(v))).override(this.THUMBNAIL_IMAGE_SIZE, this.THUMBNAIL_IMAGE_SIZE)).into(photoGalleryImageView0);
    }

    public final void loadPreviewImage(ImageView imageView0, MediaItem mediaItem0, int v, int v1) {
        A.checkNotNullParameter(imageView0, "imageView");
        A.checkNotNullParameter(mediaItem0, "mediaItem");
        ((q)((q)c.with(imageView0.getContext()).load(this.getUrl(mediaItem0)).signature(new d(mediaItem0.getDateModified()))).override(v, v1)).into(imageView0);
    }
}

