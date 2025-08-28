package net.daum.android.cafe.v5.data.model.home;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.a;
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
import net.daum.android.cafe.v5.data.model.d;
import net.daum.android.cafe.v5.domain.model.home.HomeMyCafePopularArticleItemModel.ArticleModel;
import net.daum.android.cafe.v5.domain.model.home.HomeMyCafePopularArticleItemModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0006 !\"#$%B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "content", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContent", "()Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeMyCafePopularArticleItemModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "HomeMyCafePopularArticleContentDTO", "ArticleDTO", "ArticleAddFilesDTO", "ArticleAddFileDTO", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeMyCafePopularArticleItemDTO implements HomeItemDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeMyCafePopularArticleItemDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeMyCafePopularArticleItemDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO", homeMyCafePopularArticleItemDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeMyCafePopularArticleItemDTO deserialize(j j0) {
            HomeMyCafePopularArticleContentDTO homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0 = (HomeMyCafePopularArticleContentDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0 = (HomeMyCafePopularArticleContentDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.INSTANCE, homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0);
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
            return new HomeMyCafePopularArticleItemDTO(v, homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeMyCafePopularArticleItemDTO)object0));
        }

        public final void serialize(l l0, HomeMyCafePopularArticleItemDTO homeMyCafePopularArticleItemDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeMyCafePopularArticleItemDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeMyCafePopularArticleItemDTO.write$Self$app_prodRelease(homeMyCafePopularArticleItemDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001D2\u00020\u0001:\u0002\u001C\u001DB\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001J%\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u00002\u0006\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u001AH\u0001¢\u0006\u0002\b\u001BR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFileDTO;", "", "downurl", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDownurl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class ArticleAddFileDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFileDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer homeMyCafePopularArticleItemDTO$ArticleAddFileDTO$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.INSTANCE = homeMyCafePopularArticleItemDTO$ArticleAddFileDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO", homeMyCafePopularArticleItemDTO$ArticleAddFileDTO$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("downurl", false);
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{I0.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final ArticleAddFileDTO deserialize(j j0) {
                String s;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                int v = 1;
                if(f0.decodeSequentially()) {
                    s = f0.decodeStringElement(r0, 0);
                }
                else {
                    int v1 = 0;
                    s = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                s = f0.decodeStringElement(r0, 0);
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
                return new ArticleAddFileDTO(v, s, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((ArticleAddFileDTO)object0));
            }

            public final void serialize(l l0, ArticleAddFileDTO homeMyCafePopularArticleItemDTO$ArticleAddFileDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeMyCafePopularArticleItemDTO$ArticleAddFileDTO0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.descriptor);
                ArticleAddFileDTO.write$Self$app_prodRelease(homeMyCafePopularArticleItemDTO$ArticleAddFileDTO0, h0, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFileDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFileDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final Companion Companion;
        private final String downurl;

        static {
            ArticleAddFileDTO.Companion = new Companion(null);
        }

        public ArticleAddFileDTO(int v, String s, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.downurl = s;
        }

        public ArticleAddFileDTO(String s) {
            A.checkNotNullParameter(s, "downurl");
            super();
            this.downurl = s;
        }

        public final String component1() {
            return this.downurl;
        }

        public final ArticleAddFileDTO copy(String s) {
            A.checkNotNullParameter(s, "downurl");
            return new ArticleAddFileDTO(s);
        }

        public static ArticleAddFileDTO copy$default(ArticleAddFileDTO homeMyCafePopularArticleItemDTO$ArticleAddFileDTO0, String s, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeMyCafePopularArticleItemDTO$ArticleAddFileDTO0.downurl;
            }
            return homeMyCafePopularArticleItemDTO$ArticleAddFileDTO0.copy(s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ArticleAddFileDTO ? A.areEqual(this.downurl, ((ArticleAddFileDTO)object0).downurl) : false;
        }

        public final String getDownurl() {
            return this.downurl;
        }

        @Override
        public int hashCode() {
            return this.downurl.hashCode();
        }

        @Override
        public String toString() {
            return "ArticleAddFileDTO(downurl=" + this.downurl + ")";
        }

        public static final void write$Self$app_prodRelease(ArticleAddFileDTO homeMyCafePopularArticleItemDTO$ArticleAddFileDTO0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, homeMyCafePopularArticleItemDTO$ArticleAddFileDTO0.downurl);
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001F2\u00020\u0001:\u0002\u001E\u001FB\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u000E\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000BJ\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\bHÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J%\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0001¢\u0006\u0002\b\u001DR\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFilesDTO;", "", "addfile", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFileDTO;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAddfile", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class ArticleAddFilesDTO {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFilesDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.INSTANCE = homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO", homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("addfile", false);
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{ArticleAddFilesDTO.$childSerializers[0].getValue()};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final ArticleAddFilesDTO deserialize(j j0) {
                List list0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                kotlin.l[] arr_l = ArticleAddFilesDTO.$childSerializers;
                int v = 1;
                if(f0.decodeSequentially()) {
                    list0 = (List)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), null);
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
                                list1 = (List)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), list1);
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
                return new ArticleAddFilesDTO(v, list0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((ArticleAddFilesDTO)object0));
            }

            public final void serialize(l l0, ArticleAddFilesDTO homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.descriptor);
                ArticleAddFilesDTO.write$Self$app_prodRelease(homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0, h0, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFilesDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFilesDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.INSTANCE;
            }
        }

        private static final kotlin.l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO.Companion Companion;
        private final List addfile;

        static {
            ArticleAddFilesDTO.Companion = new net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO.Companion(null);
            ArticleAddFilesDTO.$stable = 8;
            d d0 = new d(27);
            ArticleAddFilesDTO.$childSerializers = new kotlin.l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, d0)};
        }

        public ArticleAddFilesDTO(int v, List list0, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.addfile = list0;
        }

        public ArticleAddFilesDTO(List list0) {
            A.checkNotNullParameter(list0, "addfile");
            super();
            this.addfile = list0;
        }

        private static final b _childSerializers$_anonymous_() {
            return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFileDTO..serializer.INSTANCE);
        }

        public static b a() {
            return ArticleAddFilesDTO._childSerializers$_anonymous_();
        }

        public final List component1() {
            return this.addfile;
        }

        public final ArticleAddFilesDTO copy(List list0) {
            A.checkNotNullParameter(list0, "addfile");
            return new ArticleAddFilesDTO(list0);
        }

        public static ArticleAddFilesDTO copy$default(ArticleAddFilesDTO homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0, List list0, int v, Object object0) {
            if((v & 1) != 0) {
                list0 = homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0.addfile;
            }
            return homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0.copy(list0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ArticleAddFilesDTO ? A.areEqual(this.addfile, ((ArticleAddFilesDTO)object0).addfile) : false;
        }

        public final List getAddfile() {
            return this.addfile;
        }

        @Override
        public int hashCode() {
            return this.addfile.hashCode();
        }

        @Override
        public String toString() {
            return "ArticleAddFilesDTO(addfile=" + this.addfile + ")";
        }

        public static final void write$Self$app_prodRelease(ArticleAddFilesDTO homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)ArticleAddFilesDTO.$childSerializers[0].getValue()), homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0.addfile);
        }
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000267B?\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\u0006\u0010\t\u001A\u00020\u0004\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u00A2\u0006\u0004\b\u000E\u0010\u000FB]\b\u0010\u0012\u0006\u0010\u0010\u001A\u00020\u000B\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\u0004\b\u000E\u0010\u0013J\b\u0010\u001F\u001A\u00020\u0002H\u0016J\t\u0010 \u001A\u00020\u0004H\u00C6\u0003J\t\u0010!\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0007H\u00C6\u0003J\t\u0010#\u001A\u00020\u0004H\u00C6\u0003J\t\u0010$\u001A\u00020\u0004H\u00C6\u0003J\t\u0010%\u001A\u00020\u000BH\u00C6\u0003J\t\u0010&\u001A\u00020\rH\u00C6\u0003JO\u0010\'\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\u00042\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\rH\u00C6\u0001J\u0013\u0010(\u001A\u00020)2\b\u0010*\u001A\u0004\u0018\u00010+H\u00D6\u0003J\t\u0010,\u001A\u00020\u000BH\u00D6\u0001J\t\u0010-\u001A\u00020\u0004H\u00D6\u0001J%\u0010.\u001A\u00020/2\u0006\u00100\u001A\u00020\u00002\u0006\u00101\u001A\u0002022\u0006\u00103\u001A\u000204H\u0001\u00A2\u0006\u0002\b5R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0015R\u0011\u0010\t\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0015R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001E\u00A8\u00068"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeMyCafePopularArticleItemModel$ArticleModel;", "grpid", "", "fldid", "dataid", "", "fldname", "name", "commentCount", "", "addfiles", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFilesDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFilesDTO;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFilesDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGrpid", "()Ljava/lang/String;", "getFldid", "getDataid", "()J", "getFldname", "getName", "getCommentCount", "()I", "getAddfiles", "()Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleAddFilesDTO;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class ArticleDTO implements net.daum.android.cafe.v5.data.base.a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO.ArticleDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer homeMyCafePopularArticleItemDTO$ArticleDTO$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.INSTANCE = homeMyCafePopularArticleItemDTO$ArticleDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO", homeMyCafePopularArticleItemDTO$ArticleDTO$$serializer0, 7);
                pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                pluginGeneratedSerialDescriptor0.addElement("fldid", false);
                pluginGeneratedSerialDescriptor0.addElement("dataid", false);
                pluginGeneratedSerialDescriptor0.addElement("fldname", false);
                pluginGeneratedSerialDescriptor0.addElement("name", false);
                pluginGeneratedSerialDescriptor0.addElement("commentCount", false);
                pluginGeneratedSerialDescriptor0.addElement("addfiles", false);
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{I0.INSTANCE, I0.INSTANCE, d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final ArticleDTO deserialize(j j0) {
                long v4;
                String s7;
                int v3;
                String s6;
                String s5;
                int v2;
                ArticleAddFilesDTO homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0;
                String s4;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    String s = f0.decodeStringElement(r0, 0);
                    String s1 = f0.decodeStringElement(r0, 1);
                    long v = f0.decodeLongElement(r0, 2);
                    String s2 = f0.decodeStringElement(r0, 3);
                    String s3 = f0.decodeStringElement(r0, 4);
                    int v1 = f0.decodeIntElement(r0, 5);
                    s4 = s;
                    homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0 = (ArticleAddFilesDTO)f0.decodeSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.INSTANCE, null);
                    v2 = v1;
                    s5 = s2;
                    s6 = s3;
                    v3 = 0x7F;
                    s7 = s1;
                    v4 = v;
                }
                else {
                    int v5 = 0;
                    String s8 = null;
                    String s9 = null;
                    ArticleAddFilesDTO homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO1 = null;
                    long v6 = 0L;
                    String s10 = null;
                    String s11 = null;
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
                                s10 = f0.decodeStringElement(r0, 0);
                                v7 |= 1;
                                break;
                            }
                            case 1: {
                                s11 = f0.decodeStringElement(r0, 1);
                                v7 |= 2;
                                break;
                            }
                            case 2: {
                                v6 = f0.decodeLongElement(r0, 2);
                                v7 |= 4;
                                break;
                            }
                            case 3: {
                                s8 = f0.decodeStringElement(r0, 3);
                                v7 |= 8;
                                break;
                            }
                            case 4: {
                                s9 = f0.decodeStringElement(r0, 4);
                                v7 |= 16;
                                break;
                            }
                            case 5: {
                                v5 = f0.decodeIntElement(r0, 5);
                                v7 |= 0x20;
                                break;
                            }
                            case 6: {
                                homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO1 = (ArticleAddFilesDTO)f0.decodeSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.INSTANCE, homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO1);
                                v7 |= 0x40;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v8);
                            }
                        }
                    }
                    v2 = v5;
                    v3 = v7;
                    s4 = s10;
                    s7 = s11;
                    s5 = s8;
                    s6 = s9;
                    homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0 = homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO1;
                    v4 = v6;
                }
                f0.endStructure(r0);
                return new ArticleDTO(v3, s4, s7, v4, s5, s6, v2, homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((ArticleDTO)object0));
            }

            public final void serialize(l l0, ArticleDTO homeMyCafePopularArticleItemDTO$ArticleDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeMyCafePopularArticleItemDTO$ArticleDTO0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.descriptor);
                ArticleDTO.write$Self$app_prodRelease(homeMyCafePopularArticleItemDTO$ArticleDTO0, h0, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO.Companion Companion;
        private final ArticleAddFilesDTO addfiles;
        private final int commentCount;
        private final long dataid;
        private final String fldid;
        private final String fldname;
        private final String grpid;
        private final String name;

        static {
            ArticleDTO.Companion = new net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO.Companion(null);
            ArticleDTO.$stable = 8;
        }

        public ArticleDTO(int v, String s, String s1, long v1, String s2, String s3, int v2, ArticleAddFilesDTO homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0, D0 d00) {
            if(0x7F != (v & 0x7F)) {
                t0.throwMissingFieldException(v, 0x7F, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.grpid = s;
            this.fldid = s1;
            this.dataid = v1;
            this.fldname = s2;
            this.name = s3;
            this.commentCount = v2;
            this.addfiles = homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0;
        }

        public ArticleDTO(String s, String s1, long v, String s2, String s3, int v1, ArticleAddFilesDTO homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "fldid");
            A.checkNotNullParameter(s2, "fldname");
            A.checkNotNullParameter(s3, "name");
            A.checkNotNullParameter(homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0, "addfiles");
            super();
            this.grpid = s;
            this.fldid = s1;
            this.dataid = v;
            this.fldname = s2;
            this.name = s3;
            this.commentCount = v1;
            this.addfiles = homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0;
        }

        public final String component1() {
            return this.grpid;
        }

        public final String component2() {
            return this.fldid;
        }

        public final long component3() {
            return this.dataid;
        }

        public final String component4() {
            return this.fldname;
        }

        public final String component5() {
            return this.name;
        }

        public final int component6() {
            return this.commentCount;
        }

        public final ArticleAddFilesDTO component7() {
            return this.addfiles;
        }

        public final ArticleDTO copy(String s, String s1, long v, String s2, String s3, int v1, ArticleAddFilesDTO homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "fldid");
            A.checkNotNullParameter(s2, "fldname");
            A.checkNotNullParameter(s3, "name");
            A.checkNotNullParameter(homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0, "addfiles");
            return new ArticleDTO(s, s1, v, s2, s3, v1, homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0);
        }

        public static ArticleDTO copy$default(ArticleDTO homeMyCafePopularArticleItemDTO$ArticleDTO0, String s, String s1, long v, String s2, String s3, int v1, ArticleAddFilesDTO homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0, int v2, Object object0) {
            String s4 = (v2 & 1) == 0 ? s : homeMyCafePopularArticleItemDTO$ArticleDTO0.grpid;
            String s5 = (v2 & 2) == 0 ? s1 : homeMyCafePopularArticleItemDTO$ArticleDTO0.fldid;
            long v3 = (v2 & 4) == 0 ? v : homeMyCafePopularArticleItemDTO$ArticleDTO0.dataid;
            String s6 = (v2 & 8) == 0 ? s2 : homeMyCafePopularArticleItemDTO$ArticleDTO0.fldname;
            String s7 = (v2 & 16) == 0 ? s3 : homeMyCafePopularArticleItemDTO$ArticleDTO0.name;
            int v4 = (v2 & 0x20) == 0 ? v1 : homeMyCafePopularArticleItemDTO$ArticleDTO0.commentCount;
            return (v2 & 0x40) == 0 ? homeMyCafePopularArticleItemDTO$ArticleDTO0.copy(s4, s5, v3, s6, s7, v4, homeMyCafePopularArticleItemDTO$ArticleAddFilesDTO0) : homeMyCafePopularArticleItemDTO$ArticleDTO0.copy(s4, s5, v3, s6, s7, v4, homeMyCafePopularArticleItemDTO$ArticleDTO0.addfiles);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof ArticleDTO)) {
                return false;
            }
            if(!A.areEqual(this.grpid, ((ArticleDTO)object0).grpid)) {
                return false;
            }
            if(!A.areEqual(this.fldid, ((ArticleDTO)object0).fldid)) {
                return false;
            }
            if(this.dataid != ((ArticleDTO)object0).dataid) {
                return false;
            }
            if(!A.areEqual(this.fldname, ((ArticleDTO)object0).fldname)) {
                return false;
            }
            if(!A.areEqual(this.name, ((ArticleDTO)object0).name)) {
                return false;
            }
            return this.commentCount == ((ArticleDTO)object0).commentCount ? A.areEqual(this.addfiles, ((ArticleDTO)object0).addfiles) : false;
        }

        public final ArticleAddFilesDTO getAddfiles() {
            return this.addfiles;
        }

        public final int getCommentCount() {
            return this.commentCount;
        }

        public final long getDataid() {
            return this.dataid;
        }

        public final String getFldid() {
            return this.fldid;
        }

        public final String getFldname() {
            return this.fldname;
        }

        public final String getGrpid() {
            return this.grpid;
        }

        public final String getName() {
            return this.name;
        }

        @Override
        public int hashCode() {
            return this.addfiles.hashCode() + j0.c(this.commentCount, j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.fldid), 0x1F, this.dataid), 0x1F, this.fldname), 0x1F, this.name), 0x1F);
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public ArticleModel toModel() {
            String s = this.grpid;
            String s1 = this.fldid;
            long v = this.dataid;
            String s2 = this.fldname;
            String s3 = this.name;
            int v1 = this.commentCount;
            Iterable iterable0 = this.addfiles.getAddfile();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(((ArticleAddFileDTO)object0).getDownurl());
            }
            return new ArticleModel(s, s1, v, s2, s3, v1, arrayList0);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("ArticleDTO(grpid=", this.grpid, ", fldid=", this.fldid, ", dataid=");
            stringBuilder0.append(this.dataid);
            stringBuilder0.append(", fldname=");
            stringBuilder0.append(this.fldname);
            stringBuilder0.append(", name=");
            stringBuilder0.append(this.name);
            stringBuilder0.append(", commentCount=");
            stringBuilder0.append(this.commentCount);
            stringBuilder0.append(", addfiles=");
            stringBuilder0.append(this.addfiles);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        public static final void write$Self$app_prodRelease(ArticleDTO homeMyCafePopularArticleItemDTO$ArticleDTO0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, homeMyCafePopularArticleItemDTO$ArticleDTO0.grpid);
            h0.encodeStringElement(r0, 1, homeMyCafePopularArticleItemDTO$ArticleDTO0.fldid);
            h0.encodeLongElement(r0, 2, homeMyCafePopularArticleItemDTO$ArticleDTO0.dataid);
            h0.encodeStringElement(r0, 3, homeMyCafePopularArticleItemDTO$ArticleDTO0.fldname);
            h0.encodeStringElement(r0, 4, homeMyCafePopularArticleItemDTO$ArticleDTO0.name);
            h0.encodeIntElement(r0, 5, homeMyCafePopularArticleItemDTO$ArticleDTO0.commentCount);
            h0.encodeSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO..serializer.INSTANCE, homeMyCafePopularArticleItemDTO$ArticleDTO0.addfiles);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$Companion;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemType;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.Companion extends HomeItemType {
        private net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.Companion() {
            super("MY_CAFE_POPULAR_ARTICLE", 1);
        }

        public net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.Companion(s s0) {
            this();
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002+,B-\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b\u00A2\u0006\u0004\b\n\u0010\u000BBI\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\u000E\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\n\u0010\u0010J\b\u0010\u0017\u001A\u00020\u0002H\u0016J\t\u0010\u0018\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u0019\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001A\u001A\u00020\u0004H\u00C6\u0003J\u000F\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\t0\bH\u00C6\u0003J7\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\bH\u00C6\u0001J\u0013\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u00D6\u0003J\t\u0010!\u001A\u00020\rH\u00D6\u0001J\t\u0010\"\u001A\u00020\u0004H\u00D6\u0001J%\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020\u00002\u0006\u0010&\u001A\u00020\'2\u0006\u0010(\u001A\u00020)H\u0001\u00A2\u0006\u0002\b*R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016\u00A8\u0006-"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeMyCafePopularArticleItemModel;", "grpid", "", "grpcode", "grpname", "articles", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$ArticleDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGrpid", "()Ljava/lang/String;", "getGrpcode", "getGrpname", "getArticles", "()Ljava/util/List;", "toModel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class HomeMyCafePopularArticleContentDTO implements net.daum.android.cafe.v5.data.base.a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.INSTANCE = homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO", homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO$$serializer0, 4);
                pluginGeneratedSerialDescriptor0.addElement("grpid", false);
                pluginGeneratedSerialDescriptor0.addElement("grpcode", false);
                pluginGeneratedSerialDescriptor0.addElement("grpname", false);
                pluginGeneratedSerialDescriptor0.addElement("articles", false);
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                kotlin.l[] arr_l = HomeMyCafePopularArticleContentDTO.$childSerializers;
                return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, arr_l[3].getValue()};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final HomeMyCafePopularArticleContentDTO deserialize(j j0) {
                String s6;
                int v;
                String s5;
                String s4;
                List list0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                kotlin.l[] arr_l = HomeMyCafePopularArticleContentDTO.$childSerializers;
                String s = null;
                if(f0.decodeSequentially()) {
                    String s1 = f0.decodeStringElement(r0, 0);
                    String s2 = f0.decodeStringElement(r0, 1);
                    String s3 = f0.decodeStringElement(r0, 2);
                    list0 = (List)f0.decodeSerializableElement(r0, 3, ((a)arr_l[3].getValue()), null);
                    s4 = s1;
                    s5 = s3;
                    v = 15;
                    s6 = s2;
                }
                else {
                    int v1 = 0;
                    String s7 = null;
                    String s8 = null;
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
                                s = f0.decodeStringElement(r0, 0);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                s7 = f0.decodeStringElement(r0, 1);
                                v1 |= 2;
                                break;
                            }
                            case 2: {
                                s8 = f0.decodeStringElement(r0, 2);
                                v1 |= 4;
                                break;
                            }
                            case 3: {
                                list1 = (List)f0.decodeSerializableElement(r0, 3, ((a)arr_l[3].getValue()), list1);
                                v1 |= 8;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    v = v1;
                    s4 = s;
                    s6 = s7;
                    s5 = s8;
                    list0 = list1;
                }
                f0.endStructure(r0);
                return new HomeMyCafePopularArticleContentDTO(v, s4, s6, s5, list0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((HomeMyCafePopularArticleContentDTO)object0));
            }

            public final void serialize(l l0, HomeMyCafePopularArticleContentDTO homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.descriptor);
                HomeMyCafePopularArticleContentDTO.write$Self$app_prodRelease(homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0, h0, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.INSTANCE;
            }
        }

        private static final kotlin.l[] $childSerializers;
        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO.Companion Companion;
        private final List articles;
        private final String grpcode;
        private final String grpid;
        private final String grpname;

        static {
            HomeMyCafePopularArticleContentDTO.Companion = new net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO.Companion(null);
            HomeMyCafePopularArticleContentDTO.$stable = 8;
            d d0 = new d(28);
            HomeMyCafePopularArticleContentDTO.$childSerializers = new kotlin.l[]{null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, d0)};
        }

        public HomeMyCafePopularArticleContentDTO(int v, String s, String s1, String s2, List list0, D0 d00) {
            if(15 != (v & 15)) {
                t0.throwMissingFieldException(v, 15, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.grpid = s;
            this.grpcode = s1;
            this.grpname = s2;
            this.articles = list0;
        }

        public HomeMyCafePopularArticleContentDTO(String s, String s1, String s2, List list0) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "grpcode");
            A.checkNotNullParameter(s2, "grpname");
            A.checkNotNullParameter(list0, "articles");
            super();
            this.grpid = s;
            this.grpcode = s1;
            this.grpname = s2;
            this.articles = list0;
        }

        private static final b _childSerializers$_anonymous_() {
            return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleDTO..serializer.INSTANCE);
        }

        public static b a() {
            return HomeMyCafePopularArticleContentDTO._childSerializers$_anonymous_();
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

        public final List component4() {
            return this.articles;
        }

        public final HomeMyCafePopularArticleContentDTO copy(String s, String s1, String s2, List list0) {
            A.checkNotNullParameter(s, "grpid");
            A.checkNotNullParameter(s1, "grpcode");
            A.checkNotNullParameter(s2, "grpname");
            A.checkNotNullParameter(list0, "articles");
            return new HomeMyCafePopularArticleContentDTO(s, s1, s2, list0);
        }

        public static HomeMyCafePopularArticleContentDTO copy$default(HomeMyCafePopularArticleContentDTO homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0, String s, String s1, String s2, List list0, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0.grpid;
            }
            if((v & 2) != 0) {
                s1 = homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0.grpcode;
            }
            if((v & 4) != 0) {
                s2 = homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0.grpname;
            }
            if((v & 8) != 0) {
                list0 = homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0.articles;
            }
            return homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0.copy(s, s1, s2, list0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof HomeMyCafePopularArticleContentDTO)) {
                return false;
            }
            if(!A.areEqual(this.grpid, ((HomeMyCafePopularArticleContentDTO)object0).grpid)) {
                return false;
            }
            if(!A.areEqual(this.grpcode, ((HomeMyCafePopularArticleContentDTO)object0).grpcode)) {
                return false;
            }
            return A.areEqual(this.grpname, ((HomeMyCafePopularArticleContentDTO)object0).grpname) ? A.areEqual(this.articles, ((HomeMyCafePopularArticleContentDTO)object0).articles) : false;
        }

        public final List getArticles() {
            return this.articles;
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

        @Override
        public int hashCode() {
            return this.articles.hashCode() + j0.e(j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.grpcode), 0x1F, this.grpname);
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public HomeMyCafePopularArticleItemModel toModel() {
            String s = this.grpid;
            String s1 = this.grpcode;
            String s2 = this.grpname;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.articles, 10));
            for(Object object0: this.articles) {
                arrayList0.add(((ArticleDTO)object0).toModel());
            }
            return new HomeMyCafePopularArticleItemModel(s, s1, s2, arrayList0);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("HomeMyCafePopularArticleContentDTO(grpid=", this.grpid, ", grpcode=", this.grpcode, ", grpname=");
            stringBuilder0.append(this.grpname);
            stringBuilder0.append(", articles=");
            stringBuilder0.append(this.articles);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        public static final void write$Self$app_prodRelease(HomeMyCafePopularArticleContentDTO homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0.grpid);
            h0.encodeStringElement(r0, 1, homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0.grpcode);
            h0.encodeStringElement(r0, 2, homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0.grpname);
            h0.encodeSerializableElement(r0, 3, ((kotlinx.serialization.h)HomeMyCafePopularArticleContentDTO.$childSerializers[3].getValue()), homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0.articles);
        }
    }

    public static final int $stable;
    public static final net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.Companion Companion;
    private final HomeMyCafePopularArticleContentDTO content;

    static {
        HomeMyCafePopularArticleItemDTO.Companion = new net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.Companion(null);
        HomeMyCafePopularArticleItemDTO.$stable = 8;
    }

    public HomeMyCafePopularArticleItemDTO(int v, HomeMyCafePopularArticleContentDTO homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.content = homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0;
    }

    public HomeMyCafePopularArticleItemDTO(HomeMyCafePopularArticleContentDTO homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0) {
        A.checkNotNullParameter(homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0, "content");
        super();
        this.content = homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0;
    }

    public final HomeMyCafePopularArticleContentDTO component1() {
        return this.content;
    }

    public final HomeMyCafePopularArticleItemDTO copy(HomeMyCafePopularArticleContentDTO homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0) {
        A.checkNotNullParameter(homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0, "content");
        return new HomeMyCafePopularArticleItemDTO(homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0);
    }

    public static HomeMyCafePopularArticleItemDTO copy$default(HomeMyCafePopularArticleItemDTO homeMyCafePopularArticleItemDTO0, HomeMyCafePopularArticleContentDTO homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0 = homeMyCafePopularArticleItemDTO0.content;
        }
        return homeMyCafePopularArticleItemDTO0.copy(homeMyCafePopularArticleItemDTO$HomeMyCafePopularArticleContentDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeMyCafePopularArticleItemDTO ? A.areEqual(this.content, ((HomeMyCafePopularArticleItemDTO)object0).content) : false;
    }

    public final HomeMyCafePopularArticleContentDTO getContent() {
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

    public HomeMyCafePopularArticleItemModel toModel() {
        return this.content.toModel();
    }

    @Override
    public String toString() {
        return "HomeMyCafePopularArticleItemDTO(content=" + this.content + ")";
    }

    public static final void write$Self$app_prodRelease(HomeMyCafePopularArticleItemDTO homeMyCafePopularArticleItemDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO..serializer.INSTANCE, homeMyCafePopularArticleItemDTO0.content);
    }
}

