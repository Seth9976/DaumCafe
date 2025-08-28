package net.daum.android.cafe.v5.data.model.home;

import java.lang.annotation.Annotation;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.ObjectSerializer;
import net.daum.android.cafe.v5.data.model.d;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeAdItemModel;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001A\u00020\u0006H\u0016J\u0013\u0010\u0007\u001A\u00020\b2\b\u0010\t\u001A\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000B\u001A\u00020\fHÖ\u0001J\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00000\u000EJ\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeAdItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemType;", "<init>", "()V", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeAdItemModel;", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeAdItemDTO extends HomeItemType implements HomeItemDTO {
    private static final l $cachedSerializer$delegate;
    public static final int $stable;
    public static final HomeAdItemDTO INSTANCE;

    static {
        HomeAdItemDTO.INSTANCE = new HomeAdItemDTO();
        d d0 = new d(19);
        HomeAdItemDTO.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, d0);
        HomeAdItemDTO.$stable = 8;
    }

    private HomeAdItemDTO() {
        super("ADVERTISEMENT", 1);
    }

    private static final b _init_$_anonymous_() {
        return new ObjectSerializer("net.daum.android.cafe.v5.data.model.home.HomeAdItemDTO", HomeAdItemDTO.INSTANCE, new Annotation[0]);
    }

    public static b b() {
        return HomeAdItemDTO._init_$_anonymous_();
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof HomeAdItemDTO;
    }

    private final b get$cachedSerializer() {
        return (b)HomeAdItemDTO.$cachedSerializer$delegate.getValue();
    }

    @Override
    public int hashCode() {
        return 0xFDD8DC1F;
    }

    public final b serializer() {
        return this.get$cachedSerializer();
    }

    @Override  // net.daum.android.cafe.v5.data.model.home.HomeItemDTO
    public a toModel() {
        return this.toModel();
    }

    public HomeAdItemModel toModel() {
        return new HomeAdItemModel(0L, 1, null);
    }

    @Override
    public String toString() {
        return "HomeAdItemDTO";
    }
}

