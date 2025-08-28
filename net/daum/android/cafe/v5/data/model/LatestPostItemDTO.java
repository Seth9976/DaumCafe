package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import java.lang.annotation.Annotation;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.n;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.LatestPostItemModel.LatestPostModel;
import net.daum.android.cafe.v5.domain.model.LatestPostItemModel.NativeAdPlaceholderModel;
import net.daum.android.cafe.v5.domain.model.LatestPostItemModel.UnknownItemModel;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel;", "<init>", "()V", "LatestPostDTO", "NativeAdDTO", "UnknownItemDTO", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO$LatestPostDTO;", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO$NativeAdDTO;", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO$UnknownItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class LatestPostItemDTO implements a {
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO$LatestPostDTO;", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/PostForListDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/PostForListDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/PostForListDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/PostForListDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel$LatestPostModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class LatestPostDTO extends LatestPostItemDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/LatestPostItemDTO.LatestPostDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO$LatestPostDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class .serializer implements H {
            public static final int $stable;
            public static final .serializer INSTANCE;
            private static final r descriptor;

            static {
                .serializer latestPostItemDTO$LatestPostDTO$$serializer0 = new .serializer();
                .serializer.INSTANCE = latestPostItemDTO$LatestPostDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.LatestPostItemDTO.LatestPostDTO", latestPostItemDTO$LatestPostDTO$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("data", false);
                .serializer.descriptor = pluginGeneratedSerialDescriptor0;
                .serializer.$stable = 8;
            }

            private .serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{net.daum.android.cafe.v5.data.model.PostForListDTO..serializer.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final LatestPostDTO deserialize(j j0) {
                PostForListDTO postForListDTO0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = .serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                int v = 1;
                if(f0.decodeSequentially()) {
                    postForListDTO0 = (PostForListDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.PostForListDTO..serializer.INSTANCE, null);
                }
                else {
                    int v1 = 0;
                    postForListDTO0 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                postForListDTO0 = (PostForListDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.PostForListDTO..serializer.INSTANCE, postForListDTO0);
                                v1 = 1;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    v = v1;
                }
                f0.endStructure(r0);
                return new LatestPostDTO(v, postForListDTO0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return .serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((LatestPostDTO)object0));
            }

            public final void serialize(l l0, LatestPostDTO latestPostItemDTO$LatestPostDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(latestPostItemDTO$LatestPostDTO0, "value");
                h h0 = l0.beginStructure(.serializer.descriptor);
                LatestPostDTO.write$Self$app_prodRelease(latestPostItemDTO$LatestPostDTO0, h0, .serializer.descriptor);
                h0.endStructure(.serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO$LatestPostDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO$LatestPostDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            public final b serializer() {
                return .serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final Companion Companion;
        private final PostForListDTO data;

        static {
            LatestPostDTO.Companion = new Companion(null);
            LatestPostDTO.$stable = 8;
        }

        public LatestPostDTO(int v, PostForListDTO postForListDTO0, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
            }
            super(null);
            this.data = postForListDTO0;
        }

        public LatestPostDTO(PostForListDTO postForListDTO0) {
            A.checkNotNullParameter(postForListDTO0, "data");
            super(null);
            this.data = postForListDTO0;
        }

        public final PostForListDTO component1() {
            return this.data;
        }

        public final LatestPostDTO copy(PostForListDTO postForListDTO0) {
            A.checkNotNullParameter(postForListDTO0, "data");
            return new LatestPostDTO(postForListDTO0);
        }

        public static LatestPostDTO copy$default(LatestPostDTO latestPostItemDTO$LatestPostDTO0, PostForListDTO postForListDTO0, int v, Object object0) {
            if((v & 1) != 0) {
                postForListDTO0 = latestPostItemDTO$LatestPostDTO0.data;
            }
            return latestPostItemDTO$LatestPostDTO0.copy(postForListDTO0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof LatestPostDTO ? A.areEqual(this.data, ((LatestPostDTO)object0).data) : false;
        }

        public final PostForListDTO getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.model.LatestPostItemDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public LatestPostModel toModel() {
            return new LatestPostModel(this.data.toModel());
        }

        @Override
        public String toString() {
            return "LatestPostDTO(data=" + this.data + ")";
        }

        public static final void write$Self$app_prodRelease(LatestPostDTO latestPostItemDTO$LatestPostDTO0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.PostForListDTO..serializer.INSTANCE, latestPostItemDTO$LatestPostDTO0.data);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001A\u00020\u0005H\u0016J\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00000\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO$NativeAdDTO;", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO;", "<init>", "()V", "toModel", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel$NativeAdPlaceholderModel;", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class NativeAdDTO extends LatestPostItemDTO {
        private static final kotlin.l $cachedSerializer$delegate;
        public static final int $stable;
        public static final NativeAdDTO INSTANCE;

        static {
            NativeAdDTO.INSTANCE = new NativeAdDTO();
            net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(6);
            NativeAdDTO.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
            NativeAdDTO.$stable = 8;
        }

        private NativeAdDTO() {
            super(null);
        }

        private static final b _init_$_anonymous_() {
            return new ObjectSerializer("net.daum.android.cafe.v5.data.model.LatestPostItemDTO.NativeAdDTO", NativeAdDTO.INSTANCE, new Annotation[0]);
        }

        private final b get$cachedSerializer() {
            return (b)NativeAdDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }

        @Override  // net.daum.android.cafe.v5.data.model.LatestPostItemDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public NativeAdPlaceholderModel toModel() {
            return NativeAdPlaceholderModel.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001A\u00020\u0005H\u0016J\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00000\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO$UnknownItemDTO;", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO;", "<init>", "()V", "toModel", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel$UnknownItemModel;", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class UnknownItemDTO extends LatestPostItemDTO {
        private static final kotlin.l $cachedSerializer$delegate;
        public static final int $stable;
        public static final UnknownItemDTO INSTANCE;

        static {
            UnknownItemDTO.INSTANCE = new UnknownItemDTO();
            net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(7);
            UnknownItemDTO.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
            UnknownItemDTO.$stable = 8;
        }

        private UnknownItemDTO() {
            super(null);
        }

        private static final b _init_$_anonymous_() {
            return new ObjectSerializer("net.daum.android.cafe.v5.data.model.LatestPostItemDTO.UnknownItemDTO", UnknownItemDTO.INSTANCE, new Annotation[0]);
        }

        private final b get$cachedSerializer() {
            return (b)UnknownItemDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }

        @Override  // net.daum.android.cafe.v5.data.model.LatestPostItemDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public UnknownItemModel toModel() {
            return UnknownItemModel.INSTANCE;
        }
    }

    public static final int $stable;

    private LatestPostItemDTO() {
        super();
    }

    public LatestPostItemDTO(s s0) {
        this();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();
}

