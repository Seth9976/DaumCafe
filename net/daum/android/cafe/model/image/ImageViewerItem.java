package net.daum.android.cafe.model.image;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.image.i;
import net.daum.android.cafe.image.j;
import net.daum.android.cafe.image.l;
import net.daum.android.cafe.model.Comment;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001C2\u00020\u0001:\u0001\u001CB\u001B\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0013\u001A\u00020\u0003HÂ\u0003J\u000B\u0010\u0014\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u001F\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001J\t\u0010\u001B\u001A\u00020\u0003HÖ\u0001R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\n\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\r\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0011\u0010\u000F\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\fR\u0011\u0010\u0011\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\f¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/model/image/ImageViewerItem;", "", "url", "", "comment", "Lnet/daum/android/cafe/model/Comment;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/model/Comment;)V", "getComment", "()Lnet/daum/android/cafe/model/Comment;", "imageURL", "getImageURL", "()Ljava/lang/String;", "originURL", "getOriginURL", "thumbURL", "getThumbURL", "stopThumbURL", "getStopThumbURL", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ImageViewerItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/model/image/ImageViewerItem$Companion;", "", "<init>", "()V", "THUMB_BIG_SIZE", "Lnet/daum/android/cafe/image/ThumbnailOption;", "THUMB_SIZE", "STOP_THUMB_SIZE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private static final l STOP_THUMB_SIZE;
    private static final l THUMB_BIG_SIZE;
    private static final l THUMB_SIZE;
    private final Comment comment;
    private final String imageURL;
    private final String originURL;
    private final String stopThumbURL;
    private final String thumbURL;
    private final String url;

    static {
        ImageViewerItem.Companion = new Companion(null);
        ImageViewerItem.$stable = 8;
        ImageViewerItem.THUMB_BIG_SIZE = new j(800, 0).quality(80);
        ImageViewerItem.THUMB_SIZE = new g(80, 80);
        ImageViewerItem.STOP_THUMB_SIZE = new g(80, 80).stillImage();
    }

    public ImageViewerItem(String s, Comment comment0) {
        A.checkNotNullParameter(s, "url");
        super();
        this.url = s;
        this.comment = comment0;
        if(c.isDaumImagePattern(s)) {
            String s1 = c.convertImageSize(s, i.INSTANCE);
            if(s1 != null) {
                s = s1;
            }
            this.originURL = s;
            String s2 = c.convertImageSize(s, ImageViewerItem.THUMB_BIG_SIZE);
            if(s2 == null) {
                s2 = s;
            }
            this.imageURL = s2;
            String s3 = c.convertImageSize(s, ImageViewerItem.THUMB_SIZE);
            if(s3 == null) {
                s3 = s;
            }
            this.thumbURL = s3;
            String s4 = c.convertImageSize(s, ImageViewerItem.STOP_THUMB_SIZE);
            if(s4 != null) {
                s = s4;
            }
            this.stopThumbURL = s;
            return;
        }
        this.originURL = s;
        String s5 = c.loadExtImageList(s, ImageViewerItem.THUMB_BIG_SIZE);
        if(s5 == null) {
            s5 = s;
        }
        this.imageURL = s5;
        String s6 = c.loadExtImageList(s, ImageViewerItem.THUMB_SIZE);
        if(s6 == null) {
            s6 = s;
        }
        this.thumbURL = s6;
        String s7 = c.loadExtImageList(s, ImageViewerItem.STOP_THUMB_SIZE);
        if(s7 != null) {
            s = s7;
        }
        this.stopThumbURL = s;
    }

    public ImageViewerItem(String s, Comment comment0, int v, s s1) {
        if((v & 2) != 0) {
            comment0 = null;
        }
        this(s, comment0);
    }

    private final String component1() {
        return this.url;
    }

    public final Comment component2() {
        return this.comment;
    }

    public final ImageViewerItem copy(String s, Comment comment0) {
        A.checkNotNullParameter(s, "url");
        return new ImageViewerItem(s, comment0);
    }

    public static ImageViewerItem copy$default(ImageViewerItem imageViewerItem0, String s, Comment comment0, int v, Object object0) {
        if((v & 1) != 0) {
            s = imageViewerItem0.url;
        }
        if((v & 2) != 0) {
            comment0 = imageViewerItem0.comment;
        }
        return imageViewerItem0.copy(s, comment0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ImageViewerItem)) {
            return false;
        }
        return A.areEqual(this.url, ((ImageViewerItem)object0).url) ? A.areEqual(this.comment, ((ImageViewerItem)object0).comment) : false;
    }

    public final Comment getComment() {
        return this.comment;
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public final String getOriginURL() {
        return this.originURL;
    }

    public final String getStopThumbURL() {
        return this.stopThumbURL;
    }

    public final String getThumbURL() {
        return this.thumbURL;
    }

    @Override
    public int hashCode() {
        int v = this.url.hashCode();
        return this.comment == null ? v * 0x1F : v * 0x1F + this.comment.hashCode();
    }

    @Override
    public String toString() {
        return "ImageViewerItem(url=" + this.url + ", comment=" + this.comment + ")";
    }
}

