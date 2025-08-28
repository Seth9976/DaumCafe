package A9;

import Ib.G1;
import U7.p;
import android.content.Context;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.FolderType;
import net.daum.android.cafe.model.MenuItem.MenuFolder;
import net.daum.android.cafe.util.z0;

public final class h extends z1 {
    public static final int $stable;
    public static final f Companion;
    public final G1 b;
    public final p c;

    static {
        h.Companion = new f(null);
        h.$stable = 8;
    }

    public h(G1 g10, p p0, s s0) {
        super(g10.getRoot());
        this.b = g10;
        this.c = p0;
    }

    public final void bind(MenuFolder menuItem$MenuFolder0) {
        String s;
        A.checkNotNullParameter(menuItem$MenuFolder0, "menuFolder");
        int v = menuItem$MenuFolder0.getType() == FolderType.ALL_CHILD ? z0.dp2px(16) : 0;
        G1 g10 = this.b;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = g10.folderDivider.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).setMarginEnd(v);
        ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).setMarginStart(v);
        g10.folderDivider.setLayoutParams(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
        TextView textView0 = g10.nameText;
        switch(g.$EnumSwitchMapping$0[menuItem$MenuFolder0.getType().ordinal()]) {
            case 1: {
                s = this.itemView.getContext().getString(Z0.folder_type_recent);
                A.checkNotNullExpressionValue(s, "getString(...)");
                break;
            }
            case 2: {
                s = this.itemView.getContext().getString(Z0.favorites);
                A.checkNotNullExpressionValue(s, "getString(...)");
                break;
            }
            case 3: {
                s = this.itemView.getContext().getString(Z0.all);
                A.checkNotNullExpressionValue(s, "getString(...)");
                break;
            }
            default: {
                s = menuItem$MenuFolder0.getName();
            }
        }
        textView0.setText(s);
        g10.indicator.setSelected(menuItem$MenuFolder0.isExpand());
        Context context0 = this.itemView.getContext();
        this.itemView.setContentDescription(context0.getString((menuItem$MenuFolder0.isExpand() ? Z0.view_cafe_menu_folder_close_content_description : Z0.view_cafe_menu_folder_open_content_description), new Object[]{menuItem$MenuFolder0.getName()}));
        a a0 = new a(1, this, menuItem$MenuFolder0);
        this.itemView.setOnClickListener(a0);
    }
}

