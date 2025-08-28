package V6;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.kakao.emoticon.ui.tab.EmoticonTabItem.TabTag;

public abstract class f {
    public EmoticonTabItem.TabTag tabTag;

    public f() {
        super();
    }

    public void actionTrack() {
    }

    public void doClick(Context context0, View view0) {
    }

    public String getDisplayName() {
        return null;
    }

    public abstract String getItemId();

    public abstract boolean hasContentsView();

    public boolean isSelectable() {
        return true;
    }

    public void onSelected() {
    }

    public View provideView(Context context0) {
        return null;
    }

    public abstract void setIconImage(ImageView arg1);

    public abstract void setIconOnImage(ImageView arg1);
}

