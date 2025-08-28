package ua;

import Ib.K1;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.adfit.ads.media.NativeAdBinder;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d;

public final class o extends Q0 {
    public static final int $stable = 8;
    public final n b;
    public final ArrayList c;

    public o(n n0) {
        A.checkNotNullParameter(n0, "tiaraSection");
        super();
        this.b = n0;
        this.c = new ArrayList();
    }

    public final void clear() {
        this.c.clear();
        this.notifyDataSetChanged();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.c.isEmpty() ? 1 : this.c.size();
    }

    public final n getTiaraSection() {
        return this.b;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof va.o) {
            ArrayList arrayList0 = this.c;
            if(!arrayList0.isEmpty()) {
                ((va.o)z10).bind(((NativeAdBinder)arrayList0.get(v)), new d(this, 13));
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        K1 k10 = K1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(k10, "inflate(...)");
        return new va.o(k10);
    }

    public final void setData(NativeAdBinder nativeAdBinder0) {
        A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
        this.c.clear();
        this.c.add(nativeAdBinder0);
        this.notifyDataSetChanged();
    }
}

