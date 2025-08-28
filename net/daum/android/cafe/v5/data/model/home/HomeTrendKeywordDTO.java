package net.daum.android.cafe.v5.data.model.home;

import B.e;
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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeTrendKeywordModel;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \'2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002&\'B!\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nB5\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\b\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000EJ\b\u0010\u0014\u001A\u00020\u0002H\u0016J\t\u0010\u0015\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001A\u00020\bHÆ\u0003J\'\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u00062\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\bHÖ\u0001J\t\u0010\u001D\u001A\u00020\u0004HÖ\u0001J%\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u00002\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordModel;", "term", "", "isNew", "", "rankChange", "", "<init>", "(Ljava/lang/String;ZI)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTerm", "()Ljava/lang/String;", "()Z", "getRankChange", "()I", "toModel", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeTrendKeywordDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeTrendKeywordDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeTrendKeywordDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeTrendKeywordDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeTrendKeywordDTO", homeTrendKeywordDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("term", false);
            pluginGeneratedSerialDescriptor0.addElement("isNew", false);
            pluginGeneratedSerialDescriptor0.addElement("rankChange", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, i.INSTANCE, S.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeTrendKeywordDTO deserialize(j j0) {
            int v1;
            boolean z1;
            int v;
            String s1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                boolean z = f0.decodeBooleanElement(r0, 1);
                s1 = s;
                v = f0.decodeIntElement(r0, 2);
                z1 = z;
                v1 = 7;
            }
            else {
                String s2 = null;
                int v2 = 0;
                boolean z2 = false;
                int v3 = 0;
                boolean z3 = true;
                while(z3) {
                    int v4 = f0.decodeElementIndex(r0);
                    switch(v4) {
                        case -1: {
                            z3 = false;
                            break;
                        }
                        case 0: {
                            s2 = f0.decodeStringElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            z2 = f0.decodeBooleanElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            v2 = f0.decodeIntElement(r0, 2);
                            v3 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v4);
                        }
                    }
                }
                s1 = s2;
                v = v2;
                z1 = z2;
                v1 = v3;
            }
            f0.endStructure(r0);
            return new HomeTrendKeywordDTO(v1, s1, z1, v, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeTrendKeywordDTO)object0));
        }

        public final void serialize(l l0, HomeTrendKeywordDTO homeTrendKeywordDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeTrendKeywordDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeTrendKeywordDTO.write$Self$app_prodRelease(homeTrendKeywordDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final boolean isNew;
    private final int rankChange;
    private final String term;

    static {
        HomeTrendKeywordDTO.Companion = new Companion(null);
    }

    public HomeTrendKeywordDTO(int v, String s, boolean z, int v1, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.term = s;
        this.isNew = z;
        if((v & 4) == 0) {
            this.rankChange = 0;
            return;
        }
        this.rankChange = v1;
    }

    public HomeTrendKeywordDTO(String s, boolean z, int v) {
        A.checkNotNullParameter(s, "term");
        super();
        this.term = s;
        this.isNew = z;
        this.rankChange = v;
    }

    public HomeTrendKeywordDTO(String s, boolean z, int v, int v1, s s1) {
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(s, z, v);
    }

    public final String component1() {
        return this.term;
    }

    public final boolean component2() {
        return this.isNew;
    }

    public final int component3() {
        return this.rankChange;
    }

    public final HomeTrendKeywordDTO copy(String s, boolean z, int v) {
        A.checkNotNullParameter(s, "term");
        return new HomeTrendKeywordDTO(s, z, v);
    }

    public static HomeTrendKeywordDTO copy$default(HomeTrendKeywordDTO homeTrendKeywordDTO0, String s, boolean z, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = homeTrendKeywordDTO0.term;
        }
        if((v1 & 2) != 0) {
            z = homeTrendKeywordDTO0.isNew;
        }
        if((v1 & 4) != 0) {
            v = homeTrendKeywordDTO0.rankChange;
        }
        return homeTrendKeywordDTO0.copy(s, z, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeTrendKeywordDTO)) {
            return false;
        }
        if(!A.areEqual(this.term, ((HomeTrendKeywordDTO)object0).term)) {
            return false;
        }
        return this.isNew == ((HomeTrendKeywordDTO)object0).isNew ? this.rankChange == ((HomeTrendKeywordDTO)object0).rankChange : false;
    }

    public final int getRankChange() {
        return this.rankChange;
    }

    public final String getTerm() {
        return this.term;
    }

    @Override
    public int hashCode() {
        return this.rankChange + j0.f(this.term.hashCode() * 0x1F, 0x1F, this.isNew);
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeTrendKeywordModel toModel() {
        return new HomeTrendKeywordModel(this.term, this.isNew, this.rankChange);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeTrendKeywordDTO(term=");
        stringBuilder0.append(this.term);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", rankChange=");
        return e.l(this.rankChange, ")", stringBuilder0);
    }

    public static final void write$Self$app_prodRelease(HomeTrendKeywordDTO homeTrendKeywordDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, homeTrendKeywordDTO0.term);
        h0.encodeBooleanElement(r0, 1, homeTrendKeywordDTO0.isNew);
        if(h0.shouldEncodeElementDefault(r0, 2) || homeTrendKeywordDTO0.rankChange != 0) {
            h0.encodeIntElement(r0, 2, homeTrendKeywordDTO0.rankChange);
        }
    }
}

