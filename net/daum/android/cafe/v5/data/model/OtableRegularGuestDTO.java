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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtableRegularGuestModel;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.B/\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006\u00A2\u0006\u0004\b\n\u0010\u000BBG\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\n\u0010\u0010J\b\u0010\u0018\u001A\u00020\u0002H\u0016J\t\u0010\u0019\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001A\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\u001B\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0006H\u00C6\u0003J;\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\u0006H\u00C6\u0001J\u0013\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"H\u00D6\u0003J\t\u0010#\u001A\u00020\rH\u00D6\u0001J\t\u0010$\u001A\u00020\u0004H\u00D6\u0001J%\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020\u00002\u0006\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020+H\u0001\u00A2\u0006\u0002\b,R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0012R\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0014\u00A8\u0006/"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableRegularGuestDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableRegularGuestModel;", "imageUrl", "", "rank", "", "name", "totalPostCount", "totalCommentCount", "<init>", "(Ljava/lang/String;JLjava/lang/String;JJ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/String;JJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getImageUrl", "()Ljava/lang/String;", "getRank", "()J", "getName", "getTotalPostCount", "getTotalCommentCount", "toModel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableRegularGuestDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableRegularGuestDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableRegularGuestDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableRegularGuestDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableRegularGuestDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableRegularGuestDTO", otableRegularGuestDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("rank", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("totalPostCount", false);
            pluginGeneratedSerialDescriptor0.addElement("totalCommentCount", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, d0.INSTANCE, I0.INSTANCE, d0.INSTANCE, d0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableRegularGuestDTO deserialize(j j0) {
            int v5;
            long v4;
            long v3;
            String s3;
            long v2;
            String s2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                long v = f0.decodeLongElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                long v1 = f0.decodeLongElement(r0, 3);
                s2 = s;
                v2 = f0.decodeLongElement(r0, 4);
                s3 = s1;
                v3 = v;
                v4 = v1;
                v5 = 0x1F;
            }
            else {
                String s4 = null;
                long v6 = 0L;
                String s5 = null;
                int v7 = 0;
                long v8 = 0L;
                long v9 = 0L;
                boolean z = true;
                while(z) {
                    int v10 = f0.decodeElementIndex(r0);
                    switch(v10) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            s4 = f0.decodeStringElement(r0, 0);
                            v7 |= 1;
                            break;
                        }
                        case 1: {
                            v8 = f0.decodeLongElement(r0, 1);
                            v7 |= 2;
                            break;
                        }
                        case 2: {
                            s5 = f0.decodeStringElement(r0, 2);
                            v7 |= 4;
                            break;
                        }
                        case 3: {
                            v9 = f0.decodeLongElement(r0, 3);
                            v7 |= 8;
                            break;
                        }
                        case 4: {
                            v6 = f0.decodeLongElement(r0, 4);
                            v7 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v10);
                        }
                    }
                }
                s2 = s4;
                v2 = v6;
                s3 = s5;
                v3 = v8;
                v4 = v9;
                v5 = v7;
            }
            f0.endStructure(r0);
            return new OtableRegularGuestDTO(v5, s2, v3, s3, v4, v2, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableRegularGuestDTO)object0));
        }

        public final void serialize(l l0, OtableRegularGuestDTO otableRegularGuestDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableRegularGuestDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableRegularGuestDTO.write$Self$app_prodRelease(otableRegularGuestDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableRegularGuestDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableRegularGuestDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String imageUrl;
    private final String name;
    private final long rank;
    private final long totalCommentCount;
    private final long totalPostCount;

    static {
        OtableRegularGuestDTO.Companion = new Companion(null);
    }

    public OtableRegularGuestDTO(int v, String s, long v1, String s1, long v2, long v3, D0 d00) {
        if(0x1F != (v & 0x1F)) {
            t0.throwMissingFieldException(v, 0x1F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.imageUrl = s;
        this.rank = v1;
        this.name = s1;
        this.totalPostCount = v2;
        this.totalCommentCount = v3;
    }

    public OtableRegularGuestDTO(String s, long v, String s1, long v1, long v2) {
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(s1, "name");
        super();
        this.imageUrl = s;
        this.rank = v;
        this.name = s1;
        this.totalPostCount = v1;
        this.totalCommentCount = v2;
    }

    public final String component1() {
        return this.imageUrl;
    }

    public final long component2() {
        return this.rank;
    }

    public final String component3() {
        return this.name;
    }

    public final long component4() {
        return this.totalPostCount;
    }

    public final long component5() {
        return this.totalCommentCount;
    }

    public final OtableRegularGuestDTO copy(String s, long v, String s1, long v1, long v2) {
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(s1, "name");
        return new OtableRegularGuestDTO(s, v, s1, v1, v2);
    }

    public static OtableRegularGuestDTO copy$default(OtableRegularGuestDTO otableRegularGuestDTO0, String s, long v, String s1, long v1, long v2, int v3, Object object0) {
        String s2 = (v3 & 1) == 0 ? s : otableRegularGuestDTO0.imageUrl;
        long v4 = (v3 & 2) == 0 ? v : otableRegularGuestDTO0.rank;
        String s3 = (v3 & 4) == 0 ? s1 : otableRegularGuestDTO0.name;
        long v5 = (v3 & 8) == 0 ? v1 : otableRegularGuestDTO0.totalPostCount;
        return (v3 & 16) == 0 ? otableRegularGuestDTO0.copy(s2, v4, s3, v5, v2) : otableRegularGuestDTO0.copy(s2, v4, s3, v5, otableRegularGuestDTO0.totalCommentCount);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableRegularGuestDTO)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OtableRegularGuestDTO)object0).imageUrl)) {
            return false;
        }
        if(this.rank != ((OtableRegularGuestDTO)object0).rank) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableRegularGuestDTO)object0).name)) {
            return false;
        }
        return this.totalPostCount == ((OtableRegularGuestDTO)object0).totalPostCount ? this.totalCommentCount == ((OtableRegularGuestDTO)object0).totalCommentCount : false;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final long getRank() {
        return this.rank;
    }

    public final long getTotalCommentCount() {
        return this.totalCommentCount;
    }

    public final long getTotalPostCount() {
        return this.totalPostCount;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.totalCommentCount) + androidx.compose.ui.contentcapture.a.c(j0.e(androidx.compose.ui.contentcapture.a.c(this.imageUrl.hashCode() * 0x1F, 0x1F, this.rank), 0x1F, this.name), 0x1F, this.totalPostCount);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableRegularGuestModel toModel() {
        return new OtableRegularGuestModel(this.imageUrl, this.rank, this.name, this.totalPostCount, this.totalCommentCount);
    }

    @Override
    public String toString() {
        return "OtableRegularGuestDTO(imageUrl=" + this.imageUrl + ", rank=" + this.rank + ", name=" + this.name + ", totalPostCount=" + this.totalPostCount + ", totalCommentCount=" + this.totalCommentCount + ")";
    }

    public static final void write$Self$app_prodRelease(OtableRegularGuestDTO otableRegularGuestDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, otableRegularGuestDTO0.imageUrl);
        h0.encodeLongElement(r0, 1, otableRegularGuestDTO0.rank);
        h0.encodeStringElement(r0, 2, otableRegularGuestDTO0.name);
        h0.encodeLongElement(r0, 3, otableRegularGuestDTO0.totalPostCount);
        h0.encodeLongElement(r0, 4, otableRegularGuestDTO0.totalCommentCount);
    }
}

