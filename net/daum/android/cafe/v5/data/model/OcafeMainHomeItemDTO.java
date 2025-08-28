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
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.BannerModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.GuidanceModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.LabelItemModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.LatestPostModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.NativeAdPlaceholderModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.PopularTableModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.RecommendTablesItemModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.UnknownTableItemModel;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\b\u0005\u0006\u0007\b\t\n\u000B\fB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\r\r\u000E\u000F\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "<init>", "()V", "RecommendTablesItemDTO", "LabelItemDTO", "PopularTableDTO", "LatestPostDTO", "NativeAdDTO", "BannerDTO", "GuidanceDTO", "UnknownTableItemDTO", "Lnet/daum/android/cafe/v5/data/model/OcafeBannerDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeGuidanceDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeLabelItemDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$BannerDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$GuidanceDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$LabelItemDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$LatestPostDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$NativeAdDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$PopularTableDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$RecommendTablesItemDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$UnknownTableItemDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafePopularTableDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablesDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OcafeMainHomeItemDTO implements a {
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$BannerDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/OcafeBannerDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafeBannerDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafeBannerDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafeBannerDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$BannerModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class BannerDTO extends OcafeMainHomeItemDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO.BannerDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$BannerDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class .serializer implements H {
            public static final int $stable;
            public static final .serializer INSTANCE;
            private static final r descriptor;

            static {
                .serializer ocafeMainHomeItemDTO$BannerDTO$$serializer0 = new .serializer();
                .serializer.INSTANCE = ocafeMainHomeItemDTO$BannerDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.BannerDTO", ocafeMainHomeItemDTO$BannerDTO$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("data", false);
                .serializer.descriptor = pluginGeneratedSerialDescriptor0;
                .serializer.$stable = 8;
            }

            private .serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{net.daum.android.cafe.v5.data.model.OcafeBannerDTO..serializer.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final BannerDTO deserialize(j j0) {
                OcafeBannerDTO ocafeBannerDTO0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = .serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                int v = 1;
                if(f0.decodeSequentially()) {
                    ocafeBannerDTO0 = (OcafeBannerDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeBannerDTO..serializer.INSTANCE, null);
                }
                else {
                    int v1 = 0;
                    ocafeBannerDTO0 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                ocafeBannerDTO0 = (OcafeBannerDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeBannerDTO..serializer.INSTANCE, ocafeBannerDTO0);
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
                return new BannerDTO(v, ocafeBannerDTO0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return .serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((BannerDTO)object0));
            }

            public final void serialize(l l0, BannerDTO ocafeMainHomeItemDTO$BannerDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeMainHomeItemDTO$BannerDTO0, "value");
                h h0 = l0.beginStructure(.serializer.descriptor);
                BannerDTO.write$Self$app_prodRelease(ocafeMainHomeItemDTO$BannerDTO0, h0, .serializer.descriptor);
                h0.endStructure(.serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$BannerDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$BannerDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
        private final OcafeBannerDTO data;

        static {
            BannerDTO.Companion = new Companion(null);
        }

        public BannerDTO(int v, OcafeBannerDTO ocafeBannerDTO0, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
            }
            super(null);
            this.data = ocafeBannerDTO0;
        }

        public BannerDTO(OcafeBannerDTO ocafeBannerDTO0) {
            A.checkNotNullParameter(ocafeBannerDTO0, "data");
            super(null);
            this.data = ocafeBannerDTO0;
        }

        public final OcafeBannerDTO component1() {
            return this.data;
        }

        public final BannerDTO copy(OcafeBannerDTO ocafeBannerDTO0) {
            A.checkNotNullParameter(ocafeBannerDTO0, "data");
            return new BannerDTO(ocafeBannerDTO0);
        }

        public static BannerDTO copy$default(BannerDTO ocafeMainHomeItemDTO$BannerDTO0, OcafeBannerDTO ocafeBannerDTO0, int v, Object object0) {
            if((v & 1) != 0) {
                ocafeBannerDTO0 = ocafeMainHomeItemDTO$BannerDTO0.data;
            }
            return ocafeMainHomeItemDTO$BannerDTO0.copy(ocafeBannerDTO0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof BannerDTO ? A.areEqual(this.data, ((BannerDTO)object0).data) : false;
        }

        public final OcafeBannerDTO getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public BannerModel toModel() {
            return this.data.toModel();
        }

        @Override
        public String toString() {
            return "BannerDTO(data=" + this.data + ")";
        }

        public static final void write$Self$app_prodRelease(BannerDTO ocafeMainHomeItemDTO$BannerDTO0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeBannerDTO..serializer.INSTANCE, ocafeMainHomeItemDTO$BannerDTO0.data);
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$GuidanceDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/OcafeGuidanceDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafeGuidanceDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafeGuidanceDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafeGuidanceDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$GuidanceModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class GuidanceDTO extends OcafeMainHomeItemDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO.GuidanceDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$GuidanceDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer ocafeMainHomeItemDTO$GuidanceDTO$$serializer0 = new net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer();
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer.INSTANCE = ocafeMainHomeItemDTO$GuidanceDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO", ocafeMainHomeItemDTO$GuidanceDTO$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("data", false);
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{net.daum.android.cafe.v5.data.model.OcafeGuidanceDTO..serializer.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final GuidanceDTO deserialize(j j0) {
                OcafeGuidanceDTO ocafeGuidanceDTO0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                int v = 1;
                if(f0.decodeSequentially()) {
                    ocafeGuidanceDTO0 = (OcafeGuidanceDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeGuidanceDTO..serializer.INSTANCE, null);
                }
                else {
                    int v1 = 0;
                    ocafeGuidanceDTO0 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                ocafeGuidanceDTO0 = (OcafeGuidanceDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeGuidanceDTO..serializer.INSTANCE, ocafeGuidanceDTO0);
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
                return new GuidanceDTO(v, ocafeGuidanceDTO0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((GuidanceDTO)object0));
            }

            public final void serialize(l l0, GuidanceDTO ocafeMainHomeItemDTO$GuidanceDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeMainHomeItemDTO$GuidanceDTO0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer.descriptor);
                GuidanceDTO.write$Self$app_prodRelease(ocafeMainHomeItemDTO$GuidanceDTO0, h0, net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$GuidanceDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$GuidanceDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO.Companion {
            private net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO.Companion Companion;
        private final OcafeGuidanceDTO data;

        static {
            GuidanceDTO.Companion = new net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO.Companion(null);
        }

        public GuidanceDTO(int v, OcafeGuidanceDTO ocafeGuidanceDTO0, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO..serializer.INSTANCE.getDescriptor());
            }
            super(null);
            this.data = ocafeGuidanceDTO0;
        }

        public GuidanceDTO(OcafeGuidanceDTO ocafeGuidanceDTO0) {
            A.checkNotNullParameter(ocafeGuidanceDTO0, "data");
            super(null);
            this.data = ocafeGuidanceDTO0;
        }

        public final OcafeGuidanceDTO component1() {
            return this.data;
        }

        public final GuidanceDTO copy(OcafeGuidanceDTO ocafeGuidanceDTO0) {
            A.checkNotNullParameter(ocafeGuidanceDTO0, "data");
            return new GuidanceDTO(ocafeGuidanceDTO0);
        }

        public static GuidanceDTO copy$default(GuidanceDTO ocafeMainHomeItemDTO$GuidanceDTO0, OcafeGuidanceDTO ocafeGuidanceDTO0, int v, Object object0) {
            if((v & 1) != 0) {
                ocafeGuidanceDTO0 = ocafeMainHomeItemDTO$GuidanceDTO0.data;
            }
            return ocafeMainHomeItemDTO$GuidanceDTO0.copy(ocafeGuidanceDTO0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof GuidanceDTO ? A.areEqual(this.data, ((GuidanceDTO)object0).data) : false;
        }

        public final OcafeGuidanceDTO getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public GuidanceModel toModel() {
            return this.data.toModel();
        }

        @Override
        public String toString() {
            return "GuidanceDTO(data=" + this.data + ")";
        }

        public static final void write$Self$app_prodRelease(GuidanceDTO ocafeMainHomeItemDTO$GuidanceDTO0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeGuidanceDTO..serializer.INSTANCE, ocafeMainHomeItemDTO$GuidanceDTO0.data);
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$LabelItemDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/OcafeLabelItemDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafeLabelItemDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafeLabelItemDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafeLabelItemDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$LabelItemModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class LabelItemDTO extends OcafeMainHomeItemDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO.LabelItemDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$LabelItemDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer ocafeMainHomeItemDTO$LabelItemDTO$$serializer0 = new net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer();
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer.INSTANCE = ocafeMainHomeItemDTO$LabelItemDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO", ocafeMainHomeItemDTO$LabelItemDTO$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("data", false);
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{net.daum.android.cafe.v5.data.model.OcafeLabelItemDTO..serializer.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final LabelItemDTO deserialize(j j0) {
                OcafeLabelItemDTO ocafeLabelItemDTO0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                int v = 1;
                if(f0.decodeSequentially()) {
                    ocafeLabelItemDTO0 = (OcafeLabelItemDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeLabelItemDTO..serializer.INSTANCE, null);
                }
                else {
                    int v1 = 0;
                    ocafeLabelItemDTO0 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                ocafeLabelItemDTO0 = (OcafeLabelItemDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeLabelItemDTO..serializer.INSTANCE, ocafeLabelItemDTO0);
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
                return new LabelItemDTO(v, ocafeLabelItemDTO0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((LabelItemDTO)object0));
            }

            public final void serialize(l l0, LabelItemDTO ocafeMainHomeItemDTO$LabelItemDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeMainHomeItemDTO$LabelItemDTO0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer.descriptor);
                LabelItemDTO.write$Self$app_prodRelease(ocafeMainHomeItemDTO$LabelItemDTO0, h0, net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$LabelItemDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$LabelItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO.Companion {
            private net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO.Companion Companion;
        private final OcafeLabelItemDTO data;

        static {
            LabelItemDTO.Companion = new net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO.Companion(null);
        }

        public LabelItemDTO(int v, OcafeLabelItemDTO ocafeLabelItemDTO0, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO..serializer.INSTANCE.getDescriptor());
            }
            super(null);
            this.data = ocafeLabelItemDTO0;
        }

        public LabelItemDTO(OcafeLabelItemDTO ocafeLabelItemDTO0) {
            A.checkNotNullParameter(ocafeLabelItemDTO0, "data");
            super(null);
            this.data = ocafeLabelItemDTO0;
        }

        public final OcafeLabelItemDTO component1() {
            return this.data;
        }

        public final LabelItemDTO copy(OcafeLabelItemDTO ocafeLabelItemDTO0) {
            A.checkNotNullParameter(ocafeLabelItemDTO0, "data");
            return new LabelItemDTO(ocafeLabelItemDTO0);
        }

        public static LabelItemDTO copy$default(LabelItemDTO ocafeMainHomeItemDTO$LabelItemDTO0, OcafeLabelItemDTO ocafeLabelItemDTO0, int v, Object object0) {
            if((v & 1) != 0) {
                ocafeLabelItemDTO0 = ocafeMainHomeItemDTO$LabelItemDTO0.data;
            }
            return ocafeMainHomeItemDTO$LabelItemDTO0.copy(ocafeLabelItemDTO0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof LabelItemDTO ? A.areEqual(this.data, ((LabelItemDTO)object0).data) : false;
        }

        public final OcafeLabelItemDTO getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public LabelItemModel toModel() {
            return this.data.toModel();
        }

        @Override
        public String toString() {
            return "LabelItemDTO(data=" + this.data + ")";
        }

        public static final void write$Self$app_prodRelease(LabelItemDTO ocafeMainHomeItemDTO$LabelItemDTO0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeLabelItemDTO..serializer.INSTANCE, ocafeMainHomeItemDTO$LabelItemDTO0.data);
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$LatestPostDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/PostForListDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/PostForListDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/PostForListDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/PostForListDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$LatestPostModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class LatestPostDTO extends OcafeMainHomeItemDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO.LatestPostDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$LatestPostDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer ocafeMainHomeItemDTO$LatestPostDTO$$serializer0 = new net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer();
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer.INSTANCE = ocafeMainHomeItemDTO$LatestPostDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO", ocafeMainHomeItemDTO$LatestPostDTO$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("data", false);
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer() {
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
                r r0 = net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer.descriptor;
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
                return net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((LatestPostDTO)object0));
            }

            public final void serialize(l l0, LatestPostDTO ocafeMainHomeItemDTO$LatestPostDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeMainHomeItemDTO$LatestPostDTO0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer.descriptor);
                LatestPostDTO.write$Self$app_prodRelease(ocafeMainHomeItemDTO$LatestPostDTO0, h0, net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$LatestPostDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$LatestPostDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO.Companion {
            private net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO.Companion Companion;
        private final PostForListDTO data;

        static {
            LatestPostDTO.Companion = new net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO.Companion(null);
            LatestPostDTO.$stable = 8;
        }

        public LatestPostDTO(int v, PostForListDTO postForListDTO0, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO..serializer.INSTANCE.getDescriptor());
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

        public static LatestPostDTO copy$default(LatestPostDTO ocafeMainHomeItemDTO$LatestPostDTO0, PostForListDTO postForListDTO0, int v, Object object0) {
            if((v & 1) != 0) {
                postForListDTO0 = ocafeMainHomeItemDTO$LatestPostDTO0.data;
            }
            return ocafeMainHomeItemDTO$LatestPostDTO0.copy(postForListDTO0);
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

        @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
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

        public static final void write$Self$app_prodRelease(LatestPostDTO ocafeMainHomeItemDTO$LatestPostDTO0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.PostForListDTO..serializer.INSTANCE, ocafeMainHomeItemDTO$LatestPostDTO0.data);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001A\u00020\u0005H\u0016J\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00000\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$NativeAdDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "<init>", "()V", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$NativeAdPlaceholderModel;", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class NativeAdDTO extends OcafeMainHomeItemDTO {
        private static final kotlin.l $cachedSerializer$delegate;
        public static final int $stable;
        public static final NativeAdDTO INSTANCE;

        static {
            NativeAdDTO.INSTANCE = new NativeAdDTO();
            net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(11);
            NativeAdDTO.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
            NativeAdDTO.$stable = 8;
        }

        private NativeAdDTO() {
            super(null);
        }

        private static final b _init_$_anonymous_() {
            return new ObjectSerializer("net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.NativeAdDTO", NativeAdDTO.INSTANCE, new Annotation[0]);
        }

        private final b get$cachedSerializer() {
            return (b)NativeAdDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }

        @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public NativeAdPlaceholderModel toModel() {
            return new NativeAdPlaceholderModel(0L, 1, null);
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$PopularTableDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/OcafePopularTableDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafePopularTableDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafePopularTableDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafePopularTableDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$PopularTableModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class PopularTableDTO extends OcafeMainHomeItemDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO.PopularTableDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$PopularTableDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer ocafeMainHomeItemDTO$PopularTableDTO$$serializer0 = new net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer();
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer.INSTANCE = ocafeMainHomeItemDTO$PopularTableDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO", ocafeMainHomeItemDTO$PopularTableDTO$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("data", false);
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{net.daum.android.cafe.v5.data.model.OcafePopularTableDTO..serializer.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final PopularTableDTO deserialize(j j0) {
                OcafePopularTableDTO ocafePopularTableDTO0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                int v = 1;
                if(f0.decodeSequentially()) {
                    ocafePopularTableDTO0 = (OcafePopularTableDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafePopularTableDTO..serializer.INSTANCE, null);
                }
                else {
                    int v1 = 0;
                    ocafePopularTableDTO0 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                ocafePopularTableDTO0 = (OcafePopularTableDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafePopularTableDTO..serializer.INSTANCE, ocafePopularTableDTO0);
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
                return new PopularTableDTO(v, ocafePopularTableDTO0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((PopularTableDTO)object0));
            }

            public final void serialize(l l0, PopularTableDTO ocafeMainHomeItemDTO$PopularTableDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeMainHomeItemDTO$PopularTableDTO0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer.descriptor);
                PopularTableDTO.write$Self$app_prodRelease(ocafeMainHomeItemDTO$PopularTableDTO0, h0, net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$PopularTableDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$PopularTableDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO.Companion {
            private net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO.Companion Companion;
        private final OcafePopularTableDTO data;

        static {
            PopularTableDTO.Companion = new net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO.Companion(null);
            PopularTableDTO.$stable = 8;
        }

        public PopularTableDTO(int v, OcafePopularTableDTO ocafePopularTableDTO0, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO..serializer.INSTANCE.getDescriptor());
            }
            super(null);
            this.data = ocafePopularTableDTO0;
        }

        public PopularTableDTO(OcafePopularTableDTO ocafePopularTableDTO0) {
            A.checkNotNullParameter(ocafePopularTableDTO0, "data");
            super(null);
            this.data = ocafePopularTableDTO0;
        }

        public final OcafePopularTableDTO component1() {
            return this.data;
        }

        public final PopularTableDTO copy(OcafePopularTableDTO ocafePopularTableDTO0) {
            A.checkNotNullParameter(ocafePopularTableDTO0, "data");
            return new PopularTableDTO(ocafePopularTableDTO0);
        }

        public static PopularTableDTO copy$default(PopularTableDTO ocafeMainHomeItemDTO$PopularTableDTO0, OcafePopularTableDTO ocafePopularTableDTO0, int v, Object object0) {
            if((v & 1) != 0) {
                ocafePopularTableDTO0 = ocafeMainHomeItemDTO$PopularTableDTO0.data;
            }
            return ocafeMainHomeItemDTO$PopularTableDTO0.copy(ocafePopularTableDTO0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof PopularTableDTO ? A.areEqual(this.data, ((PopularTableDTO)object0).data) : false;
        }

        public final OcafePopularTableDTO getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public PopularTableModel toModel() {
            return this.data.toModel();
        }

        @Override
        public String toString() {
            return "PopularTableDTO(data=" + this.data + ")";
        }

        public static final void write$Self$app_prodRelease(PopularTableDTO ocafeMainHomeItemDTO$PopularTableDTO0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafePopularTableDTO..serializer.INSTANCE, ocafeMainHomeItemDTO$PopularTableDTO0.data);
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$RecommendTablesItemDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablesDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablesDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafeRecommendTablesDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablesDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$RecommendTablesItemModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class RecommendTablesItemDTO extends OcafeMainHomeItemDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO.RecommendTablesItemDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$RecommendTablesItemDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer ocafeMainHomeItemDTO$RecommendTablesItemDTO$$serializer0 = new net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer();
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer.INSTANCE = ocafeMainHomeItemDTO$RecommendTablesItemDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO", ocafeMainHomeItemDTO$RecommendTablesItemDTO$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("data", false);
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{net.daum.android.cafe.v5.data.model.OcafeRecommendTablesDTO..serializer.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final RecommendTablesItemDTO deserialize(j j0) {
                OcafeRecommendTablesDTO ocafeRecommendTablesDTO0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                int v = 1;
                if(f0.decodeSequentially()) {
                    ocafeRecommendTablesDTO0 = (OcafeRecommendTablesDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeRecommendTablesDTO..serializer.INSTANCE, null);
                }
                else {
                    int v1 = 0;
                    ocafeRecommendTablesDTO0 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                ocafeRecommendTablesDTO0 = (OcafeRecommendTablesDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeRecommendTablesDTO..serializer.INSTANCE, ocafeRecommendTablesDTO0);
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
                return new RecommendTablesItemDTO(v, ocafeRecommendTablesDTO0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((RecommendTablesItemDTO)object0));
            }

            public final void serialize(l l0, RecommendTablesItemDTO ocafeMainHomeItemDTO$RecommendTablesItemDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeMainHomeItemDTO$RecommendTablesItemDTO0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer.descriptor);
                RecommendTablesItemDTO.write$Self$app_prodRelease(ocafeMainHomeItemDTO$RecommendTablesItemDTO0, h0, net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$RecommendTablesItemDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$RecommendTablesItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO.Companion {
            private net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO.Companion Companion;
        private final OcafeRecommendTablesDTO data;

        static {
            RecommendTablesItemDTO.Companion = new net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO.Companion(null);
            RecommendTablesItemDTO.$stable = 8;
        }

        public RecommendTablesItemDTO(int v, OcafeRecommendTablesDTO ocafeRecommendTablesDTO0, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO..serializer.INSTANCE.getDescriptor());
            }
            super(null);
            this.data = ocafeRecommendTablesDTO0;
        }

        public RecommendTablesItemDTO(OcafeRecommendTablesDTO ocafeRecommendTablesDTO0) {
            A.checkNotNullParameter(ocafeRecommendTablesDTO0, "data");
            super(null);
            this.data = ocafeRecommendTablesDTO0;
        }

        public final OcafeRecommendTablesDTO component1() {
            return this.data;
        }

        public final RecommendTablesItemDTO copy(OcafeRecommendTablesDTO ocafeRecommendTablesDTO0) {
            A.checkNotNullParameter(ocafeRecommendTablesDTO0, "data");
            return new RecommendTablesItemDTO(ocafeRecommendTablesDTO0);
        }

        public static RecommendTablesItemDTO copy$default(RecommendTablesItemDTO ocafeMainHomeItemDTO$RecommendTablesItemDTO0, OcafeRecommendTablesDTO ocafeRecommendTablesDTO0, int v, Object object0) {
            if((v & 1) != 0) {
                ocafeRecommendTablesDTO0 = ocafeMainHomeItemDTO$RecommendTablesItemDTO0.data;
            }
            return ocafeMainHomeItemDTO$RecommendTablesItemDTO0.copy(ocafeRecommendTablesDTO0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof RecommendTablesItemDTO ? A.areEqual(this.data, ((RecommendTablesItemDTO)object0).data) : false;
        }

        public final OcafeRecommendTablesDTO getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public RecommendTablesItemModel toModel() {
            return this.data.toModel();
        }

        @Override
        public String toString() {
            return "RecommendTablesItemDTO(data=" + this.data + ")";
        }

        public static final void write$Self$app_prodRelease(RecommendTablesItemDTO ocafeMainHomeItemDTO$RecommendTablesItemDTO0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeRecommendTablesDTO..serializer.INSTANCE, ocafeMainHomeItemDTO$RecommendTablesItemDTO0.data);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001A\u00020\u0005H\u0016J\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00000\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO$UnknownTableItemDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "<init>", "()V", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$UnknownTableItemModel;", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class UnknownTableItemDTO extends OcafeMainHomeItemDTO {
        private static final kotlin.l $cachedSerializer$delegate;
        public static final int $stable;
        public static final UnknownTableItemDTO INSTANCE;

        static {
            UnknownTableItemDTO.INSTANCE = new UnknownTableItemDTO();
            net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(12);
            UnknownTableItemDTO.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
            UnknownTableItemDTO.$stable = 8;
        }

        private UnknownTableItemDTO() {
            super(null);
        }

        private static final b _init_$_anonymous_() {
            return new ObjectSerializer("net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.UnknownTableItemDTO", UnknownTableItemDTO.INSTANCE, new Annotation[0]);
        }

        private final b get$cachedSerializer() {
            return (b)UnknownTableItemDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }

        @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public UnknownTableItemModel toModel() {
            return UnknownTableItemModel.INSTANCE;
        }
    }

    public static final int $stable;

    private OcafeMainHomeItemDTO() {
        super();
    }

    public OcafeMainHomeItemDTO(s s0) {
        this();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();
}

