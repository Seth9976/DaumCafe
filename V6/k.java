package V6;

import B6.d;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.kakao.emoticon.ui.tab.EmoticonTabItem.TabTag;
import com.kakao.emoticon.util.ActionTracker;
import com.kakao.emoticon.util.i;
import kotlin.jvm.internal.A;

public final class k extends f {
    public k() {
        super();
        this.tabTag = EmoticonTabItem.TabTag.SETTING;
    }

    @Override  // V6.f
    public void actionTrack() {
        ActionTracker.pushLog$default("A001", "03", null, 4, null);
    }

    @Override  // V6.f
    public void doClick(Context context0, View view0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(view0, "view");
        i.hideSoftInput(context0, view0);
        view0.postDelayed(new j(context0), 200L);
    }

    @Override  // V6.f
    public String getItemId() {
        return "settingItem";
    }

    @Override  // V6.f
    public boolean hasContentsView() {
        return false;
    }

    @Override  // V6.f
    public boolean isSelectable() {
        return false;
    }

    @Override  // V6.f
    public void setIconImage(ImageView imageView0) {
        A.checkNotNullParameter(imageView0, "imageView");
        imageView0.setImageResource(d.emoticon_tabmenu_setting);
    }

    @Override  // V6.f
    public void setIconOnImage(ImageView imageView0) {
        A.checkNotNullParameter(imageView0, "imageView");
    }
}

