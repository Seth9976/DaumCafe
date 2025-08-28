package ua;

import Ib.l1;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myhome.adapter.MyBoardAdapter.Type;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.FavoriteFolder;
import va.d;

public final class e extends Q0 {
    public static final int $stable;
    public static final a Companion;
    public final b b;
    public List c;
    public final int d;
    public static int e;

    static {
        e.Companion = new a(null);
        e.$stable = 8;
    }

    public e(b b0) {
        A.checkNotNullParameter(b0, "listener");
        super();
        this.b = b0;
        this.c = new ArrayList();
        this.d = 1;
    }

    public static final int access$getHEADER_POSITION$cp() {
        return e.e;
    }

    public static final void access$setHEADER_POSITION$cp(int v) {
        e.e = v;
    }

    public final List getData() {
        return s0.toList(this.c);
    }

    public final FavoriteFolder getData(int v) {
        return v >= 0 ? ((FavoriteFolder)this.c.get(v - this.d)) : new FavoriteFolder();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.c.size() + this.d;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return v == e.e ? MyBoardAdapter.Type.FavFavoriteFolderHeader.ordinal() : MyBoardAdapter.Type.FavoriteFolderItem.ordinal();
    }

    public final b getListener() {
        return this.b;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof va.e) {
            ((va.e)z10).bind(this.getItemCount() - this.d);
            return;
        }
        if(z10 instanceof d) {
            ((d)z10).bind(this.getData(v));
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        int v1 = ua.d.$EnumSwitchMapping$0[MyBoardAdapter.Type.Companion.getType(v).ordinal()];
        b b0 = this.b;
        switch(v1) {
            case 1: {
                l1 l10 = l1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(l10, "inflate(...)");
                return new va.e(l10, b0, Z0.MyBoardItemView_section_title, true);
            }
            case 2: {
                View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_my_board, viewGroup0, false);
                A.checkNotNullExpressionValue(view0, "inflate(...)");
                return new d(view0, b0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void removeItem(int v) {
        this.c.remove(v);
        this.notifyItemRemoved(v + this.d);
        this.notifyItemChanged(e.e);
    }

    public final void setDataList(List list0) {
        A.checkNotNullParameter(list0, "favoriteFolderList");
        this.c = s0.toMutableList(list0);
        this.notifyDataSetChanged();
    }

    public final void updateItem(int v, FavoriteState favoriteState0) {
        ((FavoriteFolder)this.c.get(v)).setFavoriteState(favoriteState0);
        this.notifyItemChanged(v + this.d);
    }
}

