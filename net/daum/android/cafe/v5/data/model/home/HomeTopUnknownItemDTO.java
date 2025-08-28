package net.daum.android.cafe.v5.data.model.home;

import java.lang.annotation.Annotation;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.ObjectSerializer;
import net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.Unknown;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001A\u00020\u0005H\u0016J\u0013\u0010\u0006\u001A\u00020\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001A\u00020\u000BHÖ\u0001J\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00000\rJ\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTopUnknownItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "<init>", "()V", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Unknown;", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeTopUnknownItemDTO implements HomeItemDTO {
    private static final l $cachedSerializer$delegate;
    public static final int $stable;
    public static final HomeTopUnknownItemDTO INSTANCE;

    static {
        HomeTopUnknownItemDTO.INSTANCE = new HomeTopUnknownItemDTO();
        a a0 = new a(12);
        HomeTopUnknownItemDTO.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        HomeTopUnknownItemDTO.$stable = 8;
    }

    private HomeTopUnknownItemDTO() {
        super();
    }

    private static final b _init_$_anonymous_() {
        return new ObjectSerializer("net.daum.android.cafe.v5.data.model.home.HomeTopUnknownItemDTO", HomeTopUnknownItemDTO.INSTANCE, new Annotation[0]);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof HomeTopUnknownItemDTO;
    }

    private final b get$cachedSerializer() {
        return (b)HomeTopUnknownItemDTO.$cachedSerializer$delegate.getValue();
    }

    @Override
    public int hashCode() {
        return 0xA141D0CD;
    }

    public final b serializer() {
        return this.get$cachedSerializer();
    }

    @Override  // net.daum.android.cafe.v5.data.model.home.HomeItemDTO
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public Unknown toModel() {
        return Unknown.INSTANCE;
    }

    @Override
    public String toString() {
        return "HomeTopUnknownItemDTO";
    }
}

