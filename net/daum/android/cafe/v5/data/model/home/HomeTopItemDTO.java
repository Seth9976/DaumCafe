package net.daum.android.cafe.v5.data.model.home;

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

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0005 !\"#$B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001A\u00020\u000EH\u0016J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "content", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Content;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Content;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Content;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContent", "()Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Content;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Content;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "Content", "Image", "BackgroundColor", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeTopItemDTO implements HomeItemDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeTopItemDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeTopItemDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeTopItemDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO", homeTopItemDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeTopItemDTO deserialize(j j0) {
            Content homeTopItemDTO$Content0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                homeTopItemDTO$Content0 = (Content)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                homeTopItemDTO$Content0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            homeTopItemDTO$Content0 = (Content)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.INSTANCE, homeTopItemDTO$Content0);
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
            return new HomeTopItemDTO(v, homeTopItemDTO$Content0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeTopItemDTO)object0));
        }

        public final void serialize(l l0, HomeTopItemDTO homeTopItemDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeTopItemDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeTopItemDTO.write$Self$app_prodRelease(homeTopItemDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\"#B\u001F\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B¢\u0006\u0004\b\u0006\u0010\fJ\b\u0010\u0010\u001A\u00020\u0002H\u0016J\u000B\u0010\u0011\u001A\u0004\u0018\u00010\u0004HÆ\u0003J\u000B\u0010\u0012\u001A\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\u0013\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\tHÖ\u0001J\t\u0010\u0019\u001A\u00020\u0004HÖ\u0001J%\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u00002\u0006\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020 H\u0001¢\u0006\u0002\b!R\u0013\u0010\u0003\u001A\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000E¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$BackgroundColor;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$BackgroundColor;", "dark", "", "light", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDark", "()Ljava/lang/String;", "getLight", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class BackgroundColor implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeTopItemDTO.BackgroundColor.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$BackgroundColor;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer homeTopItemDTO$BackgroundColor$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.INSTANCE = homeTopItemDTO$BackgroundColor$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor", homeTopItemDTO$BackgroundColor$$serializer0, 2);
                pluginGeneratedSerialDescriptor0.addElement("dark", true);
                pluginGeneratedSerialDescriptor0.addElement("light", true);
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{I8.a.getNullable(I0.INSTANCE), I8.a.getNullable(I0.INSTANCE)};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final BackgroundColor deserialize(j j0) {
                int v;
                String s1;
                String s;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    s = (String)f0.decodeNullableSerializableElement(r0, 0, I0.INSTANCE, null);
                    s1 = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, null);
                    v = 3;
                }
                else {
                    int v1 = 0;
                    s1 = null;
                    String s2 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                s2 = (String)f0.decodeNullableSerializableElement(r0, 0, I0.INSTANCE, s2);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                s1 = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, s1);
                                v1 |= 2;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    v = v1;
                    s = s2;
                }
                f0.endStructure(r0);
                return new BackgroundColor(v, s, s1, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((BackgroundColor)object0));
            }

            public final void serialize(l l0, BackgroundColor homeTopItemDTO$BackgroundColor0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeTopItemDTO$BackgroundColor0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.descriptor);
                BackgroundColor.write$Self$app_prodRelease(homeTopItemDTO$BackgroundColor0, h0, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$BackgroundColor$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$BackgroundColor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final Companion Companion;
        private final String dark;
        private final String light;

        static {
            BackgroundColor.Companion = new Companion(null);
        }

        public BackgroundColor() {
            this(null, null, 3, null);
        }

        public BackgroundColor(int v, String s, String s1, D0 d00) {
            super();
            this.dark = (v & 1) == 0 ? null : s;
            if((v & 2) == 0) {
                this.light = null;
                return;
            }
            this.light = s1;
        }

        public BackgroundColor(String s, String s1) {
            super();
            this.dark = s;
            this.light = s1;
        }

        public BackgroundColor(String s, String s1, int v, s s2) {
            if((v & 1) != 0) {
                s = null;
            }
            if((v & 2) != 0) {
                s1 = null;
            }
            this(s, s1);
        }

        public final String component1() {
            return this.dark;
        }

        public final String component2() {
            return this.light;
        }

        public final BackgroundColor copy(String s, String s1) {
            return new BackgroundColor(s, s1);
        }

        public static BackgroundColor copy$default(BackgroundColor homeTopItemDTO$BackgroundColor0, String s, String s1, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeTopItemDTO$BackgroundColor0.dark;
            }
            if((v & 2) != 0) {
                s1 = homeTopItemDTO$BackgroundColor0.light;
            }
            return homeTopItemDTO$BackgroundColor0.copy(s, s1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof BackgroundColor)) {
                return false;
            }
            return A.areEqual(this.dark, ((BackgroundColor)object0).dark) ? A.areEqual(this.light, ((BackgroundColor)object0).light) : false;
        }

        public final String getDark() {
            return this.dark;
        }

        public final String getLight() {
            return this.light;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.dark == null ? 0 : this.dark.hashCode();
            String s = this.light;
            if(s != null) {
                v = s.hashCode();
            }
            return v1 * 0x1F + v;
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.BackgroundColor toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.BackgroundColor(this.dark, this.light);
        }

        @Override
        public String toString() {
            return "BackgroundColor(dark=" + this.dark + ", light=" + this.light + ")";
        }

        public static final void write$Self$app_prodRelease(BackgroundColor homeTopItemDTO$BackgroundColor0, h h0, r r0) {
            if(h0.shouldEncodeElementDefault(r0, 0) || homeTopItemDTO$BackgroundColor0.dark != null) {
                h0.encodeNullableSerializableElement(r0, 0, I0.INSTANCE, homeTopItemDTO$BackgroundColor0.dark);
            }
            if(h0.shouldEncodeElementDefault(r0, 1) || homeTopItemDTO$BackgroundColor0.light != null) {
                h0.encodeNullableSerializableElement(r0, 1, I0.INSTANCE, homeTopItemDTO$BackgroundColor0.light);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Companion;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemType;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Companion extends HomeItemType {
        private net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Companion() {
            super("TOP", 1);
        }

        public net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Companion(s s0) {
            this();
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002!\"B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B%\b\u0010\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000BJ\b\u0010\u000E\u001A\u00020\u000FH\u0016J\t\u0010\u0010\u001A\u00020\u0004HÆ\u0003J\u0013\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\bHÖ\u0001J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J%\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u001FH\u0001¢\u0006\u0002\b R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Content;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel;", "image", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Image;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Image;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Image;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getImage", "()Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Image;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Content;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Content implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeTopItemDTO.Content.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Content;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer homeTopItemDTO$Content$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.INSTANCE = homeTopItemDTO$Content$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content", homeTopItemDTO$Content$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("image", false);
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final Content deserialize(j j0) {
                Image homeTopItemDTO$Image0;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                int v = 1;
                if(f0.decodeSequentially()) {
                    homeTopItemDTO$Image0 = (Image)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.INSTANCE, null);
                }
                else {
                    int v1 = 0;
                    homeTopItemDTO$Image0 = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                homeTopItemDTO$Image0 = (Image)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.INSTANCE, homeTopItemDTO$Image0);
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
                return new Content(v, homeTopItemDTO$Image0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Content)object0));
            }

            public final void serialize(l l0, Content homeTopItemDTO$Content0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeTopItemDTO$Content0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.descriptor);
                Content.write$Self$app_prodRelease(homeTopItemDTO$Content0, h0, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Content$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Content;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content.Companion Companion;
        private final Image image;

        static {
            Content.Companion = new net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content.Companion(null);
        }

        public Content(int v, Image homeTopItemDTO$Image0, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.image = homeTopItemDTO$Image0;
        }

        public Content(Image homeTopItemDTO$Image0) {
            A.checkNotNullParameter(homeTopItemDTO$Image0, "image");
            super();
            this.image = homeTopItemDTO$Image0;
        }

        public final Image component1() {
            return this.image;
        }

        public final Content copy(Image homeTopItemDTO$Image0) {
            A.checkNotNullParameter(homeTopItemDTO$Image0, "image");
            return new Content(homeTopItemDTO$Image0);
        }

        public static Content copy$default(Content homeTopItemDTO$Content0, Image homeTopItemDTO$Image0, int v, Object object0) {
            if((v & 1) != 0) {
                homeTopItemDTO$Image0 = homeTopItemDTO$Content0.image;
            }
            return homeTopItemDTO$Content0.copy(homeTopItemDTO$Image0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Content ? A.areEqual(this.image, ((Content)object0).image) : false;
        }

        public final Image getImage() {
            return this.image;
        }

        @Override
        public int hashCode() {
            return this.image.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.Content toModel() {
            return new net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.Content(this.image.toModel());
        }

        @Override
        public String toString() {
            return "Content(image=" + this.image + ")";
        }

        public static final void write$Self$app_prodRelease(Content homeTopItemDTO$Content0, h h0, r r0) {
            h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.INSTANCE, homeTopItemDTO$Content0.image);
        }
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000201B;\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\u0004\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u000B\u0010\fBW\b\u0010\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\u000B\u0010\u0011J\b\u0010\u001A\u001A\u00020\u0002H\u0016J\t\u0010\u001B\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\bH\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0004H\u00C6\u0003J\u000B\u0010 \u001A\u0004\u0018\u00010\u0004H\u00C6\u0003JG\u0010!\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\u00042\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0004H\u00C6\u0001J\u0013\u0010\"\u001A\u00020#2\b\u0010$\u001A\u0004\u0018\u00010%H\u00D6\u0003J\t\u0010&\u001A\u00020\u000EH\u00D6\u0001J\t\u0010\'\u001A\u00020\u0004H\u00D6\u0001J%\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020\u00002\u0006\u0010+\u001A\u00020,2\u0006\u0010-\u001A\u00020.H\u0001\u00A2\u0006\u0002\b/R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0013R\u0013\u0010\n\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0013\u00A8\u00062"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Image;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTopItemModel$Image;", "fileType", "", "fileUrl", "mode", "bgColor", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$BackgroundColor;", "text", "bgAnimationUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$BackgroundColor;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$BackgroundColor;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFileType", "()Ljava/lang/String;", "getFileUrl", "getMode", "getBgColor", "()Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$BackgroundColor;", "getText", "getBgAnimationUrl", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Image implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeTopItemDTO.Image.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Image;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer homeTopItemDTO$Image$$serializer0 = new net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer();
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.INSTANCE = homeTopItemDTO$Image$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image", homeTopItemDTO$Image$$serializer0, 6);
                pluginGeneratedSerialDescriptor0.addElement("fileType", false);
                pluginGeneratedSerialDescriptor0.addElement("fileUrl", false);
                pluginGeneratedSerialDescriptor0.addElement("mode", false);
                pluginGeneratedSerialDescriptor0.addElement("bgColor", false);
                pluginGeneratedSerialDescriptor0.addElement("text", false);
                pluginGeneratedSerialDescriptor0.addElement("bgAnimationUrl", true);
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                b b0 = I8.a.getNullable(I0.INSTANCE);
                return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.INSTANCE, I0.INSTANCE, b0};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final Image deserialize(j j0) {
                int v;
                String s9;
                String s8;
                String s7;
                BackgroundColor homeTopItemDTO$BackgroundColor1;
                String s6;
                String s5;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                String s = null;
                if(f0.decodeSequentially()) {
                    String s1 = f0.decodeStringElement(r0, 0);
                    String s2 = f0.decodeStringElement(r0, 1);
                    String s3 = f0.decodeStringElement(r0, 2);
                    BackgroundColor homeTopItemDTO$BackgroundColor0 = (BackgroundColor)f0.decodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.INSTANCE, null);
                    String s4 = f0.decodeStringElement(r0, 4);
                    s5 = s1;
                    s6 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, null);
                    homeTopItemDTO$BackgroundColor1 = homeTopItemDTO$BackgroundColor0;
                    s7 = s4;
                    s8 = s3;
                    s9 = s2;
                    v = 0x3F;
                }
                else {
                    int v1 = 0;
                    String s10 = null;
                    String s11 = null;
                    BackgroundColor homeTopItemDTO$BackgroundColor2 = null;
                    String s12 = null;
                    String s13 = null;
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
                                s10 = f0.decodeStringElement(r0, 1);
                                v1 |= 2;
                                break;
                            }
                            case 2: {
                                s11 = f0.decodeStringElement(r0, 2);
                                v1 |= 4;
                                break;
                            }
                            case 3: {
                                homeTopItemDTO$BackgroundColor2 = (BackgroundColor)f0.decodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.INSTANCE, homeTopItemDTO$BackgroundColor2);
                                v1 |= 8;
                                break;
                            }
                            case 4: {
                                s12 = f0.decodeStringElement(r0, 4);
                                v1 |= 16;
                                break;
                            }
                            case 5: {
                                s13 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, s13);
                                v1 |= 0x20;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    v = v1;
                    s5 = s;
                    s9 = s10;
                    s8 = s11;
                    homeTopItemDTO$BackgroundColor1 = homeTopItemDTO$BackgroundColor2;
                    s7 = s12;
                    s6 = s13;
                }
                f0.endStructure(r0);
                return new Image(v, s5, s9, s8, homeTopItemDTO$BackgroundColor1, s7, s6, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Image)object0));
            }

            public final void serialize(l l0, Image homeTopItemDTO$Image0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(homeTopItemDTO$Image0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.descriptor);
                Image.write$Self$app_prodRelease(homeTopItemDTO$Image0, h0, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Image$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTopItemDTO$Image;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image.Companion {
            private net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image.Companion Companion;
        private final String bgAnimationUrl;
        private final BackgroundColor bgColor;
        private final String fileType;
        private final String fileUrl;
        private final String mode;
        private final String text;

        static {
            Image.Companion = new net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image.Companion(null);
        }

        public Image(int v, String s, String s1, String s2, BackgroundColor homeTopItemDTO$BackgroundColor0, String s3, String s4, D0 d00) {
            if(0x1F != (v & 0x1F)) {
                t0.throwMissingFieldException(v, 0x1F, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Image..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.fileType = s;
            this.fileUrl = s1;
            this.mode = s2;
            this.bgColor = homeTopItemDTO$BackgroundColor0;
            this.text = s3;
            if((v & 0x20) == 0) {
                this.bgAnimationUrl = null;
                return;
            }
            this.bgAnimationUrl = s4;
        }

        public Image(String s, String s1, String s2, BackgroundColor homeTopItemDTO$BackgroundColor0, String s3, String s4) {
            A.checkNotNullParameter(s, "fileType");
            A.checkNotNullParameter(s1, "fileUrl");
            A.checkNotNullParameter(s2, "mode");
            A.checkNotNullParameter(homeTopItemDTO$BackgroundColor0, "bgColor");
            A.checkNotNullParameter(s3, "text");
            super();
            this.fileType = s;
            this.fileUrl = s1;
            this.mode = s2;
            this.bgColor = homeTopItemDTO$BackgroundColor0;
            this.text = s3;
            this.bgAnimationUrl = s4;
        }

        public Image(String s, String s1, String s2, BackgroundColor homeTopItemDTO$BackgroundColor0, String s3, String s4, int v, s s5) {
            if((v & 0x20) != 0) {
                s4 = null;
            }
            this(s, s1, s2, homeTopItemDTO$BackgroundColor0, s3, s4);
        }

        public final String component1() {
            return this.fileType;
        }

        public final String component2() {
            return this.fileUrl;
        }

        public final String component3() {
            return this.mode;
        }

        public final BackgroundColor component4() {
            return this.bgColor;
        }

        public final String component5() {
            return this.text;
        }

        public final String component6() {
            return this.bgAnimationUrl;
        }

        public final Image copy(String s, String s1, String s2, BackgroundColor homeTopItemDTO$BackgroundColor0, String s3, String s4) {
            A.checkNotNullParameter(s, "fileType");
            A.checkNotNullParameter(s1, "fileUrl");
            A.checkNotNullParameter(s2, "mode");
            A.checkNotNullParameter(homeTopItemDTO$BackgroundColor0, "bgColor");
            A.checkNotNullParameter(s3, "text");
            return new Image(s, s1, s2, homeTopItemDTO$BackgroundColor0, s3, s4);
        }

        public static Image copy$default(Image homeTopItemDTO$Image0, String s, String s1, String s2, BackgroundColor homeTopItemDTO$BackgroundColor0, String s3, String s4, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeTopItemDTO$Image0.fileType;
            }
            if((v & 2) != 0) {
                s1 = homeTopItemDTO$Image0.fileUrl;
            }
            if((v & 4) != 0) {
                s2 = homeTopItemDTO$Image0.mode;
            }
            if((v & 8) != 0) {
                homeTopItemDTO$BackgroundColor0 = homeTopItemDTO$Image0.bgColor;
            }
            if((v & 16) != 0) {
                s3 = homeTopItemDTO$Image0.text;
            }
            if((v & 0x20) != 0) {
                s4 = homeTopItemDTO$Image0.bgAnimationUrl;
            }
            return homeTopItemDTO$Image0.copy(s, s1, s2, homeTopItemDTO$BackgroundColor0, s3, s4);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Image)) {
                return false;
            }
            if(!A.areEqual(this.fileType, ((Image)object0).fileType)) {
                return false;
            }
            if(!A.areEqual(this.fileUrl, ((Image)object0).fileUrl)) {
                return false;
            }
            if(!A.areEqual(this.mode, ((Image)object0).mode)) {
                return false;
            }
            if(!A.areEqual(this.bgColor, ((Image)object0).bgColor)) {
                return false;
            }
            return A.areEqual(this.text, ((Image)object0).text) ? A.areEqual(this.bgAnimationUrl, ((Image)object0).bgAnimationUrl) : false;
        }

        public final String getBgAnimationUrl() {
            return this.bgAnimationUrl;
        }

        public final BackgroundColor getBgColor() {
            return this.bgColor;
        }

        public final String getFileType() {
            return this.fileType;
        }

        public final String getFileUrl() {
            return this.fileUrl;
        }

        public final String getMode() {
            return this.mode;
        }

        public final String getText() {
            return this.text;
        }

        @Override
        public int hashCode() {
            int v = j0.e((this.bgColor.hashCode() + j0.e(j0.e(this.fileType.hashCode() * 0x1F, 0x1F, this.fileUrl), 0x1F, this.mode)) * 0x1F, 0x1F, this.text);
            return this.bgAnimationUrl == null ? v : v + this.bgAnimationUrl.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.Image toModel() {
            net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.BackgroundColor homeTopItemModel$BackgroundColor0 = this.bgColor.toModel();
            return new net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.Image(this.fileType, this.fileUrl, this.mode, homeTopItemModel$BackgroundColor0, this.text, this.bgAnimationUrl);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("Image(fileType=", this.fileType, ", fileUrl=", this.fileUrl, ", mode=");
            stringBuilder0.append(this.mode);
            stringBuilder0.append(", bgColor=");
            stringBuilder0.append(this.bgColor);
            stringBuilder0.append(", text=");
            return androidx.compose.ui.contentcapture.a.t(stringBuilder0, this.text, ", bgAnimationUrl=", this.bgAnimationUrl, ")");
        }

        public static final void write$Self$app_prodRelease(Image homeTopItemDTO$Image0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, homeTopItemDTO$Image0.fileType);
            h0.encodeStringElement(r0, 1, homeTopItemDTO$Image0.fileUrl);
            h0.encodeStringElement(r0, 2, homeTopItemDTO$Image0.mode);
            h0.encodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.BackgroundColor..serializer.INSTANCE, homeTopItemDTO$Image0.bgColor);
            h0.encodeStringElement(r0, 4, homeTopItemDTO$Image0.text);
            if(h0.shouldEncodeElementDefault(r0, 5) || homeTopItemDTO$Image0.bgAnimationUrl != null) {
                h0.encodeNullableSerializableElement(r0, 5, I0.INSTANCE, homeTopItemDTO$Image0.bgAnimationUrl);
            }
        }
    }

    public static final int $stable;
    public static final net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Companion Companion;
    private final Content content;

    static {
        HomeTopItemDTO.Companion = new net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Companion(null);
    }

    public HomeTopItemDTO(int v, Content homeTopItemDTO$Content0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.content = homeTopItemDTO$Content0;
    }

    public HomeTopItemDTO(Content homeTopItemDTO$Content0) {
        A.checkNotNullParameter(homeTopItemDTO$Content0, "content");
        super();
        this.content = homeTopItemDTO$Content0;
    }

    public final Content component1() {
        return this.content;
    }

    public final HomeTopItemDTO copy(Content homeTopItemDTO$Content0) {
        A.checkNotNullParameter(homeTopItemDTO$Content0, "content");
        return new HomeTopItemDTO(homeTopItemDTO$Content0);
    }

    public static HomeTopItemDTO copy$default(HomeTopItemDTO homeTopItemDTO0, Content homeTopItemDTO$Content0, int v, Object object0) {
        if((v & 1) != 0) {
            homeTopItemDTO$Content0 = homeTopItemDTO0.content;
        }
        return homeTopItemDTO0.copy(homeTopItemDTO$Content0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeTopItemDTO ? A.areEqual(this.content, ((HomeTopItemDTO)object0).content) : false;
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

    public net.daum.android.cafe.v5.domain.model.home.HomeTopItemModel.Content toModel() {
        return this.content.toModel();
    }

    @Override
    public String toString() {
        return "HomeTopItemDTO(content=" + this.content + ")";
    }

    public static final void write$Self$app_prodRelease(HomeTopItemDTO homeTopItemDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeTopItemDTO.Content..serializer.INSTANCE, homeTopItemDTO0.content);
    }
}

