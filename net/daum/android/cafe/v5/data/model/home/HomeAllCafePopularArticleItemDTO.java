package net.daum.android.cafe.v5.data.model.home;

import J8.h;
import J8.j;
import J8.l;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeAllCafePopularArticleItemModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "content", "Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemContentDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemContentDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemContentDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContent", "()Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemContentDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeAllCafePopularArticleItemModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeAllCafePopularArticleItemDTO implements HomeItemDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeAllCafePopularArticleItemDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeAllCafePopularArticleItemDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleItemDTO", homeAllCafePopularArticleItemDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleItemContentDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeAllCafePopularArticleItemDTO deserialize(j j0) {
            HomeAllCafePopularArticleItemContentDTO homeAllCafePopularArticleItemContentDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                homeAllCafePopularArticleItemContentDTO0 = (HomeAllCafePopularArticleItemContentDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleItemContentDTO..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                homeAllCafePopularArticleItemContentDTO0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            homeAllCafePopularArticleItemContentDTO0 = (HomeAllCafePopularArticleItemContentDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleItemContentDTO..serializer.INSTANCE, homeAllCafePopularArticleItemContentDTO0);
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
            return new HomeAllCafePopularArticleItemDTO(v, homeAllCafePopularArticleItemContentDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeAllCafePopularArticleItemDTO)object0));
        }

        public final void serialize(l l0, HomeAllCafePopularArticleItemDTO homeAllCafePopularArticleItemDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeAllCafePopularArticleItemDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeAllCafePopularArticleItemDTO.write$Self$app_prodRelease(homeAllCafePopularArticleItemDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemDTO$Companion;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemType;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion extends HomeItemType {
        private Companion() {
            super("ALL_CAFE_POPULAR_ARTICLE", 1);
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
    private final HomeAllCafePopularArticleItemContentDTO content;

    static {
        HomeAllCafePopularArticleItemDTO.Companion = new Companion(null);
        HomeAllCafePopularArticleItemDTO.$stable = 8;
    }

    public HomeAllCafePopularArticleItemDTO(int v, HomeAllCafePopularArticleItemContentDTO homeAllCafePopularArticleItemContentDTO0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.content = homeAllCafePopularArticleItemContentDTO0;
    }

    public HomeAllCafePopularArticleItemDTO(HomeAllCafePopularArticleItemContentDTO homeAllCafePopularArticleItemContentDTO0) {
        A.checkNotNullParameter(homeAllCafePopularArticleItemContentDTO0, "content");
        super();
        this.content = homeAllCafePopularArticleItemContentDTO0;
    }

    public final HomeAllCafePopularArticleItemContentDTO component1() {
        return this.content;
    }

    public final HomeAllCafePopularArticleItemDTO copy(HomeAllCafePopularArticleItemContentDTO homeAllCafePopularArticleItemContentDTO0) {
        A.checkNotNullParameter(homeAllCafePopularArticleItemContentDTO0, "content");
        return new HomeAllCafePopularArticleItemDTO(homeAllCafePopularArticleItemContentDTO0);
    }

    public static HomeAllCafePopularArticleItemDTO copy$default(HomeAllCafePopularArticleItemDTO homeAllCafePopularArticleItemDTO0, HomeAllCafePopularArticleItemContentDTO homeAllCafePopularArticleItemContentDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            homeAllCafePopularArticleItemContentDTO0 = homeAllCafePopularArticleItemDTO0.content;
        }
        return homeAllCafePopularArticleItemDTO0.copy(homeAllCafePopularArticleItemContentDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeAllCafePopularArticleItemDTO ? A.areEqual(this.content, ((HomeAllCafePopularArticleItemDTO)object0).content) : false;
    }

    public final HomeAllCafePopularArticleItemContentDTO getContent() {
        return this.content;
    }

    @Override
    public int hashCode() {
        return this.content.hashCode();
    }

    @Override  // net.daum.android.cafe.v5.data.model.home.HomeItemDTO
    public a toModel() {
        return this.toModel();
    }

    public HomeAllCafePopularArticleItemModel toModel() {
        return this.content.toModel();
    }

    @Override
    public String toString() {
        return "HomeAllCafePopularArticleItemDTO(content=" + this.content + ")";
    }

    public static final void write$Self$app_prodRelease(HomeAllCafePopularArticleItemDTO homeAllCafePopularArticleItemDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleItemContentDTO..serializer.INSTANCE, homeAllCafePopularArticleItemDTO0.content);
    }
}

