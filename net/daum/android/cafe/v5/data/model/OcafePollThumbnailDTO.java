package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0003\u001E\u001F B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J%\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0001¢\u0006\u0002\b\u001DR\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO$Poll;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO$Poll;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO$Poll;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO$Poll;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Poll", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafePollThumbnailDTO extends OcafePostThumbnailDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafePollThumbnailDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafePollThumbnailDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO", ocafePollThumbnailDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("data", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafePollThumbnailDTO deserialize(j j0) {
            Poll ocafePollThumbnailDTO$Poll0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                ocafePollThumbnailDTO$Poll0 = (Poll)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                ocafePollThumbnailDTO$Poll0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            ocafePollThumbnailDTO$Poll0 = (Poll)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.INSTANCE, ocafePollThumbnailDTO$Poll0);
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
            return new OcafePollThumbnailDTO(v, ocafePollThumbnailDTO$Poll0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OcafePollThumbnailDTO)object0));
        }

        public final void serialize(l l0, OcafePollThumbnailDTO ocafePollThumbnailDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafePollThumbnailDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafePollThumbnailDTO.write$Self$app_prodRelease(ocafePollThumbnailDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \'2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002&\'B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\b\u0010\u0012\u001A\u00020\u0013H\u0016J\t\u0010\u0014\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0004HÆ\u0003J\'\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\nHÖ\u0001J\t\u0010\u001D\u001A\u00020\u0004HÖ\u0001J%\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u00002\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000F¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO$Poll;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "title", "", "startDate", "endDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getStartDate", "getEndDate", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Poll;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Poll implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO.Poll.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO$Poll;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer ocafePollThumbnailDTO$Poll$$serializer0 = new net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer();
                net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.INSTANCE = ocafePollThumbnailDTO$Poll$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll", ocafePollThumbnailDTO$Poll$$serializer0, 3);
                pluginGeneratedSerialDescriptor0.addElement("title", false);
                pluginGeneratedSerialDescriptor0.addElement("startDate", false);
                pluginGeneratedSerialDescriptor0.addElement("endDate", false);
                net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final Poll deserialize(j j0) {
                int v;
                String s4;
                String s3;
                String s2;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    String s = f0.decodeStringElement(r0, 0);
                    String s1 = f0.decodeStringElement(r0, 1);
                    s2 = s;
                    s3 = f0.decodeStringElement(r0, 2);
                    s4 = s1;
                    v = 7;
                }
                else {
                    String s5 = null;
                    String s6 = null;
                    String s7 = null;
                    int v1 = 0;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                s5 = f0.decodeStringElement(r0, 0);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                s7 = f0.decodeStringElement(r0, 1);
                                v1 |= 2;
                                break;
                            }
                            case 2: {
                                s6 = f0.decodeStringElement(r0, 2);
                                v1 |= 4;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    s2 = s5;
                    s3 = s6;
                    s4 = s7;
                    v = v1;
                }
                f0.endStructure(r0);
                return new Poll(v, s2, s4, s3, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Poll)object0));
            }

            public final void serialize(l l0, Poll ocafePollThumbnailDTO$Poll0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafePollThumbnailDTO$Poll0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.descriptor);
                Poll.write$Self$app_prodRelease(ocafePollThumbnailDTO$Poll0, h0, net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO$Poll$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafePollThumbnailDTO$Poll;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll.Companion {
            private net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll.Companion Companion;
        private final String endDate;
        private final String startDate;
        private final String title;

        static {
            Poll.Companion = new net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll.Companion(null);
        }

        public Poll(int v, String s, String s1, String s2, D0 d00) {
            if(7 != (v & 7)) {
                t0.throwMissingFieldException(v, 7, net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.title = s;
            this.startDate = s1;
            this.endDate = s2;
        }

        public Poll(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "startDate");
            A.checkNotNullParameter(s2, "endDate");
            super();
            this.title = s;
            this.startDate = s1;
            this.endDate = s2;
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.startDate;
        }

        public final String component3() {
            return this.endDate;
        }

        public final Poll copy(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "startDate");
            A.checkNotNullParameter(s2, "endDate");
            return new Poll(s, s1, s2);
        }

        public static Poll copy$default(Poll ocafePollThumbnailDTO$Poll0, String s, String s1, String s2, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafePollThumbnailDTO$Poll0.title;
            }
            if((v & 2) != 0) {
                s1 = ocafePollThumbnailDTO$Poll0.startDate;
            }
            if((v & 4) != 0) {
                s2 = ocafePollThumbnailDTO$Poll0.endDate;
            }
            return ocafePollThumbnailDTO$Poll0.copy(s, s1, s2);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Poll)) {
                return false;
            }
            if(!A.areEqual(this.title, ((Poll)object0).title)) {
                return false;
            }
            return A.areEqual(this.startDate, ((Poll)object0).startDate) ? A.areEqual(this.endDate, ((Poll)object0).endDate) : false;
        }

        public final String getEndDate() {
            return this.endDate;
        }

        public final String getStartDate() {
            return this.startDate;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override
        public int hashCode() {
            return this.endDate.hashCode() + j0.e(this.title.hashCode() * 0x1F, 0x1F, this.startDate);
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Poll toModel() {
            return new net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Poll(this.title, this.startDate, this.endDate);
        }

        @Override
        public String toString() {
            return j0.r(androidx.compose.ui.contentcapture.a.w("Poll(title=", this.title, ", startDate=", this.startDate, ", endDate="), this.endDate, ")");
        }

        public static final void write$Self$app_prodRelease(Poll ocafePollThumbnailDTO$Poll0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, ocafePollThumbnailDTO$Poll0.title);
            h0.encodeStringElement(r0, 1, ocafePollThumbnailDTO$Poll0.startDate);
            h0.encodeStringElement(r0, 2, ocafePollThumbnailDTO$Poll0.endDate);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final Poll data;

    static {
        OcafePollThumbnailDTO.Companion = new Companion(null);
    }

    public OcafePollThumbnailDTO(int v, Poll ocafePollThumbnailDTO$Poll0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super(v, d00);
        this.data = ocafePollThumbnailDTO$Poll0;
    }

    public OcafePollThumbnailDTO(Poll ocafePollThumbnailDTO$Poll0) {
        A.checkNotNullParameter(ocafePollThumbnailDTO$Poll0, "data");
        super(null);
        this.data = ocafePollThumbnailDTO$Poll0;
    }

    public final Poll component1() {
        return this.data;
    }

    public final OcafePollThumbnailDTO copy(Poll ocafePollThumbnailDTO$Poll0) {
        A.checkNotNullParameter(ocafePollThumbnailDTO$Poll0, "data");
        return new OcafePollThumbnailDTO(ocafePollThumbnailDTO$Poll0);
    }

    public static OcafePollThumbnailDTO copy$default(OcafePollThumbnailDTO ocafePollThumbnailDTO0, Poll ocafePollThumbnailDTO$Poll0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafePollThumbnailDTO$Poll0 = ocafePollThumbnailDTO0.data;
        }
        return ocafePollThumbnailDTO0.copy(ocafePollThumbnailDTO$Poll0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OcafePollThumbnailDTO ? A.areEqual(this.data, ((OcafePollThumbnailDTO)object0).data) : false;
    }

    @Override  // net.daum.android.cafe.v5.data.model.OcafePostThumbnailDTO
    public a getData() {
        return this.getData();
    }

    public Poll getData() {
        return this.data;
    }

    @Override
    public int hashCode() {
        return this.data.hashCode();
    }

    @Override
    public String toString() {
        return "OcafePollThumbnailDTO(data=" + this.data + ")";
    }

    public static final void write$Self$app_prodRelease(OcafePollThumbnailDTO ocafePollThumbnailDTO0, h h0, r r0) {
        Poll ocafePollThumbnailDTO$Poll0 = ocafePollThumbnailDTO0.getData();
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO.Poll..serializer.INSTANCE, ocafePollThumbnailDTO$Poll0);
    }
}

