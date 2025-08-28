package com.kakao.kandinsky.filter.ui;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/kakao/kandinsky/filter/ui/ImageState;", "", "()V", "Failed", "Loading", "Success", "Lcom/kakao/kandinsky/filter/ui/ImageState$Failed;", "Lcom/kakao/kandinsky/filter/ui/ImageState$Loading;", "Lcom/kakao/kandinsky/filter/ui/ImageState$Success;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
abstract class ImageState {
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/kandinsky/filter/ui/ImageState$Failed;", "Lcom/kakao/kandinsky/filter/ui/ImageState;", "()V", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Failed extends ImageState {
        public static final int $stable;
        public static final Failed INSTANCE;

        static {
            Failed.INSTANCE = new Failed();
        }

        private Failed() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/kandinsky/filter/ui/ImageState$Loading;", "Lcom/kakao/kandinsky/filter/ui/ImageState;", "()V", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Loading extends ImageState {
        public static final int $stable;
        public static final Loading INSTANCE;

        static {
            Loading.INSTANCE = new Loading();
        }

        private Loading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/filter/ui/ImageState$Success;", "Lcom/kakao/kandinsky/filter/ui/ImageState;", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Success extends ImageState {
        public static final int $stable = 8;
        private final Bitmap bitmap;

        public Success(Bitmap bitmap0) {
            A.checkNotNullParameter(bitmap0, "bitmap");
            super(null);
            this.bitmap = bitmap0;
        }

        public final Bitmap component1() {
            return this.bitmap;
        }

        public final Success copy(Bitmap bitmap0) {
            A.checkNotNullParameter(bitmap0, "bitmap");
            return new Success(bitmap0);
        }

        public static Success copy$default(Success imageState$Success0, Bitmap bitmap0, int v, Object object0) {
            if((v & 1) != 0) {
                bitmap0 = imageState$Success0.bitmap;
            }
            return imageState$Success0.copy(bitmap0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Success ? A.areEqual(this.bitmap, ((Success)object0).bitmap) : false;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @Override
        public int hashCode() {
            return this.bitmap.hashCode();
        }

        @Override
        public String toString() {
            return "Success(bitmap=" + this.bitmap + ")";
        }
    }

    private ImageState() {
        super();
    }

    public ImageState(s s0) {
        this();
    }
}

