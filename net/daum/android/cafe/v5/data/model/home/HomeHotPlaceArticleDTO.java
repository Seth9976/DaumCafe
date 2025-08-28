package net.daum.android.cafe.v5.data.model.home;

import B.e;
import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import com.google.common.base.z;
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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeHotPlaceArticleModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001B\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002=>BW\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\u0006\u0010\t\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\u0004\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u0004\u0012\u0006\u0010\u000F\u001A\u00020\u0007\u00A2\u0006\u0004\b\u0010\u0010\u0011Bw\b\u0010\u0012\u0006\u0010\u0012\u001A\u00020\r\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001A\u00020\u0007\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000F\u001A\u00020\u0007\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014\u00A2\u0006\u0004\b\u0010\u0010\u0015J\b\u0010#\u001A\u00020\u0002H\u0016J\t\u0010$\u001A\u00020\u0004H\u00C6\u0003J\t\u0010%\u001A\u00020\u0004H\u00C6\u0003J\t\u0010&\u001A\u00020\u0007H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0004H\u00C6\u0003J\t\u0010(\u001A\u00020\u0007H\u00C6\u0003J\t\u0010)\u001A\u00020\u0004H\u00C6\u0003J\t\u0010*\u001A\u00020\u0004H\u00C6\u0003J\t\u0010+\u001A\u00020\rH\u00C6\u0003J\t\u0010,\u001A\u00020\u0004H\u00C6\u0003J\t\u0010-\u001A\u00020\u0007H\u00C6\u0003Jm\u0010.\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\u00042\b\b\u0002\u0010\u000B\u001A\u00020\u00042\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\u00042\b\b\u0002\u0010\u000F\u001A\u00020\u0007H\u00C6\u0001J\u0013\u0010/\u001A\u0002002\b\u00101\u001A\u0004\u0018\u000102H\u00D6\u0003J\t\u00103\u001A\u00020\rH\u00D6\u0001J\t\u00104\u001A\u00020\u0004H\u00D6\u0001J%\u00105\u001A\u0002062\u0006\u00107\u001A\u00020\u00002\u0006\u00108\u001A\u0002092\u0006\u0010:\u001A\u00020;H\u0001\u00A2\u0006\u0002\b<R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\b\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0017R\u0011\u0010\t\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001AR\u0011\u0010\n\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0017R\u0011\u0010\u000B\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0017R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u000E\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0017R\u0011\u0010\u000F\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001A\u00A8\u0006?"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceArticleDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeHotPlaceArticleModel;", "regdt", "", "fldid", "dataid", "", "readPerm", "score", "folderName", "articleTitle", "commentCnt", "", "articleRegdt", "rank", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;J)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRegdt", "()Ljava/lang/String;", "getFldid", "getDataid", "()J", "getReadPerm", "getScore", "getFolderName", "getArticleTitle", "getCommentCnt", "()I", "getArticleRegdt", "getRank", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeHotPlaceArticleDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeHotPlaceArticleDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceArticleDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeHotPlaceArticleDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeHotPlaceArticleDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeHotPlaceArticleDTO", homeHotPlaceArticleDTO$$serializer0, 10);
            pluginGeneratedSerialDescriptor0.addElement("regdt", false);
            pluginGeneratedSerialDescriptor0.addElement("fldid", false);
            pluginGeneratedSerialDescriptor0.addElement("dataid", false);
            pluginGeneratedSerialDescriptor0.addElement("readPerm", false);
            pluginGeneratedSerialDescriptor0.addElement("score", false);
            pluginGeneratedSerialDescriptor0.addElement("folderName", false);
            pluginGeneratedSerialDescriptor0.addElement("articleTitle", false);
            pluginGeneratedSerialDescriptor0.addElement("commentCnt", false);
            pluginGeneratedSerialDescriptor0.addElement("articleRegdt", false);
            pluginGeneratedSerialDescriptor0.addElement("rank", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, I0.INSTANCE, d0.INSTANCE, I0.INSTANCE, d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, I0.INSTANCE, d0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeHotPlaceArticleDTO deserialize(j j0) {
            long v6;
            long v5;
            String s10;
            long v4;
            String s9;
            String s8;
            String s7;
            String s6;
            int v3;
            int v2;
            String s5;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                long v = f0.decodeLongElement(r0, 2);
                String s2 = f0.decodeStringElement(r0, 3);
                long v1 = f0.decodeLongElement(r0, 4);
                String s3 = f0.decodeStringElement(r0, 5);
                String s4 = f0.decodeStringElement(r0, 6);
                s5 = s;
                v2 = 0x3FF;
                v3 = f0.decodeIntElement(r0, 7);
                s6 = s4;
                s7 = s3;
                s8 = s2;
                s9 = f0.decodeStringElement(r0, 8);
                v4 = v1;
                s10 = s1;
                v5 = v;
                v6 = f0.decodeLongElement(r0, 9);
            }
            else {
                String s11 = null;
                String s12 = null;
                String s13 = null;
                String s14 = null;
                String s15 = null;
                String s16 = null;
                long v7 = 0L;
                long v8 = 0L;
                long v9 = 0L;
                int v10 = 0;
                int v11 = 0;
                boolean z = true;
                while(z) {
                    int v12 = f0.decodeElementIndex(r0);
                    switch(v12) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            s11 = f0.decodeStringElement(r0, 0);
                            v10 |= 1;
                            break;
                        }
                        case 1: {
                            s16 = f0.decodeStringElement(r0, 1);
                            v10 |= 2;
                            break;
                        }
                        case 2: {
                            v8 = f0.decodeLongElement(r0, 2);
                            v10 |= 4;
                            break;
                        }
                        case 3: {
                            s14 = f0.decodeStringElement(r0, 3);
                            v10 |= 8;
                            break;
                        }
                        case 4: {
                            v7 = f0.decodeLongElement(r0, 4);
                            v10 |= 16;
                            break;
                        }
                        case 5: {
                            s13 = f0.decodeStringElement(r0, 5);
                            v10 |= 0x20;
                            break;
                        }
                        case 6: {
                            s12 = f0.decodeStringElement(r0, 6);
                            v10 |= 0x40;
                            break;
                        }
                        case 7: {
                            v11 = f0.decodeIntElement(r0, 7);
                            v10 |= 0x80;
                            break;
                        }
                        case 8: {
                            s15 = f0.decodeStringElement(r0, 8);
                            v10 |= 0x100;
                            break;
                        }
                        case 9: {
                            v9 = f0.decodeLongElement(r0, 9);
                            v10 |= 0x200;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v12);
                        }
                    }
                }
                s5 = s11;
                v2 = v10;
                v3 = v11;
                s6 = s12;
                s7 = s13;
                s8 = s14;
                s9 = s15;
                v4 = v7;
                s10 = s16;
                v5 = v8;
                v6 = v9;
            }
            f0.endStructure(r0);
            return new HomeHotPlaceArticleDTO(v2, s5, s10, v5, s8, v4, s7, s6, v3, s9, v6, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeHotPlaceArticleDTO)object0));
        }

        public final void serialize(l l0, HomeHotPlaceArticleDTO homeHotPlaceArticleDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeHotPlaceArticleDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeHotPlaceArticleDTO.write$Self$app_prodRelease(homeHotPlaceArticleDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceArticleDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceArticleDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String articleRegdt;
    private final String articleTitle;
    private final int commentCnt;
    private final long dataid;
    private final String fldid;
    private final String folderName;
    private final long rank;
    private final String readPerm;
    private final String regdt;
    private final long score;

    static {
        HomeHotPlaceArticleDTO.Companion = new Companion(null);
    }

    public HomeHotPlaceArticleDTO(int v, String s, String s1, long v1, String s2, long v2, String s3, String s4, int v3, String s5, long v4, D0 d00) {
        if(0x3FF != (v & 0x3FF)) {
            t0.throwMissingFieldException(v, 0x3FF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.regdt = s;
        this.fldid = s1;
        this.dataid = v1;
        this.readPerm = s2;
        this.score = v2;
        this.folderName = s3;
        this.articleTitle = s4;
        this.commentCnt = v3;
        this.articleRegdt = s5;
        this.rank = v4;
    }

    public HomeHotPlaceArticleDTO(String s, String s1, long v, String s2, long v1, String s3, String s4, int v2, String s5, long v3) {
        A.checkNotNullParameter(s, "regdt");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "readPerm");
        A.checkNotNullParameter(s3, "folderName");
        A.checkNotNullParameter(s4, "articleTitle");
        A.checkNotNullParameter(s5, "articleRegdt");
        super();
        this.regdt = s;
        this.fldid = s1;
        this.dataid = v;
        this.readPerm = s2;
        this.score = v1;
        this.folderName = s3;
        this.articleTitle = s4;
        this.commentCnt = v2;
        this.articleRegdt = s5;
        this.rank = v3;
    }

    public final String component1() {
        return this.regdt;
    }

    public final long component10() {
        return this.rank;
    }

    public final String component2() {
        return this.fldid;
    }

    public final long component3() {
        return this.dataid;
    }

    public final String component4() {
        return this.readPerm;
    }

    public final long component5() {
        return this.score;
    }

    public final String component6() {
        return this.folderName;
    }

    public final String component7() {
        return this.articleTitle;
    }

    public final int component8() {
        return this.commentCnt;
    }

    public final String component9() {
        return this.articleRegdt;
    }

    public final HomeHotPlaceArticleDTO copy(String s, String s1, long v, String s2, long v1, String s3, String s4, int v2, String s5, long v3) {
        A.checkNotNullParameter(s, "regdt");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "readPerm");
        A.checkNotNullParameter(s3, "folderName");
        A.checkNotNullParameter(s4, "articleTitle");
        A.checkNotNullParameter(s5, "articleRegdt");
        return new HomeHotPlaceArticleDTO(s, s1, v, s2, v1, s3, s4, v2, s5, v3);
    }

    public static HomeHotPlaceArticleDTO copy$default(HomeHotPlaceArticleDTO homeHotPlaceArticleDTO0, String s, String s1, long v, String s2, long v1, String s3, String s4, int v2, String s5, long v3, int v4, Object object0) {
        String s6 = (v4 & 1) == 0 ? s : homeHotPlaceArticleDTO0.regdt;
        String s7 = (v4 & 2) == 0 ? s1 : homeHotPlaceArticleDTO0.fldid;
        long v5 = (v4 & 4) == 0 ? v : homeHotPlaceArticleDTO0.dataid;
        String s8 = (v4 & 8) == 0 ? s2 : homeHotPlaceArticleDTO0.readPerm;
        long v6 = (v4 & 16) == 0 ? v1 : homeHotPlaceArticleDTO0.score;
        String s9 = (v4 & 0x20) == 0 ? s3 : homeHotPlaceArticleDTO0.folderName;
        String s10 = (v4 & 0x40) == 0 ? s4 : homeHotPlaceArticleDTO0.articleTitle;
        int v7 = (v4 & 0x80) == 0 ? v2 : homeHotPlaceArticleDTO0.commentCnt;
        String s11 = (v4 & 0x100) == 0 ? s5 : homeHotPlaceArticleDTO0.articleRegdt;
        return (v4 & 0x200) == 0 ? homeHotPlaceArticleDTO0.copy(s6, s7, v5, s8, v6, s9, s10, v7, s11, v3) : homeHotPlaceArticleDTO0.copy(s6, s7, v5, s8, v6, s9, s10, v7, s11, homeHotPlaceArticleDTO0.rank);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeHotPlaceArticleDTO)) {
            return false;
        }
        if(!A.areEqual(this.regdt, ((HomeHotPlaceArticleDTO)object0).regdt)) {
            return false;
        }
        if(!A.areEqual(this.fldid, ((HomeHotPlaceArticleDTO)object0).fldid)) {
            return false;
        }
        if(this.dataid != ((HomeHotPlaceArticleDTO)object0).dataid) {
            return false;
        }
        if(!A.areEqual(this.readPerm, ((HomeHotPlaceArticleDTO)object0).readPerm)) {
            return false;
        }
        if(this.score != ((HomeHotPlaceArticleDTO)object0).score) {
            return false;
        }
        if(!A.areEqual(this.folderName, ((HomeHotPlaceArticleDTO)object0).folderName)) {
            return false;
        }
        if(!A.areEqual(this.articleTitle, ((HomeHotPlaceArticleDTO)object0).articleTitle)) {
            return false;
        }
        if(this.commentCnt != ((HomeHotPlaceArticleDTO)object0).commentCnt) {
            return false;
        }
        return A.areEqual(this.articleRegdt, ((HomeHotPlaceArticleDTO)object0).articleRegdt) ? this.rank == ((HomeHotPlaceArticleDTO)object0).rank : false;
    }

    public final String getArticleRegdt() {
        return this.articleRegdt;
    }

    public final String getArticleTitle() {
        return this.articleTitle;
    }

    public final int getCommentCnt() {
        return this.commentCnt;
    }

    public final long getDataid() {
        return this.dataid;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getFolderName() {
        return this.folderName;
    }

    public final long getRank() {
        return this.rank;
    }

    public final String getReadPerm() {
        return this.readPerm;
    }

    public final String getRegdt() {
        return this.regdt;
    }

    public final long getScore() {
        return this.score;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.rank) + j0.e(j0.c(this.commentCnt, j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(j0.e(androidx.compose.ui.contentcapture.a.c(j0.e(this.regdt.hashCode() * 0x1F, 0x1F, this.fldid), 0x1F, this.dataid), 0x1F, this.readPerm), 0x1F, this.score), 0x1F, this.folderName), 0x1F, this.articleTitle), 0x1F), 0x1F, this.articleRegdt);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeHotPlaceArticleModel toModel() {
        return new HomeHotPlaceArticleModel(this.fldid, this.dataid, this.articleTitle, this.folderName, this.commentCnt);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("HomeHotPlaceArticleDTO(regdt=", this.regdt, ", fldid=", this.fldid, ", dataid=");
        stringBuilder0.append(this.dataid);
        stringBuilder0.append(", readPerm=");
        stringBuilder0.append(this.readPerm);
        stringBuilder0.append(", score=");
        stringBuilder0.append(this.score);
        stringBuilder0.append(", folderName=");
        z.z(stringBuilder0, this.folderName, ", articleTitle=", this.articleTitle, ", commentCnt=");
        j0.y(this.commentCnt, ", articleRegdt=", this.articleRegdt, ", rank=", stringBuilder0);
        return e.n(this.rank, ")", stringBuilder0);
    }

    public static final void write$Self$app_prodRelease(HomeHotPlaceArticleDTO homeHotPlaceArticleDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, homeHotPlaceArticleDTO0.regdt);
        h0.encodeStringElement(r0, 1, homeHotPlaceArticleDTO0.fldid);
        h0.encodeLongElement(r0, 2, homeHotPlaceArticleDTO0.dataid);
        h0.encodeStringElement(r0, 3, homeHotPlaceArticleDTO0.readPerm);
        h0.encodeLongElement(r0, 4, homeHotPlaceArticleDTO0.score);
        h0.encodeStringElement(r0, 5, homeHotPlaceArticleDTO0.folderName);
        h0.encodeStringElement(r0, 6, homeHotPlaceArticleDTO0.articleTitle);
        h0.encodeIntElement(r0, 7, homeHotPlaceArticleDTO0.commentCnt);
        h0.encodeStringElement(r0, 8, homeHotPlaceArticleDTO0.articleRegdt);
        h0.encodeLongElement(r0, 9, homeHotPlaceArticleDTO0.rank);
    }
}

