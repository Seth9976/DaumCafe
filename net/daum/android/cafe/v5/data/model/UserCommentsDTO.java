package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.UserCommentsModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u001D\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tB3\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\b\u0010\u0013\u001A\u00020\u0002H\u0016J\u000F\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÆ\u0003J#\u0010\u0016\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00072\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\u000BHÖ\u0001J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/UserCommentsDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/UserCommentsModel;", "userComments", "", "Lnet/daum/android/cafe/v5/data/model/UserCommentDTO;", "hasMore", "", "<init>", "(Ljava/util/List;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUserComments", "()Ljava/util/List;", "getHasMore", "()Z", "toModel", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class UserCommentsDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/UserCommentsDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/UserCommentsDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer userCommentsDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = userCommentsDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.UserCommentsDTO", userCommentsDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("userComments", false);
            pluginGeneratedSerialDescriptor0.addElement("hasMore", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{UserCommentsDTO.$childSerializers[0].getValue(), i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final UserCommentsDTO deserialize(j j0) {
            int v;
            boolean z;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = UserCommentsDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                z = f0.decodeBooleanElement(r0, 1);
                v = 3;
            }
            else {
                boolean z1 = false;
                int v1 = 0;
                List list1 = null;
                boolean z2 = true;
                while(z2) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z2 = false;
                            break;
                        }
                        case 0: {
                            list1 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list1);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            z1 = f0.decodeBooleanElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                list0 = list1;
                z = z1;
                v = v1;
            }
            f0.endStructure(r0);
            return new UserCommentsDTO(v, list0, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((UserCommentsDTO)object0));
        }

        public final void serialize(J8.l l0, UserCommentsDTO userCommentsDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(userCommentsDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            UserCommentsDTO.write$Self$app_prodRelease(userCommentsDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/UserCommentsDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/UserCommentsDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final boolean hasMore;
    private final List userComments;

    static {
        UserCommentsDTO.Companion = new Companion(null);
        UserCommentsDTO.$stable = 8;
        d d0 = new d(8);
        UserCommentsDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, d0), null};
    }

    public UserCommentsDTO(int v, List list0, boolean z, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.userComments = list0;
        this.hasMore = z;
    }

    public UserCommentsDTO(List list0, boolean z) {
        A.checkNotNullParameter(list0, "userComments");
        super();
        this.userComments = list0;
        this.hasMore = z;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.UserCommentDTO..serializer.INSTANCE);
    }

    public final List component1() {
        return this.userComments;
    }

    public final boolean component2() {
        return this.hasMore;
    }

    public final UserCommentsDTO copy(List list0, boolean z) {
        A.checkNotNullParameter(list0, "userComments");
        return new UserCommentsDTO(list0, z);
    }

    public static UserCommentsDTO copy$default(UserCommentsDTO userCommentsDTO0, List list0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = userCommentsDTO0.userComments;
        }
        if((v & 2) != 0) {
            z = userCommentsDTO0.hasMore;
        }
        return userCommentsDTO0.copy(list0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserCommentsDTO)) {
            return false;
        }
        return A.areEqual(this.userComments, ((UserCommentsDTO)object0).userComments) ? this.hasMore == ((UserCommentsDTO)object0).hasMore : false;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List getUserComments() {
        return this.userComments;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.hasMore) + this.userComments.hashCode() * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public UserCommentsModel toModel() {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.userComments, 10));
        for(Object object0: this.userComments) {
            arrayList0.add(((UserCommentDTO)object0).toModel());
        }
        return new UserCommentsModel(arrayList0, this.hasMore);
    }

    @Override
    public String toString() {
        return "UserCommentsDTO(userComments=" + this.userComments + ", hasMore=" + this.hasMore + ")";
    }

    public static final void write$Self$app_prodRelease(UserCommentsDTO userCommentsDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)UserCommentsDTO.$childSerializers[0].getValue()), userCommentsDTO0.userComments);
        h0.encodeBooleanElement(r0, 1, userCommentsDTO0.hasMore);
    }
}

