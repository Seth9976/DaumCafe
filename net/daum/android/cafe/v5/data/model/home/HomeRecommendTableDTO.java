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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendTableModel;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002CDBg\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000B\u001A\u00020\u0006\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\r\u0012\u0006\u0010\u000F\u001A\u00020\r\u0012\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011\u00A2\u0006\u0004\b\u0013\u0010\u0014B\u0087\u0001\b\u0010\u0012\u0006\u0010\u0015\u001A\u00020\r\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\r\u0012\u0006\u0010\u000F\u001A\u00020\r\u0012\u000E\u0010\u0010\u001A\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017\u00A2\u0006\u0004\b\u0013\u0010\u0018J\b\u0010(\u001A\u00020\u0002H\u0016J\t\u0010)\u001A\u00020\u0004H\u00C6\u0003J\t\u0010*\u001A\u00020\u0006H\u00C6\u0003J\t\u0010+\u001A\u00020\u0006H\u00C6\u0003J\t\u0010,\u001A\u00020\u0006H\u00C6\u0003J\t\u0010-\u001A\u00020\u0006H\u00C6\u0003J\u000B\u0010.\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\t\u0010/\u001A\u00020\u0006H\u00C6\u0003J\t\u00100\u001A\u00020\rH\u00C6\u0003J\t\u00101\u001A\u00020\rH\u00C6\u0003J\t\u00102\u001A\u00020\rH\u00C6\u0003J\u000F\u00103\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011H\u00C6\u0003J\u007F\u00104\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\u00062\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000B\u001A\u00020\u00062\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u000F\u001A\u00020\r2\u000E\b\u0002\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011H\u00C6\u0001J\u0013\u00105\u001A\u0002062\b\u00107\u001A\u0004\u0018\u000108H\u00D6\u0003J\t\u00109\u001A\u00020\rH\u00D6\u0001J\t\u0010:\u001A\u00020\u0006H\u00D6\u0001J%\u0010;\u001A\u00020<2\u0006\u0010=\u001A\u00020\u00002\u0006\u0010>\u001A\u00020?2\u0006\u0010@\u001A\u00020AH\u0001\u00A2\u0006\u0002\bBR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001CR\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001CR\u0011\u0010\t\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001CR\u0013\u0010\n\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001CR\u0011\u0010\u000B\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001CR\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\u000E\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010#R\u0011\u0010\u000F\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010#R\u0017\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'\u00A8\u0006E"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendTableDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendTableModel;", "tableId", "", "name", "", "description", "tableType", "imageUrl", "tableOptionType", "introduction", "guestCount", "", "favoriteCount", "postCount", "posts", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendTablePostDTO;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getTableType", "getImageUrl", "getTableOptionType", "getIntroduction", "getGuestCount", "()I", "getFavoriteCount", "getPostCount", "getPosts", "()Ljava/util/List;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeRecommendTableDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendTableDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendTableDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeRecommendTableDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeRecommendTableDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendTableDTO", homeRecommendTableDTO$$serializer0, 11);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("description", false);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("tableOptionType", false);
            pluginGeneratedSerialDescriptor0.addElement("introduction", false);
            pluginGeneratedSerialDescriptor0.addElement("guestCount", false);
            pluginGeneratedSerialDescriptor0.addElement("favoriteCount", false);
            pluginGeneratedSerialDescriptor0.addElement("postCount", false);
            pluginGeneratedSerialDescriptor0.addElement("posts", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = HomeRecommendTableDTO.$childSerializers;
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I8.a.getNullable(I0.INSTANCE), I0.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE, arr_l[10].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeRecommendTableDTO deserialize(j j0) {
            long v9;
            int v8;
            String s11;
            String s10;
            int v7;
            String s9;
            String s8;
            String s7;
            int v6;
            int v5;
            String s6;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = HomeRecommendTableDTO.$childSerializers;
            int v = 0;
            if(f0.decodeSequentially()) {
                long v1 = f0.decodeLongElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                String s2 = f0.decodeStringElement(r0, 3);
                String s3 = f0.decodeStringElement(r0, 4);
                String s4 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, null);
                String s5 = f0.decodeStringElement(r0, 6);
                int v2 = f0.decodeIntElement(r0, 7);
                int v3 = f0.decodeIntElement(r0, 8);
                int v4 = f0.decodeIntElement(r0, 9);
                list0 = (List)f0.decodeSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), null);
                s6 = s;
                v5 = v4;
                v6 = v2;
                s7 = s5;
                s8 = s4;
                s9 = s2;
                v7 = v3;
                s10 = s3;
                s11 = s1;
                v8 = 0x7FF;
                v9 = v1;
            }
            else {
                int v10 = 0;
                List list1 = null;
                String s12 = null;
                String s13 = null;
                String s14 = null;
                String s15 = null;
                String s16 = null;
                long v11 = 0L;
                int v12 = 0;
                String s17 = null;
                int v13 = 0;
                boolean z = true;
                while(z) {
                    int v14 = f0.decodeElementIndex(r0);
                    switch(v14) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v11 = f0.decodeLongElement(r0, 0);
                            v |= 1;
                            break;
                        }
                        case 1: {
                            s17 = f0.decodeStringElement(r0, 1);
                            v |= 2;
                            break;
                        }
                        case 2: {
                            s13 = f0.decodeStringElement(r0, 2);
                            v |= 4;
                            break;
                        }
                        case 3: {
                            s14 = f0.decodeStringElement(r0, 3);
                            v |= 8;
                            break;
                        }
                        case 4: {
                            s15 = f0.decodeStringElement(r0, 4);
                            v |= 16;
                            break;
                        }
                        case 5: {
                            s12 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, s12);
                            v |= 0x20;
                            break;
                        }
                        case 6: {
                            s16 = f0.decodeStringElement(r0, 6);
                            v |= 0x40;
                            break;
                        }
                        case 7: {
                            v13 = f0.decodeIntElement(r0, 7);
                            v |= 0x80;
                            break;
                        }
                        case 8: {
                            v12 = f0.decodeIntElement(r0, 8);
                            v |= 0x100;
                            break;
                        }
                        case 9: {
                            v10 = f0.decodeIntElement(r0, 9);
                            v |= 0x200;
                            break;
                        }
                        case 10: {
                            list1 = (List)f0.decodeSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), list1);
                            v |= 0x400;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v14);
                        }
                    }
                }
                v5 = v10;
                list0 = list1;
                s8 = s12;
                v8 = v;
                v6 = v13;
                v7 = v12;
                s6 = s17;
                s11 = s13;
                s9 = s14;
                s10 = s15;
                s7 = s16;
                v9 = v11;
            }
            f0.endStructure(r0);
            return new HomeRecommendTableDTO(v8, v9, s6, s11, s9, s10, s8, s7, v6, v7, v5, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((HomeRecommendTableDTO)object0));
        }

        public final void serialize(J8.l l0, HomeRecommendTableDTO homeRecommendTableDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeRecommendTableDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeRecommendTableDTO.write$Self$app_prodRelease(homeRecommendTableDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendTableDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendTableDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String description;
    private final int favoriteCount;
    private final int guestCount;
    private final String imageUrl;
    private final String introduction;
    private final String name;
    private final int postCount;
    private final List posts;
    private final long tableId;
    private final String tableOptionType;
    private final String tableType;

    static {
        HomeRecommendTableDTO.Companion = new Companion(null);
        HomeRecommendTableDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(11);
        HomeRecommendTableDTO.$childSerializers = new l[]{null, null, null, null, null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public HomeRecommendTableDTO(int v, long v1, String s, String s1, String s2, String s3, String s4, String s5, int v2, int v3, int v4, List list0, D0 d00) {
        if(0x7FF != (v & 0x7FF)) {
            t0.throwMissingFieldException(v, 0x7FF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.name = s;
        this.description = s1;
        this.tableType = s2;
        this.imageUrl = s3;
        this.tableOptionType = s4;
        this.introduction = s5;
        this.guestCount = v2;
        this.favoriteCount = v3;
        this.postCount = v4;
        this.posts = list0;
    }

    public HomeRecommendTableDTO(long v, String s, String s1, String s2, String s3, String s4, String s5, int v1, int v2, int v3, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "tableType");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(s5, "introduction");
        A.checkNotNullParameter(list0, "posts");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.tableType = s2;
        this.imageUrl = s3;
        this.tableOptionType = s4;
        this.introduction = s5;
        this.guestCount = v1;
        this.favoriteCount = v2;
        this.postCount = v3;
        this.posts = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeRecommendTablePostDTO..serializer.INSTANCE);
    }

    public final long component1() {
        return this.tableId;
    }

    public final int component10() {
        return this.postCount;
    }

    public final List component11() {
        return this.posts;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.tableType;
    }

    public final String component5() {
        return this.imageUrl;
    }

    public final String component6() {
        return this.tableOptionType;
    }

    public final String component7() {
        return this.introduction;
    }

    public final int component8() {
        return this.guestCount;
    }

    public final int component9() {
        return this.favoriteCount;
    }

    public final HomeRecommendTableDTO copy(long v, String s, String s1, String s2, String s3, String s4, String s5, int v1, int v2, int v3, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "tableType");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(s5, "introduction");
        A.checkNotNullParameter(list0, "posts");
        return new HomeRecommendTableDTO(v, s, s1, s2, s3, s4, s5, v1, v2, v3, list0);
    }

    public static HomeRecommendTableDTO copy$default(HomeRecommendTableDTO homeRecommendTableDTO0, long v, String s, String s1, String s2, String s3, String s4, String s5, int v1, int v2, int v3, List list0, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : homeRecommendTableDTO0.tableId;
        String s6 = (v4 & 2) == 0 ? s : homeRecommendTableDTO0.name;
        String s7 = (v4 & 4) == 0 ? s1 : homeRecommendTableDTO0.description;
        String s8 = (v4 & 8) == 0 ? s2 : homeRecommendTableDTO0.tableType;
        String s9 = (v4 & 16) == 0 ? s3 : homeRecommendTableDTO0.imageUrl;
        String s10 = (v4 & 0x20) == 0 ? s4 : homeRecommendTableDTO0.tableOptionType;
        String s11 = (v4 & 0x40) == 0 ? s5 : homeRecommendTableDTO0.introduction;
        int v6 = (v4 & 0x80) == 0 ? v1 : homeRecommendTableDTO0.guestCount;
        int v7 = (v4 & 0x100) == 0 ? v2 : homeRecommendTableDTO0.favoriteCount;
        int v8 = (v4 & 0x200) == 0 ? v3 : homeRecommendTableDTO0.postCount;
        return (v4 & 0x400) == 0 ? homeRecommendTableDTO0.copy(v5, s6, s7, s8, s9, s10, s11, v6, v7, v8, list0) : homeRecommendTableDTO0.copy(v5, s6, s7, s8, s9, s10, s11, v6, v7, v8, homeRecommendTableDTO0.posts);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeRecommendTableDTO)) {
            return false;
        }
        if(this.tableId != ((HomeRecommendTableDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((HomeRecommendTableDTO)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((HomeRecommendTableDTO)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.tableType, ((HomeRecommendTableDTO)object0).tableType)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((HomeRecommendTableDTO)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.tableOptionType, ((HomeRecommendTableDTO)object0).tableOptionType)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((HomeRecommendTableDTO)object0).introduction)) {
            return false;
        }
        if(this.guestCount != ((HomeRecommendTableDTO)object0).guestCount) {
            return false;
        }
        if(this.favoriteCount != ((HomeRecommendTableDTO)object0).favoriteCount) {
            return false;
        }
        return this.postCount == ((HomeRecommendTableDTO)object0).postCount ? A.areEqual(this.posts, ((HomeRecommendTableDTO)object0).posts) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFavoriteCount() {
        return this.favoriteCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPostCount() {
        return this.postCount;
    }

    public final List getPosts() {
        return this.posts;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableOptionType() {
        return this.tableOptionType;
    }

    public final String getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.tableType), 0x1F, this.imageUrl);
        return this.tableOptionType == null ? this.posts.hashCode() + j0.c(this.postCount, j0.c(this.favoriteCount, j0.c(this.guestCount, j0.e(v * 0x1F, 0x1F, this.introduction), 0x1F), 0x1F), 0x1F) : this.posts.hashCode() + j0.c(this.postCount, j0.c(this.favoriteCount, j0.c(this.guestCount, j0.e((v + this.tableOptionType.hashCode()) * 0x1F, 0x1F, this.introduction), 0x1F), 0x1F), 0x1F);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeRecommendTableModel toModel() {
        long v = this.tableId;
        String s = this.name;
        String s1 = this.description;
        String s2 = this.tableType;
        String s3 = this.imageUrl;
        String s4 = this.tableOptionType;
        String s5 = this.introduction;
        int v1 = this.guestCount;
        int v2 = this.favoriteCount;
        int v3 = this.postCount;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.posts, 10));
        for(Object object0: this.posts) {
            arrayList0.add(((HomeRecommendTablePostDTO)object0).toModel());
        }
        return new HomeRecommendTableModel(v, s, s1, s2, s3, s4, s5, v1, v2, v3, arrayList0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("HomeRecommendTableDTO(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", tableType=", this.tableType);
        z.z(stringBuilder0, ", imageUrl=", this.imageUrl, ", tableOptionType=", this.tableOptionType);
        stringBuilder0.append(", introduction=");
        stringBuilder0.append(this.introduction);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", favoriteCount=");
        stringBuilder0.append(this.favoriteCount);
        stringBuilder0.append(", postCount=");
        stringBuilder0.append(this.postCount);
        stringBuilder0.append(", posts=");
        stringBuilder0.append(this.posts);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(HomeRecommendTableDTO homeRecommendTableDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, homeRecommendTableDTO0.tableId);
        h0.encodeStringElement(r0, 1, homeRecommendTableDTO0.name);
        h0.encodeStringElement(r0, 2, homeRecommendTableDTO0.description);
        h0.encodeStringElement(r0, 3, homeRecommendTableDTO0.tableType);
        h0.encodeStringElement(r0, 4, homeRecommendTableDTO0.imageUrl);
        h0.encodeNullableSerializableElement(r0, 5, I0.INSTANCE, homeRecommendTableDTO0.tableOptionType);
        h0.encodeStringElement(r0, 6, homeRecommendTableDTO0.introduction);
        h0.encodeIntElement(r0, 7, homeRecommendTableDTO0.guestCount);
        h0.encodeIntElement(r0, 8, homeRecommendTableDTO0.favoriteCount);
        h0.encodeIntElement(r0, 9, homeRecommendTableDTO0.postCount);
        h0.encodeSerializableElement(r0, 10, ((kotlinx.serialization.h)HomeRecommendTableDTO.$childSerializers[10].getValue()), homeRecommendTableDTO0.posts);
    }
}

