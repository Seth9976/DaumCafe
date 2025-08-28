package net.daum.android.cafe.v5.data.model;

import B.e;
import J8.h;
import J8.j;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.WebViewCommentsModel;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B+\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BBC\b\u0010\u0012\u0006\u0010\f\u001A\u00020\t\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000E\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\n\u0010\u000FJ\b\u0010\u0015\u001A\u00020\u0002H\u0016J\u000F\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\u000F\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003J\t\u0010\u0018\u001A\u00020\tHÆ\u0003J3\u0010\u0019\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00042\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\tHÖ\u0001J\t\u0010\u001F\u001A\u00020 HÖ\u0001J%\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u00002\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0001¢\u0006\u0002\b(R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/WebViewCommentsDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/WebViewCommentsModel;", "bestComments", "", "Lnet/daum/android/cafe/v5/data/model/OtableWebViewBestCommentDTO;", "comments", "Lnet/daum/android/cafe/v5/data/model/OtablePostCommentDTO;", "commentsTotalCount", "", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBestComments", "()Ljava/util/List;", "getComments", "getCommentsTotalCount", "()I", "toModel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class WebViewCommentsDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/WebViewCommentsDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/WebViewCommentsDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer webViewCommentsDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = webViewCommentsDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.WebViewCommentsDTO", webViewCommentsDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("bestComments", false);
            pluginGeneratedSerialDescriptor0.addElement("comments", false);
            pluginGeneratedSerialDescriptor0.addElement("commentsTotalCount", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = WebViewCommentsDTO.$childSerializers;
            return new b[]{arr_l[0].getValue(), arr_l[1].getValue(), S.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final WebViewCommentsDTO deserialize(j j0) {
            int v1;
            int v;
            List list2;
            List list1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = WebViewCommentsDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                List list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                list1 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                list2 = list0;
                v = f0.decodeIntElement(r0, 2);
                v1 = 7;
            }
            else {
                int v2 = 0;
                List list3 = null;
                List list4 = null;
                int v3 = 0;
                boolean z = true;
                while(z) {
                    int v4 = f0.decodeElementIndex(r0);
                    switch(v4) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            list3 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list3);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            list4 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list4);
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
                v = v2;
                v1 = v3;
                list2 = list3;
                list1 = list4;
            }
            f0.endStructure(r0);
            return new WebViewCommentsDTO(v1, list2, list1, v, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((WebViewCommentsDTO)object0));
        }

        public final void serialize(J8.l l0, WebViewCommentsDTO webViewCommentsDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(webViewCommentsDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            WebViewCommentsDTO.write$Self$app_prodRelease(webViewCommentsDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/WebViewCommentsDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/WebViewCommentsDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List bestComments;
    private final List comments;
    private final int commentsTotalCount;

    static {
        WebViewCommentsDTO.Companion = new Companion(null);
        WebViewCommentsDTO.$stable = 8;
        d d0 = new d(15);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, d0);
        d d1 = new d(16);
        WebViewCommentsDTO.$childSerializers = new l[]{l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, d1), null};
    }

    public WebViewCommentsDTO(int v, List list0, List list1, int v1, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.bestComments = list0;
        this.comments = list1;
        this.commentsTotalCount = v1;
    }

    public WebViewCommentsDTO(List list0, List list1, int v) {
        A.checkNotNullParameter(list0, "bestComments");
        A.checkNotNullParameter(list1, "comments");
        super();
        this.bestComments = list0;
        this.comments = list1;
        this.commentsTotalCount = v;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OtableWebViewBestCommentDTO..serializer.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$2() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OtablePostCommentDTO..serializer.INSTANCE);
    }

    public final List component1() {
        return this.bestComments;
    }

    public final List component2() {
        return this.comments;
    }

    public final int component3() {
        return this.commentsTotalCount;
    }

    public final WebViewCommentsDTO copy(List list0, List list1, int v) {
        A.checkNotNullParameter(list0, "bestComments");
        A.checkNotNullParameter(list1, "comments");
        return new WebViewCommentsDTO(list0, list1, v);
    }

    public static WebViewCommentsDTO copy$default(WebViewCommentsDTO webViewCommentsDTO0, List list0, List list1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            list0 = webViewCommentsDTO0.bestComments;
        }
        if((v1 & 2) != 0) {
            list1 = webViewCommentsDTO0.comments;
        }
        if((v1 & 4) != 0) {
            v = webViewCommentsDTO0.commentsTotalCount;
        }
        return webViewCommentsDTO0.copy(list0, list1, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof WebViewCommentsDTO)) {
            return false;
        }
        if(!A.areEqual(this.bestComments, ((WebViewCommentsDTO)object0).bestComments)) {
            return false;
        }
        return A.areEqual(this.comments, ((WebViewCommentsDTO)object0).comments) ? this.commentsTotalCount == ((WebViewCommentsDTO)object0).commentsTotalCount : false;
    }

    public final List getBestComments() {
        return this.bestComments;
    }

    public final List getComments() {
        return this.comments;
    }

    public final int getCommentsTotalCount() {
        return this.commentsTotalCount;
    }

    @Override
    public int hashCode() {
        return this.commentsTotalCount + j0.i(this.comments, this.bestComments.hashCode() * 0x1F, 0x1F);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public WebViewCommentsModel toModel() {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.bestComments, 10));
        for(Object object0: this.bestComments) {
            arrayList0.add(((OtableWebViewBestCommentDTO)object0).toModel());
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(this.comments, 10));
        for(Object object1: this.comments) {
            arrayList1.add(((OtablePostCommentDTO)object1).toModel());
        }
        return new WebViewCommentsModel(arrayList0, arrayList1, this.commentsTotalCount);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("WebViewCommentsDTO(bestComments=");
        stringBuilder0.append(this.bestComments);
        stringBuilder0.append(", comments=");
        stringBuilder0.append(this.comments);
        stringBuilder0.append(", commentsTotalCount=");
        return e.l(this.commentsTotalCount, ")", stringBuilder0);
    }

    public static final void write$Self$app_prodRelease(WebViewCommentsDTO webViewCommentsDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)WebViewCommentsDTO.$childSerializers[0].getValue()), webViewCommentsDTO0.bestComments);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)WebViewCommentsDTO.$childSerializers[1].getValue()), webViewCommentsDTO0.comments);
        h0.encodeIntElement(r0, 2, webViewCommentsDTO0.commentsTotalCount);
    }
}

