package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import java.util.List;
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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0003\u001E\u001F B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J%\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0001¢\u0006\u0002\b\u001DR\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO$Image;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO$Image;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO$Image;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO$Image;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Image", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeImageThumbnailDTO extends OcafePostThumbnailDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeImageThumbnailDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeImageThumbnailDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO", ocafeImageThumbnailDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("data", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeImageThumbnailDTO deserialize(j j0) {
            Image ocafeImageThumbnailDTO$Image0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                ocafeImageThumbnailDTO$Image0 = (Image)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                ocafeImageThumbnailDTO$Image0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            ocafeImageThumbnailDTO$Image0 = (Image)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.INSTANCE, ocafeImageThumbnailDTO$Image0);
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
            return new OcafeImageThumbnailDTO(v, ocafeImageThumbnailDTO$Image0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OcafeImageThumbnailDTO)object0));
        }

        public final void serialize(l l0, OcafeImageThumbnailDTO ocafeImageThumbnailDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeImageThumbnailDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeImageThumbnailDTO.write$Self$app_prodRelease(ocafeImageThumbnailDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B)\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nB=\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\u0007\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000EJ\b\u0010\u0015\u001A\u00020\u0016H\u0016J\u000F\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0007HÆ\u0003J\u000B\u0010\u0019\u001A\u0004\u0018\u00010\u0005HÆ\u0003J/\u0010\u001A\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00072\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\u0007HÖ\u0001J\t\u0010 \u001A\u00020\u0005HÖ\u0001J%\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u00002\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0001¢\u0006\u0002\b(R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO$Image;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "imageThumbnailUrls", "", "", "count", "", "representationImageUrl", "<init>", "(Ljava/util/List;ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getImageThumbnailUrls", "()Ljava/util/List;", "getCount", "()I", "getRepresentationImageUrl", "()Ljava/lang/String;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Image;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Image implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO.Image.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO$Image;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer ocafeImageThumbnailDTO$Image$$serializer0 = new net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer();
                net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.INSTANCE = ocafeImageThumbnailDTO$Image$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image", ocafeImageThumbnailDTO$Image$$serializer0, 3);
                pluginGeneratedSerialDescriptor0.addElement("imageThumbnailUrls", false);
                pluginGeneratedSerialDescriptor0.addElement("count", false);
                pluginGeneratedSerialDescriptor0.addElement("representationImageUrl", true);
                net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{Image.$childSerializers[0].getValue(), S.INSTANCE, I8.a.getNullable(I0.INSTANCE)};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final Image deserialize(j j0) {
                int v1;
                String s;
                int v;
                List list0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                kotlin.l[] arr_l = Image.$childSerializers;
                if(f0.decodeSequentially()) {
                    list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                    v = f0.decodeIntElement(r0, 1);
                    s = (String)f0.decodeNullableSerializableElement(r0, 2, I0.INSTANCE, null);
                    v1 = 7;
                }
                else {
                    int v2 = 0;
                    List list1 = null;
                    String s1 = null;
                    int v3 = 0;
                    boolean z = true;
                    while(z) {
                        int v4 = f0.decodeElementIndex(r0);
                        switch(v4) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                list1 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list1);
                                v3 |= 1;
                                break;
                            }
                            case 1: {
                                v2 = f0.decodeIntElement(r0, 1);
                                v3 |= 2;
                                break;
                            }
                            case 2: {
                                s1 = (String)f0.decodeNullableSerializableElement(r0, 2, I0.INSTANCE, s1);
                                v3 |= 4;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v4);
                            }
                        }
                    }
                    v = v2;
                    v1 = v3;
                    list0 = list1;
                    s = s1;
                }
                f0.endStructure(r0);
                return new Image(v1, list0, v, s, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Image)object0));
            }

            public final void serialize(l l0, Image ocafeImageThumbnailDTO$Image0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeImageThumbnailDTO$Image0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.descriptor);
                Image.write$Self$app_prodRelease(ocafeImageThumbnailDTO$Image0, h0, net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO$Image$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeImageThumbnailDTO$Image;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image.Companion {
            private net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.INSTANCE;
            }
        }

        private static final kotlin.l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image.Companion Companion;
        private final int count;
        private final List imageThumbnailUrls;
        private final String representationImageUrl;

        static {
            Image.Companion = new net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image.Companion(null);
            Image.$stable = 8;
            net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(10);
            Image.$childSerializers = new kotlin.l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null, null};
        }

        public Image(int v, List list0, int v1, String s, D0 d00) {
            if(3 != (v & 3)) {
                t0.throwMissingFieldException(v, 3, net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.imageThumbnailUrls = list0;
            this.count = v1;
            if((v & 4) == 0) {
                this.representationImageUrl = null;
                return;
            }
            this.representationImageUrl = s;
        }

        public Image(List list0, int v, String s) {
            A.checkNotNullParameter(list0, "imageThumbnailUrls");
            super();
            this.imageThumbnailUrls = list0;
            this.count = v;
            this.representationImageUrl = s;
        }

        public Image(List list0, int v, String s, int v1, s s1) {
            if((v1 & 4) != 0) {
                s = null;
            }
            this(list0, v, s);
        }

        private static final b _childSerializers$_anonymous_() {
            return new kotlinx.serialization.internal.f(I0.INSTANCE);
        }

        public final List component1() {
            return this.imageThumbnailUrls;
        }

        public final int component2() {
            return this.count;
        }

        public final String component3() {
            return this.representationImageUrl;
        }

        public final Image copy(List list0, int v, String s) {
            A.checkNotNullParameter(list0, "imageThumbnailUrls");
            return new Image(list0, v, s);
        }

        public static Image copy$default(Image ocafeImageThumbnailDTO$Image0, List list0, int v, String s, int v1, Object object0) {
            if((v1 & 1) != 0) {
                list0 = ocafeImageThumbnailDTO$Image0.imageThumbnailUrls;
            }
            if((v1 & 2) != 0) {
                v = ocafeImageThumbnailDTO$Image0.count;
            }
            if((v1 & 4) != 0) {
                s = ocafeImageThumbnailDTO$Image0.representationImageUrl;
            }
            return ocafeImageThumbnailDTO$Image0.copy(list0, v, s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Image)) {
                return false;
            }
            if(!A.areEqual(this.imageThumbnailUrls, ((Image)object0).imageThumbnailUrls)) {
                return false;
            }
            return this.count == ((Image)object0).count ? A.areEqual(this.representationImageUrl, ((Image)object0).representationImageUrl) : false;
        }

        public final int getCount() {
            return this.count;
        }

        public final List getImageThumbnailUrls() {
            return this.imageThumbnailUrls;
        }

        public final String getRepresentationImageUrl() {
            return this.representationImageUrl;
        }

        @Override
        public int hashCode() {
            int v = j0.c(this.count, this.imageThumbnailUrls.hashCode() * 0x1F, 0x1F);
            return this.representationImageUrl == null ? v : v + this.representationImageUrl.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Image toModel() {
            return new net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Image(this.imageThumbnailUrls, this.count, this.representationImageUrl);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("Image(imageThumbnailUrls=");
            stringBuilder0.append(this.imageThumbnailUrls);
            stringBuilder0.append(", count=");
            stringBuilder0.append(this.count);
            stringBuilder0.append(", representationImageUrl=");
            return j0.r(stringBuilder0, this.representationImageUrl, ")");
        }

        public static final void write$Self$app_prodRelease(Image ocafeImageThumbnailDTO$Image0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)Image.$childSerializers[0].getValue()), ocafeImageThumbnailDTO$Image0.imageThumbnailUrls);
            h0.encodeIntElement(r0, 1, ocafeImageThumbnailDTO$Image0.count);
            if(h0.shouldEncodeElementDefault(r0, 2) || ocafeImageThumbnailDTO$Image0.representationImageUrl != null) {
                h0.encodeNullableSerializableElement(r0, 2, I0.INSTANCE, ocafeImageThumbnailDTO$Image0.representationImageUrl);
            }
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final Image data;

    static {
        OcafeImageThumbnailDTO.Companion = new Companion(null);
        OcafeImageThumbnailDTO.$stable = 8;
    }

    public OcafeImageThumbnailDTO(int v, Image ocafeImageThumbnailDTO$Image0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super(v, d00);
        this.data = ocafeImageThumbnailDTO$Image0;
    }

    public OcafeImageThumbnailDTO(Image ocafeImageThumbnailDTO$Image0) {
        A.checkNotNullParameter(ocafeImageThumbnailDTO$Image0, "data");
        super(null);
        this.data = ocafeImageThumbnailDTO$Image0;
    }

    public final Image component1() {
        return this.data;
    }

    public final OcafeImageThumbnailDTO copy(Image ocafeImageThumbnailDTO$Image0) {
        A.checkNotNullParameter(ocafeImageThumbnailDTO$Image0, "data");
        return new OcafeImageThumbnailDTO(ocafeImageThumbnailDTO$Image0);
    }

    public static OcafeImageThumbnailDTO copy$default(OcafeImageThumbnailDTO ocafeImageThumbnailDTO0, Image ocafeImageThumbnailDTO$Image0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeImageThumbnailDTO$Image0 = ocafeImageThumbnailDTO0.data;
        }
        return ocafeImageThumbnailDTO0.copy(ocafeImageThumbnailDTO$Image0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OcafeImageThumbnailDTO ? A.areEqual(this.data, ((OcafeImageThumbnailDTO)object0).data) : false;
    }

    @Override  // net.daum.android.cafe.v5.data.model.OcafePostThumbnailDTO
    public a getData() {
        return this.getData();
    }

    public Image getData() {
        return this.data;
    }

    @Override
    public int hashCode() {
        return this.data.hashCode();
    }

    @Override
    public String toString() {
        return "OcafeImageThumbnailDTO(data=" + this.data + ")";
    }

    public static final void write$Self$app_prodRelease(OcafeImageThumbnailDTO ocafeImageThumbnailDTO0, h h0, r r0) {
        Image ocafeImageThumbnailDTO$Image0 = ocafeImageThumbnailDTO0.getData();
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO.Image..serializer.INSTANCE, ocafeImageThumbnailDTO$Image0);
    }
}

