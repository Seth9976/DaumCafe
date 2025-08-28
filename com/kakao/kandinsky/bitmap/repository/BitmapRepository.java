package com.kakao.kandinsky.bitmap.repository;

import U7.a;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Size;
import com.kakao.kandinsky.bitmap.bitmap.BitmapUtils;
import com.kakao.kandinsky.delegate.BitmapLoader;
import com.kakao.kandinsky.utils.Logger;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlin.text.Regex;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001A\u00020\u000B*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0012\u001A\u0004\u0018\u00010\u00112\u0006\u0010\u000E\u001A\u00020\u00012\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u000FH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001A\u00020\u000F2\u0006\u0010\u0014\u001A\u00020\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0016\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u001B\u0010\u001F\u001A\u00020\u001A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u001D\u0010\u001E¨\u0006 "}, d2 = {"Lcom/kakao/kandinsky/bitmap/repository/BitmapRepository;", "", "Landroid/content/Context;", "context", "Landroid/content/ContentResolver;", "contentResolver", "Lcom/kakao/kandinsky/delegate/BitmapLoader;", "bitmapLoader", "<init>", "(Landroid/content/Context;Landroid/content/ContentResolver;Lcom/kakao/kandinsky/delegate/BitmapLoader;)V", "", "Landroid/net/Uri;", "toUri", "(Ljava/lang/String;)Landroid/net/Uri;", "imageData", "Landroid/util/Size;", "requireSize", "Landroid/graphics/Bitmap;", "getBitmap", "(Ljava/lang/Object;Landroid/util/Size;Lkotlin/coroutines/d;)Ljava/lang/Object;", "uri", "getBitmapSize", "(Ljava/lang/String;)Landroid/util/Size;", "Landroid/content/Context;", "Landroid/content/ContentResolver;", "Lcom/kakao/kandinsky/delegate/BitmapLoader;", "Lkotlin/text/Regex;", "uriCheckRegex$delegate", "Lkotlin/l;", "getUriCheckRegex", "()Lkotlin/text/Regex;", "uriCheckRegex", "bitmap_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BitmapRepository {
    private final BitmapLoader bitmapLoader;
    private final ContentResolver contentResolver;
    private final Context context;
    private final l uriCheckRegex$delegate;

    public BitmapRepository(Context context0, ContentResolver contentResolver0, BitmapLoader bitmapLoader0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(contentResolver0, "contentResolver");
        super();
        this.context = context0;
        this.contentResolver = contentResolver0;
        this.bitmapLoader = bitmapLoader0;
        this.uriCheckRegex$delegate = n.lazy(com.kakao.kandinsky.bitmap.repository.BitmapRepository.uriCheckRegex.2.INSTANCE);

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlin/text/Regex;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.bitmap.repository.BitmapRepository.uriCheckRegex.2 extends Lambda implements a {
            public static final com.kakao.kandinsky.bitmap.repository.BitmapRepository.uriCheckRegex.2 INSTANCE;

            static {
                com.kakao.kandinsky.bitmap.repository.BitmapRepository.uriCheckRegex.2.INSTANCE = new com.kakao.kandinsky.bitmap.repository.BitmapRepository.uriCheckRegex.2();
            }

            public com.kakao.kandinsky.bitmap.repository.BitmapRepository.uriCheckRegex.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Regex invoke() {
                return new Regex("^[a-zA-Z.]+://.+");
            }
        }

    }

    public final Object getBitmap(Object object0, Size size0, d d0) {
        return this.bitmapLoader == null ? null : this.bitmapLoader.getBitmap(this.context, object0, size0, d0);
    }

    public static Object getBitmap$default(BitmapRepository bitmapRepository0, Object object0, Size size0, d d0, int v, Object object1) {
        if((v & 2) != 0) {
            size0 = null;
        }
        return bitmapRepository0.getBitmap(object0, size0, d0);
    }

    @f
    public final Size getBitmapSize(String s) {
        A.checkNotNullParameter(s, "uri");
        Uri uri0 = this.toUri(s);
        Logger.INSTANCE.log("getBitmapSize " + s + ", " + uri0);
        return BitmapUtils.INSTANCE.getBitmapSize(uri0, this.contentResolver);
    }

    private final Regex getUriCheckRegex() {
        return (Regex)this.uriCheckRegex$delegate.getValue();
    }

    private final Uri toUri(String s) {
        Uri uri0;
        if(this.getUriCheckRegex().matches(s)) {
            Logger.INSTANCE.log("bitmap uri");
            uri0 = Uri.parse(s);
            A.checkNotNull(uri0);
            return uri0;
        }
        Logger.INSTANCE.log("bitmap file");
        uri0 = Uri.fromFile(new File(s));
        A.checkNotNull(uri0);
        return uri0;
    }
}

