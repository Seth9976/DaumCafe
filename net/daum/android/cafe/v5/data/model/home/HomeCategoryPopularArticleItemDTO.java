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
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryPopularArticleItemModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "content", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleContentDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleContentDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleContentDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContent", "()Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleContentDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryPopularArticleItemModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeCategoryPopularArticleItemDTO implements HomeItemDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleItemDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleItemDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeCategoryPopularArticleItemDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeCategoryPopularArticleItemDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeCategoryPopularArticleItemDTO", homeCategoryPopularArticleItemDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.home.HomeCategoryPopularArticleContentDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeCategoryPopularArticleItemDTO deserialize(j j0) {
            HomeCategoryPopularArticleContentDTO homeCategoryPopularArticleContentDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                homeCategoryPopularArticleContentDTO0 = (HomeCategoryPopularArticleContentDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeCategoryPopularArticleContentDTO..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                homeCategoryPopularArticleContentDTO0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            homeCategoryPopularArticleContentDTO0 = (HomeCategoryPopularArticleContentDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeCategoryPopularArticleContentDTO..serializer.INSTANCE, homeCategoryPopularArticleContentDTO0);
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
            return new HomeCategoryPopularArticleItemDTO(v, homeCategoryPopularArticleContentDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeCategoryPopularArticleItemDTO)object0));
        }

        public final void serialize(l l0, HomeCategoryPopularArticleItemDTO homeCategoryPopularArticleItemDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeCategoryPopularArticleItemDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeCategoryPopularArticleItemDTO.write$Self$app_prodRelease(homeCategoryPopularArticleItemDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleItemDTO$Companion;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemType;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion extends HomeItemType {
        private Companion() {
            super("CATEGORY_POPULAR_ARTICLE", 1);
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
    private final HomeCategoryPopularArticleContentDTO content;

    static {
        HomeCategoryPopularArticleItemDTO.Companion = new Companion(null);
        HomeCategoryPopularArticleItemDTO.$stable = 8;
    }

    public HomeCategoryPopularArticleItemDTO(int v, HomeCategoryPopularArticleContentDTO homeCategoryPopularArticleContentDTO0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.content = homeCategoryPopularArticleContentDTO0;
    }

    public HomeCategoryPopularArticleItemDTO(HomeCategoryPopularArticleContentDTO homeCategoryPopularArticleContentDTO0) {
        A.checkNotNullParameter(homeCategoryPopularArticleContentDTO0, "content");
        super();
        this.content = homeCategoryPopularArticleContentDTO0;
    }

    public final HomeCategoryPopularArticleContentDTO component1() {
        return this.content;
    }

    public final HomeCategoryPopularArticleItemDTO copy(HomeCategoryPopularArticleContentDTO homeCategoryPopularArticleContentDTO0) {
        A.checkNotNullParameter(homeCategoryPopularArticleContentDTO0, "content");
        return new HomeCategoryPopularArticleItemDTO(homeCategoryPopularArticleContentDTO0);
    }

    public static HomeCategoryPopularArticleItemDTO copy$default(HomeCategoryPopularArticleItemDTO homeCategoryPopularArticleItemDTO0, HomeCategoryPopularArticleContentDTO homeCategoryPopularArticleContentDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            homeCategoryPopularArticleContentDTO0 = homeCategoryPopularArticleItemDTO0.content;
        }
        return homeCategoryPopularArticleItemDTO0.copy(homeCategoryPopularArticleContentDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeCategoryPopularArticleItemDTO ? A.areEqual(this.content, ((HomeCategoryPopularArticleItemDTO)object0).content) : false;
    }

    public final HomeCategoryPopularArticleContentDTO getContent() {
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

    public HomeCategoryPopularArticleItemModel toModel() {
        return this.content.toModel();
    }

    @Override
    public String toString() {
        return "HomeCategoryPopularArticleItemDTO(content=" + this.content + ")";
    }

    public static final void write$Self$app_prodRelease(HomeCategoryPopularArticleItemDTO homeCategoryPopularArticleItemDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeCategoryPopularArticleContentDTO..serializer.INSTANCE, homeCategoryPopularArticleItemDTO0.content);
    }
}

