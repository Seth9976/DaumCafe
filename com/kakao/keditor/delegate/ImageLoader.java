package com.kakao.keditor.delegate;

import U7.a;
import U7.l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u007F\u0010\u0011\u001A\u00020\u000B2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u00042\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\n2\u0010\b\u0002\u0010\r\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\n2\u0010\b\u0002\u0010\u000E\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001A\u00020\u000FH&¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0019\u001A\u00020\u000B2\u0006\u0010\u0013\u001A\u00020\u00042\u0006\u0010\u0015\u001A\u00020\u00142\u0014\u0010\u0018\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u000B0\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001A¨\u0006\u001B"}, d2 = {"Lcom/kakao/keditor/delegate/ImageLoader;", "", "Landroid/widget/ImageView;", "imageView", "", "uri", "itemType", "Landroid/graphics/drawable/Drawable;", "placeHolder", "onError", "Lkotlin/Function0;", "Lkotlin/L;", "onSucceed", "onFailed", "onCompleted", "", "clearBeforeLoad", "loadImage", "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;LU7/a;LU7/a;LU7/a;Z)V", "src", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Ljava/io/File;", "callback", "downloadImage", "(Ljava/lang/String;Landroid/content/Context;LU7/l;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface ImageLoader {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void downloadImage(ImageLoader imageLoader0, String s, Context context0, l l0) {
            A.checkNotNullParameter(s, "src");
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(l0, "callback");
        }

        public static void loadImage$default(ImageLoader imageLoader0, ImageView imageView0, String s, String s1, Drawable drawable0, Drawable drawable1, a a0, a a1, a a2, boolean z, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImage");
            }
            imageLoader0.loadImage(imageView0, s, s1, ((v & 8) == 0 ? drawable0 : null), ((v & 16) == 0 ? drawable1 : null), ((v & 0x20) == 0 ? a0 : null), ((v & 0x40) == 0 ? a1 : null), ((v & 0x80) == 0 ? a2 : null), ((v & 0x100) == 0 ? z : false));
        }
    }

    void downloadImage(String arg1, Context arg2, l arg3);

    void loadImage(ImageView arg1, String arg2, String arg3, Drawable arg4, Drawable arg5, a arg6, a arg7, a arg8, boolean arg9);
}

