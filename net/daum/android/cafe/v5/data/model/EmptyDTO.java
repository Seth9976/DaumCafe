package net.daum.android.cafe.v5.data.model;

import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.EmptyModel;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001A\u00020\u0002H\u0016J\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00000\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/EmptyDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/EmptyModel;", "<init>", "()V", "toModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g(with = Tb.g.class)
public final class EmptyDTO implements a {
    private static final l $cachedSerializer$delegate;
    public static final int $stable;
    public static final EmptyDTO INSTANCE;

    static {
        EmptyDTO.INSTANCE = new EmptyDTO();
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(23);
        EmptyDTO.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, g0);
        EmptyDTO.$stable = 8;
    }

    private EmptyDTO() {
        super();
    }

    private static final b _init_$_anonymous_() {
        return new Tb.g();
    }

    public static b a() {
        return EmptyDTO._init_$_anonymous_();
    }

    private final b get$cachedSerializer() {
        return (b)EmptyDTO.$cachedSerializer$delegate.getValue();
    }

    public final b serializer() {
        return this.get$cachedSerializer();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public EmptyModel toModel() {
        return EmptyModel.INSTANCE;
    }
}

