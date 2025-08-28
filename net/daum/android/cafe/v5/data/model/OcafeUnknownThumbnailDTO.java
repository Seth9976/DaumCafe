package net.daum.android.cafe.v5.data.model;

import java.lang.annotation.Annotation;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.ObjectSerializer;
import net.daum.android.cafe.v5.data.base.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BHÖ\u0003J\t\u0010\f\u001A\u00020\rHÖ\u0001J\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00000\u000FJ\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeUnknownThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "<init>", "()V", "data", "Lnet/daum/android/cafe/v5/data/model/OcafeUnknownThumbnailDTO$Unknown;", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafeUnknownThumbnailDTO$Unknown;", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "Unknown", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeUnknownThumbnailDTO extends OcafePostThumbnailDTO {
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001A\u00020\u0006H\u0016J\u0013\u0010\u0007\u001A\u00020\b2\b\u0010\t\u001A\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000B\u001A\u00020\fHÖ\u0001J\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00000\u000EJ\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeUnknownThumbnailDTO$Unknown;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "<init>", "()V", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Unknown;", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Unknown implements a {
        private static final l $cachedSerializer$delegate;
        public static final int $stable;
        public static final Unknown INSTANCE;

        static {
            Unknown.INSTANCE = new Unknown();
            b b0 = new b(1);
            Unknown.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, b0);
            Unknown.$stable = 8;
        }

        private Unknown() {
            super();
        }

        private static final kotlinx.serialization.b _init_$_anonymous_() {
            return new ObjectSerializer("net.daum.android.cafe.v5.data.model.OcafeUnknownThumbnailDTO.Unknown", Unknown.INSTANCE, new Annotation[0]);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Unknown;
        }

        private final kotlinx.serialization.b get$cachedSerializer() {
            return (kotlinx.serialization.b)Unknown.$cachedSerializer$delegate.getValue();
        }

        @Override
        public int hashCode() {
            return 0x9F9655F1;
        }

        public final kotlinx.serialization.b serializer() {
            return this.get$cachedSerializer();
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Unknown toModel() {
            return net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Unknown.INSTANCE;
        }

        @Override
        public String toString() {
            return "Unknown";
        }
    }

    private static final l $cachedSerializer$delegate;
    public static final int $stable;
    public static final OcafeUnknownThumbnailDTO INSTANCE;
    private static final Unknown data;

    static {
        OcafeUnknownThumbnailDTO.INSTANCE = new OcafeUnknownThumbnailDTO();
        OcafeUnknownThumbnailDTO.data = Unknown.INSTANCE;
        b b0 = new b(0);
        OcafeUnknownThumbnailDTO.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, b0);
        OcafeUnknownThumbnailDTO.$stable = 8;
    }

    private OcafeUnknownThumbnailDTO() {
        super(null);
    }

    private static final kotlinx.serialization.b _init_$_anonymous_() {
        return new ObjectSerializer("net.daum.android.cafe.v5.data.model.OcafeUnknownThumbnailDTO", OcafeUnknownThumbnailDTO.INSTANCE, new Annotation[0]);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof OcafeUnknownThumbnailDTO;
    }

    private final kotlinx.serialization.b get$cachedSerializer() {
        return (kotlinx.serialization.b)OcafeUnknownThumbnailDTO.$cachedSerializer$delegate.getValue();
    }

    @Override  // net.daum.android.cafe.v5.data.model.OcafePostThumbnailDTO
    public a getData() {
        return this.getData();
    }

    public Unknown getData() {
        return OcafeUnknownThumbnailDTO.data;
    }

    @Override
    public int hashCode() {
        return 828737205;
    }

    public final kotlinx.serialization.b serializer() {
        return this.get$cachedSerializer();
    }

    @Override
    public String toString() {
        return "OcafeUnknownThumbnailDTO";
    }
}

