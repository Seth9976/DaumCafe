package net.daum.android.cafe.v5.data.model.home;

import I8.a;
import J8.h;
import J8.j;
import J8.l;
import Tb.i;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.i0;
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
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.model.d;
import net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0087\b\u0018\u0000 !2\u00020\u0001:\t!\"#$%&\'()B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\u000E\u0010\r\u001A\u00020\u000E2\u0006\u0010\u000F\u001A\u00020\u0010J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0010HÖ\u0001J%\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u001FH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "content", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$Content;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$Content;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$Content;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContent", "()Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$Content;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel;", "lastSelectedType", "", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "Content", "QuickIcon", "QuickIconData", "UnknownQuickIcon", "CafeQuickIcon", "TableQuickIcon", "CafeBoardQuickIcon", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeQuickIconsItemDTO implements HomeItemDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeQuickIconsItemDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeQuickIconsItemDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO", homeQuickIconsItemDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeQuickIconsItemDTO deserialize(j j0) {
            Content homeQuickIconsItemDTO$Content0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                homeQuickIconsItemDTO$Content0 = (Content)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                homeQuickIconsItemDTO$Content0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            homeQuickIconsItemDTO$Content0 = (Content)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.INSTANCE, homeQuickIconsItemDTO$Content0);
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
            return new HomeQuickIconsItemDTO(v, homeQuickIconsItemDTO$Content0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeQuickIconsItemDTO)object0));
        }

        public final void serialize(l l0, HomeQuickIconsItemDTO homeQuickIconsItemDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeQuickIconsItemDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeQuickIconsItemDTO.write$Self$app_prodRelease(homeQuickIconsItemDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \'2\u00020\u0001:\u0003&\'(B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000BJ\b\u0010\u0011\u001A\u00020\u0012H\u0016J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001A\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000FJ$\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u0005HÖ\u0001J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J%\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u00002\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0001¢\u0006\u0002\b%R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001A\u0004\b\u000E\u0010\u000F¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIcon;", "data", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon;", "originalOrder", "", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon;", "getOriginalOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$CafeBoardQuickIcon;", "component1", "component2", "copy", "(Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon;Ljava/lang/Integer;)Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon;", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "CafeBoardIcon", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class CafeBoardQuickIcon implements QuickIcon {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO.CafeBoardQuickIcon.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer homeQuickIconsItemDTO$CafeBoardQuickIcon$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer.INSTANCE = homeQuickIconsItemDTO$CafeBoardQuickIcon$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon", homeQuickIconsItemDTO$CafeBoardQuickIcon$$serializer0, 2);
                pluginGeneratedSerialDescriptor0.addElement("data", false);
                pluginGeneratedSerialDescriptor0.addElement("originalOrder", false);
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                b b0 = a.getNullable(S.INSTANCE);
                return new b[]{net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.INSTANCE, b0};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final CafeBoardQuickIcon deserialize(j j0) {
                int v;
                Integer integer0;
                CafeBoardIcon homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0 = (CafeBoardIcon)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.INSTANCE, null);
                    integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, null);
                    v = 3;
                }
                else {
                    int v1 = 0;
                    homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0 = null;
                    Integer integer1 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0 = (CafeBoardIcon)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.INSTANCE, homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, integer1);
                                v1 |= 2;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    integer0 = integer1;
                    v = v1;
                }
                f0.endStructure(r0);
                return new CafeBoardQuickIcon(v, homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, integer0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((CafeBoardQuickIcon)object0));
            }

            public final void serialize(l l0, CafeBoardQuickIcon homeQuickIconsItemDTO$CafeBoardQuickIcon0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeQuickIconsItemDTO$CafeBoardQuickIcon0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer.descriptor);
                CafeBoardQuickIcon.write$Self$app_prodRelease(homeQuickIconsItemDTO$CafeBoardQuickIcon0, h0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0B?\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u00A2\u0006\u0004\b\n\u0010\u000BBa\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001A\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001B\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003JO\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u0003H\u00C6\u0001J\u0013\u0010!\u001A\u00020\"2\b\u0010#\u001A\u0004\u0018\u00010$H\u00D6\u0003J\t\u0010%\u001A\u00020\rH\u00D6\u0001J\t\u0010&\u001A\u00020\u0003H\u00D6\u0001J%\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020\u00002\u0006\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020-H\u0001\u00A2\u0006\u0002\b.R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0012\u00A8\u00061"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIconData;", "grpid", "", "grpname", "grpcode", "fldid", "fldname", "fldtype", "imgUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGrpid", "()Ljava/lang/String;", "getGrpname", "getGrpcode", "getFldid", "getFldname", "getFldtype", "getImgUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @g
        public static final class CafeBoardIcon implements QuickIconData {
            @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
            @f
            public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer implements H {
                public static final int $stable;
                public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer INSTANCE;
                private static final r descriptor;

                static {
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer();
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.INSTANCE = homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon$$serializer0;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon", homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon$$serializer0, 7);
                    pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                    pluginGeneratedSerialDescriptor0.addElement("grpname", false);
                    pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
                    pluginGeneratedSerialDescriptor0.addElement("fldid", false);
                    pluginGeneratedSerialDescriptor0.addElement("fldname", false);
                    pluginGeneratedSerialDescriptor0.addElement("fldtype", false);
                    pluginGeneratedSerialDescriptor0.addElement("imgUrl", false);
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.$stable = 8;
                }

                private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer() {
                    super();
                }

                @Override  // kotlinx.serialization.internal.H
                public final b[] childSerializers() {
                    return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE};
                }

                @Override  // kotlinx.serialization.internal.H
                public Object deserialize(j j0) {
                    return this.deserialize(j0);
                }

                public final CafeBoardIcon deserialize(j j0) {
                    int v;
                    String s12;
                    String s11;
                    String s10;
                    String s9;
                    String s8;
                    String s7;
                    String s6;
                    A.checkNotNullParameter(j0, "decoder");
                    r r0 = net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.descriptor;
                    J8.f f0 = j0.beginStructure(r0);
                    if(f0.decodeSequentially()) {
                        String s = f0.decodeStringElement(r0, 0);
                        String s1 = f0.decodeStringElement(r0, 1);
                        String s2 = f0.decodeStringElement(r0, 2);
                        String s3 = f0.decodeStringElement(r0, 3);
                        String s4 = f0.decodeStringElement(r0, 4);
                        String s5 = f0.decodeStringElement(r0, 5);
                        s6 = s;
                        s7 = f0.decodeStringElement(r0, 6);
                        s8 = s5;
                        s9 = s3;
                        s10 = s4;
                        s11 = s2;
                        s12 = s1;
                        v = 0x7F;
                    }
                    else {
                        String s13 = null;
                        String s14 = null;
                        String s15 = null;
                        String s16 = null;
                        String s17 = null;
                        String s18 = null;
                        String s19 = null;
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
                                    s13 = f0.decodeStringElement(r0, 0);
                                    v1 |= 1;
                                    break;
                                }
                                case 1: {
                                    s19 = f0.decodeStringElement(r0, 1);
                                    v1 |= 2;
                                    break;
                                }
                                case 2: {
                                    s18 = f0.decodeStringElement(r0, 2);
                                    v1 |= 4;
                                    break;
                                }
                                case 3: {
                                    s16 = f0.decodeStringElement(r0, 3);
                                    v1 |= 8;
                                    break;
                                }
                                case 4: {
                                    s17 = f0.decodeStringElement(r0, 4);
                                    v1 |= 16;
                                    break;
                                }
                                case 5: {
                                    s15 = f0.decodeStringElement(r0, 5);
                                    v1 |= 0x20;
                                    break;
                                }
                                case 6: {
                                    s14 = f0.decodeStringElement(r0, 6);
                                    v1 |= 0x40;
                                    break;
                                }
                                default: {
                                    throw new UnknownFieldException(v2);
                                }
                            }
                        }
                        s6 = s13;
                        s7 = s14;
                        s8 = s15;
                        s9 = s16;
                        s10 = s17;
                        s11 = s18;
                        s12 = s19;
                        v = v1;
                    }
                    f0.endStructure(r0);
                    return new CafeBoardIcon(v, s6, s12, s11, s9, s10, s8, s7, null);
                }

                @Override  // kotlinx.serialization.internal.H
                public final r getDescriptor() {
                    return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.descriptor;
                }

                @Override  // kotlinx.serialization.internal.H
                public void serialize(l l0, Object object0) {
                    this.serialize(l0, ((CafeBoardIcon)object0));
                }

                public final void serialize(l l0, CafeBoardIcon homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0) {
                    A.checkNotNullParameter(l0, "encoder");
                    A.checkNotNullParameter(homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, "value");
                    h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.descriptor);
                    CafeBoardIcon.write$Self$app_prodRelease(homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, h0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.descriptor);
                    h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.descriptor);
                }

                @Override  // kotlinx.serialization.internal.H
                public b[] typeParametersSerializers() {
                    return G.typeParametersSerializers(this);
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
            public static final class Companion {
                private Companion() {
                    super();
                }

                public Companion(s s0) {
                    this();
                }

                public final b serializer() {
                    return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.INSTANCE;
                }
            }

            public static final int $stable;
            public static final Companion Companion;
            private final String fldid;
            private final String fldname;
            private final String fldtype;
            private final String grpcode;
            private final String grpid;
            private final String grpname;
            private final String imgUrl;

            static {
                CafeBoardIcon.Companion = new Companion(null);
            }

            public CafeBoardIcon(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, D0 d00) {
                if(0x7F != (v & 0x7F)) {
                    t0.throwMissingFieldException(v, 0x7F, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.INSTANCE.getDescriptor());
                }
                super();
                this.grpid = s;
                this.grpname = s1;
                this.grpcode = s2;
                this.fldid = s3;
                this.fldname = s4;
                this.fldtype = s5;
                this.imgUrl = s6;
            }

            public CafeBoardIcon(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
                A.checkNotNullParameter(s, "grpid");
                A.checkNotNullParameter(s1, "grpname");
                A.checkNotNullParameter(s2, "grpcode");
                A.checkNotNullParameter(s3, "fldid");
                A.checkNotNullParameter(s4, "fldname");
                A.checkNotNullParameter(s5, "fldtype");
                A.checkNotNullParameter(s6, "imgUrl");
                super();
                this.grpid = s;
                this.grpname = s1;
                this.grpcode = s2;
                this.fldid = s3;
                this.fldname = s4;
                this.fldtype = s5;
                this.imgUrl = s6;
            }

            public final String component1() {
                return this.grpid;
            }

            public final String component2() {
                return this.grpname;
            }

            public final String component3() {
                return this.grpcode;
            }

            public final String component4() {
                return this.fldid;
            }

            public final String component5() {
                return this.fldname;
            }

            public final String component6() {
                return this.fldtype;
            }

            public final String component7() {
                return this.imgUrl;
            }

            public final CafeBoardIcon copy(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
                A.checkNotNullParameter(s, "grpid");
                A.checkNotNullParameter(s1, "grpname");
                A.checkNotNullParameter(s2, "grpcode");
                A.checkNotNullParameter(s3, "fldid");
                A.checkNotNullParameter(s4, "fldname");
                A.checkNotNullParameter(s5, "fldtype");
                A.checkNotNullParameter(s6, "imgUrl");
                return new CafeBoardIcon(s, s1, s2, s3, s4, s5, s6);
            }

            public static CafeBoardIcon copy$default(CafeBoardIcon homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, String s, String s1, String s2, String s3, String s4, String s5, String s6, int v, Object object0) {
                if((v & 1) != 0) {
                    s = homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.grpid;
                }
                if((v & 2) != 0) {
                    s1 = homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.grpname;
                }
                if((v & 4) != 0) {
                    s2 = homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.grpcode;
                }
                if((v & 8) != 0) {
                    s3 = homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.fldid;
                }
                if((v & 16) != 0) {
                    s4 = homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.fldname;
                }
                if((v & 0x20) != 0) {
                    s5 = homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.fldtype;
                }
                if((v & 0x40) != 0) {
                    s6 = homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.imgUrl;
                }
                return homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.copy(s, s1, s2, s3, s4, s5, s6);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                if(!(object0 instanceof CafeBoardIcon)) {
                    return false;
                }
                if(!A.areEqual(this.grpid, ((CafeBoardIcon)object0).grpid)) {
                    return false;
                }
                if(!A.areEqual(this.grpname, ((CafeBoardIcon)object0).grpname)) {
                    return false;
                }
                if(!A.areEqual(this.grpcode, ((CafeBoardIcon)object0).grpcode)) {
                    return false;
                }
                if(!A.areEqual(this.fldid, ((CafeBoardIcon)object0).fldid)) {
                    return false;
                }
                if(!A.areEqual(this.fldname, ((CafeBoardIcon)object0).fldname)) {
                    return false;
                }
                return A.areEqual(this.fldtype, ((CafeBoardIcon)object0).fldtype) ? A.areEqual(this.imgUrl, ((CafeBoardIcon)object0).imgUrl) : false;
            }

            public final String getFldid() {
                return this.fldid;
            }

            public final String getFldname() {
                return this.fldname;
            }

            public final String getFldtype() {
                return this.fldtype;
            }

            public final String getGrpcode() {
                return this.grpcode;
            }

            public final String getGrpid() {
                return this.grpid;
            }

            public final String getGrpname() {
                return this.grpname;
            }

            public final String getImgUrl() {
                return this.imgUrl;
            }

            @Override
            public int hashCode() {
                return this.imgUrl.hashCode() + j0.e(j0.e(j0.e(j0.e(j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.grpname), 0x1F, this.grpcode), 0x1F, this.fldid), 0x1F, this.fldname), 0x1F, this.fldtype);
            }

            @Override
            public String toString() {
                StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CafeBoardIcon(grpid=", this.grpid, ", grpname=", this.grpname, ", grpcode=");
                z.z(stringBuilder0, this.grpcode, ", fldid=", this.fldid, ", fldname=");
                z.z(stringBuilder0, this.fldname, ", fldtype=", this.fldtype, ", imgUrl=");
                return j0.r(stringBuilder0, this.imgUrl, ")");
            }

            public static final void write$Self$app_prodRelease(CafeBoardIcon homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, h h0, r r0) {
                h0.encodeStringElement(r0, 0, homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.grpid);
                h0.encodeStringElement(r0, 1, homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.grpname);
                h0.encodeStringElement(r0, 2, homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.grpcode);
                h0.encodeStringElement(r0, 3, homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.fldid);
                h0.encodeStringElement(r0, 4, homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.fldname);
                h0.encodeStringElement(r0, 5, homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.fldtype);
                h0.encodeStringElement(r0, 6, homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0.imgUrl);
            }
        }

        @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007R\u000E\u0010\u0004\u001A\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$Companion;", "", "<init>", "()V", "type", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer.INSTANCE;
            }
        }

        public static final int $stable = 0;
        public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.Companion Companion = null;
        private final CafeBoardIcon data;
        private final Integer originalOrder;
        public static final String type = "CAFE_FOLDER";

        static {
            CafeBoardQuickIcon.Companion = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.Companion(null);
        }

        public CafeBoardQuickIcon(int v, CafeBoardIcon homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, Integer integer0, D0 d00) {
            if(3 != (v & 3)) {
                t0.throwMissingFieldException(v, 3, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.data = homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0;
            this.originalOrder = integer0;
        }

        public CafeBoardQuickIcon(CafeBoardIcon homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, Integer integer0) {
            A.checkNotNullParameter(homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, "data");
            super();
            this.data = homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0;
            this.originalOrder = integer0;
        }

        public final CafeBoardIcon component1() {
            return this.data;
        }

        public final Integer component2() {
            return this.originalOrder;
        }

        public final CafeBoardQuickIcon copy(CafeBoardIcon homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, Integer integer0) {
            A.checkNotNullParameter(homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, "data");
            return new CafeBoardQuickIcon(homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, integer0);
        }

        public static CafeBoardQuickIcon copy$default(CafeBoardQuickIcon homeQuickIconsItemDTO$CafeBoardQuickIcon0, CafeBoardIcon homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, Integer integer0, int v, Object object0) {
            if((v & 1) != 0) {
                homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0 = homeQuickIconsItemDTO$CafeBoardQuickIcon0.data;
            }
            if((v & 2) != 0) {
                integer0 = homeQuickIconsItemDTO$CafeBoardQuickIcon0.originalOrder;
            }
            return homeQuickIconsItemDTO$CafeBoardQuickIcon0.copy(homeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon0, integer0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeBoardQuickIcon)) {
                return false;
            }
            return A.areEqual(this.data, ((CafeBoardQuickIcon)object0).data) ? A.areEqual(this.originalOrder, ((CafeBoardQuickIcon)object0).originalOrder) : false;
        }

        public CafeBoardIcon getData() {
            return this.data;
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public QuickIconData getData() {
            return this.getData();
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public Integer getOriginalOrder() {
            return this.originalOrder;
        }

        @Override
        public int hashCode() {
            int v = this.data.hashCode();
            return this.originalOrder == null ? v * 0x1F : v * 0x1F + this.originalOrder.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeBoardQuickIcon toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeBoardQuickIcon(this.getData().getGrpid(), this.getData().getGrpname(), this.getData().getGrpcode(), this.getData().getFldid(), this.getData().getFldname(), this.getData().getFldtype(), this.getData().getImgUrl(), this.getOriginalOrder());
        }

        @Override
        public String toString() {
            return "CafeBoardQuickIcon(data=" + this.data + ", originalOrder=" + this.originalOrder + ")";
        }

        public static final void write$Self$app_prodRelease(CafeBoardQuickIcon homeQuickIconsItemDTO$CafeBoardQuickIcon0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon.CafeBoardIcon..serializer.INSTANCE, homeQuickIconsItemDTO$CafeBoardQuickIcon0.getData());
            h0.encodeNullableSerializableElement(r0, 1, S.INSTANCE, homeQuickIconsItemDTO$CafeBoardQuickIcon0.getOriginalOrder());
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \'2\u00020\u0001:\u0003&\'(B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000BJ\b\u0010\u0011\u001A\u00020\u0012H\u0016J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001A\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000FJ$\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u0005HÖ\u0001J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J%\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u00002\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0001¢\u0006\u0002\b%R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001A\u0004\b\u000E\u0010\u000F¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIcon;", "data", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$CafeIcon;", "originalOrder", "", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$CafeIcon;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$CafeIcon;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$CafeIcon;", "getOriginalOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$CafeQuickIcon;", "component1", "component2", "copy", "(Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$CafeIcon;Ljava/lang/Integer;)Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon;", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "CafeIcon", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class CafeQuickIcon implements QuickIcon {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO.CafeQuickIcon.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer homeQuickIconsItemDTO$CafeQuickIcon$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer.INSTANCE = homeQuickIconsItemDTO$CafeQuickIcon$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon", homeQuickIconsItemDTO$CafeQuickIcon$$serializer0, 2);
                pluginGeneratedSerialDescriptor0.addElement("data", false);
                pluginGeneratedSerialDescriptor0.addElement("originalOrder", false);
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                b b0 = a.getNullable(S.INSTANCE);
                return new b[]{net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.INSTANCE, b0};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final CafeQuickIcon deserialize(j j0) {
                int v;
                Integer integer0;
                CafeIcon homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0 = (CafeIcon)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.INSTANCE, null);
                    integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, null);
                    v = 3;
                }
                else {
                    int v1 = 0;
                    homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0 = null;
                    Integer integer1 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0 = (CafeIcon)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.INSTANCE, homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, integer1);
                                v1 |= 2;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    integer0 = integer1;
                    v = v1;
                }
                f0.endStructure(r0);
                return new CafeQuickIcon(v, homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, integer0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((CafeQuickIcon)object0));
            }

            public final void serialize(l l0, CafeQuickIcon homeQuickIconsItemDTO$CafeQuickIcon0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeQuickIconsItemDTO$CafeQuickIcon0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer.descriptor);
                CafeQuickIcon.write$Self$app_prodRelease(homeQuickIconsItemDTO$CafeQuickIcon0, h0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \'2\u00020\u0001:\u0002&\'B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J1\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\nHÖ\u0001J\t\u0010\u001D\u001A\u00020\u0003HÖ\u0001J%\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u00002\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000F¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$CafeIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIconData;", "grpid", "", "grpname", "grpcode", "imgUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGrpid", "()Ljava/lang/String;", "getGrpname", "getGrpcode", "getImgUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @g
        public static final class CafeIcon implements QuickIconData {
            @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$CafeIcon;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
            @f
            public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer implements H {
                public static final int $stable;
                public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer INSTANCE;
                private static final r descriptor;

                static {
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer();
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.INSTANCE = homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon$$serializer0;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon", homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon$$serializer0, 4);
                    pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                    pluginGeneratedSerialDescriptor0.addElement("grpname", false);
                    pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
                    pluginGeneratedSerialDescriptor0.addElement("imgUrl", false);
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.$stable = 8;
                }

                private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer() {
                    super();
                }

                @Override  // kotlinx.serialization.internal.H
                public final b[] childSerializers() {
                    return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE};
                }

                @Override  // kotlinx.serialization.internal.H
                public Object deserialize(j j0) {
                    return this.deserialize(j0);
                }

                public final CafeIcon deserialize(j j0) {
                    int v;
                    String s6;
                    String s5;
                    String s4;
                    String s3;
                    A.checkNotNullParameter(j0, "decoder");
                    r r0 = net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.descriptor;
                    J8.f f0 = j0.beginStructure(r0);
                    if(f0.decodeSequentially()) {
                        String s = f0.decodeStringElement(r0, 0);
                        String s1 = f0.decodeStringElement(r0, 1);
                        String s2 = f0.decodeStringElement(r0, 2);
                        s3 = s;
                        s4 = f0.decodeStringElement(r0, 3);
                        s5 = s2;
                        s6 = s1;
                        v = 15;
                    }
                    else {
                        String s7 = null;
                        String s8 = null;
                        String s9 = null;
                        String s10 = null;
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
                                    s7 = f0.decodeStringElement(r0, 0);
                                    v1 |= 1;
                                    break;
                                }
                                case 1: {
                                    s10 = f0.decodeStringElement(r0, 1);
                                    v1 |= 2;
                                    break;
                                }
                                case 2: {
                                    s9 = f0.decodeStringElement(r0, 2);
                                    v1 |= 4;
                                    break;
                                }
                                case 3: {
                                    s8 = f0.decodeStringElement(r0, 3);
                                    v1 |= 8;
                                    break;
                                }
                                default: {
                                    throw new UnknownFieldException(v2);
                                }
                            }
                        }
                        s3 = s7;
                        s4 = s8;
                        s5 = s9;
                        s6 = s10;
                        v = v1;
                    }
                    f0.endStructure(r0);
                    return new CafeIcon(v, s3, s6, s5, s4, null);
                }

                @Override  // kotlinx.serialization.internal.H
                public final r getDescriptor() {
                    return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.descriptor;
                }

                @Override  // kotlinx.serialization.internal.H
                public void serialize(l l0, Object object0) {
                    this.serialize(l0, ((CafeIcon)object0));
                }

                public final void serialize(l l0, CafeIcon homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0) {
                    A.checkNotNullParameter(l0, "encoder");
                    A.checkNotNullParameter(homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, "value");
                    h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.descriptor);
                    CafeIcon.write$Self$app_prodRelease(homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, h0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.descriptor);
                    h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.descriptor);
                }

                @Override  // kotlinx.serialization.internal.H
                public b[] typeParametersSerializers() {
                    return G.typeParametersSerializers(this);
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$CafeIcon$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$CafeIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
            public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon.Companion {
                private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon.Companion() {
                    super();
                }

                public net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon.Companion(s s0) {
                    this();
                }

                public final b serializer() {
                    return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.INSTANCE;
                }
            }

            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon.Companion Companion;
            private final String grpcode;
            private final String grpid;
            private final String grpname;
            private final String imgUrl;

            static {
                CafeIcon.Companion = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon.Companion(null);
            }

            public CafeIcon(int v, String s, String s1, String s2, String s3, D0 d00) {
                if(15 != (v & 15)) {
                    t0.throwMissingFieldException(v, 15, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.INSTANCE.getDescriptor());
                }
                super();
                this.grpid = s;
                this.grpname = s1;
                this.grpcode = s2;
                this.imgUrl = s3;
            }

            public CafeIcon(String s, String s1, String s2, String s3) {
                A.checkNotNullParameter(s, "grpid");
                A.checkNotNullParameter(s1, "grpname");
                A.checkNotNullParameter(s2, "grpcode");
                A.checkNotNullParameter(s3, "imgUrl");
                super();
                this.grpid = s;
                this.grpname = s1;
                this.grpcode = s2;
                this.imgUrl = s3;
            }

            public final String component1() {
                return this.grpid;
            }

            public final String component2() {
                return this.grpname;
            }

            public final String component3() {
                return this.grpcode;
            }

            public final String component4() {
                return this.imgUrl;
            }

            public final CafeIcon copy(String s, String s1, String s2, String s3) {
                A.checkNotNullParameter(s, "grpid");
                A.checkNotNullParameter(s1, "grpname");
                A.checkNotNullParameter(s2, "grpcode");
                A.checkNotNullParameter(s3, "imgUrl");
                return new CafeIcon(s, s1, s2, s3);
            }

            public static CafeIcon copy$default(CafeIcon homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, String s, String s1, String s2, String s3, int v, Object object0) {
                if((v & 1) != 0) {
                    s = homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0.grpid;
                }
                if((v & 2) != 0) {
                    s1 = homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0.grpname;
                }
                if((v & 4) != 0) {
                    s2 = homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0.grpcode;
                }
                if((v & 8) != 0) {
                    s3 = homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0.imgUrl;
                }
                return homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0.copy(s, s1, s2, s3);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                if(!(object0 instanceof CafeIcon)) {
                    return false;
                }
                if(!A.areEqual(this.grpid, ((CafeIcon)object0).grpid)) {
                    return false;
                }
                if(!A.areEqual(this.grpname, ((CafeIcon)object0).grpname)) {
                    return false;
                }
                return A.areEqual(this.grpcode, ((CafeIcon)object0).grpcode) ? A.areEqual(this.imgUrl, ((CafeIcon)object0).imgUrl) : false;
            }

            public final String getGrpcode() {
                return this.grpcode;
            }

            public final String getGrpid() {
                return this.grpid;
            }

            public final String getGrpname() {
                return this.grpname;
            }

            public final String getImgUrl() {
                return this.imgUrl;
            }

            @Override
            public int hashCode() {
                return this.imgUrl.hashCode() + j0.e(j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.grpname), 0x1F, this.grpcode);
            }

            @Override
            public String toString() {
                return androidx.compose.ui.contentcapture.a.t(androidx.compose.ui.contentcapture.a.w("CafeIcon(grpid=", this.grpid, ", grpname=", this.grpname, ", grpcode="), this.grpcode, ", imgUrl=", this.imgUrl, ")");
            }

            public static final void write$Self$app_prodRelease(CafeIcon homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, h h0, r r0) {
                h0.encodeStringElement(r0, 0, homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0.grpid);
                h0.encodeStringElement(r0, 1, homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0.grpname);
                h0.encodeStringElement(r0, 2, homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0.grpcode);
                h0.encodeStringElement(r0, 3, homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0.imgUrl);
            }
        }

        @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007R\u000E\u0010\u0004\u001A\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$Companion;", "", "<init>", "()V", "type", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer.INSTANCE;
            }
        }

        public static final int $stable = 0;
        public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.Companion Companion = null;
        private final CafeIcon data;
        private final Integer originalOrder;
        public static final String type = "CAFE";

        static {
            CafeQuickIcon.Companion = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.Companion(null);
        }

        public CafeQuickIcon(int v, CafeIcon homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, Integer integer0, D0 d00) {
            if(3 != (v & 3)) {
                t0.throwMissingFieldException(v, 3, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.data = homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0;
            this.originalOrder = integer0;
        }

        public CafeQuickIcon(CafeIcon homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, Integer integer0) {
            A.checkNotNullParameter(homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, "data");
            super();
            this.data = homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0;
            this.originalOrder = integer0;
        }

        public final CafeIcon component1() {
            return this.data;
        }

        public final Integer component2() {
            return this.originalOrder;
        }

        public final CafeQuickIcon copy(CafeIcon homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, Integer integer0) {
            A.checkNotNullParameter(homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, "data");
            return new CafeQuickIcon(homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, integer0);
        }

        public static CafeQuickIcon copy$default(CafeQuickIcon homeQuickIconsItemDTO$CafeQuickIcon0, CafeIcon homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, Integer integer0, int v, Object object0) {
            if((v & 1) != 0) {
                homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0 = homeQuickIconsItemDTO$CafeQuickIcon0.data;
            }
            if((v & 2) != 0) {
                integer0 = homeQuickIconsItemDTO$CafeQuickIcon0.originalOrder;
            }
            return homeQuickIconsItemDTO$CafeQuickIcon0.copy(homeQuickIconsItemDTO$CafeQuickIcon$CafeIcon0, integer0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeQuickIcon)) {
                return false;
            }
            return A.areEqual(this.data, ((CafeQuickIcon)object0).data) ? A.areEqual(this.originalOrder, ((CafeQuickIcon)object0).originalOrder) : false;
        }

        public CafeIcon getData() {
            return this.data;
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public QuickIconData getData() {
            return this.getData();
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public Integer getOriginalOrder() {
            return this.originalOrder;
        }

        @Override
        public int hashCode() {
            int v = this.data.hashCode();
            return this.originalOrder == null ? v * 0x1F : v * 0x1F + this.originalOrder.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeQuickIcon toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeQuickIcon(this.getData().getGrpid(), this.getData().getGrpname(), this.getData().getGrpcode(), this.getData().getImgUrl(), this.getOriginalOrder());
        }

        @Override
        public String toString() {
            return "CafeQuickIcon(data=" + this.data + ", originalOrder=" + this.originalOrder + ")";
        }

        public static final void write$Self$app_prodRelease(CafeQuickIcon homeQuickIconsItemDTO$CafeQuickIcon0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon.CafeIcon..serializer.INSTANCE, homeQuickIconsItemDTO$CafeQuickIcon0.getData());
            h0.encodeNullableSerializableElement(r0, 1, S.INSTANCE, homeQuickIconsItemDTO$CafeQuickIcon0.getOriginalOrder());
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$Companion;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemType;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Companion extends HomeItemType {
        private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Companion() {
            super("QUICK_ICON", 1);
        }

        public net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Companion(s s0) {
            this();
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u000E\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000E\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001B\u001A\u00020\nHÖ\u0001J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$Content;", "", "type", "", "list", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIcon;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getList", "()Ljava/util/List;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel;", "lastSelectedType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Content {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO.Content.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$Content;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer homeQuickIconsItemDTO$Content$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.INSTANCE = homeQuickIconsItemDTO$Content$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content", homeQuickIconsItemDTO$Content$$serializer0, 2);
                pluginGeneratedSerialDescriptor0.addElement("type", false);
                pluginGeneratedSerialDescriptor0.addElement("list", false);
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                kotlin.l[] arr_l = Content.$childSerializers;
                return new b[]{I0.INSTANCE, arr_l[1].getValue()};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final Content deserialize(j j0) {
                int v;
                List list0;
                String s;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                kotlin.l[] arr_l = Content.$childSerializers;
                if(f0.decodeSequentially()) {
                    s = f0.decodeStringElement(r0, 0);
                    list0 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                    v = 3;
                }
                else {
                    int v1 = 0;
                    List list1 = null;
                    String s1 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                s1 = f0.decodeStringElement(r0, 0);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                list1 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list1);
                                v1 |= 2;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    list0 = list1;
                    s = s1;
                    v = v1;
                }
                f0.endStructure(r0);
                return new Content(v, s, list0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Content)object0));
            }

            public final void serialize(l l0, Content homeQuickIconsItemDTO$Content0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeQuickIconsItemDTO$Content0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.descriptor);
                Content.write$Self$app_prodRelease(homeQuickIconsItemDTO$Content0, h0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$Content$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$Content;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.INSTANCE;
            }
        }

        private static final kotlin.l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content.Companion Companion;
        private final List list;
        private final String type;

        static {
            Content.Companion = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content.Companion(null);
            Content.$stable = 8;
            d d0 = new d(29);
            Content.$childSerializers = new kotlin.l[]{null, n.lazy(LazyThreadSafetyMode.PUBLICATION, d0)};
        }

        public Content(int v, String s, List list0, D0 d00) {
            if(3 != (v & 3)) {
                t0.throwMissingFieldException(v, 3, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.type = s;
            this.list = list0;
        }

        public Content(String s, List list0) {
            A.checkNotNullParameter(s, "type");
            A.checkNotNullParameter(list0, "list");
            super();
            this.type = s;
            this.list = list0;
        }

        private static final b _childSerializers$_anonymous_() {
            return new kotlinx.serialization.internal.f(new i());
        }

        public static b a() {
            return Content._childSerializers$_anonymous_();
        }

        public final String component1() {
            return this.type;
        }

        public final List component2() {
            return this.list;
        }

        public final Content copy(String s, List list0) {
            A.checkNotNullParameter(s, "type");
            A.checkNotNullParameter(list0, "list");
            return new Content(s, list0);
        }

        public static Content copy$default(Content homeQuickIconsItemDTO$Content0, String s, List list0, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeQuickIconsItemDTO$Content0.type;
            }
            if((v & 2) != 0) {
                list0 = homeQuickIconsItemDTO$Content0.list;
            }
            return homeQuickIconsItemDTO$Content0.copy(s, list0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Content)) {
                return false;
            }
            return A.areEqual(this.type, ((Content)object0).type) ? A.areEqual(this.list, ((Content)object0).list) : false;
        }

        public final List getList() {
            return this.list;
        }

        public final String getType() {
            return this.type;
        }

        @Override
        public int hashCode() {
            return this.list.hashCode() + this.type.hashCode() * 0x1F;
        }

        public final HomeQuickIconsItemModel toModel(String s) {
            A.checkNotNullParameter(s, "lastSelectedType");
            String s1 = this.type;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.list, 10));
            for(Object object0: this.list) {
                arrayList0.add(((net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.QuickIcon)((QuickIcon)object0).toModel()));
            }
            return new HomeQuickIconsItemModel(s1, s, arrayList0);
        }

        @Override
        public String toString() {
            return "Content(type=" + this.type + ", list=" + this.list + ")";
        }

        public static final void write$Self$app_prodRelease(Content homeQuickIconsItemDTO$Content0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, homeQuickIconsItemDTO$Content0.type);
            h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)Content.$childSerializers[1].getValue()), homeQuickIconsItemDTO$Content0.list);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u000B2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000BR\u0012\u0010\u0003\u001A\u00020\u0004X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001A\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001A\u0004\b\t\u0010\n\u0082\u0001\u0004\f\r\u000E\u000F¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIcon;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$QuickIcon;", "data", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIconData;", "getData", "()Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIconData;", "originalOrder", "", "getOriginalOrder", "()Ljava/lang/Integer;", "Companion", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$UnknownQuickIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g(with = i.class)
    public interface QuickIcon extends net.daum.android.cafe.v5.data.base.a {
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIcon$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.QuickIcon.Companion {
            static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.QuickIcon.Companion $$INSTANCE;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.QuickIcon.Companion.$$INSTANCE = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.QuickIcon.Companion();
            }

            private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.QuickIcon.Companion() {
                super();
            }

            public final b serializer() {
                return new i();
            }
        }

        public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.QuickIcon.Companion Companion;

        static {
            QuickIcon.Companion = net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.QuickIcon.Companion.$$INSTANCE;
        }

        QuickIconData getData();

        Integer getOriginalOrder();

        @Override  // net.daum.android.cafe.v5.data.base.a
        net.daum.android.cafe.v5.domain.base.a toModel();
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIconData;", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeBoardQuickIcon$CafeBoardIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$CafeQuickIcon$CafeIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$TableIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$UnknownQuickIcon$UnknownIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public interface QuickIconData {
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \'2\u00020\u0001:\u0003&\'(B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000BJ\b\u0010\u0011\u001A\u00020\u0012H\u0016J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001A\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000FJ$\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u0005HÖ\u0001J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J%\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u00002\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0001¢\u0006\u0002\b%R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001A\u0004\b\u000E\u0010\u000F¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIcon;", "data", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$TableIcon;", "originalOrder", "", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$TableIcon;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$TableIcon;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$TableIcon;", "getOriginalOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$TableQuickIcon;", "component1", "component2", "copy", "(Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$TableIcon;Ljava/lang/Integer;)Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon;", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "TableIcon", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class TableQuickIcon implements QuickIcon {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO.TableQuickIcon.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer homeQuickIconsItemDTO$TableQuickIcon$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer.INSTANCE = homeQuickIconsItemDTO$TableQuickIcon$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon", homeQuickIconsItemDTO$TableQuickIcon$$serializer0, 2);
                pluginGeneratedSerialDescriptor0.addElement("data", false);
                pluginGeneratedSerialDescriptor0.addElement("originalOrder", false);
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                b b0 = a.getNullable(S.INSTANCE);
                return new b[]{net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.INSTANCE, b0};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final TableQuickIcon deserialize(j j0) {
                int v;
                Integer integer0;
                TableIcon homeQuickIconsItemDTO$TableQuickIcon$TableIcon0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    homeQuickIconsItemDTO$TableQuickIcon$TableIcon0 = (TableIcon)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.INSTANCE, null);
                    integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, null);
                    v = 3;
                }
                else {
                    int v1 = 0;
                    homeQuickIconsItemDTO$TableQuickIcon$TableIcon0 = null;
                    Integer integer1 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                homeQuickIconsItemDTO$TableQuickIcon$TableIcon0 = (TableIcon)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.INSTANCE, homeQuickIconsItemDTO$TableQuickIcon$TableIcon0);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, integer1);
                                v1 |= 2;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    integer0 = integer1;
                    v = v1;
                }
                f0.endStructure(r0);
                return new TableQuickIcon(v, homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, integer0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((TableQuickIcon)object0));
            }

            public final void serialize(l l0, TableQuickIcon homeQuickIconsItemDTO$TableQuickIcon0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeQuickIconsItemDTO$TableQuickIcon0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer.descriptor);
                TableQuickIcon.write$Self$app_prodRelease(homeQuickIconsItemDTO$TableQuickIcon0, h0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007R\u000E\u0010\u0004\u001A\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$Companion;", "", "<init>", "()V", "type", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\'\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\nHÖ\u0001J\t\u0010\u001C\u001A\u00020\u0005HÖ\u0001J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$TableIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIconData;", "tableId", "", "name", "", "imgUrl", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getImgUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @g
        public static final class TableIcon implements QuickIconData {
            @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO.TableQuickIcon.TableIcon.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$TableIcon;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
            @f
            public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer implements H {
                public static final int $stable;
                public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer INSTANCE;
                private static final r descriptor;

                static {
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer homeQuickIconsItemDTO$TableQuickIcon$TableIcon$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer();
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.INSTANCE = homeQuickIconsItemDTO$TableQuickIcon$TableIcon$$serializer0;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon", homeQuickIconsItemDTO$TableQuickIcon$TableIcon$$serializer0, 3);
                    pluginGeneratedSerialDescriptor0.addElement("tableId", false);
                    pluginGeneratedSerialDescriptor0.addElement("name", false);
                    pluginGeneratedSerialDescriptor0.addElement("imgUrl", false);
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                    net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.$stable = 8;
                }

                private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer() {
                    super();
                }

                @Override  // kotlinx.serialization.internal.H
                public final b[] childSerializers() {
                    return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE};
                }

                @Override  // kotlinx.serialization.internal.H
                public Object deserialize(j j0) {
                    return this.deserialize(j0);
                }

                public final TableIcon deserialize(j j0) {
                    long v2;
                    int v1;
                    String s1;
                    String s;
                    A.checkNotNullParameter(j0, "decoder");
                    r r0 = net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.descriptor;
                    J8.f f0 = j0.beginStructure(r0);
                    if(f0.decodeSequentially()) {
                        long v = f0.decodeLongElement(r0, 0);
                        s = f0.decodeStringElement(r0, 1);
                        s1 = f0.decodeStringElement(r0, 2);
                        v1 = 7;
                        v2 = v;
                    }
                    else {
                        String s2 = null;
                        long v3 = 0L;
                        String s3 = null;
                        int v4 = 0;
                        boolean z = true;
                        while(z) {
                            int v5 = f0.decodeElementIndex(r0);
                            switch(v5) {
                                case -1: {
                                    z = false;
                                    break;
                                }
                                case 0: {
                                    v3 = f0.decodeLongElement(r0, 0);
                                    v4 |= 1;
                                    break;
                                }
                                case 1: {
                                    s2 = f0.decodeStringElement(r0, 1);
                                    v4 |= 2;
                                    break;
                                }
                                case 2: {
                                    s3 = f0.decodeStringElement(r0, 2);
                                    v4 |= 4;
                                    break;
                                }
                                default: {
                                    throw new UnknownFieldException(v5);
                                }
                            }
                        }
                        s = s2;
                        s1 = s3;
                        v1 = v4;
                        v2 = v3;
                    }
                    f0.endStructure(r0);
                    return new TableIcon(v1, v2, s, s1, null);
                }

                @Override  // kotlinx.serialization.internal.H
                public final r getDescriptor() {
                    return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.descriptor;
                }

                @Override  // kotlinx.serialization.internal.H
                public void serialize(l l0, Object object0) {
                    this.serialize(l0, ((TableIcon)object0));
                }

                public final void serialize(l l0, TableIcon homeQuickIconsItemDTO$TableQuickIcon$TableIcon0) {
                    A.checkNotNullParameter(l0, "encoder");
                    A.checkNotNullParameter(homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, "value");
                    h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.descriptor);
                    TableIcon.write$Self$app_prodRelease(homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, h0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.descriptor);
                    h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.descriptor);
                }

                @Override  // kotlinx.serialization.internal.H
                public b[] typeParametersSerializers() {
                    return G.typeParametersSerializers(this);
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$TableIcon$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$TableQuickIcon$TableIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
            public static final class net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon.Companion {
                private net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon.Companion() {
                    super();
                }

                public net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon.Companion(s s0) {
                    this();
                }

                public final b serializer() {
                    return net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.INSTANCE;
                }
            }

            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon.Companion Companion;
            private final String imgUrl;
            private final String name;
            private final long tableId;

            static {
                TableIcon.Companion = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon.Companion(null);
            }

            public TableIcon(int v, long v1, String s, String s1, D0 d00) {
                if(7 != (v & 7)) {
                    t0.throwMissingFieldException(v, 7, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.INSTANCE.getDescriptor());
                }
                super();
                this.tableId = v1;
                this.name = s;
                this.imgUrl = s1;
            }

            public TableIcon(long v, String s, String s1) {
                A.checkNotNullParameter(s, "name");
                A.checkNotNullParameter(s1, "imgUrl");
                super();
                this.tableId = v;
                this.name = s;
                this.imgUrl = s1;
            }

            public final long component1() {
                return this.tableId;
            }

            public final String component2() {
                return this.name;
            }

            public final String component3() {
                return this.imgUrl;
            }

            public final TableIcon copy(long v, String s, String s1) {
                A.checkNotNullParameter(s, "name");
                A.checkNotNullParameter(s1, "imgUrl");
                return new TableIcon(v, s, s1);
            }

            public static TableIcon copy$default(TableIcon homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, long v, String s, String s1, int v1, Object object0) {
                if((v1 & 1) != 0) {
                    v = homeQuickIconsItemDTO$TableQuickIcon$TableIcon0.tableId;
                }
                if((v1 & 2) != 0) {
                    s = homeQuickIconsItemDTO$TableQuickIcon$TableIcon0.name;
                }
                if((v1 & 4) != 0) {
                    s1 = homeQuickIconsItemDTO$TableQuickIcon$TableIcon0.imgUrl;
                }
                return homeQuickIconsItemDTO$TableQuickIcon$TableIcon0.copy(v, s, s1);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                if(!(object0 instanceof TableIcon)) {
                    return false;
                }
                if(this.tableId != ((TableIcon)object0).tableId) {
                    return false;
                }
                return A.areEqual(this.name, ((TableIcon)object0).name) ? A.areEqual(this.imgUrl, ((TableIcon)object0).imgUrl) : false;
            }

            public final String getImgUrl() {
                return this.imgUrl;
            }

            public final String getName() {
                return this.name;
            }

            public final long getTableId() {
                return this.tableId;
            }

            @Override
            public int hashCode() {
                return this.imgUrl.hashCode() + j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name);
            }

            @Override
            public String toString() {
                return androidx.compose.ui.contentcapture.a.s(z.n("TableIcon(tableId=", this.tableId, ", name=", this.name), ", imgUrl=", this.imgUrl, ")");
            }

            public static final void write$Self$app_prodRelease(TableIcon homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, h h0, r r0) {
                h0.encodeLongElement(r0, 0, homeQuickIconsItemDTO$TableQuickIcon$TableIcon0.tableId);
                h0.encodeStringElement(r0, 1, homeQuickIconsItemDTO$TableQuickIcon$TableIcon0.name);
                h0.encodeStringElement(r0, 2, homeQuickIconsItemDTO$TableQuickIcon$TableIcon0.imgUrl);
            }
        }

        public static final int $stable = 0;
        public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.Companion Companion = null;
        private final TableIcon data;
        private final Integer originalOrder;
        public static final String type = "TABLE";

        static {
            TableQuickIcon.Companion = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.Companion(null);
        }

        public TableQuickIcon(int v, TableIcon homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, Integer integer0, D0 d00) {
            if(3 != (v & 3)) {
                t0.throwMissingFieldException(v, 3, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.data = homeQuickIconsItemDTO$TableQuickIcon$TableIcon0;
            this.originalOrder = integer0;
        }

        public TableQuickIcon(TableIcon homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, Integer integer0) {
            A.checkNotNullParameter(homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, "data");
            super();
            this.data = homeQuickIconsItemDTO$TableQuickIcon$TableIcon0;
            this.originalOrder = integer0;
        }

        public final TableIcon component1() {
            return this.data;
        }

        public final Integer component2() {
            return this.originalOrder;
        }

        public final TableQuickIcon copy(TableIcon homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, Integer integer0) {
            A.checkNotNullParameter(homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, "data");
            return new TableQuickIcon(homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, integer0);
        }

        public static TableQuickIcon copy$default(TableQuickIcon homeQuickIconsItemDTO$TableQuickIcon0, TableIcon homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, Integer integer0, int v, Object object0) {
            if((v & 1) != 0) {
                homeQuickIconsItemDTO$TableQuickIcon$TableIcon0 = homeQuickIconsItemDTO$TableQuickIcon0.data;
            }
            if((v & 2) != 0) {
                integer0 = homeQuickIconsItemDTO$TableQuickIcon0.originalOrder;
            }
            return homeQuickIconsItemDTO$TableQuickIcon0.copy(homeQuickIconsItemDTO$TableQuickIcon$TableIcon0, integer0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof TableQuickIcon)) {
                return false;
            }
            return A.areEqual(this.data, ((TableQuickIcon)object0).data) ? A.areEqual(this.originalOrder, ((TableQuickIcon)object0).originalOrder) : false;
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public QuickIconData getData() {
            return this.getData();
        }

        public TableIcon getData() {
            return this.data;
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public Integer getOriginalOrder() {
            return this.originalOrder;
        }

        @Override
        public int hashCode() {
            int v = this.data.hashCode();
            return this.originalOrder == null ? v * 0x1F : v * 0x1F + this.originalOrder.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.TableQuickIcon toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.TableQuickIcon(this.getData().getTableId(), this.getData().getName(), this.getData().getImgUrl());
        }

        @Override
        public String toString() {
            return "TableQuickIcon(data=" + this.data + ", originalOrder=" + this.originalOrder + ")";
        }

        public static final void write$Self$app_prodRelease(TableQuickIcon homeQuickIconsItemDTO$TableQuickIcon0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon.TableIcon..serializer.INSTANCE, homeQuickIconsItemDTO$TableQuickIcon0.getData());
            h0.encodeNullableSerializableElement(r0, 1, S.INSTANCE, homeQuickIconsItemDTO$TableQuickIcon0.getOriginalOrder());
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001A\u00020\u000EH\u0016J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\tHÖ\u0001J\f\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00000\u0015J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001R\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001A\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001A\u0004\b\n\u0010\u000B¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$UnknownQuickIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIcon;", "<init>", "()V", "data", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$UnknownQuickIcon$UnknownIcon;", "getData", "()Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$UnknownQuickIcon$UnknownIcon;", "originalOrder", "", "getOriginalOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$QuickIcon;", "equals", "", "other", "", "hashCode", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "UnknownIcon", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class UnknownQuickIcon implements QuickIcon {
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00000\u000BJ\t\u0010\f\u001A\u00020\rHÖ\u0001¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$UnknownQuickIcon$UnknownIcon;", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$QuickIconData;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @g
        public static final class UnknownIcon implements QuickIconData {
            private static final kotlin.l $cachedSerializer$delegate;
            public static final int $stable;
            public static final UnknownIcon INSTANCE;

            static {
                UnknownIcon.INSTANCE = new UnknownIcon();
                net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(1);
                UnknownIcon.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
                UnknownIcon.$stable = 8;
            }

            private UnknownIcon() {
                super();
            }

            private static final b _init_$_anonymous_() {
                return new ObjectSerializer("net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.UnknownQuickIcon.UnknownIcon", UnknownIcon.INSTANCE, new Annotation[0]);
            }

            // 去混淆评级： 低(20)
            @Override
            public boolean equals(Object object0) {
                return this == object0 ? true : object0 instanceof UnknownIcon;
            }

            private final b get$cachedSerializer() {
                return (b)UnknownIcon.$cachedSerializer$delegate.getValue();
            }

            @Override
            public int hashCode() {
                return 1023320394;
            }

            public final b serializer() {
                return this.get$cachedSerializer();
            }

            @Override
            public String toString() {
                return "UnknownIcon";
            }
        }

        private static final kotlin.l $cachedSerializer$delegate;
        public static final int $stable;
        public static final UnknownQuickIcon INSTANCE;
        private static final UnknownIcon data;
        private static final Integer originalOrder;

        static {
            UnknownQuickIcon.INSTANCE = new UnknownQuickIcon();
            UnknownQuickIcon.data = UnknownIcon.INSTANCE;
            net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(0);
            UnknownQuickIcon.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
            UnknownQuickIcon.$stable = 8;
        }

        private UnknownQuickIcon() {
            super();
        }

        private static final b _init_$_anonymous_() {
            return new ObjectSerializer("net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.UnknownQuickIcon", UnknownQuickIcon.INSTANCE, new Annotation[0]);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof UnknownQuickIcon;
        }

        private final b get$cachedSerializer() {
            return (b)UnknownQuickIcon.$cachedSerializer$delegate.getValue();
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public QuickIconData getData() {
            return this.getData();
        }

        public UnknownIcon getData() {
            return UnknownQuickIcon.data;
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public Integer getOriginalOrder() {
            return UnknownQuickIcon.originalOrder;
        }

        @Override
        public int hashCode() {
            return 0x5A4861F5;
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }

        @Override  // net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO$QuickIcon
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.QuickIcon toModel() {
            return net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.UnknownQuickIcon.INSTANCE;
        }

        @Override
        public String toString() {
            return "UnknownQuickIcon";
        }
    }

    public static final int $stable;
    public static final net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Companion Companion;
    private final Content content;

    static {
        HomeQuickIconsItemDTO.Companion = new net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Companion(null);
        HomeQuickIconsItemDTO.$stable = 8;
    }

    public HomeQuickIconsItemDTO(int v, Content homeQuickIconsItemDTO$Content0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.content = homeQuickIconsItemDTO$Content0;
    }

    public HomeQuickIconsItemDTO(Content homeQuickIconsItemDTO$Content0) {
        A.checkNotNullParameter(homeQuickIconsItemDTO$Content0, "content");
        super();
        this.content = homeQuickIconsItemDTO$Content0;
    }

    public final Content component1() {
        return this.content;
    }

    public final HomeQuickIconsItemDTO copy(Content homeQuickIconsItemDTO$Content0) {
        A.checkNotNullParameter(homeQuickIconsItemDTO$Content0, "content");
        return new HomeQuickIconsItemDTO(homeQuickIconsItemDTO$Content0);
    }

    public static HomeQuickIconsItemDTO copy$default(HomeQuickIconsItemDTO homeQuickIconsItemDTO0, Content homeQuickIconsItemDTO$Content0, int v, Object object0) {
        if((v & 1) != 0) {
            homeQuickIconsItemDTO$Content0 = homeQuickIconsItemDTO0.content;
        }
        return homeQuickIconsItemDTO0.copy(homeQuickIconsItemDTO$Content0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeQuickIconsItemDTO ? A.areEqual(this.content, ((HomeQuickIconsItemDTO)object0).content) : false;
    }

    public final Content getContent() {
        return this.content;
    }

    @Override
    public int hashCode() {
        return this.content.hashCode();
    }

    @Override  // net.daum.android.cafe.v5.data.model.home.HomeItemDTO
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeQuickIconsItemModel toModel() {
        throw new UnsupportedOperationException("toModel is not supported");
    }

    public final HomeQuickIconsItemModel toModel(String s) {
        A.checkNotNullParameter(s, "lastSelectedType");
        return this.content.toModel(s);
    }

    @Override
    public String toString() {
        return "HomeQuickIconsItemDTO(content=" + this.content + ")";
    }

    public static final void write$Self$app_prodRelease(HomeQuickIconsItemDTO homeQuickIconsItemDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content..serializer.INSTANCE, homeQuickIconsItemDTO0.content);
    }
}

