package com.kakao.keditor.media;

import T2.n;
import U7.a;
import U7.l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.q;
import com.bumptech.glide.request.h;
import com.kakao.keditor.delegate.ImageLoader;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0013\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\b\u0010\n\u001A\u0004\u0018\u00010\t2\b\u0010\u000B\u001A\u0004\u0018\u00010\t2\u000E\u0010\u000E\u001A\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000E\u0010\u000F\u001A\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000E\u0010\u0010\u001A\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0012\u001A\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u001B\u001A\u00020\r2\u0006\u0010\u0015\u001A\u00020\u00062\u0006\u0010\u0017\u001A\u00020\u00162\u0014\u0010\u001A\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\r0\u0018H\u0016¢\u0006\u0004\b\u001B\u0010\u001C¨\u0006\u001D"}, d2 = {"Lcom/kakao/keditor/media/GlideSimpleImageLoader;", "Lcom/kakao/keditor/delegate/ImageLoader;", "<init>", "()V", "Landroid/widget/ImageView;", "imageView", "", "uri", "itemType", "Landroid/graphics/drawable/Drawable;", "placeHolder", "onError", "Lkotlin/Function0;", "Lkotlin/L;", "onSucceed", "onFailed", "onCompleted", "", "clearBeforeLoad", "loadImage", "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;LU7/a;LU7/a;LU7/a;Z)V", "src", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Ljava/io/File;", "callback", "downloadImage", "(Ljava/lang/String;Landroid/content/Context;LU7/l;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GlideSimpleImageLoader implements ImageLoader {
    public static final GlideSimpleImageLoader INSTANCE;

    static {
        GlideSimpleImageLoader.INSTANCE = new GlideSimpleImageLoader();
    }

    private GlideSimpleImageLoader() {
        super();
    }

    @Override  // com.kakao.keditor.delegate.ImageLoader
    public void downloadImage(String s, Context context0, l l0) {
        A.checkNotNullParameter(s, "src");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "callback");
        c.with(context0).downloadOnly().load(s).listener(new h() {
            final l $callback;

            {
                this.$callback = l0;
                super();
            }

            @Override  // com.bumptech.glide.request.h
            public boolean onLoadFailed(GlideException glideException0, Object object0, n n0, boolean z) {
                this.$callback.invoke(null);
                return false;
            }

            public boolean onResourceReady(File file0, Object object0, n n0, DataSource dataSource0, boolean z) {
                this.$callback.invoke(file0);
                return false;
            }

            @Override  // com.bumptech.glide.request.h
            public boolean onResourceReady(Object object0, Object object1, n n0, DataSource dataSource0, boolean z) {
                return this.onResourceReady(((File)object0), object1, n0, dataSource0, z);
            }
        }).submit();
    }

    @Override  // com.kakao.keditor.delegate.ImageLoader
    public void loadImage(ImageView imageView0, String s, String s1, Drawable drawable0, Drawable drawable1, a a0, a a1, a a2, boolean z) {
        A.checkNotNullParameter(imageView0, "imageView");
        A.checkNotNullParameter(s, "uri");
        A.checkNotNullParameter(s1, "itemType");
        if(z) {
            c.with(imageView0.getContext()).clear(imageView0);
        }
        ((q)((q)c.with(imageView0.getContext()).load(s).placeholder(drawable0)).error(drawable1)).listener(new h(a2, a0) {
            final a $onCompleted;
            final a $onFailed;
            final a $onSucceed;

            {
                this.$onFailed = a0;
                this.$onCompleted = a1;
                this.$onSucceed = a2;
                super();
            }

            @Override  // com.bumptech.glide.request.h
            public boolean onLoadFailed(GlideException glideException0, Object object0, n n0, boolean z) {
                a a0 = this.$onFailed;
                if(a0 != null) {
                    a0.invoke();
                }
                a a1 = this.$onCompleted;
                if(a1 != null) {
                    a1.invoke();
                }
                return false;
            }

            public boolean onResourceReady(Drawable drawable0, Object object0, n n0, DataSource dataSource0, boolean z) {
                a a0 = this.$onSucceed;
                if(a0 != null) {
                    a0.invoke();
                }
                a a1 = this.$onCompleted;
                if(a1 != null) {
                    a1.invoke();
                }
                return false;
            }

            @Override  // com.bumptech.glide.request.h
            public boolean onResourceReady(Object object0, Object object1, n n0, DataSource dataSource0, boolean z) {
                return this.onResourceReady(((Drawable)object0), object1, n0, dataSource0, z);
            }
        }).into(imageView0);
    }
}

