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
import kotlin.jvm.internal.A;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.myhome.adapter.MyCafeAdapter.Type;
import net.daum.android.cafe.model.Cafe;
import va.e;

public final class i extends Q0 {
    public static final int $stable = 8;
    public final f b;
    public final ArrayList c;
    public List d;
    public List e;

    public i(f f0) {
        A.checkNotNullParameter(f0, "listener");
        super();
        this.b = f0;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final Cafe getData(int v) {
        if(v < 0) {
            return new Cafe();
        }
        int v1 = this.d.size();
        return v >= v1 ? ((Cafe)this.e.get(v - v1)) : ((Cafe)this.d.get(v));
    }

    public final int getGroupDividerPosition() {
        return this.d.size() - 1;
    }

    public final List getHeaderList() {
        return this.c;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.e.size() + this.d.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        MyCafeAdapter.Type myCafeAdapter$Type0 = MyCafeAdapter.Type.CafeItem;
        if(v == 0) {
            return this.d.size() == 1 ? MyCafeAdapter.Type.NoFavCafeHeader.ordinal() : MyCafeAdapter.Type.FavCafeHeader.ordinal();
        }
        if(v == this.d.size()) {
            myCafeAdapter$Type0 = MyCafeAdapter.Type.MyCafeHeader;
        }
        return myCafeAdapter$Type0.ordinal();
    }

    public final f getListener() {
        return this.b;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        int v1 = this.getItemViewType(v);
        boolean z = true;
        switch(h.$EnumSwitchMapping$0[MyCafeAdapter.Type.Companion.getType(v1).ordinal()]) {
            case 1: {
                ((e)z10).bind(this.d.size() - 1);
                return;
            }
            case 2: {
                ((e)z10).bind(this.e.size() - 1);
                return;
            }
            case 4: {
                Cafe cafe0 = this.getData(v);
                if(v >= this.d.size()) {
                    z = false;
                }
                ((va.h)z10).bind(cafe0, z);
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        MyCafeAdapter.Type myCafeAdapter$Type0 = MyCafeAdapter.Type.Companion.getType(v);
        f f0 = this.b;
        switch(h.$EnumSwitchMapping$0[myCafeAdapter$Type0.ordinal()]) {
            case 1: 
            case 2: {
                l1 l10 = l1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
                A.checkNotNullExpressionValue(l10, "inflate(...)");
                return new e(l10, f0, myCafeAdapter$Type0.getResId(), myCafeAdapter$Type0.isEdit());
            }
            case 3: {
                View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_my_cafe_header_empty_fav, viewGroup0, false);
                A.checkNotNullExpressionValue(view0, "inflate(...)");
                return new va.i(view0);
            }
            case 4: {
                View view1 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_my_cafe, viewGroup0, false);
                A.checkNotNullExpressionValue(view1, "inflate(...)");
                return new va.h(view1, f0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void setDataList(List list0, List list1) {
        A.checkNotNullParameter(list0, "favCafeList");
        A.checkNotNullParameter(list1, "cafeList");
        list0.add(0, new Cafe());
        list1.add(0, new Cafe());
        this.d = list0;
        this.e = list1;
        ArrayList arrayList0 = this.c;
        arrayList0.clear();
        if(this.d.size() > 1) {
            arrayList0.add(0);
        }
        arrayList0.add(this.d.size());
        this.notifyDataSetChanged();
    }
}

