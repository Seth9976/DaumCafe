package net.daum.android.cafe.model;

import J8.h;
import J8.j;
import Tb.o;
import java.time.OffsetDateTime;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.util.setting.e;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0007HÆ\u0003J\'\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\u000BHÖ\u0001J\t\u0010 \u001A\u00020\u0003HÖ\u0001J%\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u00002\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001A\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0010¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/model/OcafeFavoriteGuideLastShown;", "Lnet/daum/android/cafe/util/setting/DataStoreEntity;", "userId", "", "tableId", "", "date", "Ljava/time/OffsetDateTime;", "<init>", "(Ljava/lang/String;JLjava/time/OffsetDateTime;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/time/OffsetDateTime;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUserId", "()Ljava/lang/String;", "getTableId", "()J", "getDate", "()Ljava/time/OffsetDateTime;", "key", "getKey", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeFavoriteGuideLastShown implements e {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/model/OcafeFavoriteGuideLastShown.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/model/OcafeFavoriteGuideLastShown;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeFavoriteGuideLastShown$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeFavoriteGuideLastShown$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.model.OcafeFavoriteGuideLastShown", ocafeFavoriteGuideLastShown$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("userId", false);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("date", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OcafeFavoriteGuideLastShown.$childSerializers;
            return new b[]{I0.INSTANCE, d0.INSTANCE, arr_l[2].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeFavoriteGuideLastShown deserialize(j j0) {
            long v2;
            int v1;
            String s2;
            OffsetDateTime offsetDateTime0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafeFavoriteGuideLastShown.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                String s1 = f0.decodeStringElement(r0, 0);
                long v = f0.decodeLongElement(r0, 1);
                offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 2, ((a)arr_l[2].getValue()), null);
                s2 = s1;
                v1 = 7;
                v2 = v;
            }
            else {
                long v3 = 0L;
                int v4 = 0;
                OffsetDateTime offsetDateTime1 = null;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            s = f0.decodeStringElement(r0, 0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            v3 = f0.decodeLongElement(r0, 1);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            offsetDateTime1 = (OffsetDateTime)f0.decodeSerializableElement(r0, 2, ((a)arr_l[2].getValue()), offsetDateTime1);
                            v4 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v4;
                s2 = s;
                v2 = v3;
                offsetDateTime0 = offsetDateTime1;
            }
            f0.endStructure(r0);
            return new OcafeFavoriteGuideLastShown(v1, s2, v2, offsetDateTime0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafeFavoriteGuideLastShown)object0));
        }

        public final void serialize(J8.l l0, OcafeFavoriteGuideLastShown ocafeFavoriteGuideLastShown0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeFavoriteGuideLastShown0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeFavoriteGuideLastShown.write$Self$app_prodRelease(ocafeFavoriteGuideLastShown0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/model/OcafeFavoriteGuideLastShown$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/model/OcafeFavoriteGuideLastShown;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    private static final l[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final OffsetDateTime date;
    private final long tableId;
    private final String userId;

    static {
        OcafeFavoriteGuideLastShown.Companion = new Companion(null);
        OcafeFavoriteGuideLastShown.$stable = 8;
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(4);
        OcafeFavoriteGuideLastShown.$childSerializers = new l[]{null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, g0)};
    }

    public OcafeFavoriteGuideLastShown(int v, String s, long v1, OffsetDateTime offsetDateTime0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.userId = s;
        this.tableId = v1;
        this.date = offsetDateTime0;
    }

    public OcafeFavoriteGuideLastShown(String s, long v, OffsetDateTime offsetDateTime0) {
        A.checkNotNullParameter(s, "userId");
        A.checkNotNullParameter(offsetDateTime0, "date");
        super();
        this.userId = s;
        this.tableId = v;
        this.date = offsetDateTime0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new o();
    }

    public static b a() {
        return OcafeFavoriteGuideLastShown._childSerializers$_anonymous_();
    }

    public final String component1() {
        return this.userId;
    }

    public final long component2() {
        return this.tableId;
    }

    public final OffsetDateTime component3() {
        return this.date;
    }

    public final OcafeFavoriteGuideLastShown copy(String s, long v, OffsetDateTime offsetDateTime0) {
        A.checkNotNullParameter(s, "userId");
        A.checkNotNullParameter(offsetDateTime0, "date");
        return new OcafeFavoriteGuideLastShown(s, v, offsetDateTime0);
    }

    public static OcafeFavoriteGuideLastShown copy$default(OcafeFavoriteGuideLastShown ocafeFavoriteGuideLastShown0, String s, long v, OffsetDateTime offsetDateTime0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = ocafeFavoriteGuideLastShown0.userId;
        }
        if((v1 & 2) != 0) {
            v = ocafeFavoriteGuideLastShown0.tableId;
        }
        if((v1 & 4) != 0) {
            offsetDateTime0 = ocafeFavoriteGuideLastShown0.date;
        }
        return ocafeFavoriteGuideLastShown0.copy(s, v, offsetDateTime0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeFavoriteGuideLastShown)) {
            return false;
        }
        if(!A.areEqual(this.userId, ((OcafeFavoriteGuideLastShown)object0).userId)) {
            return false;
        }
        return this.tableId == ((OcafeFavoriteGuideLastShown)object0).tableId ? A.areEqual(this.date, ((OcafeFavoriteGuideLastShown)object0).date) : false;
    }

    public final OffsetDateTime getDate() {
        return this.date;
    }

    @Override  // net.daum.android.cafe.util.setting.e
    public String getKey() {
        return this.userId + "_" + this.tableId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getUserId() {
        return this.userId;
    }

    @Override
    public int hashCode() {
        return this.date.hashCode() + androidx.compose.ui.contentcapture.a.c(this.userId.hashCode() * 0x1F, 0x1F, this.tableId);
    }

    @Override
    public String toString() {
        return "OcafeFavoriteGuideLastShown(userId=" + this.userId + ", tableId=" + this.tableId + ", date=" + this.date + ")";
    }

    public static final void write$Self$app_prodRelease(OcafeFavoriteGuideLastShown ocafeFavoriteGuideLastShown0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, ocafeFavoriteGuideLastShown0.userId);
        h0.encodeLongElement(r0, 1, ocafeFavoriteGuideLastShown0.tableId);
        h0.encodeSerializableElement(r0, 2, ((kotlinx.serialization.h)OcafeFavoriteGuideLastShown.$childSerializers[2].getValue()), ocafeFavoriteGuideLastShown0.date);
    }
}

