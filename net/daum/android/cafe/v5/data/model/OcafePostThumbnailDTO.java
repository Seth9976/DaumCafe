package net.daum.android.cafe.v5.data.model;

import J8.h;
import java.lang.annotation.Annotation;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.d;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.ObjectSerializer;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004B\u001B\b\u0016\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\u0003\u0010\tJ\b\u0010\r\u001A\u00020\u0002H\u0016J \u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u00002\u0006\u0010\u0011\u001A\u00020\u00122\u0006\u0010\u0013\u001A\u00020\u0014H\u0007R\u0018\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001X¦\u0004¢\u0006\u0006\u001A\u0004\b\u000B\u0010\f\u0082\u0001\u0006\u0016\u0017\u0018\u0019\u001A\u001B¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "<init>", "()V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "data", "getData", "()Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Companion", "Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeUnknownThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class OcafePostThumbnailDTO implements a {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)OcafePostThumbnailDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    private static final l $cachedSerializer$delegate;
    public static final int $stable;
    public static final Companion Companion;

    static {
        OcafePostThumbnailDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(16);
        OcafePostThumbnailDTO.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
    }

    private OcafePostThumbnailDTO() {
        super();
    }

    public OcafePostThumbnailDTO(int v, D0 d00) {
        super();
    }

    public OcafePostThumbnailDTO(s s0) {
        this();
    }

    private static final b _init_$_anonymous_() {
        d d0 = G.getOrCreateKotlinClass(OcafePostThumbnailDTO.class);
        d[] arr_d = {G.getOrCreateKotlinClass(OcafeImageThumbnailDTO.class), G.getOrCreateKotlinClass(OcafeOpenGraphThumbnailDTO.class), G.getOrCreateKotlinClass(OcafeOpenGraphVideoThumbnailDTO.class), G.getOrCreateKotlinClass(OcafePollThumbnailDTO.class), G.getOrCreateKotlinClass(OcafeUnknownThumbnailDTO.class), G.getOrCreateKotlinClass(OcafeVideoThumbnailDTO.class)};
        ObjectSerializer objectSerializer0 = new ObjectSerializer("net.daum.android.cafe.v5.data.model.OcafeUnknownThumbnailDTO", OcafeUnknownThumbnailDTO.INSTANCE, new Annotation[0]);
        return new SealedClassSerializer("net.daum.android.cafe.v5.data.model.OcafePostThumbnailDTO", d0, arr_d, new b[]{.serializer.INSTANCE, net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO..serializer.INSTANCE, objectSerializer0, net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO..serializer.INSTANCE}, new Annotation[0]);
    }

    public abstract a getData();

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OcafePostThumbnailModel toModel() {
        return (OcafePostThumbnailModel)this.getData().toModel();
    }

    public static final void write$Self(OcafePostThumbnailDTO ocafePostThumbnailDTO0, h h0, r r0) {
    }
}

