package v9;

import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.home.view.EntrancePagerAdapter.ViewType;
import net.daum.android.cafe.model.AppEntranceType.Advertisement;
import net.daum.android.cafe.model.AppEntranceType.EntranceImage;
import net.daum.android.cafe.model.AppEntranceType.NewAdvertisement;
import net.daum.android.cafe.model.AppEntranceType;

public final class m extends Q0 {
    public static final int $stable = 8;
    public final NativeAdLoader b;
    public final List c;
    public final View.OnTouchListener d;

    public m(NativeAdLoader nativeAdLoader0, List list0, View.OnTouchListener view$OnTouchListener0) {
        A.checkNotNullParameter(nativeAdLoader0, "adLoader");
        A.checkNotNullParameter(list0, "entranceTypeList");
        A.checkNotNullParameter(view$OnTouchListener0, "onTouchListener");
        super();
        this.b = nativeAdLoader0;
        this.c = list0;
        this.d = view$OnTouchListener0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.c.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        AppEntranceType appEntranceType0 = (AppEntranceType)this.c.get(v);
        if(appEntranceType0 instanceof EntranceImage) {
            return EntrancePagerAdapter.ViewType.ENTRANCE_IMAGE.ordinal();
        }
        if(appEntranceType0 instanceof Advertisement) {
            return EntrancePagerAdapter.ViewType.ADVERTISEMENT.ordinal();
        }
        if(!(appEntranceType0 instanceof NewAdvertisement)) {
            throw new NoWhenBranchMatchedException();
        }
        return EntrancePagerAdapter.ViewType.NEW_ADVERTISEMENT.ordinal();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        AppEntranceType appEntranceType0 = (AppEntranceType)this.c.get(v);
        if(appEntranceType0 instanceof EntranceImage) {
            ((g)z10).bind(((EntranceImage)appEntranceType0));
            return;
        }
        if(appEntranceType0 instanceof Advertisement) {
            ((e)z10).bind(((Advertisement)appEntranceType0));
            return;
        }
        if(!(appEntranceType0 instanceof NewAdvertisement)) {
            throw new NoWhenBranchMatchedException();
        }
        ((j)z10).bind(((NewAdvertisement)appEntranceType0));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        int v1 = l.$EnumSwitchMapping$0[EntrancePagerAdapter.ViewType.Companion.get(v).ordinal()];
        View.OnTouchListener view$OnTouchListener0 = this.d;
        switch(v1) {
            case 1: {
                return g.Companion.create(viewGroup0, view$OnTouchListener0);
            }
            case 2: {
                return e.Companion.create(viewGroup0, this.b, view$OnTouchListener0);
            }
            case 3: {
                return j.Companion.create(viewGroup0, view$OnTouchListener0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onViewAttachedToWindow(z1 z10) {
        A.checkNotNullParameter(z10, "holder");
        super.onViewAttachedToWindow(z10);
        if(z10 instanceof j) {
            ((j)z10).resumeBannerAd();
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onViewDetachedFromWindow(z1 z10) {
        A.checkNotNullParameter(z10, "holder");
        super.onViewDetachedFromWindow(z10);
        if(z10 instanceof j) {
            ((j)z10).pauseBannerAd();
        }
    }
}

