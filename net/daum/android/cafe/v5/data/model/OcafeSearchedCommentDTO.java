package net.daum.android.cafe.v5.data.model;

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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.SearchedCommentModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00029:B\u0087\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\u0006\u0010\t\u001A\u00020\u0004\u0012\u0006\u0010\n\u001A\u00020\u0004\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000E\u001A\u00020\u0004\u0012\u0006\u0010\u000F\u001A\u00020\u0004\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0013\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018B\u00AB\u0001\b\u0010\u0012\u0006\u0010\u0019\u001A\u00020\u0011\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\b\u0010\u001A\u001A\u0004\u0018\u00010\u001B\u00A2\u0006\u0004\b\u0017\u0010\u001CJ\b\u00100\u001A\u00020\u0002H\u0016J%\u00101\u001A\u0002022\u0006\u00103\u001A\u00020\u00002\u0006\u00104\u001A\u0002052\u0006\u00106\u001A\u000207H\u0001\u00A2\u0006\u0002\b8R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001ER\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\b\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001ER\u0011\u0010\t\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001ER\u0011\u0010\n\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001ER\u0011\u0010\u000B\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u001ER\u0013\u0010\f\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001ER\u0013\u0010\r\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u001ER\u0011\u0010\u000E\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\u001ER\u0011\u0010\u000F\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010\u001ER\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0011\u0010\u0014\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010-R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010/\u00A8\u0006;"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeSearchedCommentDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SearchedCommentModel;", "commentId", "", "postId", "tableId", "", "tableName", "title", "content", "url", "imageUrl", "emoticonUrl", "postUrl", "nickname", "recommendCount", "", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "isNew", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCommentId", "()Ljava/lang/String;", "getPostId", "getTableId", "()J", "getTableName", "getTitle", "getContent", "getUrl", "getImageUrl", "getEmoticonUrl", "getPostUrl", "getNickname", "getRecommendCount", "()I", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "()Z", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeSearchedCommentDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeSearchedCommentDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedCommentDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeSearchedCommentDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeSearchedCommentDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeSearchedCommentDTO", ocafeSearchedCommentDTO$$serializer0, 15);
            pluginGeneratedSerialDescriptor0.addElement("commentId", false);
            pluginGeneratedSerialDescriptor0.addElement("postId", false);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("tableName", false);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("url", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", true);
            pluginGeneratedSerialDescriptor0.addElement("emoticonUrl", true);
            pluginGeneratedSerialDescriptor0.addElement("postUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("nickname", false);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("updatedAt", false);
            pluginGeneratedSerialDescriptor0.addElement("isNew", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OcafeSearchedCommentDTO.$childSerializers;
            return new b[]{I0.INSTANCE, I0.INSTANCE, d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I8.a.getNullable(I0.INSTANCE), I8.a.getNullable(I0.INSTANCE), I0.INSTANCE, I0.INSTANCE, S.INSTANCE, arr_l[12].getValue(), arr_l[13].getValue(), i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeSearchedCommentDTO deserialize(j j0) {
            long v4;
            String s19;
            String s18;
            int v3;
            String s17;
            String s16;
            String s15;
            String s14;
            String s13;
            String s12;
            String s11;
            String s10;
            int v2;
            boolean z;
            OffsetDateTime offsetDateTime2;
            OffsetDateTime offsetDateTime1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafeSearchedCommentDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                long v = f0.decodeLongElement(r0, 2);
                String s2 = f0.decodeStringElement(r0, 3);
                String s3 = f0.decodeStringElement(r0, 4);
                String s4 = f0.decodeStringElement(r0, 5);
                String s5 = f0.decodeStringElement(r0, 6);
                String s6 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, null);
                String s7 = (String)f0.decodeNullableSerializableElement(r0, 8, I0.INSTANCE, null);
                String s8 = f0.decodeStringElement(r0, 9);
                String s9 = f0.decodeStringElement(r0, 10);
                int v1 = f0.decodeIntElement(r0, 11);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 12, ((kotlinx.serialization.a)arr_l[12].getValue()), null);
                offsetDateTime1 = (OffsetDateTime)f0.decodeSerializableElement(r0, 13, ((kotlinx.serialization.a)arr_l[13].getValue()), null);
                offsetDateTime2 = offsetDateTime0;
                z = f0.decodeBooleanElement(r0, 14);
                v2 = v1;
                s10 = s7;
                s11 = s8;
                s12 = s6;
                s13 = s5;
                s14 = s4;
                s15 = s2;
                s16 = s9;
                s17 = s3;
                v3 = 0x7FFF;
                s18 = s;
                s19 = s1;
                v4 = v;
            }
            else {
                String s20 = null;
                boolean z1 = false;
                int v5 = 0;
                int v6 = 0;
                String s21 = null;
                String s22 = null;
                OffsetDateTime offsetDateTime3 = null;
                OffsetDateTime offsetDateTime4 = null;
                String s23 = null;
                String s24 = null;
                String s25 = null;
                String s26 = null;
                String s27 = null;
                long v7 = 0L;
                String s28 = null;
                String s29 = null;
                boolean z2 = true;
                while(z2) {
                    int v8 = f0.decodeElementIndex(r0);
                    switch(v8) {
                        case -1: {
                            z2 = false;
                            break;
                        }
                        case 0: {
                            v5 |= 1;
                            s20 = f0.decodeStringElement(r0, 0);
                            break;
                        }
                        case 1: {
                            s28 = f0.decodeStringElement(r0, 1);
                            v5 |= 2;
                            break;
                        }
                        case 2: {
                            v7 = f0.decodeLongElement(r0, 2);
                            v5 |= 4;
                            break;
                        }
                        case 3: {
                            s29 = f0.decodeStringElement(r0, 3);
                            v5 |= 8;
                            break;
                        }
                        case 4: {
                            s23 = f0.decodeStringElement(r0, 4);
                            v5 |= 16;
                            break;
                        }
                        case 5: {
                            s24 = f0.decodeStringElement(r0, 5);
                            v5 |= 0x20;
                            break;
                        }
                        case 6: {
                            s25 = f0.decodeStringElement(r0, 6);
                            v5 |= 0x40;
                            break;
                        }
                        case 7: {
                            s21 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, s21);
                            v5 |= 0x80;
                            break;
                        }
                        case 8: {
                            s22 = (String)f0.decodeNullableSerializableElement(r0, 8, I0.INSTANCE, s22);
                            v5 |= 0x100;
                            break;
                        }
                        case 9: {
                            s26 = f0.decodeStringElement(r0, 9);
                            v5 |= 0x200;
                            break;
                        }
                        case 10: {
                            s27 = f0.decodeStringElement(r0, 10);
                            v5 |= 0x400;
                            break;
                        }
                        case 11: {
                            v6 = f0.decodeIntElement(r0, 11);
                            v5 |= 0x800;
                            break;
                        }
                        case 12: {
                            offsetDateTime4 = (OffsetDateTime)f0.decodeSerializableElement(r0, 12, ((kotlinx.serialization.a)arr_l[12].getValue()), offsetDateTime4);
                            v5 |= 0x1000;
                            break;
                        }
                        case 13: {
                            offsetDateTime3 = (OffsetDateTime)f0.decodeSerializableElement(r0, 13, ((kotlinx.serialization.a)arr_l[13].getValue()), offsetDateTime3);
                            v5 |= 0x2000;
                            break;
                        }
                        case 14: {
                            z1 = f0.decodeBooleanElement(r0, 14);
                            v5 |= 0x4000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v8);
                        }
                    }
                }
                s12 = s21;
                s10 = s22;
                z = z1;
                offsetDateTime1 = offsetDateTime3;
                v3 = v5;
                offsetDateTime2 = offsetDateTime4;
                s18 = s20;
                s19 = s28;
                s15 = s29;
                s17 = s23;
                s14 = s24;
                s13 = s25;
                s11 = s26;
                s16 = s27;
                v2 = v6;
                v4 = v7;
            }
            f0.endStructure(r0);
            return new OcafeSearchedCommentDTO(v3, s18, s19, v4, s15, s17, s14, s13, s12, s10, s11, s16, v2, offsetDateTime2, offsetDateTime1, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafeSearchedCommentDTO)object0));
        }

        public final void serialize(J8.l l0, OcafeSearchedCommentDTO ocafeSearchedCommentDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeSearchedCommentDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeSearchedCommentDTO.write$Self$app_prodRelease(ocafeSearchedCommentDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeSearchedCommentDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedCommentDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String commentId;
    private final String content;
    private final OffsetDateTime createdAt;
    private final String emoticonUrl;
    private final String imageUrl;
    private final boolean isNew;
    private final String nickname;
    private final String postId;
    private final String postUrl;
    private final int recommendCount;
    private final long tableId;
    private final String tableName;
    private final String title;
    private final OffsetDateTime updatedAt;
    private final String url;

    static {
        OcafeSearchedCommentDTO.Companion = new Companion(null);
        OcafeSearchedCommentDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(21);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.a a1 = new net.daum.android.cafe.v5.data.model.a(22);
        OcafeSearchedCommentDTO.$childSerializers = new l[]{null, null, null, null, null, null, null, null, null, null, null, null, l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, a1), null};
    }

    public OcafeSearchedCommentDTO(int v, String s, String s1, long v1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v2, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, D0 d00) {
        if(0x7E7F != (v & 0x7E7F)) {
            t0.throwMissingFieldException(v, 0x7E7F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.commentId = s;
        this.postId = s1;
        this.tableId = v1;
        this.tableName = s2;
        this.title = s3;
        this.content = s4;
        this.url = s5;
        this.imageUrl = (v & 0x80) == 0 ? null : s6;
        this.emoticonUrl = (v & 0x100) == 0 ? null : s7;
        this.postUrl = s8;
        this.nickname = s9;
        this.recommendCount = v2;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.isNew = z;
    }

    public OcafeSearchedCommentDTO(String s, String s1, long v, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "tableName");
        A.checkNotNullParameter(s3, "title");
        A.checkNotNullParameter(s4, "content");
        A.checkNotNullParameter(s5, "url");
        A.checkNotNullParameter(s8, "postUrl");
        A.checkNotNullParameter(s9, "nickname");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        super();
        this.commentId = s;
        this.postId = s1;
        this.tableId = v;
        this.tableName = s2;
        this.title = s3;
        this.content = s4;
        this.url = s5;
        this.imageUrl = s6;
        this.emoticonUrl = s7;
        this.postUrl = s8;
        this.nickname = s9;
        this.recommendCount = v1;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.isNew = z;
    }

    public OcafeSearchedCommentDTO(String s, String s1, long v, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, int v2, s s10) {
        this(s, s1, v, s2, s3, s4, s5, ((v2 & 0x80) == 0 ? s6 : null), ((v2 & 0x100) == 0 ? s7 : null), s8, s9, v1, offsetDateTime0, offsetDateTime1, z);
    }

    private static final b _childSerializers$_anonymous_() {
        return new o();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return new o();
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getContent() {
        return this.content;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final String getEmoticonUrl() {
        return this.emoticonUrl;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getPostUrl() {
        return this.postUrl;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public SearchedCommentModel toModel() {
        String s = this.imageUrl == null ? "" : this.imageUrl;
        return this.emoticonUrl == null ? new SearchedCommentModel(this.commentId, this.postId, this.tableId, this.tableName, this.title, this.content, this.url, s, "", this.postUrl, this.nickname, this.recommendCount, this.createdAt, this.updatedAt, this.isNew) : new SearchedCommentModel(this.commentId, this.postId, this.tableId, this.tableName, this.title, this.content, this.url, s, this.emoticonUrl, this.postUrl, this.nickname, this.recommendCount, this.createdAt, this.updatedAt, this.isNew);
    }

    public static final void write$Self$app_prodRelease(OcafeSearchedCommentDTO ocafeSearchedCommentDTO0, h h0, r r0) {
        l[] arr_l = OcafeSearchedCommentDTO.$childSerializers;
        h0.encodeStringElement(r0, 0, ocafeSearchedCommentDTO0.commentId);
        h0.encodeStringElement(r0, 1, ocafeSearchedCommentDTO0.postId);
        h0.encodeLongElement(r0, 2, ocafeSearchedCommentDTO0.tableId);
        h0.encodeStringElement(r0, 3, ocafeSearchedCommentDTO0.tableName);
        h0.encodeStringElement(r0, 4, ocafeSearchedCommentDTO0.title);
        h0.encodeStringElement(r0, 5, ocafeSearchedCommentDTO0.content);
        h0.encodeStringElement(r0, 6, ocafeSearchedCommentDTO0.url);
        if(h0.shouldEncodeElementDefault(r0, 7) || ocafeSearchedCommentDTO0.imageUrl != null) {
            h0.encodeNullableSerializableElement(r0, 7, I0.INSTANCE, ocafeSearchedCommentDTO0.imageUrl);
        }
        if(h0.shouldEncodeElementDefault(r0, 8) || ocafeSearchedCommentDTO0.emoticonUrl != null) {
            h0.encodeNullableSerializableElement(r0, 8, I0.INSTANCE, ocafeSearchedCommentDTO0.emoticonUrl);
        }
        h0.encodeStringElement(r0, 9, ocafeSearchedCommentDTO0.postUrl);
        h0.encodeStringElement(r0, 10, ocafeSearchedCommentDTO0.nickname);
        h0.encodeIntElement(r0, 11, ocafeSearchedCommentDTO0.recommendCount);
        h0.encodeSerializableElement(r0, 12, ((kotlinx.serialization.h)arr_l[12].getValue()), ocafeSearchedCommentDTO0.createdAt);
        h0.encodeSerializableElement(r0, 13, ((kotlinx.serialization.h)arr_l[13].getValue()), ocafeSearchedCommentDTO0.updatedAt);
        h0.encodeBooleanElement(r0, 14, ocafeSearchedCommentDTO0.isNew);
    }
}

