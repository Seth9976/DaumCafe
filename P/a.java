package p;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import k.b;
import k.d;
import k.j;

public final class a {
    public Context a;

    public boolean enableHomeButtonByDefault() {
        return this.a.getApplicationInfo().targetSdkVersion < 14;
    }

    public static a get(Context context0) {
        a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a0.a = context0;
        return a0;
    }

    public int getEmbeddedMenuWidthLimit() {
        return this.a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int getMaxActionButtons() {
        Configuration configuration0 = this.a.getResources().getConfiguration();
        int v = configuration0.screenWidthDp;
        int v1 = configuration0.screenHeightDp;
        if(configuration0.smallestScreenWidthDp <= 600 && v <= 600 && (v <= 960 || v1 <= 720) && (v <= 720 || v1 <= 960)) {
            if(v < 500 && (v <= 640 || v1 <= 480) && (v <= 480 || v1 <= 640)) {
                return v < 360 ? 2 : 3;
            }
            return 4;
        }
        return 5;
    }

    public int getStackedTabMaxWidth() {
        return this.a.getResources().getDimensionPixelSize(d.abc_action_bar_stacked_tab_max_width);
    }

    public int getTabContainerHeight() {
        Context context0 = this.a;
        TypedArray typedArray0 = context0.obtainStyledAttributes(null, j.ActionBar, k.a.actionBarStyle, 0);
        int v = typedArray0.getLayoutDimension(j.ActionBar_height, 0);
        Resources resources0 = context0.getResources();
        if(!this.hasEmbeddedTabs()) {
            v = Math.min(v, resources0.getDimensionPixelSize(d.abc_action_bar_stacked_max_height));
        }
        typedArray0.recycle();
        return v;
    }

    public boolean hasEmbeddedTabs() {
        return this.a.getResources().getBoolean(b.abc_action_bar_embed_tabs);
    }

    public boolean showsOverflowMenuButton() [...] // Inlined contents
}

