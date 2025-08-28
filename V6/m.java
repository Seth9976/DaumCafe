package V6;

import B6.d;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.kakao.emoticon.ui.tab.EmoticonTabItem.TabTag;
import com.kakao.emoticon.util.i;

public final class m extends f {
    public m() {
        super();
        this.tabTag = EmoticonTabItem.TabTag.STORE;
    }

    @Override  // V6.f
    public void doClick(Context context0, View view0) {
        i.hideSoftInput(context0, view0);
        view0.postDelayed(new l(context0, 0), 200L);
    }

    @Override  // V6.f
    public String getItemId() {
        return "storeItem";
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
        imageView0.setImageResource(d.store_tabmenu);
    }

    @Override  // V6.f
    public void setIconOnImage(ImageView imageView0) {
    }
}

