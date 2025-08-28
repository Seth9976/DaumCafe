package net.daum.android.cafe.v5.data.model.home;

import B.e;
import J8.h;
import J8.j;
import J8.l;
import Tb.o;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u0000  2\u00020\u0001:\b !\"#$%&\'B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "content", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$Content;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$Content;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$Content;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContent", "()Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$Content;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "Content", "RecommendFanCafe", "FanCafe", "FandomCafe", "StarArticles", "StarArticle", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeRecommendFanCafeItemDTO implements HomeItemDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeRecommendFanCafeItemDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeRecommendFanCafeItemDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO", homeRecommendFanCafeItemDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeRecommendFanCafeItemDTO deserialize(j j0) {
            Content homeRecommendFanCafeItemDTO$Content0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                homeRecommendFanCafeItemDTO$Content0 = (Content)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                homeRecommendFanCafeItemDTO$Content0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            homeRecommendFanCafeItemDTO$Content0 = (Content)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.INSTANCE, homeRecommendFanCafeItemDTO$Content0);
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
            return new HomeRecommendFanCafeItemDTO(v, homeRecommendFanCafeItemDTO$Content0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeRecommendFanCafeItemDTO)object0));
        }

        public final void serialize(l l0, HomeRecommendFanCafeItemDTO homeRecommendFanCafeItemDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeRecommendFanCafeItemDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeRecommendFanCafeItemDTO.write$Self$app_prodRelease(homeRecommendFanCafeItemDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$Companion;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemType;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion extends HomeItemType {
        private Companion() {
            super("RECOMMEND_FAN_CAFE", 1);
        }

        public Companion(s s0) {
            this();
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B1\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\t0\u0004\u00A2\u0006\u0004\b\n\u0010\u000BBK\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000E\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\n\u0010\u0010J\b\u0010\u0015\u001A\u00020\u0002H\u0016J\u000F\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003J\u000F\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004H\u00C6\u0003J\u000F\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\t0\u0004H\u00C6\u0003J9\u0010\u0019\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00042\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u00042\u000E\b\u0002\u0010\b\u001A\b\u0012\u0004\u0012\u00020\t0\u0004H\u00C6\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DH\u00D6\u0003J\t\u0010\u001E\u001A\u00020\rH\u00D6\u0001J\t\u0010\u001F\u001A\u00020 H\u00D6\u0001J%\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u00002\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0001\u00A2\u0006\u0002\b(R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0017\u0010\b\u001A\b\u0012\u0004\u0012\u00020\t0\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012\u00A8\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$Content;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel;", "recommendFancafes", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$RecommendFanCafe;", "fandomCafe", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FandomCafe;", "starArticles", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticles;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRecommendFancafes", "()Ljava/util/List;", "getFandomCafe", "getStarArticles", "toModel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Content implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO.Content.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$Content;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer homeRecommendFanCafeItemDTO$Content$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.INSTANCE = homeRecommendFanCafeItemDTO$Content$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content", homeRecommendFanCafeItemDTO$Content$$serializer0, 3);
                pluginGeneratedSerialDescriptor0.addElement("recommendFancafes", false);
                pluginGeneratedSerialDescriptor0.addElement("fandomCafe", false);
                pluginGeneratedSerialDescriptor0.addElement("starArticles", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                kotlin.l[] arr_l = Content.$childSerializers;
                return new b[]{arr_l[0].getValue(), arr_l[1].getValue(), arr_l[2].getValue()};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final Content deserialize(j j0) {
                List list5;
                int v;
                List list4;
                List list3;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                kotlin.l[] arr_l = Content.$childSerializers;
                List list0 = null;
                if(f0.decodeSequentially()) {
                    List list1 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                    List list2 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                    list3 = (List)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                    list4 = list1;
                    v = 7;
                    list5 = list2;
                }
                else {
                    int v1 = 0;
                    List list6 = null;
                    List list7 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list0);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                list6 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list6);
                                v1 |= 2;
                                break;
                            }
                            case 2: {
                                list7 = (List)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), list7);
                                v1 |= 4;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    v = v1;
                    list4 = list0;
                    list5 = list6;
                    list3 = list7;
                }
                f0.endStructure(r0);
                return new Content(v, list4, list5, list3, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Content)object0));
            }

            public final void serialize(l l0, Content homeRecommendFanCafeItemDTO$Content0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendFanCafeItemDTO$Content0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.descriptor);
                Content.write$Self$app_prodRelease(homeRecommendFanCafeItemDTO$Content0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$Content$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$Content;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.INSTANCE;
            }
        }

        private static final kotlin.l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content.Companion Companion;
        private final List fandomCafe;
        private final List recommendFancafes;
        private final List starArticles;

        static {
            Content.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content.Companion(null);
            Content.$stable = 8;
            net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(5);
            kotlin.l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
            net.daum.android.cafe.v5.data.model.home.a a1 = new net.daum.android.cafe.v5.data.model.home.a(6);
            kotlin.l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a1);
            net.daum.android.cafe.v5.data.model.home.a a2 = new net.daum.android.cafe.v5.data.model.home.a(7);
            Content.$childSerializers = new kotlin.l[]{l0, l1, n.lazy(LazyThreadSafetyMode.PUBLICATION, a2)};
        }

        public Content(int v, List list0, List list1, List list2, D0 d00) {
            if(7 != (v & 7)) {
                t0.throwMissingFieldException(v, 7, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.recommendFancafes = list0;
            this.fandomCafe = list1;
            this.starArticles = list2;
        }

        public Content(List list0, List list1, List list2) {
            A.checkNotNullParameter(list0, "recommendFancafes");
            A.checkNotNullParameter(list1, "fandomCafe");
            A.checkNotNullParameter(list2, "starArticles");
            super();
            this.recommendFancafes = list0;
            this.fandomCafe = list1;
            this.starArticles = list2;
        }

        private static final b _childSerializers$_anonymous_() {
            return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.INSTANCE);
        }

        private static final b _childSerializers$_anonymous_$3() {
            return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.INSTANCE);
        }

        private static final b _childSerializers$_anonymous_$4() {
            return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.INSTANCE);
        }

        public final List component1() {
            return this.recommendFancafes;
        }

        public final List component2() {
            return this.fandomCafe;
        }

        public final List component3() {
            return this.starArticles;
        }

        public final Content copy(List list0, List list1, List list2) {
            A.checkNotNullParameter(list0, "recommendFancafes");
            A.checkNotNullParameter(list1, "fandomCafe");
            A.checkNotNullParameter(list2, "starArticles");
            return new Content(list0, list1, list2);
        }

        public static Content copy$default(Content homeRecommendFanCafeItemDTO$Content0, List list0, List list1, List list2, int v, Object object0) {
            if((v & 1) != 0) {
                list0 = homeRecommendFanCafeItemDTO$Content0.recommendFancafes;
            }
            if((v & 2) != 0) {
                list1 = homeRecommendFanCafeItemDTO$Content0.fandomCafe;
            }
            if((v & 4) != 0) {
                list2 = homeRecommendFanCafeItemDTO$Content0.starArticles;
            }
            return homeRecommendFanCafeItemDTO$Content0.copy(list0, list1, list2);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Content)) {
                return false;
            }
            if(!A.areEqual(this.recommendFancafes, ((Content)object0).recommendFancafes)) {
                return false;
            }
            return A.areEqual(this.fandomCafe, ((Content)object0).fandomCafe) ? A.areEqual(this.starArticles, ((Content)object0).starArticles) : false;
        }

        public final List getFandomCafe() {
            return this.fandomCafe;
        }

        public final List getRecommendFancafes() {
            return this.recommendFancafes;
        }

        public final List getStarArticles() {
            return this.starArticles;
        }

        @Override
        public int hashCode() {
            return this.starArticles.hashCode() + j0.i(this.fandomCafe, this.recommendFancafes.hashCode() * 0x1F, 0x1F);
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public HomeRecommendFanCafeItemModel toModel() {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.recommendFancafes, 10));
            for(Object object0: this.recommendFancafes) {
                arrayList0.add(((RecommendFanCafe)object0).toModel());
            }
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(this.fandomCafe, 10));
            for(Object object1: this.fandomCafe) {
                arrayList1.add(((FandomCafe)object1).toModel());
            }
            ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(this.starArticles, 10));
            for(Object object2: this.starArticles) {
                arrayList2.add(((StarArticles)object2).toModel());
            }
            return new HomeRecommendFanCafeItemModel(arrayList0, arrayList1, arrayList2);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("Content(recommendFancafes=");
            stringBuilder0.append(this.recommendFancafes);
            stringBuilder0.append(", fandomCafe=");
            stringBuilder0.append(this.fandomCafe);
            stringBuilder0.append(", starArticles=");
            return d.d(stringBuilder0, this.starArticles, ")");
        }

        public static final void write$Self$app_prodRelease(Content homeRecommendFanCafeItemDTO$Content0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)Content.$childSerializers[0].getValue()), homeRecommendFanCafeItemDTO$Content0.recommendFancafes);
            h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)Content.$childSerializers[1].getValue()), homeRecommendFanCafeItemDTO$Content0.fandomCafe);
            h0.encodeSerializableElement(r0, 2, ((kotlinx.serialization.h)Content.$childSerializers[2].getValue()), homeRecommendFanCafeItemDTO$Content0.starArticles);
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002HIB\u007F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0004\u0012\u0006\u0010\u000B\u001A\u00020\t\u0012\u0006\u0010\f\u001A\u00020\t\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\t\u0012\u0006\u0010\u0010\u001A\u00020\u0004\u0012\u0006\u0010\u0011\u001A\u00020\u0004\u0012\u0006\u0010\u0012\u001A\u00020\u0004\u0012\u0006\u0010\u0013\u001A\u00020\u0004\u0012\u0006\u0010\u0014\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0015\u0010\u0016B\u00A7\u0001\b\u0010\u0012\u0006\u0010\u0017\u001A\u00020\u000E\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000B\u001A\u00020\t\u0012\u0006\u0010\f\u001A\u00020\t\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\t\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019\u00A2\u0006\u0004\b\u0015\u0010\u001AJ\b\u0010*\u001A\u00020\u0002H\u0016J\t\u0010+\u001A\u00020\u0004H\u00C6\u0003J\t\u0010,\u001A\u00020\u0004H\u00C6\u0003J\t\u0010-\u001A\u00020\u0004H\u00C6\u0003J\t\u0010.\u001A\u00020\u0004H\u00C6\u0003J\t\u0010/\u001A\u00020\tH\u00C6\u0003J\t\u00100\u001A\u00020\u0004H\u00C6\u0003J\t\u00101\u001A\u00020\tH\u00C6\u0003J\t\u00102\u001A\u00020\tH\u00C6\u0003J\t\u00103\u001A\u00020\u000EH\u00C6\u0003J\t\u00104\u001A\u00020\tH\u00C6\u0003J\t\u00105\u001A\u00020\u0004H\u00C6\u0003J\t\u00106\u001A\u00020\u0004H\u00C6\u0003J\t\u00107\u001A\u00020\u0004H\u00C6\u0003J\t\u00108\u001A\u00020\u0004H\u00C6\u0003J\t\u00109\u001A\u00020\u0004H\u00C6\u0003J\u009F\u0001\u0010:\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u00042\b\b\u0002\u0010\u000B\u001A\u00020\t2\b\b\u0002\u0010\f\u001A\u00020\t2\b\b\u0002\u0010\r\u001A\u00020\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\t2\b\b\u0002\u0010\u0010\u001A\u00020\u00042\b\b\u0002\u0010\u0011\u001A\u00020\u00042\b\b\u0002\u0010\u0012\u001A\u00020\u00042\b\b\u0002\u0010\u0013\u001A\u00020\u00042\b\b\u0002\u0010\u0014\u001A\u00020\u0004H\u00C6\u0001J\u0013\u0010;\u001A\u00020\t2\b\u0010<\u001A\u0004\u0018\u00010=H\u00D6\u0003J\t\u0010>\u001A\u00020\u000EH\u00D6\u0001J\t\u0010?\u001A\u00020\u0004H\u00D6\u0001J%\u0010@\u001A\u00020A2\u0006\u0010B\u001A\u00020\u00002\u0006\u0010C\u001A\u00020D2\u0006\u0010E\u001A\u00020FH\u0001\u00A2\u0006\u0002\bGR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001CR\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001CR\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001CR\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\b\u0010 R\u0011\u0010\n\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001CR\u0011\u0010\u000B\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010 R\u0011\u0010\f\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010 R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\u000F\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010 R\u0011\u0010\u0010\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u001CR\u0011\u0010\u0011\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001CR\u0011\u0010\u0012\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u001CR\u0011\u0010\u0013\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\u001CR\u0011\u0010\u0014\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010\u001C\u00A8\u0006J"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FanCafe;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FanCafe;", "grpid", "", "grpcode", "grpname", "starName", "isOfficial", "", "regdt", "isManage", "isStarjoin", "cheerWidgetId", "", "useCheerWidget", "categoryName", "categoryId", "sectionImageUrl", "rankingImageUrl", "toprankImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGrpid", "()Ljava/lang/String;", "getGrpcode", "getGrpname", "getStarName", "()Z", "getRegdt", "getCheerWidgetId", "()I", "getUseCheerWidget", "getCategoryName", "getCategoryId", "getSectionImageUrl", "getRankingImageUrl", "getToprankImageUrl", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class FanCafe implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO.FanCafe.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FanCafe;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer homeRecommendFanCafeItemDTO$FanCafe$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.INSTANCE = homeRecommendFanCafeItemDTO$FanCafe$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe", homeRecommendFanCafeItemDTO$FanCafe$$serializer0, 15);
                pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
                pluginGeneratedSerialDescriptor0.addElement("grpname", false);
                pluginGeneratedSerialDescriptor0.addElement("starName", false);
                pluginGeneratedSerialDescriptor0.addElement("isOfficial", false);
                pluginGeneratedSerialDescriptor0.addElement("regdt", false);
                pluginGeneratedSerialDescriptor0.addElement("isManage", false);
                pluginGeneratedSerialDescriptor0.addElement("isStarjoin", false);
                pluginGeneratedSerialDescriptor0.addElement("cheerWidgetId", false);
                pluginGeneratedSerialDescriptor0.addElement("useCheerWidget", false);
                pluginGeneratedSerialDescriptor0.addElement("categoryName", false);
                pluginGeneratedSerialDescriptor0.addElement("categoryId", false);
                pluginGeneratedSerialDescriptor0.addElement("sectionImageUrl", false);
                pluginGeneratedSerialDescriptor0.addElement("rankingImageUrl", false);
                pluginGeneratedSerialDescriptor0.addElement("toprankImageUrl", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, i.INSTANCE, I0.INSTANCE, i.INSTANCE, i.INSTANCE, S.INSTANCE, i.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final FanCafe deserialize(j j0) {
                int v2;
                String s18;
                String s17;
                boolean z7;
                int v1;
                String s16;
                String s15;
                boolean z6;
                boolean z5;
                boolean z4;
                String s14;
                String s13;
                String s12;
                String s11;
                String s10;
                String s9;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    String s = f0.decodeStringElement(r0, 0);
                    String s1 = f0.decodeStringElement(r0, 1);
                    String s2 = f0.decodeStringElement(r0, 2);
                    String s3 = f0.decodeStringElement(r0, 3);
                    boolean z = f0.decodeBooleanElement(r0, 4);
                    String s4 = f0.decodeStringElement(r0, 5);
                    boolean z1 = f0.decodeBooleanElement(r0, 6);
                    boolean z2 = f0.decodeBooleanElement(r0, 7);
                    int v = f0.decodeIntElement(r0, 8);
                    boolean z3 = f0.decodeBooleanElement(r0, 9);
                    String s5 = f0.decodeStringElement(r0, 10);
                    String s6 = f0.decodeStringElement(r0, 11);
                    String s7 = f0.decodeStringElement(r0, 12);
                    String s8 = f0.decodeStringElement(r0, 13);
                    s9 = s;
                    s10 = s1;
                    s11 = f0.decodeStringElement(r0, 14);
                    s12 = s7;
                    s13 = s6;
                    s14 = s5;
                    z4 = z3;
                    z5 = z2;
                    z6 = z1;
                    s15 = s4;
                    s16 = s3;
                    v1 = v;
                    z7 = z;
                    s17 = s8;
                    s18 = s2;
                    v2 = 0x7FFF;
                }
                else {
                    int v3 = 0;
                    String s19 = null;
                    boolean z8 = false;
                    boolean z9 = false;
                    boolean z10 = false;
                    int v4 = 0;
                    boolean z11 = false;
                    String s20 = null;
                    String s21 = null;
                    String s22 = null;
                    String s23 = null;
                    String s24 = null;
                    String s25 = null;
                    String s26 = null;
                    String s27 = null;
                    String s28 = null;
                    boolean z12 = true;
                    while(z12) {
                        int v5 = f0.decodeElementIndex(r0);
                        switch(v5) {
                            case -1: {
                                z12 = false;
                                break;
                            }
                            case 0: {
                                s19 = f0.decodeStringElement(r0, 0);
                                v3 |= 1;
                                break;
                            }
                            case 1: {
                                s20 = f0.decodeStringElement(r0, 1);
                                v3 |= 2;
                                break;
                            }
                            case 2: {
                                s21 = f0.decodeStringElement(r0, 2);
                                v3 |= 4;
                                break;
                            }
                            case 3: {
                                s27 = f0.decodeStringElement(r0, 3);
                                v3 |= 8;
                                break;
                            }
                            case 4: {
                                z11 = f0.decodeBooleanElement(r0, 4);
                                v3 |= 16;
                                break;
                            }
                            case 5: {
                                s26 = f0.decodeStringElement(r0, 5);
                                v3 |= 0x20;
                                break;
                            }
                            case 6: {
                                z10 = f0.decodeBooleanElement(r0, 6);
                                v3 |= 0x40;
                                break;
                            }
                            case 7: {
                                z9 = f0.decodeBooleanElement(r0, 7);
                                v3 |= 0x80;
                                break;
                            }
                            case 8: {
                                v4 = f0.decodeIntElement(r0, 8);
                                v3 |= 0x100;
                                break;
                            }
                            case 9: {
                                z8 = f0.decodeBooleanElement(r0, 9);
                                v3 |= 0x200;
                                break;
                            }
                            case 10: {
                                s25 = f0.decodeStringElement(r0, 10);
                                v3 |= 0x400;
                                break;
                            }
                            case 11: {
                                s24 = f0.decodeStringElement(r0, 11);
                                v3 |= 0x800;
                                break;
                            }
                            case 12: {
                                s23 = f0.decodeStringElement(r0, 12);
                                v3 |= 0x1000;
                                break;
                            }
                            case 13: {
                                s28 = f0.decodeStringElement(r0, 13);
                                v3 |= 0x2000;
                                break;
                            }
                            case 14: {
                                s22 = f0.decodeStringElement(r0, 14);
                                v3 |= 0x4000;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v5);
                            }
                        }
                    }
                    v2 = v3;
                    s9 = s19;
                    s10 = s20;
                    s18 = s21;
                    s11 = s22;
                    s12 = s23;
                    s13 = s24;
                    s14 = s25;
                    z4 = z8;
                    z5 = z9;
                    z6 = z10;
                    s15 = s26;
                    s16 = s27;
                    v1 = v4;
                    z7 = z11;
                    s17 = s28;
                }
                f0.endStructure(r0);
                return new FanCafe(v2, s9, s10, s18, s16, z7, s15, z6, z5, v1, z4, s14, s13, s12, s17, s11, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((FanCafe)object0));
            }

            public final void serialize(l l0, FanCafe homeRecommendFanCafeItemDTO$FanCafe0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendFanCafeItemDTO$FanCafe0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.descriptor);
                FanCafe.write$Self$app_prodRelease(homeRecommendFanCafeItemDTO$FanCafe0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FanCafe$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FanCafe;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe.Companion Companion;
        private final String categoryId;
        private final String categoryName;
        private final int cheerWidgetId;
        private final String grpcode;
        private final String grpid;
        private final String grpname;
        private final boolean isManage;
        private final boolean isOfficial;
        private final boolean isStarjoin;
        private final String rankingImageUrl;
        private final String regdt;
        private final String sectionImageUrl;
        private final String starName;
        private final String toprankImageUrl;
        private final boolean useCheerWidget;

        static {
            FanCafe.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe.Companion(null);
        }

        public FanCafe(int v, String s, String s1, String s2, String s3, boolean z, String s4, boolean z1, boolean z2, int v1, boolean z3, String s5, String s6, String s7, String s8, String s9, D0 d00) {
            if(0x7FFF != (v & 0x7FFF)) {
                t0.throwMissingFieldException(v, 0x7FFF, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.grpid = s;
            this.grpcode = s1;
            this.grpname = s2;
            this.starName = s3;
            this.isOfficial = z;
            this.regdt = s4;
            this.isManage = z1;
            this.isStarjoin = z2;
            this.cheerWidgetId = v1;
            this.useCheerWidget = z3;
            this.categoryName = s5;
            this.categoryId = s6;
            this.sectionImageUrl = s7;
            this.rankingImageUrl = s8;
            this.toprankImageUrl = s9;
        }

        public FanCafe(String s, String s1, String s2, String s3, boolean z, String s4, boolean z1, boolean z2, int v, boolean z3, String s5, String s6, String s7, String s8, String s9) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "grpcode");
            A.checkNotNullParameter(s2, "grpname");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "regdt");
            A.checkNotNullParameter(s5, "categoryName");
            A.checkNotNullParameter(s6, "categoryId");
            A.checkNotNullParameter(s7, "sectionImageUrl");
            A.checkNotNullParameter(s8, "rankingImageUrl");
            A.checkNotNullParameter(s9, "toprankImageUrl");
            super();
            this.grpid = s;
            this.grpcode = s1;
            this.grpname = s2;
            this.starName = s3;
            this.isOfficial = z;
            this.regdt = s4;
            this.isManage = z1;
            this.isStarjoin = z2;
            this.cheerWidgetId = v;
            this.useCheerWidget = z3;
            this.categoryName = s5;
            this.categoryId = s6;
            this.sectionImageUrl = s7;
            this.rankingImageUrl = s8;
            this.toprankImageUrl = s9;
        }

        public final String component1() {
            return this.grpid;
        }

        public final boolean component10() {
            return this.useCheerWidget;
        }

        public final String component11() {
            return this.categoryName;
        }

        public final String component12() {
            return this.categoryId;
        }

        public final String component13() {
            return this.sectionImageUrl;
        }

        public final String component14() {
            return this.rankingImageUrl;
        }

        public final String component15() {
            return this.toprankImageUrl;
        }

        public final String component2() {
            return this.grpcode;
        }

        public final String component3() {
            return this.grpname;
        }

        public final String component4() {
            return this.starName;
        }

        public final boolean component5() {
            return this.isOfficial;
        }

        public final String component6() {
            return this.regdt;
        }

        public final boolean component7() {
            return this.isManage;
        }

        public final boolean component8() {
            return this.isStarjoin;
        }

        public final int component9() {
            return this.cheerWidgetId;
        }

        public final FanCafe copy(String s, String s1, String s2, String s3, boolean z, String s4, boolean z1, boolean z2, int v, boolean z3, String s5, String s6, String s7, String s8, String s9) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "grpcode");
            A.checkNotNullParameter(s2, "grpname");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "regdt");
            A.checkNotNullParameter(s5, "categoryName");
            A.checkNotNullParameter(s6, "categoryId");
            A.checkNotNullParameter(s7, "sectionImageUrl");
            A.checkNotNullParameter(s8, "rankingImageUrl");
            A.checkNotNullParameter(s9, "toprankImageUrl");
            return new FanCafe(s, s1, s2, s3, z, s4, z1, z2, v, z3, s5, s6, s7, s8, s9);
        }

        public static FanCafe copy$default(FanCafe homeRecommendFanCafeItemDTO$FanCafe0, String s, String s1, String s2, String s3, boolean z, String s4, boolean z1, boolean z2, int v, boolean z3, String s5, String s6, String s7, String s8, String s9, int v1, Object object0) {
            String s10 = (v1 & 1) == 0 ? s : homeRecommendFanCafeItemDTO$FanCafe0.grpid;
            String s11 = (v1 & 2) == 0 ? s1 : homeRecommendFanCafeItemDTO$FanCafe0.grpcode;
            String s12 = (v1 & 4) == 0 ? s2 : homeRecommendFanCafeItemDTO$FanCafe0.grpname;
            String s13 = (v1 & 8) == 0 ? s3 : homeRecommendFanCafeItemDTO$FanCafe0.starName;
            boolean z4 = (v1 & 16) == 0 ? z : homeRecommendFanCafeItemDTO$FanCafe0.isOfficial;
            String s14 = (v1 & 0x20) == 0 ? s4 : homeRecommendFanCafeItemDTO$FanCafe0.regdt;
            boolean z5 = (v1 & 0x40) == 0 ? z1 : homeRecommendFanCafeItemDTO$FanCafe0.isManage;
            boolean z6 = (v1 & 0x80) == 0 ? z2 : homeRecommendFanCafeItemDTO$FanCafe0.isStarjoin;
            int v2 = (v1 & 0x100) == 0 ? v : homeRecommendFanCafeItemDTO$FanCafe0.cheerWidgetId;
            boolean z7 = (v1 & 0x200) == 0 ? z3 : homeRecommendFanCafeItemDTO$FanCafe0.useCheerWidget;
            String s15 = (v1 & 0x400) == 0 ? s5 : homeRecommendFanCafeItemDTO$FanCafe0.categoryName;
            String s16 = (v1 & 0x800) == 0 ? s6 : homeRecommendFanCafeItemDTO$FanCafe0.categoryId;
            String s17 = (v1 & 0x1000) == 0 ? s7 : homeRecommendFanCafeItemDTO$FanCafe0.sectionImageUrl;
            String s18 = (v1 & 0x2000) == 0 ? s8 : homeRecommendFanCafeItemDTO$FanCafe0.rankingImageUrl;
            return (v1 & 0x4000) == 0 ? homeRecommendFanCafeItemDTO$FanCafe0.copy(s10, s11, s12, s13, z4, s14, z5, z6, v2, z7, s15, s16, s17, s18, s9) : homeRecommendFanCafeItemDTO$FanCafe0.copy(s10, s11, s12, s13, z4, s14, z5, z6, v2, z7, s15, s16, s17, s18, homeRecommendFanCafeItemDTO$FanCafe0.toprankImageUrl);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof FanCafe)) {
                return false;
            }
            if(!A.areEqual(this.grpid, ((FanCafe)object0).grpid)) {
                return false;
            }
            if(!A.areEqual(this.grpcode, ((FanCafe)object0).grpcode)) {
                return false;
            }
            if(!A.areEqual(this.grpname, ((FanCafe)object0).grpname)) {
                return false;
            }
            if(!A.areEqual(this.starName, ((FanCafe)object0).starName)) {
                return false;
            }
            if(this.isOfficial != ((FanCafe)object0).isOfficial) {
                return false;
            }
            if(!A.areEqual(this.regdt, ((FanCafe)object0).regdt)) {
                return false;
            }
            if(this.isManage != ((FanCafe)object0).isManage) {
                return false;
            }
            if(this.isStarjoin != ((FanCafe)object0).isStarjoin) {
                return false;
            }
            if(this.cheerWidgetId != ((FanCafe)object0).cheerWidgetId) {
                return false;
            }
            if(this.useCheerWidget != ((FanCafe)object0).useCheerWidget) {
                return false;
            }
            if(!A.areEqual(this.categoryName, ((FanCafe)object0).categoryName)) {
                return false;
            }
            if(!A.areEqual(this.categoryId, ((FanCafe)object0).categoryId)) {
                return false;
            }
            if(!A.areEqual(this.sectionImageUrl, ((FanCafe)object0).sectionImageUrl)) {
                return false;
            }
            return A.areEqual(this.rankingImageUrl, ((FanCafe)object0).rankingImageUrl) ? A.areEqual(this.toprankImageUrl, ((FanCafe)object0).toprankImageUrl) : false;
        }

        public final String getCategoryId() {
            return this.categoryId;
        }

        public final String getCategoryName() {
            return this.categoryName;
        }

        public final int getCheerWidgetId() {
            return this.cheerWidgetId;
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

        public final String getRankingImageUrl() {
            return this.rankingImageUrl;
        }

        public final String getRegdt() {
            return this.regdt;
        }

        public final String getSectionImageUrl() {
            return this.sectionImageUrl;
        }

        public final String getStarName() {
            return this.starName;
        }

        public final String getToprankImageUrl() {
            return this.toprankImageUrl;
        }

        public final boolean getUseCheerWidget() {
            return this.useCheerWidget;
        }

        @Override
        public int hashCode() {
            return this.toprankImageUrl.hashCode() + j0.e(j0.e(j0.e(j0.e(j0.f(j0.c(this.cheerWidgetId, j0.f(j0.f(j0.e(j0.f(j0.e(j0.e(j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.grpcode), 0x1F, this.grpname), 0x1F, this.starName), 0x1F, this.isOfficial), 0x1F, this.regdt), 0x1F, this.isManage), 0x1F, this.isStarjoin), 0x1F), 0x1F, this.useCheerWidget), 0x1F, this.categoryName), 0x1F, this.categoryId), 0x1F, this.sectionImageUrl), 0x1F, this.rankingImageUrl);
        }

        public final boolean isManage() {
            return this.isManage;
        }

        public final boolean isOfficial() {
            return this.isOfficial;
        }

        public final boolean isStarjoin() {
            return this.isStarjoin;
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.FanCafe toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.FanCafe(this.grpid, this.grpcode, this.grpname, this.starName, this.isOfficial, this.regdt, this.isManage, this.isStarjoin, this.cheerWidgetId, this.useCheerWidget, this.categoryName, this.categoryId, this.sectionImageUrl, this.rankingImageUrl, this.toprankImageUrl);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("FanCafe(grpid=", this.grpid, ", grpcode=", this.grpcode, ", grpname=");
            z.z(stringBuilder0, this.grpname, ", starName=", this.starName, ", isOfficial=");
            stringBuilder0.append(this.isOfficial);
            stringBuilder0.append(", regdt=");
            stringBuilder0.append(this.regdt);
            stringBuilder0.append(", isManage=");
            stringBuilder0.append(this.isManage);
            stringBuilder0.append(", isStarjoin=");
            stringBuilder0.append(this.isStarjoin);
            stringBuilder0.append(", cheerWidgetId=");
            stringBuilder0.append(this.cheerWidgetId);
            stringBuilder0.append(", useCheerWidget=");
            stringBuilder0.append(this.useCheerWidget);
            stringBuilder0.append(", categoryName=");
            z.z(stringBuilder0, this.categoryName, ", categoryId=", this.categoryId, ", sectionImageUrl=");
            z.z(stringBuilder0, this.sectionImageUrl, ", rankingImageUrl=", this.rankingImageUrl, ", toprankImageUrl=");
            return j0.r(stringBuilder0, this.toprankImageUrl, ")");
        }

        public static final void write$Self$app_prodRelease(FanCafe homeRecommendFanCafeItemDTO$FanCafe0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, homeRecommendFanCafeItemDTO$FanCafe0.grpid);
            h0.encodeStringElement(r0, 1, homeRecommendFanCafeItemDTO$FanCafe0.grpcode);
            h0.encodeStringElement(r0, 2, homeRecommendFanCafeItemDTO$FanCafe0.grpname);
            h0.encodeStringElement(r0, 3, homeRecommendFanCafeItemDTO$FanCafe0.starName);
            h0.encodeBooleanElement(r0, 4, homeRecommendFanCafeItemDTO$FanCafe0.isOfficial);
            h0.encodeStringElement(r0, 5, homeRecommendFanCafeItemDTO$FanCafe0.regdt);
            h0.encodeBooleanElement(r0, 6, homeRecommendFanCafeItemDTO$FanCafe0.isManage);
            h0.encodeBooleanElement(r0, 7, homeRecommendFanCafeItemDTO$FanCafe0.isStarjoin);
            h0.encodeIntElement(r0, 8, homeRecommendFanCafeItemDTO$FanCafe0.cheerWidgetId);
            h0.encodeBooleanElement(r0, 9, homeRecommendFanCafeItemDTO$FanCafe0.useCheerWidget);
            h0.encodeStringElement(r0, 10, homeRecommendFanCafeItemDTO$FanCafe0.categoryName);
            h0.encodeStringElement(r0, 11, homeRecommendFanCafeItemDTO$FanCafe0.categoryId);
            h0.encodeStringElement(r0, 12, homeRecommendFanCafeItemDTO$FanCafe0.sectionImageUrl);
            h0.encodeStringElement(r0, 13, homeRecommendFanCafeItemDTO$FanCafe0.rankingImageUrl);
            h0.encodeStringElement(r0, 14, homeRecommendFanCafeItemDTO$FanCafe0.toprankImageUrl);
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002BCBg\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\u0004\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u000E\u0012\u0006\u0010\u0010\u001A\u00020\u000E\u0012\u0006\u0010\u0011\u001A\u00020\n\u00A2\u0006\u0004\b\u0012\u0010\u0013B\u0087\u0001\b\u0010\u0012\u0006\u0010\u0014\u001A\u00020\n\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u000E\u0012\u0006\u0010\u0010\u001A\u00020\u000E\u0012\u0006\u0010\u0011\u001A\u00020\n\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\u0004\b\u0012\u0010\u0017J\b\u0010\'\u001A\u00020\u0002H\u0016J\t\u0010(\u001A\u00020\u0004H\u00C6\u0003J\t\u0010)\u001A\u00020\u0004H\u00C6\u0003J\t\u0010*\u001A\u00020\u0004H\u00C6\u0003J\t\u0010+\u001A\u00020\u0004H\u00C6\u0003J\t\u0010,\u001A\u00020\u0004H\u00C6\u0003J\t\u0010-\u001A\u00020\nH\u00C6\u0003J\t\u0010.\u001A\u00020\nH\u00C6\u0003J\t\u0010/\u001A\u00020\u0004H\u00C6\u0003J\t\u00100\u001A\u00020\u000EH\u00C6\u0003J\t\u00101\u001A\u00020\u000EH\u00C6\u0003J\t\u00102\u001A\u00020\u000EH\u00C6\u0003J\t\u00103\u001A\u00020\nH\u00C6\u0003J\u0081\u0001\u00104\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\f\u001A\u00020\u00042\b\b\u0002\u0010\r\u001A\u00020\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\u000E2\b\b\u0002\u0010\u0010\u001A\u00020\u000E2\b\b\u0002\u0010\u0011\u001A\u00020\nH\u00C6\u0001J\u0013\u00105\u001A\u00020\u000E2\b\u00106\u001A\u0004\u0018\u000107H\u00D6\u0003J\t\u00108\u001A\u00020\nH\u00D6\u0001J\t\u00109\u001A\u00020\u0004H\u00D6\u0001J%\u0010:\u001A\u00020;2\u0006\u0010<\u001A\u00020\u00002\u0006\u0010=\u001A\u00020>2\u0006\u0010?\u001A\u00020@H\u0001\u00A2\u0006\u0002\bAR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0019R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0019R\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0019R\u0011\u0010\b\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0019R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\u000B\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001FR\u0011\u0010\f\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0019R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010#R\u0011\u0010\u0010\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010#R\u0011\u0010\u0011\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001F\u00A8\u0006D"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FandomCafe;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FandomCafe;", "grpid", "", "grpcode", "grpname", "starName", "profileImageUrl", "fandomCurrRank", "", "cafeCurrRank", "cafeLevelName", "manage", "", "starJoin", "official", "memberCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZZZI)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZZZILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGrpid", "()Ljava/lang/String;", "getGrpcode", "getGrpname", "getStarName", "getProfileImageUrl", "getFandomCurrRank", "()I", "getCafeCurrRank", "getCafeLevelName", "getManage", "()Z", "getStarJoin", "getOfficial", "getMemberCount", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class FandomCafe implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO.FandomCafe.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FandomCafe;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer homeRecommendFanCafeItemDTO$FandomCafe$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.INSTANCE = homeRecommendFanCafeItemDTO$FandomCafe$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe", homeRecommendFanCafeItemDTO$FandomCafe$$serializer0, 12);
                pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
                pluginGeneratedSerialDescriptor0.addElement("grpname", false);
                pluginGeneratedSerialDescriptor0.addElement("starName", false);
                pluginGeneratedSerialDescriptor0.addElement("profileImageUrl", false);
                pluginGeneratedSerialDescriptor0.addElement("fandomCurrRank", false);
                pluginGeneratedSerialDescriptor0.addElement("cafeCurrRank", false);
                pluginGeneratedSerialDescriptor0.addElement("cafeLevelName", false);
                pluginGeneratedSerialDescriptor0.addElement("manage", false);
                pluginGeneratedSerialDescriptor0.addElement("starJoin", false);
                pluginGeneratedSerialDescriptor0.addElement("official", false);
                pluginGeneratedSerialDescriptor0.addElement("memberCount", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, S.INSTANCE, I0.INSTANCE, i.INSTANCE, i.INSTANCE, i.INSTANCE, S.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final FandomCafe deserialize(j j0) {
                int v6;
                String s11;
                String s10;
                String s9;
                boolean z5;
                String s8;
                int v5;
                int v4;
                String s7;
                boolean z4;
                boolean z3;
                int v3;
                String s6;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                int v = 0;
                if(f0.decodeSequentially()) {
                    String s = f0.decodeStringElement(r0, 0);
                    String s1 = f0.decodeStringElement(r0, 1);
                    String s2 = f0.decodeStringElement(r0, 2);
                    String s3 = f0.decodeStringElement(r0, 3);
                    String s4 = f0.decodeStringElement(r0, 4);
                    int v1 = f0.decodeIntElement(r0, 5);
                    int v2 = f0.decodeIntElement(r0, 6);
                    String s5 = f0.decodeStringElement(r0, 7);
                    boolean z = f0.decodeBooleanElement(r0, 8);
                    boolean z1 = f0.decodeBooleanElement(r0, 9);
                    boolean z2 = f0.decodeBooleanElement(r0, 10);
                    s6 = s;
                    v3 = f0.decodeIntElement(r0, 11);
                    z3 = z2;
                    z4 = z1;
                    s7 = s5;
                    v4 = v2;
                    v5 = v1;
                    s8 = s3;
                    z5 = z;
                    s9 = s4;
                    s10 = s2;
                    s11 = s1;
                    v6 = 0xFFF;
                }
                else {
                    String s12 = null;
                    String s13 = null;
                    String s14 = null;
                    String s15 = null;
                    String s16 = null;
                    String s17 = null;
                    int v7 = 0;
                    boolean z6 = false;
                    boolean z7 = false;
                    int v8 = 0;
                    int v9 = 0;
                    boolean z8 = false;
                    boolean z9 = true;
                    while(z9) {
                        int v10 = f0.decodeElementIndex(r0);
                        switch(v10) {
                            case -1: {
                                z9 = false;
                                break;
                            }
                            case 0: {
                                v |= 1;
                                s12 = f0.decodeStringElement(r0, 0);
                                break;
                            }
                            case 1: {
                                s17 = f0.decodeStringElement(r0, 1);
                                v |= 2;
                                break;
                            }
                            case 2: {
                                s16 = f0.decodeStringElement(r0, 2);
                                v |= 4;
                                break;
                            }
                            case 3: {
                                s14 = f0.decodeStringElement(r0, 3);
                                v |= 8;
                                break;
                            }
                            case 4: {
                                s15 = f0.decodeStringElement(r0, 4);
                                v |= 16;
                                break;
                            }
                            case 5: {
                                v9 = f0.decodeIntElement(r0, 5);
                                v |= 0x20;
                                break;
                            }
                            case 6: {
                                v8 = f0.decodeIntElement(r0, 6);
                                v |= 0x40;
                                break;
                            }
                            case 7: {
                                s13 = f0.decodeStringElement(r0, 7);
                                v |= 0x80;
                                break;
                            }
                            case 8: {
                                z8 = f0.decodeBooleanElement(r0, 8);
                                v |= 0x100;
                                break;
                            }
                            case 9: {
                                z7 = f0.decodeBooleanElement(r0, 9);
                                v |= 0x200;
                                break;
                            }
                            case 10: {
                                z6 = f0.decodeBooleanElement(r0, 10);
                                v |= 0x400;
                                break;
                            }
                            case 11: {
                                v7 = f0.decodeIntElement(r0, 11);
                                v |= 0x800;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v10);
                            }
                        }
                    }
                    s6 = s12;
                    v6 = v;
                    v3 = v7;
                    z3 = z6;
                    z4 = z7;
                    s7 = s13;
                    v4 = v8;
                    v5 = v9;
                    s8 = s14;
                    z5 = z8;
                    s9 = s15;
                    s10 = s16;
                    s11 = s17;
                }
                f0.endStructure(r0);
                return new FandomCafe(v6, s6, s11, s10, s8, s9, v5, v4, s7, z5, z4, z3, v3, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((FandomCafe)object0));
            }

            public final void serialize(l l0, FandomCafe homeRecommendFanCafeItemDTO$FandomCafe0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendFanCafeItemDTO$FandomCafe0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.descriptor);
                FandomCafe.write$Self$app_prodRelease(homeRecommendFanCafeItemDTO$FandomCafe0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FandomCafe$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FandomCafe;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe.Companion Companion;
        private final int cafeCurrRank;
        private final String cafeLevelName;
        private final int fandomCurrRank;
        private final String grpcode;
        private final String grpid;
        private final String grpname;
        private final boolean manage;
        private final int memberCount;
        private final boolean official;
        private final String profileImageUrl;
        private final boolean starJoin;
        private final String starName;

        static {
            FandomCafe.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe.Companion(null);
        }

        public FandomCafe(int v, String s, String s1, String s2, String s3, String s4, int v1, int v2, String s5, boolean z, boolean z1, boolean z2, int v3, D0 d00) {
            if(0xFFF != (v & 0xFFF)) {
                t0.throwMissingFieldException(v, 0xFFF, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FandomCafe..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.grpid = s;
            this.grpcode = s1;
            this.grpname = s2;
            this.starName = s3;
            this.profileImageUrl = s4;
            this.fandomCurrRank = v1;
            this.cafeCurrRank = v2;
            this.cafeLevelName = s5;
            this.manage = z;
            this.starJoin = z1;
            this.official = z2;
            this.memberCount = v3;
        }

        public FandomCafe(String s, String s1, String s2, String s3, String s4, int v, int v1, String s5, boolean z, boolean z1, boolean z2, int v2) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "grpcode");
            A.checkNotNullParameter(s2, "grpname");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "profileImageUrl");
            A.checkNotNullParameter(s5, "cafeLevelName");
            super();
            this.grpid = s;
            this.grpcode = s1;
            this.grpname = s2;
            this.starName = s3;
            this.profileImageUrl = s4;
            this.fandomCurrRank = v;
            this.cafeCurrRank = v1;
            this.cafeLevelName = s5;
            this.manage = z;
            this.starJoin = z1;
            this.official = z2;
            this.memberCount = v2;
        }

        public final String component1() {
            return this.grpid;
        }

        public final boolean component10() {
            return this.starJoin;
        }

        public final boolean component11() {
            return this.official;
        }

        public final int component12() {
            return this.memberCount;
        }

        public final String component2() {
            return this.grpcode;
        }

        public final String component3() {
            return this.grpname;
        }

        public final String component4() {
            return this.starName;
        }

        public final String component5() {
            return this.profileImageUrl;
        }

        public final int component6() {
            return this.fandomCurrRank;
        }

        public final int component7() {
            return this.cafeCurrRank;
        }

        public final String component8() {
            return this.cafeLevelName;
        }

        public final boolean component9() {
            return this.manage;
        }

        public final FandomCafe copy(String s, String s1, String s2, String s3, String s4, int v, int v1, String s5, boolean z, boolean z1, boolean z2, int v2) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "grpcode");
            A.checkNotNullParameter(s2, "grpname");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "profileImageUrl");
            A.checkNotNullParameter(s5, "cafeLevelName");
            return new FandomCafe(s, s1, s2, s3, s4, v, v1, s5, z, z1, z2, v2);
        }

        public static FandomCafe copy$default(FandomCafe homeRecommendFanCafeItemDTO$FandomCafe0, String s, String s1, String s2, String s3, String s4, int v, int v1, String s5, boolean z, boolean z1, boolean z2, int v2, int v3, Object object0) {
            String s6 = (v3 & 1) == 0 ? s : homeRecommendFanCafeItemDTO$FandomCafe0.grpid;
            String s7 = (v3 & 2) == 0 ? s1 : homeRecommendFanCafeItemDTO$FandomCafe0.grpcode;
            String s8 = (v3 & 4) == 0 ? s2 : homeRecommendFanCafeItemDTO$FandomCafe0.grpname;
            String s9 = (v3 & 8) == 0 ? s3 : homeRecommendFanCafeItemDTO$FandomCafe0.starName;
            String s10 = (v3 & 16) == 0 ? s4 : homeRecommendFanCafeItemDTO$FandomCafe0.profileImageUrl;
            int v4 = (v3 & 0x20) == 0 ? v : homeRecommendFanCafeItemDTO$FandomCafe0.fandomCurrRank;
            int v5 = (v3 & 0x40) == 0 ? v1 : homeRecommendFanCafeItemDTO$FandomCafe0.cafeCurrRank;
            String s11 = (v3 & 0x80) == 0 ? s5 : homeRecommendFanCafeItemDTO$FandomCafe0.cafeLevelName;
            boolean z3 = (v3 & 0x100) == 0 ? z : homeRecommendFanCafeItemDTO$FandomCafe0.manage;
            boolean z4 = (v3 & 0x200) == 0 ? z1 : homeRecommendFanCafeItemDTO$FandomCafe0.starJoin;
            boolean z5 = (v3 & 0x400) == 0 ? z2 : homeRecommendFanCafeItemDTO$FandomCafe0.official;
            return (v3 & 0x800) == 0 ? homeRecommendFanCafeItemDTO$FandomCafe0.copy(s6, s7, s8, s9, s10, v4, v5, s11, z3, z4, z5, v2) : homeRecommendFanCafeItemDTO$FandomCafe0.copy(s6, s7, s8, s9, s10, v4, v5, s11, z3, z4, z5, homeRecommendFanCafeItemDTO$FandomCafe0.memberCount);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof FandomCafe)) {
                return false;
            }
            if(!A.areEqual(this.grpid, ((FandomCafe)object0).grpid)) {
                return false;
            }
            if(!A.areEqual(this.grpcode, ((FandomCafe)object0).grpcode)) {
                return false;
            }
            if(!A.areEqual(this.grpname, ((FandomCafe)object0).grpname)) {
                return false;
            }
            if(!A.areEqual(this.starName, ((FandomCafe)object0).starName)) {
                return false;
            }
            if(!A.areEqual(this.profileImageUrl, ((FandomCafe)object0).profileImageUrl)) {
                return false;
            }
            if(this.fandomCurrRank != ((FandomCafe)object0).fandomCurrRank) {
                return false;
            }
            if(this.cafeCurrRank != ((FandomCafe)object0).cafeCurrRank) {
                return false;
            }
            if(!A.areEqual(this.cafeLevelName, ((FandomCafe)object0).cafeLevelName)) {
                return false;
            }
            if(this.manage != ((FandomCafe)object0).manage) {
                return false;
            }
            if(this.starJoin != ((FandomCafe)object0).starJoin) {
                return false;
            }
            return this.official == ((FandomCafe)object0).official ? this.memberCount == ((FandomCafe)object0).memberCount : false;
        }

        public final int getCafeCurrRank() {
            return this.cafeCurrRank;
        }

        public final String getCafeLevelName() {
            return this.cafeLevelName;
        }

        public final int getFandomCurrRank() {
            return this.fandomCurrRank;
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

        public final boolean getManage() {
            return this.manage;
        }

        public final int getMemberCount() {
            return this.memberCount;
        }

        public final boolean getOfficial() {
            return this.official;
        }

        public final String getProfileImageUrl() {
            return this.profileImageUrl;
        }

        public final boolean getStarJoin() {
            return this.starJoin;
        }

        public final String getStarName() {
            return this.starName;
        }

        @Override
        public int hashCode() {
            return this.memberCount + j0.f(j0.f(j0.f(j0.e(j0.c(this.cafeCurrRank, j0.c(this.fandomCurrRank, j0.e(j0.e(j0.e(j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.grpcode), 0x1F, this.grpname), 0x1F, this.starName), 0x1F, this.profileImageUrl), 0x1F), 0x1F), 0x1F, this.cafeLevelName), 0x1F, this.manage), 0x1F, this.starJoin), 0x1F, this.official);
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.FandomCafe toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.FandomCafe(this.grpid, this.grpcode, this.grpname, this.starName, this.profileImageUrl, this.fandomCurrRank, this.cafeCurrRank, this.cafeLevelName, this.manage, this.starJoin, this.official, this.memberCount);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("FandomCafe(grpid=", this.grpid, ", grpcode=", this.grpcode, ", grpname=");
            z.z(stringBuilder0, this.grpname, ", starName=", this.starName, ", profileImageUrl=");
            androidx.compose.ui.contentcapture.a.A(this.fandomCurrRank, this.profileImageUrl, ", fandomCurrRank=", ", cafeCurrRank=", stringBuilder0);
            j0.y(this.cafeCurrRank, ", cafeLevelName=", this.cafeLevelName, ", manage=", stringBuilder0);
            stringBuilder0.append(this.manage);
            stringBuilder0.append(", starJoin=");
            stringBuilder0.append(this.starJoin);
            stringBuilder0.append(", official=");
            stringBuilder0.append(this.official);
            stringBuilder0.append(", memberCount=");
            stringBuilder0.append(this.memberCount);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        public static final void write$Self$app_prodRelease(FandomCafe homeRecommendFanCafeItemDTO$FandomCafe0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, homeRecommendFanCafeItemDTO$FandomCafe0.grpid);
            h0.encodeStringElement(r0, 1, homeRecommendFanCafeItemDTO$FandomCafe0.grpcode);
            h0.encodeStringElement(r0, 2, homeRecommendFanCafeItemDTO$FandomCafe0.grpname);
            h0.encodeStringElement(r0, 3, homeRecommendFanCafeItemDTO$FandomCafe0.starName);
            h0.encodeStringElement(r0, 4, homeRecommendFanCafeItemDTO$FandomCafe0.profileImageUrl);
            h0.encodeIntElement(r0, 5, homeRecommendFanCafeItemDTO$FandomCafe0.fandomCurrRank);
            h0.encodeIntElement(r0, 6, homeRecommendFanCafeItemDTO$FandomCafe0.cafeCurrRank);
            h0.encodeStringElement(r0, 7, homeRecommendFanCafeItemDTO$FandomCafe0.cafeLevelName);
            h0.encodeBooleanElement(r0, 8, homeRecommendFanCafeItemDTO$FandomCafe0.manage);
            h0.encodeBooleanElement(r0, 9, homeRecommendFanCafeItemDTO$FandomCafe0.starJoin);
            h0.encodeBooleanElement(r0, 10, homeRecommendFanCafeItemDTO$FandomCafe0.official);
            h0.encodeIntElement(r0, 11, homeRecommendFanCafeItemDTO$FandomCafe0.memberCount);
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002,-B-\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\t\u00A2\u0006\u0004\b\u000B\u0010\fBG\b\u0010\u0012\u0006\u0010\r\u001A\u00020\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\u000B\u0010\u0010J\b\u0010\u0018\u001A\u00020\u0002H\u0016J\t\u0010\u0019\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001A\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\u001B\u001A\u00020\u0006H\u00C6\u0003J\u000F\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\n0\tH\u00C6\u0003J7\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\u000E\b\u0002\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\tH\u00C6\u0001J\u0013\u0010\u001E\u001A\u00020\u001F2\b\u0010 \u001A\u0004\u0018\u00010!H\u00D6\u0003J\t\u0010\"\u001A\u00020\u0004H\u00D6\u0001J\t\u0010#\u001A\u00020\u0006H\u00D6\u0001J%\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\u00002\u0006\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020*H\u0001\u00A2\u0006\u0002\b+R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0014R\u0017\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017\u00A8\u0006."}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$RecommendFanCafe;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$RecommendFanCafe;", "id", "", "label", "", "subject", "fancafes", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FanCafe;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getLabel", "()Ljava/lang/String;", "getSubject", "getFancafes", "()Ljava/util/List;", "toModel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class RecommendFanCafe implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO.RecommendFanCafe.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$RecommendFanCafe;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer homeRecommendFanCafeItemDTO$RecommendFanCafe$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.INSTANCE = homeRecommendFanCafeItemDTO$RecommendFanCafe$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe", homeRecommendFanCafeItemDTO$RecommendFanCafe$$serializer0, 4);
                pluginGeneratedSerialDescriptor0.addElement("id", false);
                pluginGeneratedSerialDescriptor0.addElement("label", false);
                pluginGeneratedSerialDescriptor0.addElement("subject", false);
                pluginGeneratedSerialDescriptor0.addElement("fancafes", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                kotlin.l[] arr_l = RecommendFanCafe.$childSerializers;
                return new b[]{S.INSTANCE, I0.INSTANCE, I0.INSTANCE, arr_l[3].getValue()};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final RecommendFanCafe deserialize(j j0) {
                String s3;
                int v2;
                String s2;
                int v1;
                List list0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                kotlin.l[] arr_l = RecommendFanCafe.$childSerializers;
                if(f0.decodeSequentially()) {
                    int v = f0.decodeIntElement(r0, 0);
                    String s = f0.decodeStringElement(r0, 1);
                    String s1 = f0.decodeStringElement(r0, 2);
                    list0 = (List)f0.decodeSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), null);
                    v1 = v;
                    s2 = s1;
                    v2 = 15;
                    s3 = s;
                }
                else {
                    int v3 = 0;
                    String s4 = null;
                    String s5 = null;
                    List list1 = null;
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
                                v3 = f0.decodeIntElement(r0, 0);
                                v4 |= 1;
                                break;
                            }
                            case 1: {
                                s4 = f0.decodeStringElement(r0, 1);
                                v4 |= 2;
                                break;
                            }
                            case 2: {
                                s5 = f0.decodeStringElement(r0, 2);
                                v4 |= 4;
                                break;
                            }
                            case 3: {
                                list1 = (List)f0.decodeSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), list1);
                                v4 |= 8;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v5);
                            }
                        }
                    }
                    v1 = v3;
                    v2 = v4;
                    s3 = s4;
                    s2 = s5;
                    list0 = list1;
                }
                f0.endStructure(r0);
                return new RecommendFanCafe(v2, v1, s3, s2, list0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((RecommendFanCafe)object0));
            }

            public final void serialize(l l0, RecommendFanCafe homeRecommendFanCafeItemDTO$RecommendFanCafe0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendFanCafeItemDTO$RecommendFanCafe0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.descriptor);
                RecommendFanCafe.write$Self$app_prodRelease(homeRecommendFanCafeItemDTO$RecommendFanCafe0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$RecommendFanCafe$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$RecommendFanCafe;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.INSTANCE;
            }
        }

        private static final kotlin.l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe.Companion Companion;
        private final List fancafes;
        private final int id;
        private final String label;
        private final String subject;

        static {
            RecommendFanCafe.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe.Companion(null);
            RecommendFanCafe.$stable = 8;
            net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(8);
            RecommendFanCafe.$childSerializers = new kotlin.l[]{null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
        }

        public RecommendFanCafe(int v, int v1, String s, String s1, List list0, D0 d00) {
            if(15 != (v & 15)) {
                t0.throwMissingFieldException(v, 15, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.RecommendFanCafe..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.id = v1;
            this.label = s;
            this.subject = s1;
            this.fancafes = list0;
        }

        public RecommendFanCafe(int v, String s, String s1, List list0) {
            A.checkNotNullParameter(s, "label");
            A.checkNotNullParameter(s1, "subject");
            A.checkNotNullParameter(list0, "fancafes");
            super();
            this.id = v;
            this.label = s;
            this.subject = s1;
            this.fancafes = list0;
        }

        private static final b _childSerializers$_anonymous_() {
            return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.INSTANCE);
        }

        public final int component1() {
            return this.id;
        }

        public final String component2() {
            return this.label;
        }

        public final String component3() {
            return this.subject;
        }

        public final List component4() {
            return this.fancafes;
        }

        public final RecommendFanCafe copy(int v, String s, String s1, List list0) {
            A.checkNotNullParameter(s, "label");
            A.checkNotNullParameter(s1, "subject");
            A.checkNotNullParameter(list0, "fancafes");
            return new RecommendFanCafe(v, s, s1, list0);
        }

        public static RecommendFanCafe copy$default(RecommendFanCafe homeRecommendFanCafeItemDTO$RecommendFanCafe0, int v, String s, String s1, List list0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = homeRecommendFanCafeItemDTO$RecommendFanCafe0.id;
            }
            if((v1 & 2) != 0) {
                s = homeRecommendFanCafeItemDTO$RecommendFanCafe0.label;
            }
            if((v1 & 4) != 0) {
                s1 = homeRecommendFanCafeItemDTO$RecommendFanCafe0.subject;
            }
            if((v1 & 8) != 0) {
                list0 = homeRecommendFanCafeItemDTO$RecommendFanCafe0.fancafes;
            }
            return homeRecommendFanCafeItemDTO$RecommendFanCafe0.copy(v, s, s1, list0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof RecommendFanCafe)) {
                return false;
            }
            if(this.id != ((RecommendFanCafe)object0).id) {
                return false;
            }
            if(!A.areEqual(this.label, ((RecommendFanCafe)object0).label)) {
                return false;
            }
            return A.areEqual(this.subject, ((RecommendFanCafe)object0).subject) ? A.areEqual(this.fancafes, ((RecommendFanCafe)object0).fancafes) : false;
        }

        public final List getFancafes() {
            return this.fancafes;
        }

        public final int getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getSubject() {
            return this.subject;
        }

        @Override
        public int hashCode() {
            return this.fancafes.hashCode() + j0.e(j0.e(this.id * 0x1F, 0x1F, this.label), 0x1F, this.subject);
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.RecommendFanCafe toModel() {
            int v = this.id;
            String s = this.label;
            String s1 = this.subject;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.fancafes, 10));
            for(Object object0: this.fancafes) {
                arrayList0.add(((FanCafe)object0).toModel());
            }
            return new net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.RecommendFanCafe(v, s, s1, arrayList0);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = e.w("RecommendFanCafe(id=", this.id, ", label=", this.label, ", subject=");
            stringBuilder0.append(this.subject);
            stringBuilder0.append(", fancafes=");
            stringBuilder0.append(this.fancafes);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        public static final void write$Self$app_prodRelease(RecommendFanCafe homeRecommendFanCafeItemDTO$RecommendFanCafe0, h h0, r r0) {
            h0.encodeIntElement(r0, 0, homeRecommendFanCafeItemDTO$RecommendFanCafe0.id);
            h0.encodeStringElement(r0, 1, homeRecommendFanCafeItemDTO$RecommendFanCafe0.label);
            h0.encodeStringElement(r0, 2, homeRecommendFanCafeItemDTO$RecommendFanCafe0.subject);
            h0.encodeSerializableElement(r0, 3, ((kotlinx.serialization.h)RecommendFanCafe.$childSerializers[3].getValue()), homeRecommendFanCafeItemDTO$RecommendFanCafe0.fancafes);
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002HIBo\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\u000B\u001A\u00020\t\u0012\u0006\u0010\f\u001A\u00020\t\u0012\u0006\u0010\r\u001A\u00020\u0004\u0012\u0006\u0010\u000E\u001A\u00020\t\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\t\u0012\u0006\u0010\u0012\u001A\u00020\t\u0012\u0006\u0010\u0013\u001A\u00020\t\u00A2\u0006\u0004\b\u0014\u0010\u0015B\u0095\u0001\b\u0010\u0012\u0006\u0010\u0016\u001A\u00020\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\t\u0012\b\u0010\f\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001A\u00020\u0004\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018\u00A2\u0006\u0004\b\u0014\u0010\u0019J\b\u0010,\u001A\u00020\u0002H\u0016J\t\u0010-\u001A\u00020\u0004H\u00C6\u0003J\t\u0010.\u001A\u00020\u0006H\u00C6\u0003J\t\u0010/\u001A\u00020\u0004H\u00C6\u0003J\t\u00100\u001A\u00020\tH\u00C6\u0003J\t\u00101\u001A\u00020\tH\u00C6\u0003J\t\u00102\u001A\u00020\tH\u00C6\u0003J\t\u00103\u001A\u00020\tH\u00C6\u0003J\t\u00104\u001A\u00020\u0004H\u00C6\u0003J\t\u00105\u001A\u00020\tH\u00C6\u0003J\t\u00106\u001A\u00020\u0010H\u00C6\u0003J\t\u00107\u001A\u00020\tH\u00C6\u0003J\t\u00108\u001A\u00020\tH\u00C6\u0003J\t\u00109\u001A\u00020\tH\u00C6\u0003J\u008B\u0001\u0010:\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\t2\b\b\u0002\u0010\u000B\u001A\u00020\t2\b\b\u0002\u0010\f\u001A\u00020\t2\b\b\u0002\u0010\r\u001A\u00020\u00042\b\b\u0002\u0010\u000E\u001A\u00020\t2\b\b\u0002\u0010\u000F\u001A\u00020\u00102\b\b\u0002\u0010\u0011\u001A\u00020\t2\b\b\u0002\u0010\u0012\u001A\u00020\t2\b\b\u0002\u0010\u0013\u001A\u00020\tH\u00C6\u0001J\u0013\u0010;\u001A\u00020\u00102\b\u0010<\u001A\u0004\u0018\u00010=H\u00D6\u0003J\t\u0010>\u001A\u00020\u0004H\u00D6\u0001J\t\u0010?\u001A\u00020\tH\u00D6\u0001J%\u0010@\u001A\u00020A2\u0006\u0010B\u001A\u00020\u00002\u0006\u0010C\u001A\u00020D2\u0006\u0010E\u001A\u00020FH\u0001\u00A2\u0006\u0002\bGR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u001C\u0010\u0005\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001BR\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\n\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\"R\u0011\u0010\u000B\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\"R\u0011\u0010\f\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\"R\u0011\u0010\r\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001BR\u0011\u0010\u000E\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\"R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010(R\u0011\u0010\u0011\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010\"R\u0011\u0010\u0012\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010\"R\u0011\u0010\u0013\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010\"\u00A8\u0006J"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticle;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$StarArticle;", "commentCnt", "", "createdDate", "Ljava/time/OffsetDateTime;", "dataid", "fldid", "", "grpcode", "grpid", "grpname", "hour", "imgUrl", "isSearchOpen", "", "keyword", "regdate", "title", "<init>", "(ILjava/time/OffsetDateTime;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/time/OffsetDateTime;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCommentCnt", "()I", "getCreatedDate$annotations", "()V", "getCreatedDate", "()Ljava/time/OffsetDateTime;", "getDataid", "getFldid", "()Ljava/lang/String;", "getGrpcode", "getGrpid", "getGrpname", "getHour", "getImgUrl", "()Z", "getKeyword", "getRegdate", "getTitle", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class StarArticle implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO.StarArticle.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticle;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer homeRecommendFanCafeItemDTO$StarArticle$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.INSTANCE = homeRecommendFanCafeItemDTO$StarArticle$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle", homeRecommendFanCafeItemDTO$StarArticle$$serializer0, 13);
                pluginGeneratedSerialDescriptor0.addElement("commentCnt", false);
                pluginGeneratedSerialDescriptor0.addElement("createdDate", false);
                pluginGeneratedSerialDescriptor0.addElement("dataid", false);
                pluginGeneratedSerialDescriptor0.addElement("fldid", false);
                pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
                pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                pluginGeneratedSerialDescriptor0.addElement("grpname", false);
                pluginGeneratedSerialDescriptor0.addElement("hour", false);
                pluginGeneratedSerialDescriptor0.addElement("imgUrl", false);
                pluginGeneratedSerialDescriptor0.addElement("isSearchOpen", false);
                pluginGeneratedSerialDescriptor0.addElement("keyword", false);
                pluginGeneratedSerialDescriptor0.addElement("regdate", false);
                pluginGeneratedSerialDescriptor0.addElement("title", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                kotlin.l[] arr_l = StarArticle.$childSerializers;
                return new b[]{S.INSTANCE, arr_l[1].getValue(), S.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, I0.INSTANCE, i.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final StarArticle deserialize(j j0) {
                int v6;
                String s12;
                String s11;
                String s10;
                String s9;
                String s8;
                String s7;
                int v5;
                boolean z1;
                String s6;
                String s5;
                int v4;
                int v3;
                OffsetDateTime offsetDateTime1;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                kotlin.l[] arr_l = StarArticle.$childSerializers;
                if(f0.decodeSequentially()) {
                    int v = f0.decodeIntElement(r0, 0);
                    OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                    int v1 = f0.decodeIntElement(r0, 2);
                    String s = f0.decodeStringElement(r0, 3);
                    String s1 = f0.decodeStringElement(r0, 4);
                    String s2 = f0.decodeStringElement(r0, 5);
                    String s3 = f0.decodeStringElement(r0, 6);
                    int v2 = f0.decodeIntElement(r0, 7);
                    String s4 = f0.decodeStringElement(r0, 8);
                    boolean z = f0.decodeBooleanElement(r0, 9);
                    offsetDateTime1 = offsetDateTime0;
                    v3 = v;
                    v4 = v1;
                    s5 = s;
                    s6 = f0.decodeStringElement(r0, 10);
                    z1 = z;
                    v5 = v2;
                    s7 = s3;
                    s8 = s2;
                    s9 = s1;
                    s10 = s4;
                    s11 = f0.decodeStringElement(r0, 11);
                    s12 = f0.decodeStringElement(r0, 12);
                    v6 = 0x1FFF;
                }
                else {
                    int v7 = 0;
                    boolean z2 = false;
                    int v8 = 0;
                    String s13 = null;
                    String s14 = null;
                    String s15 = null;
                    String s16 = null;
                    String s17 = null;
                    String s18 = null;
                    String s19 = null;
                    String s20 = null;
                    int v9 = 0;
                    OffsetDateTime offsetDateTime2 = null;
                    int v10 = 0;
                    boolean z3 = true;
                    while(z3) {
                        int v11 = f0.decodeElementIndex(r0);
                        switch(v11) {
                            case -1: {
                                z3 = false;
                                break;
                            }
                            case 0: {
                                v10 = f0.decodeIntElement(r0, 0);
                                v9 |= 1;
                                break;
                            }
                            case 1: {
                                offsetDateTime2 = (OffsetDateTime)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), offsetDateTime2);
                                v9 |= 2;
                                break;
                            }
                            case 2: {
                                v7 = f0.decodeIntElement(r0, 2);
                                v9 |= 4;
                                break;
                            }
                            case 3: {
                                s13 = f0.decodeStringElement(r0, 3);
                                v9 |= 8;
                                break;
                            }
                            case 4: {
                                s14 = f0.decodeStringElement(r0, 4);
                                v9 |= 16;
                                break;
                            }
                            case 5: {
                                s15 = f0.decodeStringElement(r0, 5);
                                v9 |= 0x20;
                                break;
                            }
                            case 6: {
                                s16 = f0.decodeStringElement(r0, 6);
                                v9 |= 0x40;
                                break;
                            }
                            case 7: {
                                v8 = f0.decodeIntElement(r0, 7);
                                v9 |= 0x80;
                                break;
                            }
                            case 8: {
                                s17 = f0.decodeStringElement(r0, 8);
                                v9 |= 0x100;
                                break;
                            }
                            case 9: {
                                z2 = f0.decodeBooleanElement(r0, 9);
                                v9 |= 0x200;
                                break;
                            }
                            case 10: {
                                s18 = f0.decodeStringElement(r0, 10);
                                v9 |= 0x400;
                                break;
                            }
                            case 11: {
                                s19 = f0.decodeStringElement(r0, 11);
                                v9 |= 0x800;
                                break;
                            }
                            case 12: {
                                s20 = f0.decodeStringElement(r0, 12);
                                v9 |= 0x1000;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v11);
                            }
                        }
                    }
                    offsetDateTime1 = offsetDateTime2;
                    v3 = v10;
                    v6 = v9;
                    v4 = v7;
                    s5 = s13;
                    s9 = s14;
                    s8 = s15;
                    s7 = s16;
                    s10 = s17;
                    s6 = s18;
                    s11 = s19;
                    s12 = s20;
                    z1 = z2;
                    v5 = v8;
                }
                f0.endStructure(r0);
                return new StarArticle(v6, v3, offsetDateTime1, v4, s5, s9, s8, s7, v5, s10, z1, s6, s11, s12, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((StarArticle)object0));
            }

            public final void serialize(l l0, StarArticle homeRecommendFanCafeItemDTO$StarArticle0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendFanCafeItemDTO$StarArticle0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.descriptor);
                StarArticle.write$Self$app_prodRelease(homeRecommendFanCafeItemDTO$StarArticle0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticle$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticle;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.INSTANCE;
            }
        }

        private static final kotlin.l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle.Companion Companion;
        private final int commentCnt;
        private final OffsetDateTime createdDate;
        private final int dataid;
        private final String fldid;
        private final String grpcode;
        private final String grpid;
        private final String grpname;
        private final int hour;
        private final String imgUrl;
        private final boolean isSearchOpen;
        private final String keyword;
        private final String regdate;
        private final String title;

        static {
            StarArticle.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle.Companion(null);
            StarArticle.$stable = 8;
            net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(9);
            StarArticle.$childSerializers = new kotlin.l[]{null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null, null, null, null, null, null, null, null, null, null, null};
        }

        public StarArticle(int v, int v1, OffsetDateTime offsetDateTime0, int v2, String s, String s1, String s2, String s3, int v3, String s4, boolean z, String s5, String s6, String s7, D0 d00) {
            if(0x1FFF != (v & 0x1FFF)) {
                t0.throwMissingFieldException(v, 0x1FFF, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.commentCnt = v1;
            this.createdDate = offsetDateTime0;
            this.dataid = v2;
            this.fldid = s;
            this.grpcode = s1;
            this.grpid = s2;
            this.grpname = s3;
            this.hour = v3;
            this.imgUrl = s4;
            this.isSearchOpen = z;
            this.keyword = s5;
            this.regdate = s6;
            this.title = s7;
        }

        public StarArticle(int v, OffsetDateTime offsetDateTime0, int v1, String s, String s1, String s2, String s3, int v2, String s4, boolean z, String s5, String s6, String s7) {
            A.checkNotNullParameter(offsetDateTime0, "createdDate");
            A.checkNotNullParameter(s, "fldid");
            A.checkNotNullParameter(s1, "grpcode");
            A.checkNotNullParameter(s2, "grpid");
            A.checkNotNullParameter(s3, "grpname");
            A.checkNotNullParameter(s4, "imgUrl");
            A.checkNotNullParameter(s5, "keyword");
            A.checkNotNullParameter(s6, "regdate");
            A.checkNotNullParameter(s7, "title");
            super();
            this.commentCnt = v;
            this.createdDate = offsetDateTime0;
            this.dataid = v1;
            this.fldid = s;
            this.grpcode = s1;
            this.grpid = s2;
            this.grpname = s3;
            this.hour = v2;
            this.imgUrl = s4;
            this.isSearchOpen = z;
            this.keyword = s5;
            this.regdate = s6;
            this.title = s7;
        }

        private static final b _childSerializers$_anonymous_() {
            return new o();
        }

        public final int component1() {
            return this.commentCnt;
        }

        public final boolean component10() {
            return this.isSearchOpen;
        }

        public final String component11() {
            return this.keyword;
        }

        public final String component12() {
            return this.regdate;
        }

        public final String component13() {
            return this.title;
        }

        public final OffsetDateTime component2() {
            return this.createdDate;
        }

        public final int component3() {
            return this.dataid;
        }

        public final String component4() {
            return this.fldid;
        }

        public final String component5() {
            return this.grpcode;
        }

        public final String component6() {
            return this.grpid;
        }

        public final String component7() {
            return this.grpname;
        }

        public final int component8() {
            return this.hour;
        }

        public final String component9() {
            return this.imgUrl;
        }

        public final StarArticle copy(int v, OffsetDateTime offsetDateTime0, int v1, String s, String s1, String s2, String s3, int v2, String s4, boolean z, String s5, String s6, String s7) {
            A.checkNotNullParameter(offsetDateTime0, "createdDate");
            A.checkNotNullParameter(s, "fldid");
            A.checkNotNullParameter(s1, "grpcode");
            A.checkNotNullParameter(s2, "grpid");
            A.checkNotNullParameter(s3, "grpname");
            A.checkNotNullParameter(s4, "imgUrl");
            A.checkNotNullParameter(s5, "keyword");
            A.checkNotNullParameter(s6, "regdate");
            A.checkNotNullParameter(s7, "title");
            return new StarArticle(v, offsetDateTime0, v1, s, s1, s2, s3, v2, s4, z, s5, s6, s7);
        }

        public static StarArticle copy$default(StarArticle homeRecommendFanCafeItemDTO$StarArticle0, int v, OffsetDateTime offsetDateTime0, int v1, String s, String s1, String s2, String s3, int v2, String s4, boolean z, String s5, String s6, String s7, int v3, Object object0) {
            int v4 = (v3 & 1) == 0 ? v : homeRecommendFanCafeItemDTO$StarArticle0.commentCnt;
            OffsetDateTime offsetDateTime1 = (v3 & 2) == 0 ? offsetDateTime0 : homeRecommendFanCafeItemDTO$StarArticle0.createdDate;
            int v5 = (v3 & 4) == 0 ? v1 : homeRecommendFanCafeItemDTO$StarArticle0.dataid;
            String s8 = (v3 & 8) == 0 ? s : homeRecommendFanCafeItemDTO$StarArticle0.fldid;
            String s9 = (v3 & 16) == 0 ? s1 : homeRecommendFanCafeItemDTO$StarArticle0.grpcode;
            String s10 = (v3 & 0x20) == 0 ? s2 : homeRecommendFanCafeItemDTO$StarArticle0.grpid;
            String s11 = (v3 & 0x40) == 0 ? s3 : homeRecommendFanCafeItemDTO$StarArticle0.grpname;
            int v6 = (v3 & 0x80) == 0 ? v2 : homeRecommendFanCafeItemDTO$StarArticle0.hour;
            String s12 = (v3 & 0x100) == 0 ? s4 : homeRecommendFanCafeItemDTO$StarArticle0.imgUrl;
            boolean z1 = (v3 & 0x200) == 0 ? z : homeRecommendFanCafeItemDTO$StarArticle0.isSearchOpen;
            String s13 = (v3 & 0x400) == 0 ? s5 : homeRecommendFanCafeItemDTO$StarArticle0.keyword;
            String s14 = (v3 & 0x800) == 0 ? s6 : homeRecommendFanCafeItemDTO$StarArticle0.regdate;
            return (v3 & 0x1000) == 0 ? homeRecommendFanCafeItemDTO$StarArticle0.copy(v4, offsetDateTime1, v5, s8, s9, s10, s11, v6, s12, z1, s13, s14, s7) : homeRecommendFanCafeItemDTO$StarArticle0.copy(v4, offsetDateTime1, v5, s8, s9, s10, s11, v6, s12, z1, s13, s14, homeRecommendFanCafeItemDTO$StarArticle0.title);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof StarArticle)) {
                return false;
            }
            if(this.commentCnt != ((StarArticle)object0).commentCnt) {
                return false;
            }
            if(!A.areEqual(this.createdDate, ((StarArticle)object0).createdDate)) {
                return false;
            }
            if(this.dataid != ((StarArticle)object0).dataid) {
                return false;
            }
            if(!A.areEqual(this.fldid, ((StarArticle)object0).fldid)) {
                return false;
            }
            if(!A.areEqual(this.grpcode, ((StarArticle)object0).grpcode)) {
                return false;
            }
            if(!A.areEqual(this.grpid, ((StarArticle)object0).grpid)) {
                return false;
            }
            if(!A.areEqual(this.grpname, ((StarArticle)object0).grpname)) {
                return false;
            }
            if(this.hour != ((StarArticle)object0).hour) {
                return false;
            }
            if(!A.areEqual(this.imgUrl, ((StarArticle)object0).imgUrl)) {
                return false;
            }
            if(this.isSearchOpen != ((StarArticle)object0).isSearchOpen) {
                return false;
            }
            if(!A.areEqual(this.keyword, ((StarArticle)object0).keyword)) {
                return false;
            }
            return A.areEqual(this.regdate, ((StarArticle)object0).regdate) ? A.areEqual(this.title, ((StarArticle)object0).title) : false;
        }

        public final int getCommentCnt() {
            return this.commentCnt;
        }

        public final OffsetDateTime getCreatedDate() {
            return this.createdDate;
        }

        @g(with = o.class)
        public static void getCreatedDate$annotations() {
        }

        public final int getDataid() {
            return this.dataid;
        }

        public final String getFldid() {
            return this.fldid;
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

        public final int getHour() {
            return this.hour;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getKeyword() {
            return this.keyword;
        }

        public final String getRegdate() {
            return this.regdate;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override
        public int hashCode() {
            return this.title.hashCode() + j0.e(j0.e(j0.f(j0.e(j0.c(this.hour, j0.e(j0.e(j0.e(j0.e(j0.c(this.dataid, z.c(this.createdDate, this.commentCnt * 0x1F, 0x1F), 0x1F), 0x1F, this.fldid), 0x1F, this.grpcode), 0x1F, this.grpid), 0x1F, this.grpname), 0x1F), 0x1F, this.imgUrl), 0x1F, this.isSearchOpen), 0x1F, this.keyword), 0x1F, this.regdate);
        }

        public final boolean isSearchOpen() {
            return this.isSearchOpen;
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.StarArticle toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.StarArticle(this.commentCnt, this.createdDate, this.dataid, this.fldid, this.grpcode, this.grpid, this.grpname, this.hour, this.imgUrl, this.isSearchOpen, this.keyword, this.regdate, this.title);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("StarArticle(commentCnt=");
            stringBuilder0.append(this.commentCnt);
            stringBuilder0.append(", createdDate=");
            stringBuilder0.append(this.createdDate);
            stringBuilder0.append(", dataid=");
            j0.y(this.dataid, ", fldid=", this.fldid, ", grpcode=", stringBuilder0);
            z.z(stringBuilder0, this.grpcode, ", grpid=", this.grpid, ", grpname=");
            androidx.compose.ui.contentcapture.a.A(this.hour, this.grpname, ", hour=", ", imgUrl=", stringBuilder0);
            stringBuilder0.append(this.imgUrl);
            stringBuilder0.append(", isSearchOpen=");
            stringBuilder0.append(this.isSearchOpen);
            stringBuilder0.append(", keyword=");
            z.z(stringBuilder0, this.keyword, ", regdate=", this.regdate, ", title=");
            return j0.r(stringBuilder0, this.title, ")");
        }

        public static final void write$Self$app_prodRelease(StarArticle homeRecommendFanCafeItemDTO$StarArticle0, h h0, r r0) {
            h0.encodeIntElement(r0, 0, homeRecommendFanCafeItemDTO$StarArticle0.commentCnt);
            h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)StarArticle.$childSerializers[1].getValue()), homeRecommendFanCafeItemDTO$StarArticle0.createdDate);
            h0.encodeIntElement(r0, 2, homeRecommendFanCafeItemDTO$StarArticle0.dataid);
            h0.encodeStringElement(r0, 3, homeRecommendFanCafeItemDTO$StarArticle0.fldid);
            h0.encodeStringElement(r0, 4, homeRecommendFanCafeItemDTO$StarArticle0.grpcode);
            h0.encodeStringElement(r0, 5, homeRecommendFanCafeItemDTO$StarArticle0.grpid);
            h0.encodeStringElement(r0, 6, homeRecommendFanCafeItemDTO$StarArticle0.grpname);
            h0.encodeIntElement(r0, 7, homeRecommendFanCafeItemDTO$StarArticle0.hour);
            h0.encodeStringElement(r0, 8, homeRecommendFanCafeItemDTO$StarArticle0.imgUrl);
            h0.encodeBooleanElement(r0, 9, homeRecommendFanCafeItemDTO$StarArticle0.isSearchOpen);
            h0.encodeStringElement(r0, 10, homeRecommendFanCafeItemDTO$StarArticle0.keyword);
            h0.encodeStringElement(r0, 11, homeRecommendFanCafeItemDTO$StarArticle0.regdate);
            h0.encodeStringElement(r0, 12, homeRecommendFanCafeItemDTO$StarArticle0.title);
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB/\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\b\u0010\u0012\u001A\u00020\u0002H\u0016J\t\u0010\u0013\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0006HÆ\u0003J\u001D\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\nHÖ\u0001J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticles;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$StarArticles;", "starArticle", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticle;", "fancafe", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FanCafe;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticle;Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FanCafe;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticle;Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FanCafe;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStarArticle", "()Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticle;", "getFancafe", "()Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$FanCafe;", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class StarArticles implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO.StarArticles.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticles;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer homeRecommendFanCafeItemDTO$StarArticles$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.INSTANCE = homeRecommendFanCafeItemDTO$StarArticles$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles", homeRecommendFanCafeItemDTO$StarArticles$$serializer0, 2);
                pluginGeneratedSerialDescriptor0.addElement("starArticle", false);
                pluginGeneratedSerialDescriptor0.addElement("fancafe", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final StarArticles deserialize(j j0) {
                int v;
                FanCafe homeRecommendFanCafeItemDTO$FanCafe0;
                StarArticle homeRecommendFanCafeItemDTO$StarArticle0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    homeRecommendFanCafeItemDTO$StarArticle0 = (StarArticle)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.INSTANCE, null);
                    homeRecommendFanCafeItemDTO$FanCafe0 = (FanCafe)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.INSTANCE, null);
                    v = 3;
                }
                else {
                    int v1 = 0;
                    homeRecommendFanCafeItemDTO$StarArticle0 = null;
                    FanCafe homeRecommendFanCafeItemDTO$FanCafe1 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                homeRecommendFanCafeItemDTO$StarArticle0 = (StarArticle)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.INSTANCE, homeRecommendFanCafeItemDTO$StarArticle0);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                homeRecommendFanCafeItemDTO$FanCafe1 = (FanCafe)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.INSTANCE, homeRecommendFanCafeItemDTO$FanCafe1);
                                v1 |= 2;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    homeRecommendFanCafeItemDTO$FanCafe0 = homeRecommendFanCafeItemDTO$FanCafe1;
                    v = v1;
                }
                f0.endStructure(r0);
                return new StarArticles(v, homeRecommendFanCafeItemDTO$StarArticle0, homeRecommendFanCafeItemDTO$FanCafe0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((StarArticles)object0));
            }

            public final void serialize(l l0, StarArticles homeRecommendFanCafeItemDTO$StarArticles0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendFanCafeItemDTO$StarArticles0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.descriptor);
                StarArticles.write$Self$app_prodRelease(homeRecommendFanCafeItemDTO$StarArticles0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticles$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendFanCafeItemDTO$StarArticles;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles.Companion Companion;
        private final FanCafe fancafe;
        private final StarArticle starArticle;

        static {
            StarArticles.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles.Companion(null);
            StarArticles.$stable = 8;
        }

        public StarArticles(int v, StarArticle homeRecommendFanCafeItemDTO$StarArticle0, FanCafe homeRecommendFanCafeItemDTO$FanCafe0, D0 d00) {
            if(3 != (v & 3)) {
                t0.throwMissingFieldException(v, 3, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticles..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.starArticle = homeRecommendFanCafeItemDTO$StarArticle0;
            this.fancafe = homeRecommendFanCafeItemDTO$FanCafe0;
        }

        public StarArticles(StarArticle homeRecommendFanCafeItemDTO$StarArticle0, FanCafe homeRecommendFanCafeItemDTO$FanCafe0) {
            A.checkNotNullParameter(homeRecommendFanCafeItemDTO$StarArticle0, "starArticle");
            A.checkNotNullParameter(homeRecommendFanCafeItemDTO$FanCafe0, "fancafe");
            super();
            this.starArticle = homeRecommendFanCafeItemDTO$StarArticle0;
            this.fancafe = homeRecommendFanCafeItemDTO$FanCafe0;
        }

        public final StarArticle component1() {
            return this.starArticle;
        }

        public final FanCafe component2() {
            return this.fancafe;
        }

        public final StarArticles copy(StarArticle homeRecommendFanCafeItemDTO$StarArticle0, FanCafe homeRecommendFanCafeItemDTO$FanCafe0) {
            A.checkNotNullParameter(homeRecommendFanCafeItemDTO$StarArticle0, "starArticle");
            A.checkNotNullParameter(homeRecommendFanCafeItemDTO$FanCafe0, "fancafe");
            return new StarArticles(homeRecommendFanCafeItemDTO$StarArticle0, homeRecommendFanCafeItemDTO$FanCafe0);
        }

        public static StarArticles copy$default(StarArticles homeRecommendFanCafeItemDTO$StarArticles0, StarArticle homeRecommendFanCafeItemDTO$StarArticle0, FanCafe homeRecommendFanCafeItemDTO$FanCafe0, int v, Object object0) {
            if((v & 1) != 0) {
                homeRecommendFanCafeItemDTO$StarArticle0 = homeRecommendFanCafeItemDTO$StarArticles0.starArticle;
            }
            if((v & 2) != 0) {
                homeRecommendFanCafeItemDTO$FanCafe0 = homeRecommendFanCafeItemDTO$StarArticles0.fancafe;
            }
            return homeRecommendFanCafeItemDTO$StarArticles0.copy(homeRecommendFanCafeItemDTO$StarArticle0, homeRecommendFanCafeItemDTO$FanCafe0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof StarArticles)) {
                return false;
            }
            return A.areEqual(this.starArticle, ((StarArticles)object0).starArticle) ? A.areEqual(this.fancafe, ((StarArticles)object0).fancafe) : false;
        }

        public final FanCafe getFancafe() {
            return this.fancafe;
        }

        public final StarArticle getStarArticle() {
            return this.starArticle;
        }

        @Override
        public int hashCode() {
            return this.fancafe.hashCode() + this.starArticle.hashCode() * 0x1F;
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.StarArticles toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.StarArticles(this.starArticle.toModel(), this.fancafe.toModel());
        }

        @Override
        public String toString() {
            return "StarArticles(starArticle=" + this.starArticle + ", fancafe=" + this.fancafe + ")";
        }

        public static final void write$Self$app_prodRelease(StarArticles homeRecommendFanCafeItemDTO$StarArticles0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.StarArticle..serializer.INSTANCE, homeRecommendFanCafeItemDTO$StarArticles0.starArticle);
            h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.FanCafe..serializer.INSTANCE, homeRecommendFanCafeItemDTO$StarArticles0.fancafe);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final Content content;

    static {
        HomeRecommendFanCafeItemDTO.Companion = new Companion(null);
        HomeRecommendFanCafeItemDTO.$stable = 8;
    }

    public HomeRecommendFanCafeItemDTO(int v, Content homeRecommendFanCafeItemDTO$Content0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.content = homeRecommendFanCafeItemDTO$Content0;
    }

    public HomeRecommendFanCafeItemDTO(Content homeRecommendFanCafeItemDTO$Content0) {
        A.checkNotNullParameter(homeRecommendFanCafeItemDTO$Content0, "content");
        super();
        this.content = homeRecommendFanCafeItemDTO$Content0;
    }

    public final Content component1() {
        return this.content;
    }

    public final HomeRecommendFanCafeItemDTO copy(Content homeRecommendFanCafeItemDTO$Content0) {
        A.checkNotNullParameter(homeRecommendFanCafeItemDTO$Content0, "content");
        return new HomeRecommendFanCafeItemDTO(homeRecommendFanCafeItemDTO$Content0);
    }

    public static HomeRecommendFanCafeItemDTO copy$default(HomeRecommendFanCafeItemDTO homeRecommendFanCafeItemDTO0, Content homeRecommendFanCafeItemDTO$Content0, int v, Object object0) {
        if((v & 1) != 0) {
            homeRecommendFanCafeItemDTO$Content0 = homeRecommendFanCafeItemDTO0.content;
        }
        return homeRecommendFanCafeItemDTO0.copy(homeRecommendFanCafeItemDTO$Content0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeRecommendFanCafeItemDTO ? A.areEqual(this.content, ((HomeRecommendFanCafeItemDTO)object0).content) : false;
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

    public HomeRecommendFanCafeItemModel toModel() {
        return this.content.toModel();
    }

    @Override
    public String toString() {
        return "HomeRecommendFanCafeItemDTO(content=" + this.content + ")";
    }

    public static final void write$Self$app_prodRelease(HomeRecommendFanCafeItemDTO homeRecommendFanCafeItemDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content..serializer.INSTANCE, homeRecommendFanCafeItemDTO0.content);
    }
}

