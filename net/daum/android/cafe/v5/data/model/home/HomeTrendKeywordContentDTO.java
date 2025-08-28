package net.daum.android.cafe.v5.data.model.home;

import J8.h;
import J8.j;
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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeTrendKeywordItemModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B\'\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0002\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BB=\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F¢\u0006\u0004\b\n\u0010\u0010J\b\u0010\u0017\u001A\u00020\u0002H\u0016J\u000F\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001A\u001A\u00020\tHÆ\u0003J-\u0010\u001B\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\t2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\rHÖ\u0001J\t\u0010 \u001A\u00020\u0007HÖ\u0001J%\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u00002\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0001¢\u0006\u0002\b(R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordContentDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordItemModel;", "searchTerms", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordDTO;", "time", "", "showBizBoard", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSearchTerms", "()Ljava/util/List;", "getTime", "()Ljava/lang/String;", "getShowBizBoard", "()Z", "toModel", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeTrendKeywordContentDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeTrendKeywordContentDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordContentDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeTrendKeywordContentDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeTrendKeywordContentDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeTrendKeywordContentDTO", homeTrendKeywordContentDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("searchTerms", false);
            pluginGeneratedSerialDescriptor0.addElement("time", false);
            pluginGeneratedSerialDescriptor0.addElement("showBizBoard", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{HomeTrendKeywordContentDTO.$childSerializers[0].getValue(), I0.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeTrendKeywordContentDTO deserialize(j j0) {
            int v;
            boolean z;
            String s;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = HomeTrendKeywordContentDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                s = f0.decodeStringElement(r0, 1);
                z = f0.decodeBooleanElement(r0, 2);
                v = 7;
            }
            else {
                boolean z1 = false;
                List list1 = null;
                String s1 = null;
                int v1 = 0;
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
                            s1 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            z1 = f0.decodeBooleanElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z = z1;
                v = v1;
                list0 = list1;
                s = s1;
            }
            f0.endStructure(r0);
            return new HomeTrendKeywordContentDTO(v, list0, s, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((HomeTrendKeywordContentDTO)object0));
        }

        public final void serialize(J8.l l0, HomeTrendKeywordContentDTO homeTrendKeywordContentDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeTrendKeywordContentDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeTrendKeywordContentDTO.write$Self$app_prodRelease(homeTrendKeywordContentDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordContentDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordContentDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List searchTerms;
    private final boolean showBizBoard;
    private final String time;

    static {
        HomeTrendKeywordContentDTO.Companion = new Companion(null);
        HomeTrendKeywordContentDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(13);
        HomeTrendKeywordContentDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null, null};
    }

    public HomeTrendKeywordContentDTO(int v, List list0, String s, boolean z, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.searchTerms = list0;
        this.time = s;
        if((v & 4) == 0) {
            this.showBizBoard = false;
            return;
        }
        this.showBizBoard = z;
    }

    public HomeTrendKeywordContentDTO(List list0, String s, boolean z) {
        A.checkNotNullParameter(list0, "searchTerms");
        A.checkNotNullParameter(s, "time");
        super();
        this.searchTerms = list0;
        this.time = s;
        this.showBizBoard = z;
    }

    public HomeTrendKeywordContentDTO(List list0, String s, boolean z, int v, s s1) {
        if((v & 4) != 0) {
            z = false;
        }
        this(list0, s, z);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeTrendKeywordDTO..serializer.INSTANCE);
    }

    public final List component1() {
        return this.searchTerms;
    }

    public final String component2() {
        return this.time;
    }

    public final boolean component3() {
        return this.showBizBoard;
    }

    public final HomeTrendKeywordContentDTO copy(List list0, String s, boolean z) {
        A.checkNotNullParameter(list0, "searchTerms");
        A.checkNotNullParameter(s, "time");
        return new HomeTrendKeywordContentDTO(list0, s, z);
    }

    public static HomeTrendKeywordContentDTO copy$default(HomeTrendKeywordContentDTO homeTrendKeywordContentDTO0, List list0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeTrendKeywordContentDTO0.searchTerms;
        }
        if((v & 2) != 0) {
            s = homeTrendKeywordContentDTO0.time;
        }
        if((v & 4) != 0) {
            z = homeTrendKeywordContentDTO0.showBizBoard;
        }
        return homeTrendKeywordContentDTO0.copy(list0, s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeTrendKeywordContentDTO)) {
            return false;
        }
        if(!A.areEqual(this.searchTerms, ((HomeTrendKeywordContentDTO)object0).searchTerms)) {
            return false;
        }
        return A.areEqual(this.time, ((HomeTrendKeywordContentDTO)object0).time) ? this.showBizBoard == ((HomeTrendKeywordContentDTO)object0).showBizBoard : false;
    }

    public final List getSearchTerms() {
        return this.searchTerms;
    }

    public final boolean getShowBizBoard() {
        return this.showBizBoard;
    }

    public final String getTime() {
        return this.time;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.showBizBoard) + j0.e(this.searchTerms.hashCode() * 0x1F, 0x1F, this.time);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeTrendKeywordItemModel toModel() {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.searchTerms, 10));
        for(Object object0: this.searchTerms) {
            arrayList0.add(((HomeTrendKeywordDTO)object0).toModel());
        }
        return new HomeTrendKeywordItemModel(arrayList0, this.time, this.showBizBoard);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeTrendKeywordContentDTO(searchTerms=");
        stringBuilder0.append(this.searchTerms);
        stringBuilder0.append(", time=");
        stringBuilder0.append(this.time);
        stringBuilder0.append(", showBizBoard=");
        return z.l(stringBuilder0, this.showBizBoard, ")");
    }

    public static final void write$Self$app_prodRelease(HomeTrendKeywordContentDTO homeTrendKeywordContentDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)HomeTrendKeywordContentDTO.$childSerializers[0].getValue()), homeTrendKeywordContentDTO0.searchTerms);
        h0.encodeStringElement(r0, 1, homeTrendKeywordContentDTO0.time);
        if(h0.shouldEncodeElementDefault(r0, 2) || homeTrendKeywordContentDTO0.showBizBoard) {
            h0.encodeBooleanElement(r0, 2, homeTrendKeywordContentDTO0.showBizBoard);
        }
    }
}

