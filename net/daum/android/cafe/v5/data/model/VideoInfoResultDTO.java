package net.daum.android.cafe.v5.data.model;

import B.e;
import J8.h;
import J8.j;
import androidx.compose.animation.j0;
import java.util.Map;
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
import kotlinx.serialization.internal.X;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.VideoInfoResultModel;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000267BK\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0012\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r\u00A2\u0006\u0004\b\u000E\u0010\u000FBc\b\u0010\u0012\u0006\u0010\u0010\u001A\u00020\u0006\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0014\u0010\f\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\u0004\b\u000E\u0010\u0013J\b\u0010\u001F\u001A\u00020\u0002H\u0016J\t\u0010 \u001A\u00020\u0004H\u00C6\u0003J\t\u0010!\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0006H\u00C6\u0003J\t\u0010#\u001A\u00020\u0006H\u00C6\u0003J\t\u0010$\u001A\u00020\u0006H\u00C6\u0003J\t\u0010%\u001A\u00020\u000BH\u00C6\u0003J\u0015\u0010&\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\rH\u00C6\u0003J[\u0010\'\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\u00062\b\b\u0002\u0010\n\u001A\u00020\u000B2\u0014\b\u0002\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\rH\u00C6\u0001J\u0013\u0010(\u001A\u00020)2\b\u0010*\u001A\u0004\u0018\u00010+H\u00D6\u0003J\t\u0010,\u001A\u00020\u0006H\u00D6\u0001J\t\u0010-\u001A\u00020\u0004H\u00D6\u0001J%\u0010.\u001A\u00020/2\u0006\u00100\u001A\u00020\u00002\u0006\u00101\u001A\u0002022\u0006\u00103\u001A\u000204H\u0001\u00A2\u0006\u0002\b5R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0017R\u0011\u0010\t\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0017R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u001D\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001E\u00A8\u00068"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/VideoInfoResultDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/VideoInfoResultModel;", "vid", "", "durationSec", "", "width", "height", "rotate", "fileSize", "", "thumbnailUrlMap", "", "<init>", "(Ljava/lang/String;IIIIJLjava/util/Map;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;IIIIJLjava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVid", "()Ljava/lang/String;", "getDurationSec", "()I", "getWidth", "getHeight", "getRotate", "getFileSize", "()J", "getThumbnailUrlMap", "()Ljava/util/Map;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class VideoInfoResultDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/VideoInfoResultDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/VideoInfoResultDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer videoInfoResultDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = videoInfoResultDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.VideoInfoResultDTO", videoInfoResultDTO$$serializer0, 7);
            pluginGeneratedSerialDescriptor0.addElement("vid", false);
            pluginGeneratedSerialDescriptor0.addElement("durationSec", false);
            pluginGeneratedSerialDescriptor0.addElement("width", false);
            pluginGeneratedSerialDescriptor0.addElement("height", false);
            pluginGeneratedSerialDescriptor0.addElement("rotate", false);
            pluginGeneratedSerialDescriptor0.addElement("fileSize", false);
            pluginGeneratedSerialDescriptor0.addElement("thumbnailUrlMap", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = VideoInfoResultDTO.$childSerializers;
            return new b[]{I0.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE, d0.INSTANCE, arr_l[6].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final VideoInfoResultDTO deserialize(j j0) {
            long v10;
            int v9;
            int v8;
            int v7;
            int v6;
            int v5;
            String s1;
            Map map0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = VideoInfoResultDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                int v = f0.decodeIntElement(r0, 1);
                int v1 = f0.decodeIntElement(r0, 2);
                int v2 = f0.decodeIntElement(r0, 3);
                int v3 = f0.decodeIntElement(r0, 4);
                long v4 = f0.decodeLongElement(r0, 5);
                map0 = (Map)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), null);
                s1 = s;
                v5 = 0x7F;
                v6 = v2;
                v7 = v3;
                v8 = v1;
                v9 = v;
                v10 = v4;
            }
            else {
                int v11 = 0;
                int v12 = 0;
                String s2 = null;
                long v13 = 0L;
                int v14 = 0;
                int v15 = 0;
                Map map1 = null;
                int v16 = 0;
                boolean z = true;
                while(z) {
                    int v17 = f0.decodeElementIndex(r0);
                    switch(v17) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v11 |= 1;
                            s2 = f0.decodeStringElement(r0, 0);
                            break;
                        }
                        case 1: {
                            v12 = f0.decodeIntElement(r0, 1);
                            v11 |= 2;
                            break;
                        }
                        case 2: {
                            v15 = f0.decodeIntElement(r0, 2);
                            v11 |= 4;
                            break;
                        }
                        case 3: {
                            v16 = f0.decodeIntElement(r0, 3);
                            v11 |= 8;
                            break;
                        }
                        case 4: {
                            v14 = f0.decodeIntElement(r0, 4);
                            v11 |= 16;
                            break;
                        }
                        case 5: {
                            v13 = f0.decodeLongElement(r0, 5);
                            v11 |= 0x20;
                            break;
                        }
                        case 6: {
                            map1 = (Map)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), map1);
                            v11 |= 0x40;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v17);
                        }
                    }
                }
                v5 = v11;
                map0 = map1;
                v6 = v16;
                v7 = v14;
                v8 = v15;
                v9 = v12;
                s1 = s2;
                v10 = v13;
            }
            f0.endStructure(r0);
            return new VideoInfoResultDTO(v5, s1, v9, v8, v6, v7, v10, map0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((VideoInfoResultDTO)object0));
        }

        public final void serialize(J8.l l0, VideoInfoResultDTO videoInfoResultDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(videoInfoResultDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            VideoInfoResultDTO.write$Self$app_prodRelease(videoInfoResultDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/VideoInfoResultDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/VideoInfoResultDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final int durationSec;
    private final long fileSize;
    private final int height;
    private final int rotate;
    private final Map thumbnailUrlMap;
    private final String vid;
    private final int width;

    static {
        VideoInfoResultDTO.Companion = new Companion(null);
        VideoInfoResultDTO.$stable = 8;
        d d0 = new d(13);
        VideoInfoResultDTO.$childSerializers = new l[]{null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, d0)};
    }

    public VideoInfoResultDTO(int v, String s, int v1, int v2, int v3, int v4, long v5, Map map0, D0 d00) {
        if(0x7F != (v & 0x7F)) {
            t0.throwMissingFieldException(v, 0x7F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.vid = s;
        this.durationSec = v1;
        this.width = v2;
        this.height = v3;
        this.rotate = v4;
        this.fileSize = v5;
        this.thumbnailUrlMap = map0;
    }

    public VideoInfoResultDTO(String s, int v, int v1, int v2, int v3, long v4, Map map0) {
        A.checkNotNullParameter(s, "vid");
        A.checkNotNullParameter(map0, "thumbnailUrlMap");
        super();
        this.vid = s;
        this.durationSec = v;
        this.width = v1;
        this.height = v2;
        this.rotate = v3;
        this.fileSize = v4;
        this.thumbnailUrlMap = map0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new X(I0.INSTANCE, I0.INSTANCE);
    }

    public final String component1() {
        return this.vid;
    }

    public final int component2() {
        return this.durationSec;
    }

    public final int component3() {
        return this.width;
    }

    public final int component4() {
        return this.height;
    }

    public final int component5() {
        return this.rotate;
    }

    public final long component6() {
        return this.fileSize;
    }

    public final Map component7() {
        return this.thumbnailUrlMap;
    }

    public final VideoInfoResultDTO copy(String s, int v, int v1, int v2, int v3, long v4, Map map0) {
        A.checkNotNullParameter(s, "vid");
        A.checkNotNullParameter(map0, "thumbnailUrlMap");
        return new VideoInfoResultDTO(s, v, v1, v2, v3, v4, map0);
    }

    public static VideoInfoResultDTO copy$default(VideoInfoResultDTO videoInfoResultDTO0, String s, int v, int v1, int v2, int v3, long v4, Map map0, int v5, Object object0) {
        String s1 = (v5 & 1) == 0 ? s : videoInfoResultDTO0.vid;
        int v6 = (v5 & 2) == 0 ? v : videoInfoResultDTO0.durationSec;
        int v7 = (v5 & 4) == 0 ? v1 : videoInfoResultDTO0.width;
        int v8 = (v5 & 8) == 0 ? v2 : videoInfoResultDTO0.height;
        int v9 = (v5 & 16) == 0 ? v3 : videoInfoResultDTO0.rotate;
        long v10 = (v5 & 0x20) == 0 ? v4 : videoInfoResultDTO0.fileSize;
        return (v5 & 0x40) == 0 ? videoInfoResultDTO0.copy(s1, v6, v7, v8, v9, v10, map0) : videoInfoResultDTO0.copy(s1, v6, v7, v8, v9, v10, videoInfoResultDTO0.thumbnailUrlMap);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof VideoInfoResultDTO)) {
            return false;
        }
        if(!A.areEqual(this.vid, ((VideoInfoResultDTO)object0).vid)) {
            return false;
        }
        if(this.durationSec != ((VideoInfoResultDTO)object0).durationSec) {
            return false;
        }
        if(this.width != ((VideoInfoResultDTO)object0).width) {
            return false;
        }
        if(this.height != ((VideoInfoResultDTO)object0).height) {
            return false;
        }
        if(this.rotate != ((VideoInfoResultDTO)object0).rotate) {
            return false;
        }
        return this.fileSize == ((VideoInfoResultDTO)object0).fileSize ? A.areEqual(this.thumbnailUrlMap, ((VideoInfoResultDTO)object0).thumbnailUrlMap) : false;
    }

    public final int getDurationSec() {
        return this.durationSec;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getRotate() {
        return this.rotate;
    }

    public final Map getThumbnailUrlMap() {
        return this.thumbnailUrlMap;
    }

    public final String getVid() {
        return this.vid;
    }

    public final int getWidth() {
        return this.width;
    }

    @Override
    public int hashCode() {
        return this.thumbnailUrlMap.hashCode() + androidx.compose.ui.contentcapture.a.c(j0.c(this.rotate, j0.c(this.height, j0.c(this.width, j0.c(this.durationSec, this.vid.hashCode() * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F), 0x1F, this.fileSize);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public VideoInfoResultModel toModel() {
        return new VideoInfoResultModel(this.vid, this.durationSec, this.width, this.height, this.rotate, this.fileSize, this.thumbnailUrlMap);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.v("VideoInfoResultDTO(vid=", this.durationSec, this.vid, ", durationSec=", ", width=");
        e.D(stringBuilder0, this.width, ", height=", this.height, ", rotate=");
        stringBuilder0.append(this.rotate);
        stringBuilder0.append(", fileSize=");
        stringBuilder0.append(this.fileSize);
        stringBuilder0.append(", thumbnailUrlMap=");
        stringBuilder0.append(this.thumbnailUrlMap);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(VideoInfoResultDTO videoInfoResultDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, videoInfoResultDTO0.vid);
        h0.encodeIntElement(r0, 1, videoInfoResultDTO0.durationSec);
        h0.encodeIntElement(r0, 2, videoInfoResultDTO0.width);
        h0.encodeIntElement(r0, 3, videoInfoResultDTO0.height);
        h0.encodeIntElement(r0, 4, videoInfoResultDTO0.rotate);
        h0.encodeLongElement(r0, 5, videoInfoResultDTO0.fileSize);
        h0.encodeSerializableElement(r0, 6, ((kotlinx.serialization.h)VideoInfoResultDTO.$childSerializers[6].getValue()), videoInfoResultDTO0.thumbnailUrlMap);
    }
}

