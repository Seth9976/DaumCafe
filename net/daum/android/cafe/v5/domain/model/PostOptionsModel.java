package net.daum.android.cafe.v5.domain.model;

import J8.h;
import J8.j;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002\'(B%\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tB=\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\u000E\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J\u000F\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J-\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CHÖ\u0003J\t\u0010\u001D\u001A\u00020\u000BHÖ\u0001J\t\u0010\u001E\u001A\u00020\u0005HÖ\u0001J%\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\u00002\u0006\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/PostOptionsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "postId", "", "options", "", "<init>", "(JLjava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class PostOptionsModel implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/domain/model/PostOptionsModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/domain/model/PostOptionsModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer postOptionsModel$$serializer0 = new .serializer();
            .serializer.INSTANCE = postOptionsModel$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.domain.model.PostOptionsModel", postOptionsModel$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("postId", false);
            pluginGeneratedSerialDescriptor0.addElement("options", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = PostOptionsModel.$childSerializers;
            return new b[]{d0.INSTANCE, I0.INSTANCE, arr_l[2].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final PostOptionsModel deserialize(j j0) {
            long v2;
            int v1;
            String s2;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = PostOptionsModel.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                list0 = (List)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                s2 = s1;
                v1 = 7;
                v2 = v;
            }
            else {
                int v3 = 0;
                long v4 = 0L;
                List list1 = null;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v4 = f0.decodeLongElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            s = f0.decodeStringElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            list1 = (List)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), list1);
                            v3 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                s2 = s;
                list0 = list1;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new PostOptionsModel(v1, v2, s2, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((PostOptionsModel)object0));
        }

        public final void serialize(J8.l l0, PostOptionsModel postOptionsModel0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(postOptionsModel0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            PostOptionsModel.write$Self$app_prodRelease(postOptionsModel0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/PostOptionsModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/domain/model/PostOptionsModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List options;
    private final String postId;
    private final long tableId;

    static {
        PostOptionsModel.Companion = new Companion(null);
        PostOptionsModel.$stable = 8;
        net.daum.android.cafe.v5.data.model.request.a a0 = new net.daum.android.cafe.v5.data.model.request.a(29);
        PostOptionsModel.$childSerializers = new l[]{null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public PostOptionsModel(int v, long v1, String s, List list0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.postId = s;
        this.options = list0;
    }

    public PostOptionsModel(long v, String s, List list0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(list0, "options");
        super();
        this.tableId = v;
        this.postId = s;
        this.options = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(I0.INSTANCE);
    }

    public static b a() {
        return PostOptionsModel._childSerializers$_anonymous_();
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.postId;
    }

    public final List component3() {
        return this.options;
    }

    public final PostOptionsModel copy(long v, String s, List list0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(list0, "options");
        return new PostOptionsModel(v, s, list0);
    }

    public static PostOptionsModel copy$default(PostOptionsModel postOptionsModel0, long v, String s, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = postOptionsModel0.tableId;
        }
        if((v1 & 2) != 0) {
            s = postOptionsModel0.postId;
        }
        if((v1 & 4) != 0) {
            list0 = postOptionsModel0.options;
        }
        return postOptionsModel0.copy(v, s, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostOptionsModel)) {
            return false;
        }
        if(this.tableId != ((PostOptionsModel)object0).tableId) {
            return false;
        }
        return A.areEqual(this.postId, ((PostOptionsModel)object0).postId) ? A.areEqual(this.options, ((PostOptionsModel)object0).options) : false;
    }

    public final List getOptions() {
        return this.options;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    @Override
    public int hashCode() {
        return this.options.hashCode() + j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("PostOptionsModel(tableId=", this.tableId, ", postId=", this.postId);
        stringBuilder0.append(", options=");
        stringBuilder0.append(this.options);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(PostOptionsModel postOptionsModel0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, postOptionsModel0.tableId);
        h0.encodeStringElement(r0, 1, postOptionsModel0.postId);
        h0.encodeSerializableElement(r0, 2, ((kotlinx.serialization.h)PostOptionsModel.$childSerializers[2].getValue()), postOptionsModel0.options);
    }
}

