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
import net.daum.android.cafe.activity.myhome.adapter.MyFriendAdapter.Type;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.FollowingUser;
import va.e;
import va.m;

public final class n extends Q0 {
    public static final int $stable;
    public static final j Companion;
    public final k b;
    public List c;
    public final int d;
    public static int e;

    static {
        n.Companion = new j(null);
        n.$stable = 8;
    }

    public n(k k0) {
        A.checkNotNullParameter(k0, "listener");
        super();
        this.b = k0;
        this.c = new ArrayList();
        this.d = 1;
    }

    public static final int access$getHEADER_POSITION$cp() {
        return n.e;
    }

    public static final void access$setHEADER_POSITION$cp(int v) {
        n.e = v;
    }

    public final List getData() {
        return s0.toList(this.c);
    }

    public final FollowingUser getData(int v) {
        return v >= 0 ? ((FollowingUser)this.c.get(v - this.d)) : new FollowingUser();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.c.size() + this.d;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return v == n.e ? MyFriendAdapter.Type.FavFavoriteFolderHeader.ordinal() : MyFriendAdapter.Type.FavoriteFolderItem.ordinal();
    }

    public final k getListener() {
        return this.b;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof e) {
            ((e)z10).bind(this.getItemCount() - this.d);
            return;
        }
        if(z10 instanceof m) {
            ((m)z10).bind(this.getData(v));
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(ua.m.$EnumSwitchMapping$0[MyFriendAdapter.Type.Companion.getType(v).ordinal()]) {
            case 1: {
                l1 l10 = l1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(l10, "inflate(...)");
                return new e(l10, null, Z0.MyFriendItemView_section_title, false, 10, null);
            }
            case 2: {
                View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_my_friend, viewGroup0, false);
                A.checkNotNullExpressionValue(view0, "inflate(...)");
                return new m(view0, this.b);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void removeItem(int v) {
        this.c.remove(v);
        this.notifyItemRemoved(v + this.d);
        this.notifyItemChanged(n.e);
    }

    public final void setDataList(List list0) {
        A.checkNotNullParameter(list0, "favoriteFolderList");
        this.c = s0.toMutableList(list0);
        this.notifyDataSetChanged();
    }

    public final void updateItem(int v, FavoriteState favoriteState0) {
        ((FollowingUser)this.c.get(v)).setFavoriteState(favoriteState0);
        this.notifyItemChanged(v + this.d);
    }
}

