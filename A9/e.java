package A9;

import Ib.F1;
import U7.l;
import U7.q;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.MenuItem.MenuBoard;
import net.daum.android.cafe.util.z0;

public final class e extends z1 {
    public static final int $stable;
    public static final d Companion;
    public final F1 b;
    public final l c;
    public final q d;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(F1 f10, l l0, q q0, s s0) {
        super(f10.getRoot());
        this.b = f10;
        this.c = l0;
        this.d = q0;
    }

    public final void bind(MenuBoard menuItem$MenuBoard0) {
        A.checkNotNullParameter(menuItem$MenuBoard0, "menuBoard");
        Board board0 = menuItem$MenuBoard0.getBoard();
        F1 f10 = this.b;
        boolean z = false;
        boolean z1 = menuItem$MenuBoard0.getType().isBoard() && board0.hasIndent();
        ViewKt.setVisibleOrGone(f10.indent, z1);
        int v = board0.getBoardIcon();
        f10.typeImage.setImageResource(v);
        f10.nameText.setText(board0.getName());
        boolean z2 = board0.isBlocked();
        f10.nameText.setEnabled(!z2);
        ViewKt.setVisibleOrGone(f10.newIcon, board0.isHasNewChild());
        A.checkNotNullExpressionValue(f10.newIcon, "newIcon");
        boolean z3 = f10.newIcon.getVisibility() == 0;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = f10.nameText.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).setMarginEnd((z3 ? z0.dp2px(16) : 0));
        f10.nameText.setLayoutParams(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
        if(!board0.isApplyBoard() && !board0.isLinkBoard()) {
            z = true;
            FavoriteState favoriteState0 = board0.getFavoriteState();
            A.checkNotNullExpressionValue(favoriteState0, "getFavoriteState(...)");
            f10.favoriteButton.setState(favoriteState0);
        }
        ViewKt.setVisibleOrInVisible(f10.favoriteButton, z);
        ViewKt.setVisibleOrGone(f10.bottomMargin, menuItem$MenuBoard0.isLastItemInFolder());
        a a0 = new a(0, this, board0);
        this.itemView.setOnClickListener(a0);
        b b0 = new b(this, 0, board0, menuItem$MenuBoard0);
        f10.favoriteButton.setOnClickListener(b0);
    }
}

