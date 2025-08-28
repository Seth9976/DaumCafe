package tb;

import U7.l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.q;
import com.kakao.keditor.delegate.ImageLoader;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.image.j;

public final class c implements ImageLoader {
    public static final int $stable;
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // com.kakao.keditor.delegate.ImageLoader
    public void downloadImage(String s, Context context0, l l0) {
        A.checkNotNullParameter(s, "src");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "callback");
        com.bumptech.glide.c.with(context0).downloadOnly().load(s).listener(new a(l0)).submit();
    }

    @Override  // com.kakao.keditor.delegate.ImageLoader
    public void loadImage(ImageView imageView0, String s, String s1, Drawable drawable0, Drawable drawable1, U7.a a0, U7.a a1, U7.a a2, boolean z) {
        A.checkNotNullParameter(imageView0, "imageView");
        A.checkNotNullParameter(s, "uri");
        A.checkNotNullParameter(s1, "itemType");
        if(z) {
            com.bumptech.glide.c.with(imageView0.getContext()).clear(imageView0);
        }
        String s2 = A.areEqual(s1, "poll") || A.areEqual(s1, "opengraph") ? net.daum.android.cafe.image.c.convertImageSize(s, new g(0xA0, 0xA0)) : net.daum.android.cafe.image.c.convertImageSize(s, new j(0x400, 0));
        ((q)((q)com.bumptech.glide.c.with(imageView0.getContext()).load(s2).placeholder(drawable0)).error(drawable1)).listener(new b(a1, a2, a0)).into(imageView0);
    }
}

