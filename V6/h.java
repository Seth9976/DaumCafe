package V6;

import U6.c;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.controller.e;
import com.kakao.emoticon.net.response.Emoticon;
import com.kakao.emoticon.ui.tab.EmoticonTabItem.TabTag;
import com.kakao.emoticon.util.ActionTracker;

public final class h extends f {
    public final Emoticon a;
    public final g b;

    public h(Emoticon emoticon0, g g0) {
        super();
        this.tabTag = EmoticonTabItem.TabTag.EXPIRED_EMOTICON;
        this.a = emoticon0;
        this.b = g0;
    }

    @Override  // V6.f
    public void actionTrack() {
        ActionTracker.incrementTabCount();
    }

    @Override  // V6.f
    public String getDisplayName() {
        return KakaoEmoticon.getApplication().getApplicationContext().getString(B6.h.label_emoticon_expired);
    }

    @Override  // V6.f
    public String getItemId() {
        return this.a.getId();
    }

    @Override  // V6.f
    public boolean hasContentsView() {
        return true;
    }

    @Override  // V6.f
    public View provideView(Context context0) {
        return new c(context0, this.a, this.b);
    }

    @Override  // V6.f
    public void setIconImage(ImageView imageView0) {
        e.INSTANCE.loadOffIcon(imageView0, this.a);
    }

    @Override  // V6.f
    public void setIconOnImage(ImageView imageView0) {
        e.INSTANCE.loadOnIcon(imageView0, this.a);
    }
}

