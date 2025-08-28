package V6;

import S6.d;
import U6.r;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.kakao.emoticon.ui.tab.EmoticonTabItem.TabTag;
import com.kakao.emoticon.util.ActionTracker;
import kotlin.jvm.internal.A;

public final class i extends f {
    public final d a;
    public final String b;
    public final String c;

    public i(d d0, String s, String s1) {
        super();
        this.tabTag = EmoticonTabItem.TabTag.LOGIN;
        this.b = s;
        this.c = s1;
        this.a = d0;
    }

    @Override  // V6.f
    public void actionTrack() {
        ActionTracker.pushLog$default("A001", "07", null, 4, null);
    }

    @Override  // V6.f
    public String getItemId() {
        return "loginItem";
    }

    @Override  // V6.f
    public boolean hasContentsView() {
        return true;
    }

    @Override  // V6.f
    public boolean isSelectable() {
        return true;
    }

    @Override  // V6.f
    public View provideView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new r(context0, this.b, this.c, this.a);
    }

    @Override  // V6.f
    public void setIconImage(ImageView imageView0) {
        A.checkNotNullParameter(imageView0, "imageView");
        imageView0.setImageResource(B6.d.tabmenu_login_off);
    }

    @Override  // V6.f
    public void setIconOnImage(ImageView imageView0) {
        A.checkNotNullParameter(imageView0, "imageView");
        imageView0.setImageResource(B6.d.tabmenu_login_on);
    }
}

