package net.daum.android.cafe.v5.data.model.home;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import com.google.common.base.z;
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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0007 !\"#$%&B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "content", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Content;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Content;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Content;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContent", "()Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Content;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "Content", "Recommend", "Cafe", "CafeArticle", "Category", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeRecommendCafeItemDTO implements HomeItemDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeRecommendCafeItemDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeRecommendCafeItemDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO", homeRecommendCafeItemDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeRecommendCafeItemDTO deserialize(j j0) {
            Content homeRecommendCafeItemDTO$Content0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                homeRecommendCafeItemDTO$Content0 = (Content)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                homeRecommendCafeItemDTO$Content0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            homeRecommendCafeItemDTO$Content0 = (Content)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.INSTANCE, homeRecommendCafeItemDTO$Content0);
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
            return new HomeRecommendCafeItemDTO(v, homeRecommendCafeItemDTO$Content0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeRecommendCafeItemDTO)object0));
        }

        public final void serialize(l l0, HomeRecommendCafeItemDTO homeRecommendCafeItemDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeRecommendCafeItemDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeRecommendCafeItemDTO.write$Self$app_prodRelease(homeRecommendCafeItemDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002;<BW\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\u0006\u0010\f\u001A\u00020\n\u0012\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E\u00A2\u0006\u0004\b\u0010\u0010\u0011Bw\b\u0010\u0012\u0006\u0010\u0012\u001A\u00020\n\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001A\u00020\n\u0012\u000E\u0010\r\u001A\n\u0012\u0004\u0012\u00020\u000F\u0018\u00010\u000E\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014\u00A2\u0006\u0004\b\u0010\u0010\u0015J\b\u0010\"\u001A\u00020\u0002H\u0016J\t\u0010#\u001A\u00020\u0004H\u00C6\u0003J\t\u0010$\u001A\u00020\u0004H\u00C6\u0003J\t\u0010%\u001A\u00020\u0004H\u00C6\u0003J\t\u0010&\u001A\u00020\u0004H\u00C6\u0003J\u000B\u0010\'\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003J\t\u0010(\u001A\u00020\nH\u00C6\u0003J\t\u0010)\u001A\u00020\u0004H\u00C6\u0003J\t\u0010*\u001A\u00020\nH\u00C6\u0003J\u000F\u0010+\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000EH\u00C6\u0003Jk\u0010,\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\u00042\b\b\u0002\u0010\f\u001A\u00020\n2\u000E\b\u0002\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000EH\u00C6\u0001J\u0013\u0010-\u001A\u00020.2\b\u0010/\u001A\u0004\u0018\u000100H\u00D6\u0003J\t\u00101\u001A\u00020\nH\u00D6\u0001J\t\u00102\u001A\u00020\u0004H\u00D6\u0001J%\u00103\u001A\u0002042\u0006\u00105\u001A\u00020\u00002\u0006\u00106\u001A\u0002072\u0006\u00108\u001A\u000209H\u0001\u00A2\u0006\u0002\b:R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0017R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0017R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\u000B\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0017R\u0011\u0010\f\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001DR\u0017\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!\u00A8\u0006="}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Cafe;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Cafe;", "grpid", "", "grpcode", "grpname", "description", "iconimg", "memberCount", "", "rankLevelName", "rankLevel", "articles", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$CafeArticle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGrpid", "()Ljava/lang/String;", "getGrpcode", "getGrpname", "getDescription", "getIconimg", "getMemberCount", "()I", "getRankLevelName", "getRankLevel", "getArticles", "()Ljava/util/List;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Cafe implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO.Cafe.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Cafe;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer homeRecommendCafeItemDTO$Cafe$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.INSTANCE = homeRecommendCafeItemDTO$Cafe$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe", homeRecommendCafeItemDTO$Cafe$$serializer0, 9);
                pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
                pluginGeneratedSerialDescriptor0.addElement("grpname", false);
                pluginGeneratedSerialDescriptor0.addElement("description", false);
                pluginGeneratedSerialDescriptor0.addElement("iconimg", false);
                pluginGeneratedSerialDescriptor0.addElement("memberCount", false);
                pluginGeneratedSerialDescriptor0.addElement("rankLevelName", false);
                pluginGeneratedSerialDescriptor0.addElement("rankLevel", false);
                pluginGeneratedSerialDescriptor0.addElement("articles", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                kotlin.l[] arr_l = Cafe.$childSerializers;
                return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I8.a.getNullable(I0.INSTANCE), S.INSTANCE, I0.INSTANCE, S.INSTANCE, arr_l[8].getValue()};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final Cafe deserialize(j j0) {
                String s11;
                int v4;
                String s10;
                String s9;
                String s8;
                int v3;
                String s7;
                int v2;
                String s6;
                List list0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                kotlin.l[] arr_l = Cafe.$childSerializers;
                if(f0.decodeSequentially()) {
                    String s = f0.decodeStringElement(r0, 0);
                    String s1 = f0.decodeStringElement(r0, 1);
                    String s2 = f0.decodeStringElement(r0, 2);
                    String s3 = f0.decodeStringElement(r0, 3);
                    String s4 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, null);
                    int v = f0.decodeIntElement(r0, 5);
                    String s5 = f0.decodeStringElement(r0, 6);
                    int v1 = f0.decodeIntElement(r0, 7);
                    list0 = (List)f0.decodeSerializableElement(r0, 8, ((kotlinx.serialization.a)arr_l[8].getValue()), null);
                    s6 = s;
                    v2 = v1;
                    s7 = s5;
                    v3 = v;
                    s8 = s3;
                    s9 = s4;
                    s10 = s2;
                    v4 = 0x1FF;
                    s11 = s1;
                }
                else {
                    int v5 = 0;
                    int v6 = 0;
                    List list1 = null;
                    String s12 = null;
                    String s13 = null;
                    String s14 = null;
                    String s15 = null;
                    String s16 = null;
                    String s17 = null;
                    int v7 = 0;
                    boolean z = true;
                    while(z) {
                        int v8 = f0.decodeElementIndex(r0);
                        switch(v8) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                v6 |= 1;
                                s12 = f0.decodeStringElement(r0, 0);
                                break;
                            }
                            case 1: {
                                s13 = f0.decodeStringElement(r0, 1);
                                v6 |= 2;
                                break;
                            }
                            case 2: {
                                s14 = f0.decodeStringElement(r0, 2);
                                v6 |= 4;
                                break;
                            }
                            case 3: {
                                s15 = f0.decodeStringElement(r0, 3);
                                v6 |= 8;
                                break;
                            }
                            case 4: {
                                s17 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, s17);
                                v6 |= 16;
                                break;
                            }
                            case 5: {
                                v7 = f0.decodeIntElement(r0, 5);
                                v6 |= 0x20;
                                break;
                            }
                            case 6: {
                                s16 = f0.decodeStringElement(r0, 6);
                                v6 |= 0x40;
                                break;
                            }
                            case 7: {
                                v5 = f0.decodeIntElement(r0, 7);
                                v6 |= 0x80;
                                break;
                            }
                            case 8: {
                                list1 = (List)f0.decodeSerializableElement(r0, 8, ((kotlinx.serialization.a)arr_l[8].getValue()), list1);
                                v6 |= 0x100;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v8);
                            }
                        }
                    }
                    v2 = v5;
                    list0 = list1;
                    s9 = s17;
                    v3 = v7;
                    v4 = v6;
                    s6 = s12;
                    s11 = s13;
                    s10 = s14;
                    s8 = s15;
                    s7 = s16;
                }
                f0.endStructure(r0);
                return new Cafe(v4, s6, s11, s10, s8, s9, v3, s7, v2, list0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Cafe)object0));
            }

            public final void serialize(l l0, Cafe homeRecommendCafeItemDTO$Cafe0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendCafeItemDTO$Cafe0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.descriptor);
                Cafe.write$Self$app_prodRelease(homeRecommendCafeItemDTO$Cafe0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Cafe$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Cafe;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.INSTANCE;
            }
        }

        private static final kotlin.l[] $childSerializers;
        public static final int $stable;
        public static final Companion Companion;
        private final List articles;
        private final String description;
        private final String grpcode;
        private final String grpid;
        private final String grpname;
        private final String iconimg;
        private final int memberCount;
        private final int rankLevel;
        private final String rankLevelName;

        static {
            Cafe.Companion = new Companion(null);
            Cafe.$stable = 8;
            net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(2);
            Cafe.$childSerializers = new kotlin.l[]{null, null, null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
        }

        public Cafe(int v, String s, String s1, String s2, String s3, String s4, int v1, String s5, int v2, List list0, D0 d00) {
            if(0x1FF != (v & 0x1FF)) {
                t0.throwMissingFieldException(v, 0x1FF, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.grpid = s;
            this.grpcode = s1;
            this.grpname = s2;
            this.description = s3;
            this.iconimg = s4;
            this.memberCount = v1;
            this.rankLevelName = s5;
            this.rankLevel = v2;
            this.articles = list0;
        }

        public Cafe(String s, String s1, String s2, String s3, String s4, int v, String s5, int v1, List list0) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "grpcode");
            A.checkNotNullParameter(s2, "grpname");
            A.checkNotNullParameter(s3, "description");
            A.checkNotNullParameter(s5, "rankLevelName");
            A.checkNotNullParameter(list0, "articles");
            super();
            this.grpid = s;
            this.grpcode = s1;
            this.grpname = s2;
            this.description = s3;
            this.iconimg = s4;
            this.memberCount = v;
            this.rankLevelName = s5;
            this.rankLevel = v1;
            this.articles = list0;
        }

        private static final b _childSerializers$_anonymous_() {
            return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.INSTANCE);
        }

        public final String component1() {
            return this.grpid;
        }

        public final String component2() {
            return this.grpcode;
        }

        public final String component3() {
            return this.grpname;
        }

        public final String component4() {
            return this.description;
        }

        public final String component5() {
            return this.iconimg;
        }

        public final int component6() {
            return this.memberCount;
        }

        public final String component7() {
            return this.rankLevelName;
        }

        public final int component8() {
            return this.rankLevel;
        }

        public final List component9() {
            return this.articles;
        }

        public final Cafe copy(String s, String s1, String s2, String s3, String s4, int v, String s5, int v1, List list0) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "grpcode");
            A.checkNotNullParameter(s2, "grpname");
            A.checkNotNullParameter(s3, "description");
            A.checkNotNullParameter(s5, "rankLevelName");
            A.checkNotNullParameter(list0, "articles");
            return new Cafe(s, s1, s2, s3, s4, v, s5, v1, list0);
        }

        public static Cafe copy$default(Cafe homeRecommendCafeItemDTO$Cafe0, String s, String s1, String s2, String s3, String s4, int v, String s5, int v1, List list0, int v2, Object object0) {
            String s6 = (v2 & 1) == 0 ? s : homeRecommendCafeItemDTO$Cafe0.grpid;
            String s7 = (v2 & 2) == 0 ? s1 : homeRecommendCafeItemDTO$Cafe0.grpcode;
            String s8 = (v2 & 4) == 0 ? s2 : homeRecommendCafeItemDTO$Cafe0.grpname;
            String s9 = (v2 & 8) == 0 ? s3 : homeRecommendCafeItemDTO$Cafe0.description;
            String s10 = (v2 & 16) == 0 ? s4 : homeRecommendCafeItemDTO$Cafe0.iconimg;
            int v3 = (v2 & 0x20) == 0 ? v : homeRecommendCafeItemDTO$Cafe0.memberCount;
            String s11 = (v2 & 0x40) == 0 ? s5 : homeRecommendCafeItemDTO$Cafe0.rankLevelName;
            int v4 = (v2 & 0x80) == 0 ? v1 : homeRecommendCafeItemDTO$Cafe0.rankLevel;
            return (v2 & 0x100) == 0 ? homeRecommendCafeItemDTO$Cafe0.copy(s6, s7, s8, s9, s10, v3, s11, v4, list0) : homeRecommendCafeItemDTO$Cafe0.copy(s6, s7, s8, s9, s10, v3, s11, v4, homeRecommendCafeItemDTO$Cafe0.articles);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Cafe)) {
                return false;
            }
            if(!A.areEqual(this.grpid, ((Cafe)object0).grpid)) {
                return false;
            }
            if(!A.areEqual(this.grpcode, ((Cafe)object0).grpcode)) {
                return false;
            }
            if(!A.areEqual(this.grpname, ((Cafe)object0).grpname)) {
                return false;
            }
            if(!A.areEqual(this.description, ((Cafe)object0).description)) {
                return false;
            }
            if(!A.areEqual(this.iconimg, ((Cafe)object0).iconimg)) {
                return false;
            }
            if(this.memberCount != ((Cafe)object0).memberCount) {
                return false;
            }
            if(!A.areEqual(this.rankLevelName, ((Cafe)object0).rankLevelName)) {
                return false;
            }
            return this.rankLevel == ((Cafe)object0).rankLevel ? A.areEqual(this.articles, ((Cafe)object0).articles) : false;
        }

        public final List getArticles() {
            return this.articles;
        }

        public final String getDescription() {
            return this.description;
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

        public final String getIconimg() {
            return this.iconimg;
        }

        public final int getMemberCount() {
            return this.memberCount;
        }

        public final int getRankLevel() {
            return this.rankLevel;
        }

        public final String getRankLevelName() {
            return this.rankLevelName;
        }

        @Override
        public int hashCode() {
            int v = j0.e(j0.e(j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.grpcode), 0x1F, this.grpname), 0x1F, this.description);
            return this.iconimg == null ? this.articles.hashCode() + j0.c(this.rankLevel, j0.e(j0.c(this.memberCount, v * 0x1F, 0x1F), 0x1F, this.rankLevelName), 0x1F) : this.articles.hashCode() + j0.c(this.rankLevel, j0.e(j0.c(this.memberCount, (v + this.iconimg.hashCode()) * 0x1F, 0x1F), 0x1F, this.rankLevelName), 0x1F);
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Cafe toModel() {
            String s = this.grpid;
            String s1 = this.grpcode;
            String s2 = this.grpname;
            String s3 = this.description;
            String s4 = this.iconimg;
            int v = this.memberCount;
            String s5 = this.rankLevelName;
            int v1 = this.rankLevel;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.articles, 10));
            for(Object object0: this.articles) {
                arrayList0.add(((CafeArticle)object0).toModel());
            }
            return new net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Cafe(s, s1, s2, s3, s4, v, s5, v1, arrayList0);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("Cafe(grpid=", this.grpid, ", grpcode=", this.grpcode, ", grpname=");
            z.z(stringBuilder0, this.grpname, ", description=", this.description, ", iconimg=");
            androidx.compose.ui.contentcapture.a.A(this.memberCount, this.iconimg, ", memberCount=", ", rankLevelName=", stringBuilder0);
            androidx.compose.ui.contentcapture.a.A(this.rankLevel, this.rankLevelName, ", rankLevel=", ", articles=", stringBuilder0);
            return d.d(stringBuilder0, this.articles, ")");
        }

        public static final void write$Self$app_prodRelease(Cafe homeRecommendCafeItemDTO$Cafe0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, homeRecommendCafeItemDTO$Cafe0.grpid);
            h0.encodeStringElement(r0, 1, homeRecommendCafeItemDTO$Cafe0.grpcode);
            h0.encodeStringElement(r0, 2, homeRecommendCafeItemDTO$Cafe0.grpname);
            h0.encodeStringElement(r0, 3, homeRecommendCafeItemDTO$Cafe0.description);
            h0.encodeNullableSerializableElement(r0, 4, I0.INSTANCE, homeRecommendCafeItemDTO$Cafe0.iconimg);
            h0.encodeIntElement(r0, 5, homeRecommendCafeItemDTO$Cafe0.memberCount);
            h0.encodeStringElement(r0, 6, homeRecommendCafeItemDTO$Cafe0.rankLevelName);
            h0.encodeIntElement(r0, 7, homeRecommendCafeItemDTO$Cafe0.rankLevel);
            h0.encodeSerializableElement(r0, 8, ((kotlinx.serialization.h)Cafe.$childSerializers[8].getValue()), homeRecommendCafeItemDTO$Cafe0.articles);
        }
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000201B9\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\u0006\u0010\t\u001A\u00020\n\u00A2\u0006\u0004\b\u000B\u0010\fBU\b\u0010\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\u000B\u0010\u0011J\b\u0010\u001A\u001A\u00020\u0002H\u0016J\u000B\u0010\u001B\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0004H\u00C6\u0003J\t\u0010 \u001A\u00020\nH\u00C6\u0003JG\u0010!\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\nH\u00C6\u0001J\u0013\u0010\"\u001A\u00020#2\b\u0010$\u001A\u0004\u0018\u00010%H\u00D6\u0003J\t\u0010&\u001A\u00020\u000EH\u00D6\u0001J\t\u0010\'\u001A\u00020\u0004H\u00D6\u0001J%\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020\u00002\u0006\u0010+\u001A\u00020,2\u0006\u0010-\u001A\u00020.H\u0001\u00A2\u0006\u0002\b/R\u0013\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0013R\u0011\u0010\b\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0013R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019\u00A8\u00062"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$CafeArticle;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$CafeArticle;", "representationImage", "", "title", "grpid", "grpcode", "fldid", "dataid", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepresentationImage", "()Ljava/lang/String;", "getTitle", "getGrpid", "getGrpcode", "getFldid", "getDataid", "()J", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class CafeArticle implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO.CafeArticle.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$CafeArticle;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer homeRecommendCafeItemDTO$CafeArticle$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.INSTANCE = homeRecommendCafeItemDTO$CafeArticle$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle", homeRecommendCafeItemDTO$CafeArticle$$serializer0, 6);
                pluginGeneratedSerialDescriptor0.addElement("representationImage", false);
                pluginGeneratedSerialDescriptor0.addElement("title", false);
                pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
                pluginGeneratedSerialDescriptor0.addElement("fldid", false);
                pluginGeneratedSerialDescriptor0.addElement("dataid", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{I8.a.getNullable(I0.INSTANCE), I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, d0.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final CafeArticle deserialize(j j0) {
                long v1;
                String s8;
                String s7;
                String s6;
                String s5;
                int v;
                String s4;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                String s = null;
                if(f0.decodeSequentially()) {
                    String s1 = (String)f0.decodeNullableSerializableElement(r0, 0, I0.INSTANCE, null);
                    String s2 = f0.decodeStringElement(r0, 1);
                    String s3 = f0.decodeStringElement(r0, 2);
                    s4 = s1;
                    v = 0x3F;
                    s5 = f0.decodeStringElement(r0, 3);
                    s6 = f0.decodeStringElement(r0, 4);
                    s7 = s3;
                    s8 = s2;
                    v1 = f0.decodeLongElement(r0, 5);
                }
                else {
                    long v2 = 0L;
                    int v3 = 0;
                    String s9 = null;
                    String s10 = null;
                    String s11 = null;
                    String s12 = null;
                    boolean z = true;
                    while(z) {
                        int v4 = f0.decodeElementIndex(r0);
                        switch(v4) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                s = (String)f0.decodeNullableSerializableElement(r0, 0, I0.INSTANCE, s);
                                v3 |= 1;
                                break;
                            }
                            case 1: {
                                s9 = f0.decodeStringElement(r0, 1);
                                v3 |= 2;
                                break;
                            }
                            case 2: {
                                s10 = f0.decodeStringElement(r0, 2);
                                v3 |= 4;
                                break;
                            }
                            case 3: {
                                s11 = f0.decodeStringElement(r0, 3);
                                v3 |= 8;
                                break;
                            }
                            case 4: {
                                s12 = f0.decodeStringElement(r0, 4);
                                v3 |= 16;
                                break;
                            }
                            case 5: {
                                v2 = f0.decodeLongElement(r0, 5);
                                v3 |= 0x20;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v4);
                            }
                        }
                    }
                    v = v3;
                    s4 = s;
                    v1 = v2;
                    s8 = s9;
                    s7 = s10;
                    s5 = s11;
                    s6 = s12;
                }
                f0.endStructure(r0);
                return new CafeArticle(v, s4, s8, s7, s5, s6, v1, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((CafeArticle)object0));
            }

            public final void serialize(l l0, CafeArticle homeRecommendCafeItemDTO$CafeArticle0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendCafeItemDTO$CafeArticle0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.descriptor);
                CafeArticle.write$Self$app_prodRelease(homeRecommendCafeItemDTO$CafeArticle0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$CafeArticle$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$CafeArticle;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle.Companion Companion;
        private final long dataid;
        private final String fldid;
        private final String grpcode;
        private final String grpid;
        private final String representationImage;
        private final String title;

        static {
            CafeArticle.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle.Companion(null);
        }

        public CafeArticle(int v, String s, String s1, String s2, String s3, String s4, long v1, D0 d00) {
            if(0x3F != (v & 0x3F)) {
                t0.throwMissingFieldException(v, 0x3F, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.CafeArticle..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.representationImage = s;
            this.title = s1;
            this.grpid = s2;
            this.grpcode = s3;
            this.fldid = s4;
            this.dataid = v1;
        }

        public CafeArticle(String s, String s1, String s2, String s3, String s4, long v) {
            A.checkNotNullParameter(s1, "title");
            A.checkNotNullParameter(s2, "grpid");
            A.checkNotNullParameter(s3, "grpcode");
            A.checkNotNullParameter(s4, "fldid");
            super();
            this.representationImage = s;
            this.title = s1;
            this.grpid = s2;
            this.grpcode = s3;
            this.fldid = s4;
            this.dataid = v;
        }

        public final String component1() {
            return this.representationImage;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.grpid;
        }

        public final String component4() {
            return this.grpcode;
        }

        public final String component5() {
            return this.fldid;
        }

        public final long component6() {
            return this.dataid;
        }

        public final CafeArticle copy(String s, String s1, String s2, String s3, String s4, long v) {
            A.checkNotNullParameter(s1, "title");
            A.checkNotNullParameter(s2, "grpid");
            A.checkNotNullParameter(s3, "grpcode");
            A.checkNotNullParameter(s4, "fldid");
            return new CafeArticle(s, s1, s2, s3, s4, v);
        }

        public static CafeArticle copy$default(CafeArticle homeRecommendCafeItemDTO$CafeArticle0, String s, String s1, String s2, String s3, String s4, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                s = homeRecommendCafeItemDTO$CafeArticle0.representationImage;
            }
            if((v1 & 2) != 0) {
                s1 = homeRecommendCafeItemDTO$CafeArticle0.title;
            }
            if((v1 & 4) != 0) {
                s2 = homeRecommendCafeItemDTO$CafeArticle0.grpid;
            }
            if((v1 & 8) != 0) {
                s3 = homeRecommendCafeItemDTO$CafeArticle0.grpcode;
            }
            if((v1 & 16) != 0) {
                s4 = homeRecommendCafeItemDTO$CafeArticle0.fldid;
            }
            if((v1 & 0x20) != 0) {
                v = homeRecommendCafeItemDTO$CafeArticle0.dataid;
            }
            return homeRecommendCafeItemDTO$CafeArticle0.copy(s, s1, s2, s3, s4, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeArticle)) {
                return false;
            }
            if(!A.areEqual(this.representationImage, ((CafeArticle)object0).representationImage)) {
                return false;
            }
            if(!A.areEqual(this.title, ((CafeArticle)object0).title)) {
                return false;
            }
            if(!A.areEqual(this.grpid, ((CafeArticle)object0).grpid)) {
                return false;
            }
            if(!A.areEqual(this.grpcode, ((CafeArticle)object0).grpcode)) {
                return false;
            }
            return A.areEqual(this.fldid, ((CafeArticle)object0).fldid) ? this.dataid == ((CafeArticle)object0).dataid : false;
        }

        public final long getDataid() {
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

        public final String getRepresentationImage() {
            return this.representationImage;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override
        public int hashCode() {
            return this.representationImage == null ? Long.hashCode(this.dataid) + j0.e(j0.e(j0.e(j0.e(0, 0x1F, this.title), 0x1F, this.grpid), 0x1F, this.grpcode), 0x1F, this.fldid) : Long.hashCode(this.dataid) + j0.e(j0.e(j0.e(j0.e(this.representationImage.hashCode() * 0x1F, 0x1F, this.title), 0x1F, this.grpid), 0x1F, this.grpcode), 0x1F, this.fldid);
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.CafeArticle toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.CafeArticle(this.representationImage, this.title, this.grpid, this.grpcode, this.fldid, this.dataid);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CafeArticle(representationImage=", this.representationImage, ", title=", this.title, ", grpid=");
            z.z(stringBuilder0, this.grpid, ", grpcode=", this.grpcode, ", fldid=");
            stringBuilder0.append(this.fldid);
            stringBuilder0.append(", dataid=");
            stringBuilder0.append(this.dataid);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        public static final void write$Self$app_prodRelease(CafeArticle homeRecommendCafeItemDTO$CafeArticle0, h h0, r r0) {
            h0.encodeNullableSerializableElement(r0, 0, I0.INSTANCE, homeRecommendCafeItemDTO$CafeArticle0.representationImage);
            h0.encodeStringElement(r0, 1, homeRecommendCafeItemDTO$CafeArticle0.title);
            h0.encodeStringElement(r0, 2, homeRecommendCafeItemDTO$CafeArticle0.grpid);
            h0.encodeStringElement(r0, 3, homeRecommendCafeItemDTO$CafeArticle0.grpcode);
            h0.encodeStringElement(r0, 4, homeRecommendCafeItemDTO$CafeArticle0.fldid);
            h0.encodeLongElement(r0, 5, homeRecommendCafeItemDTO$CafeArticle0.dataid);
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB-\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\b\u0010\u0012\u001A\u00020\u0002H\u0016J\t\u0010\u0013\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0006HÆ\u0003J\u001D\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\nHÖ\u0001J\t\u0010\u001B\u001A\u00020\u0006HÖ\u0001J%\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u00002\u0006\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Category;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Category;", "id", "", "name", "", "<init>", "(JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Category implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO.Category.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Category;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer homeRecommendCafeItemDTO$Category$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.INSTANCE = homeRecommendCafeItemDTO$Category$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category", homeRecommendCafeItemDTO$Category$$serializer0, 2);
                pluginGeneratedSerialDescriptor0.addElement("id", false);
                pluginGeneratedSerialDescriptor0.addElement("name", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{d0.INSTANCE, I0.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final Category deserialize(j j0) {
                long v2;
                int v1;
                String s;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    long v = f0.decodeLongElement(r0, 0);
                    s = f0.decodeStringElement(r0, 1);
                    v1 = 3;
                    v2 = v;
                }
                else {
                    String s1 = null;
                    long v3 = 0L;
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
                                s1 = f0.decodeStringElement(r0, 1);
                                v4 |= 2;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v5);
                            }
                        }
                    }
                    s = s1;
                    v1 = v4;
                    v2 = v3;
                }
                f0.endStructure(r0);
                return new Category(v1, v2, s, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Category)object0));
            }

            public final void serialize(l l0, Category homeRecommendCafeItemDTO$Category0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendCafeItemDTO$Category0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.descriptor);
                Category.write$Self$app_prodRelease(homeRecommendCafeItemDTO$Category0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Category$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Category;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category.Companion Companion;
        private final long id;
        private final String name;

        static {
            Category.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category.Companion(null);
        }

        public Category(int v, long v1, String s, D0 d00) {
            if(3 != (v & 3)) {
                t0.throwMissingFieldException(v, 3, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.id = v1;
            this.name = s;
        }

        public Category(long v, String s) {
            A.checkNotNullParameter(s, "name");
            super();
            this.id = v;
            this.name = s;
        }

        public final long component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final Category copy(long v, String s) {
            A.checkNotNullParameter(s, "name");
            return new Category(v, s);
        }

        public static Category copy$default(Category homeRecommendCafeItemDTO$Category0, long v, String s, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = homeRecommendCafeItemDTO$Category0.id;
            }
            if((v1 & 2) != 0) {
                s = homeRecommendCafeItemDTO$Category0.name;
            }
            return homeRecommendCafeItemDTO$Category0.copy(v, s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Category)) {
                return false;
            }
            return this.id == ((Category)object0).id ? A.areEqual(this.name, ((Category)object0).name) : false;
        }

        public final long getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        @Override
        public int hashCode() {
            return this.name.hashCode() + Long.hashCode(this.id) * 0x1F;
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Category toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Category(this.id, this.name);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = z.n("Category(id=", this.id, ", name=", this.name);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        public static final void write$Self$app_prodRelease(Category homeRecommendCafeItemDTO$Category0, h h0, r r0) {
            h0.encodeLongElement(r0, 0, homeRecommendCafeItemDTO$Category0.id);
            h0.encodeStringElement(r0, 1, homeRecommendCafeItemDTO$Category0.name);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Companion;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemType;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Companion extends HomeItemType {
        private net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Companion() {
            super("RECOMMEND_CAFE", 1);
        }

        public net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Companion(s s0) {
            this();
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002!\"B\u0015\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B¢\u0006\u0004\b\u0006\u0010\fJ\b\u0010\u000F\u001A\u00020\u0002H\u0016J\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\u0019\u0010\u0011\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\tHÖ\u0001J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J%\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u001FH\u0001¢\u0006\u0002\b R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Content;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel;", "recommends", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Recommend;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRecommends", "()Ljava/util/List;", "toModel", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Content implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO.Content.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Content;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer homeRecommendCafeItemDTO$Content$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.INSTANCE = homeRecommendCafeItemDTO$Content$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content", homeRecommendCafeItemDTO$Content$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("recommends", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{Content.$childSerializers[0].getValue()};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final Content deserialize(j j0) {
                List list0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                kotlin.l[] arr_l = Content.$childSerializers;
                int v = 1;
                if(f0.decodeSequentially()) {
                    list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                }
                else {
                    int v1 = 0;
                    List list1 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                list1 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list1);
                                v1 = 1;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    list0 = list1;
                    v = v1;
                }
                f0.endStructure(r0);
                return new Content(v, list0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Content)object0));
            }

            public final void serialize(l l0, Content homeRecommendCafeItemDTO$Content0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendCafeItemDTO$Content0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.descriptor);
                Content.write$Self$app_prodRelease(homeRecommendCafeItemDTO$Content0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Content$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Content;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.INSTANCE;
            }
        }

        private static final kotlin.l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content.Companion Companion;
        private final List recommends;

        static {
            Content.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content.Companion(null);
            Content.$stable = 8;
            net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(3);
            Content.$childSerializers = new kotlin.l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
        }

        public Content(int v, List list0, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.recommends = list0;
        }

        public Content(List list0) {
            A.checkNotNullParameter(list0, "recommends");
            super();
            this.recommends = list0;
        }

        private static final b _childSerializers$_anonymous_() {
            return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.INSTANCE);
        }

        public final List component1() {
            return this.recommends;
        }

        public final Content copy(List list0) {
            A.checkNotNullParameter(list0, "recommends");
            return new Content(list0);
        }

        public static Content copy$default(Content homeRecommendCafeItemDTO$Content0, List list0, int v, Object object0) {
            if((v & 1) != 0) {
                list0 = homeRecommendCafeItemDTO$Content0.recommends;
            }
            return homeRecommendCafeItemDTO$Content0.copy(list0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Content ? A.areEqual(this.recommends, ((Content)object0).recommends) : false;
        }

        public final List getRecommends() {
            return this.recommends;
        }

        @Override
        public int hashCode() {
            return this.recommends.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public HomeRecommendCafeItemModel toModel() {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.recommends, 10));
            for(Object object0: this.recommends) {
                arrayList0.add(((Recommend)object0).toModel());
            }
            return new HomeRecommendCafeItemModel(arrayList0);
        }

        @Override
        public String toString() {
            return "Content(recommends=" + this.recommends + ")";
        }

        public static final void write$Self$app_prodRelease(Content homeRecommendCafeItemDTO$Content0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)Content.$childSerializers[0].getValue()), homeRecommendCafeItemDTO$Content0.recommends);
        }
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \'2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002&\'B\u001D\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tB5\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\b\u0010\u0013\u001A\u00020\u0002H\u0016J\u000F\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÆ\u0003J#\u0010\u0016\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u000BHÖ\u0001J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J%\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u00002\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0001¢\u0006\u0002\b%R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Recommend;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Recommend;", "cafes", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Cafe;", "category", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Category;", "<init>", "(Ljava/util/List;Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Category;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Category;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCafes", "()Ljava/util/List;", "getCategory", "()Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Category;", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Recommend implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO.Recommend.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Recommend;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer homeRecommendCafeItemDTO$Recommend$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.INSTANCE = homeRecommendCafeItemDTO$Recommend$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend", homeRecommendCafeItemDTO$Recommend$$serializer0, 2);
                pluginGeneratedSerialDescriptor0.addElement("cafes", false);
                pluginGeneratedSerialDescriptor0.addElement("category", false);
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{Recommend.$childSerializers[0].getValue(), net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final Recommend deserialize(j j0) {
                int v;
                Category homeRecommendCafeItemDTO$Category0;
                List list0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                kotlin.l[] arr_l = Recommend.$childSerializers;
                if(f0.decodeSequentially()) {
                    list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                    homeRecommendCafeItemDTO$Category0 = (Category)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.INSTANCE, null);
                    v = 3;
                }
                else {
                    int v1 = 0;
                    List list1 = null;
                    Category homeRecommendCafeItemDTO$Category1 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                list1 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list1);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                homeRecommendCafeItemDTO$Category1 = (Category)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.INSTANCE, homeRecommendCafeItemDTO$Category1);
                                v1 |= 2;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    list0 = list1;
                    homeRecommendCafeItemDTO$Category0 = homeRecommendCafeItemDTO$Category1;
                    v = v1;
                }
                f0.endStructure(r0);
                return new Recommend(v, list0, homeRecommendCafeItemDTO$Category0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Recommend)object0));
            }

            public final void serialize(l l0, Recommend homeRecommendCafeItemDTO$Recommend0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeRecommendCafeItemDTO$Recommend0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.descriptor);
                Recommend.write$Self$app_prodRelease(homeRecommendCafeItemDTO$Recommend0, h0, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Recommend$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendCafeItemDTO$Recommend;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.INSTANCE;
            }
        }

        private static final kotlin.l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend.Companion Companion;
        private final List cafes;
        private final Category category;

        static {
            Recommend.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend.Companion(null);
            Recommend.$stable = 8;
            net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(4);
            Recommend.$childSerializers = new kotlin.l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null};
        }

        public Recommend(int v, List list0, Category homeRecommendCafeItemDTO$Category0, D0 d00) {
            if(3 != (v & 3)) {
                t0.throwMissingFieldException(v, 3, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Recommend..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.cafes = list0;
            this.category = homeRecommendCafeItemDTO$Category0;
        }

        public Recommend(List list0, Category homeRecommendCafeItemDTO$Category0) {
            A.checkNotNullParameter(list0, "cafes");
            A.checkNotNullParameter(homeRecommendCafeItemDTO$Category0, "category");
            super();
            this.cafes = list0;
            this.category = homeRecommendCafeItemDTO$Category0;
        }

        private static final b _childSerializers$_anonymous_() {
            return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Cafe..serializer.INSTANCE);
        }

        public final List component1() {
            return this.cafes;
        }

        public final Category component2() {
            return this.category;
        }

        public final Recommend copy(List list0, Category homeRecommendCafeItemDTO$Category0) {
            A.checkNotNullParameter(list0, "cafes");
            A.checkNotNullParameter(homeRecommendCafeItemDTO$Category0, "category");
            return new Recommend(list0, homeRecommendCafeItemDTO$Category0);
        }

        public static Recommend copy$default(Recommend homeRecommendCafeItemDTO$Recommend0, List list0, Category homeRecommendCafeItemDTO$Category0, int v, Object object0) {
            if((v & 1) != 0) {
                list0 = homeRecommendCafeItemDTO$Recommend0.cafes;
            }
            if((v & 2) != 0) {
                homeRecommendCafeItemDTO$Category0 = homeRecommendCafeItemDTO$Recommend0.category;
            }
            return homeRecommendCafeItemDTO$Recommend0.copy(list0, homeRecommendCafeItemDTO$Category0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Recommend)) {
                return false;
            }
            return A.areEqual(this.cafes, ((Recommend)object0).cafes) ? A.areEqual(this.category, ((Recommend)object0).category) : false;
        }

        public final List getCafes() {
            return this.cafes;
        }

        public final Category getCategory() {
            return this.category;
        }

        @Override
        public int hashCode() {
            return this.category.hashCode() + this.cafes.hashCode() * 0x1F;
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Recommend toModel() {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.cafes, 10));
            for(Object object0: this.cafes) {
                arrayList0.add(((Cafe)object0).toModel());
            }
            return new net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Recommend(arrayList0, this.category.toModel());
        }

        @Override
        public String toString() {
            return "Recommend(cafes=" + this.cafes + ", category=" + this.category + ")";
        }

        public static final void write$Self$app_prodRelease(Recommend homeRecommendCafeItemDTO$Recommend0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)Recommend.$childSerializers[0].getValue()), homeRecommendCafeItemDTO$Recommend0.cafes);
            h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Category..serializer.INSTANCE, homeRecommendCafeItemDTO$Recommend0.category);
        }
    }

    public static final int $stable;
    public static final net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Companion Companion;
    private final Content content;

    static {
        HomeRecommendCafeItemDTO.Companion = new net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Companion(null);
        HomeRecommendCafeItemDTO.$stable = 8;
    }

    public HomeRecommendCafeItemDTO(int v, Content homeRecommendCafeItemDTO$Content0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.content = homeRecommendCafeItemDTO$Content0;
    }

    public HomeRecommendCafeItemDTO(Content homeRecommendCafeItemDTO$Content0) {
        A.checkNotNullParameter(homeRecommendCafeItemDTO$Content0, "content");
        super();
        this.content = homeRecommendCafeItemDTO$Content0;
    }

    public final Content component1() {
        return this.content;
    }

    public final HomeRecommendCafeItemDTO copy(Content homeRecommendCafeItemDTO$Content0) {
        A.checkNotNullParameter(homeRecommendCafeItemDTO$Content0, "content");
        return new HomeRecommendCafeItemDTO(homeRecommendCafeItemDTO$Content0);
    }

    public static HomeRecommendCafeItemDTO copy$default(HomeRecommendCafeItemDTO homeRecommendCafeItemDTO0, Content homeRecommendCafeItemDTO$Content0, int v, Object object0) {
        if((v & 1) != 0) {
            homeRecommendCafeItemDTO$Content0 = homeRecommendCafeItemDTO0.content;
        }
        return homeRecommendCafeItemDTO0.copy(homeRecommendCafeItemDTO$Content0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeRecommendCafeItemDTO ? A.areEqual(this.content, ((HomeRecommendCafeItemDTO)object0).content) : false;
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

    public HomeRecommendCafeItemModel toModel() {
        return this.content.toModel();
    }

    @Override
    public String toString() {
        return "HomeRecommendCafeItemDTO(content=" + this.content + ")";
    }

    public static final void write$Self$app_prodRelease(HomeRecommendCafeItemDTO homeRecommendCafeItemDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeRecommendCafeItemDTO.Content..serializer.INSTANCE, homeRecommendCafeItemDTO0.content);
    }
}

