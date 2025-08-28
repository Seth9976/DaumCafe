package com.kakao.kandinsky.mosaic.contract;

import B.e;
import O.i;
import O.l;
import O.r;
import android.graphics.Matrix;
import com.kakao.kandinsky.core.kdphoto.Blur.Type;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Mosaic;
import com.kakao.kandinsky.mosaic.ViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0011\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000B\f\r\u000E\u000F\u0010\u0011\u0012\u0082\u0001\u0011\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001A\u001B\u001C\u001D\u001E\u001F !\"#¨\u0006$"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "", "Cancel", "ChangeBlurType", "ChangeIntensity", "ChangeMosaicType", "ChangeViewType", "ClearMosaic", "ClickEmptyArea", "DeleteSelectedBlur", "DeleteSelectedMosaic", "Init", "MoveSelectBlur", "MoveSelectMosaic", "ScaleNRotateSelectBlur", "ScaleNRotateSelectMosaic", "SelectMosaic", "UpdateContentBounds", "UpdatePhoto", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$Cancel;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ChangeBlurType;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ChangeIntensity;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ChangeMosaicType;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ChangeViewType;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ClearMosaic;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ClickEmptyArea;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$DeleteSelectedBlur;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$DeleteSelectedMosaic;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$Init;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$MoveSelectBlur;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$MoveSelectMosaic;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ScaleNRotateSelectBlur;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ScaleNRotateSelectMosaic;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$SelectMosaic;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$UpdatePhoto;", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface MosaicIntent {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$Cancel;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Cancel implements MosaicIntent {
        public static final int $stable;
        public static final Cancel INSTANCE;

        static {
            Cancel.INSTANCE = new Cancel();
        }

        private Cancel() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Cancel;
        }

        @Override
        public int hashCode() {
            return 0x8CC400B4;
        }

        @Override
        public String toString() {
            return "Cancel";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ChangeBlurType;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "type", "Lcom/kakao/kandinsky/core/kdphoto/Blur$Type;", "(Lcom/kakao/kandinsky/core/kdphoto/Blur$Type;)V", "getType", "()Lcom/kakao/kandinsky/core/kdphoto/Blur$Type;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeBlurType implements MosaicIntent {
        public static final int $stable;
        private final Type type;

        public ChangeBlurType(Type blur$Type0) {
            A.checkNotNullParameter(blur$Type0, "type");
            super();
            this.type = blur$Type0;
        }

        public final Type component1() {
            return this.type;
        }

        public final ChangeBlurType copy(Type blur$Type0) {
            A.checkNotNullParameter(blur$Type0, "type");
            return new ChangeBlurType(blur$Type0);
        }

        public static ChangeBlurType copy$default(ChangeBlurType mosaicIntent$ChangeBlurType0, Type blur$Type0, int v, Object object0) {
            if((v & 1) != 0) {
                blur$Type0 = mosaicIntent$ChangeBlurType0.type;
            }
            return mosaicIntent$ChangeBlurType0.copy(blur$Type0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeBlurType ? this.type == ((ChangeBlurType)object0).type : false;
        }

        public final Type getType() {
            return this.type;
        }

        @Override
        public int hashCode() {
            return this.type.hashCode();
        }

        @Override
        public String toString() {
            return "ChangeBlurType(type=" + this.type + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ChangeIntensity;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "offset", "", "(F)V", "getOffset", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeIntensity implements MosaicIntent {
        public static final int $stable;
        private final float offset;

        public ChangeIntensity(float f) {
            super();
            this.offset = f;
        }

        public final float component1() {
            return this.offset;
        }

        public final ChangeIntensity copy(float f) {
            return new ChangeIntensity(f);
        }

        public static ChangeIntensity copy$default(ChangeIntensity mosaicIntent$ChangeIntensity0, float f, int v, Object object0) {
            if((v & 1) != 0) {
                f = mosaicIntent$ChangeIntensity0.offset;
            }
            return mosaicIntent$ChangeIntensity0.copy(f);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeIntensity ? Float.compare(this.offset, ((ChangeIntensity)object0).offset) == 0 : false;
        }

        public final float getOffset() {
            return this.offset;
        }

        @Override
        public int hashCode() {
            return Float.hashCode(this.offset);
        }

        @Override
        public String toString() {
            return "ChangeIntensity(offset=" + this.offset + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ChangeMosaicType;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "type", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;)V", "getType", "()Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeMosaicType implements MosaicIntent {
        public static final int $stable;
        private final com.kakao.kandinsky.core.kdphoto.Mosaic.Type type;

        public ChangeMosaicType(com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type0) {
            A.checkNotNullParameter(mosaic$Type0, "type");
            super();
            this.type = mosaic$Type0;
        }

        public final com.kakao.kandinsky.core.kdphoto.Mosaic.Type component1() {
            return this.type;
        }

        public final ChangeMosaicType copy(com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type0) {
            A.checkNotNullParameter(mosaic$Type0, "type");
            return new ChangeMosaicType(mosaic$Type0);
        }

        public static ChangeMosaicType copy$default(ChangeMosaicType mosaicIntent$ChangeMosaicType0, com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type0, int v, Object object0) {
            if((v & 1) != 0) {
                mosaic$Type0 = mosaicIntent$ChangeMosaicType0.type;
            }
            return mosaicIntent$ChangeMosaicType0.copy(mosaic$Type0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeMosaicType ? this.type == ((ChangeMosaicType)object0).type : false;
        }

        public final com.kakao.kandinsky.core.kdphoto.Mosaic.Type getType() {
            return this.type;
        }

        @Override
        public int hashCode() {
            return this.type.hashCode();
        }

        @Override
        public String toString() {
            return "ChangeMosaicType(type=" + this.type + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ChangeViewType;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "viewType", "Lcom/kakao/kandinsky/mosaic/ViewType;", "(Lcom/kakao/kandinsky/mosaic/ViewType;)V", "getViewType", "()Lcom/kakao/kandinsky/mosaic/ViewType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeViewType implements MosaicIntent {
        public static final int $stable;
        private final ViewType viewType;

        public ChangeViewType(ViewType viewType0) {
            A.checkNotNullParameter(viewType0, "viewType");
            super();
            this.viewType = viewType0;
        }

        public final ViewType component1() {
            return this.viewType;
        }

        public final ChangeViewType copy(ViewType viewType0) {
            A.checkNotNullParameter(viewType0, "viewType");
            return new ChangeViewType(viewType0);
        }

        public static ChangeViewType copy$default(ChangeViewType mosaicIntent$ChangeViewType0, ViewType viewType0, int v, Object object0) {
            if((v & 1) != 0) {
                viewType0 = mosaicIntent$ChangeViewType0.viewType;
            }
            return mosaicIntent$ChangeViewType0.copy(viewType0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeViewType ? this.viewType == ((ChangeViewType)object0).viewType : false;
        }

        public final ViewType getViewType() {
            return this.viewType;
        }

        @Override
        public int hashCode() {
            return this.viewType.hashCode();
        }

        @Override
        public String toString() {
            return "ChangeViewType(viewType=" + this.viewType + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ClearMosaic;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ClearMosaic implements MosaicIntent {
        public static final int $stable;
        public static final ClearMosaic INSTANCE;

        static {
            ClearMosaic.INSTANCE = new ClearMosaic();
        }

        private ClearMosaic() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof ClearMosaic;
        }

        @Override
        public int hashCode() {
            return 0xFAFEA33D;
        }

        @Override
        public String toString() {
            return "ClearMosaic";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001A\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001D\u0010\u000B\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001A\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0010\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001A\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001D\u0010\u0003\u001A\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001A\u0004\b\u0018\u0010\u0007\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\u0019"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ClickEmptyArea;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "LO/i;", "offset", "<init>", "(JLkotlin/jvm/internal/s;)V", "component1-F1C5BW0", "()J", "component1", "copy-k-4lQ0M", "(J)Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ClickEmptyArea;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getOffset-F1C5BW0", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ClickEmptyArea implements MosaicIntent {
        public static final int $stable;
        private final long offset;

        private ClickEmptyArea(long v) {
            super();
            this.offset = v;
        }

        public ClickEmptyArea(long v, s s0) {
            this(v);
        }

        public final long component1-F1C5BW0() {
            return this.offset;
        }

        public final ClickEmptyArea copy-k-4lQ0M(long v) {
            return new ClickEmptyArea(v, null);
        }

        public static ClickEmptyArea copy-k-4lQ0M$default(ClickEmptyArea mosaicIntent$ClickEmptyArea0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = mosaicIntent$ClickEmptyArea0.offset;
            }
            return mosaicIntent$ClickEmptyArea0.copy-k-4lQ0M(v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ClickEmptyArea ? i.equals-impl0(this.offset, ((ClickEmptyArea)object0).offset) : false;
        }

        public final long getOffset-F1C5BW0() {
            return this.offset;
        }

        @Override
        public int hashCode() {
            return i.hashCode-impl(this.offset);
        }

        @Override
        public String toString() {
            return e.o("ClickEmptyArea(offset=", i.toString-impl(this.offset), ")");
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$DeleteSelectedBlur;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "blur", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "(Lcom/kakao/kandinsky/core/kdphoto/Blur;)V", "getBlur", "()Lcom/kakao/kandinsky/core/kdphoto/Blur;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class DeleteSelectedBlur implements MosaicIntent {
        public static final int $stable;
        private final Blur blur;

        public DeleteSelectedBlur(Blur blur0) {
            A.checkNotNullParameter(blur0, "blur");
            super();
            this.blur = blur0;
        }

        public final Blur component1() {
            return this.blur;
        }

        public final DeleteSelectedBlur copy(Blur blur0) {
            A.checkNotNullParameter(blur0, "blur");
            return new DeleteSelectedBlur(blur0);
        }

        public static DeleteSelectedBlur copy$default(DeleteSelectedBlur mosaicIntent$DeleteSelectedBlur0, Blur blur0, int v, Object object0) {
            if((v & 1) != 0) {
                blur0 = mosaicIntent$DeleteSelectedBlur0.blur;
            }
            return mosaicIntent$DeleteSelectedBlur0.copy(blur0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof DeleteSelectedBlur ? A.areEqual(this.blur, ((DeleteSelectedBlur)object0).blur) : false;
        }

        public final Blur getBlur() {
            return this.blur;
        }

        @Override
        public int hashCode() {
            return this.blur.hashCode();
        }

        @Override
        public String toString() {
            return "DeleteSelectedBlur(blur=" + this.blur + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$DeleteSelectedMosaic;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "mosaic", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic;)V", "getMosaic", "()Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class DeleteSelectedMosaic implements MosaicIntent {
        public static final int $stable;
        private final Mosaic mosaic;

        public DeleteSelectedMosaic(Mosaic mosaic0) {
            A.checkNotNullParameter(mosaic0, "mosaic");
            super();
            this.mosaic = mosaic0;
        }

        public final Mosaic component1() {
            return this.mosaic;
        }

        public final DeleteSelectedMosaic copy(Mosaic mosaic0) {
            A.checkNotNullParameter(mosaic0, "mosaic");
            return new DeleteSelectedMosaic(mosaic0);
        }

        public static DeleteSelectedMosaic copy$default(DeleteSelectedMosaic mosaicIntent$DeleteSelectedMosaic0, Mosaic mosaic0, int v, Object object0) {
            if((v & 1) != 0) {
                mosaic0 = mosaicIntent$DeleteSelectedMosaic0.mosaic;
            }
            return mosaicIntent$DeleteSelectedMosaic0.copy(mosaic0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof DeleteSelectedMosaic ? A.areEqual(this.mosaic, ((DeleteSelectedMosaic)object0).mosaic) : false;
        }

        public final Mosaic getMosaic() {
            return this.mosaic;
        }

        @Override
        public int hashCode() {
            return this.mosaic.hashCode();
        }

        @Override
        public String toString() {
            return "DeleteSelectedMosaic(mosaic=" + this.mosaic + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$Init;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Init implements MosaicIntent {
        public static final int $stable;
        public static final Init INSTANCE;

        static {
            Init.INSTANCE = new Init();
        }

        private Init() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Init;
        }

        @Override
        public int hashCode() {
            return 0x755E7DCA;
        }

        @Override
        public String toString() {
            return "Init";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001A\u00020\u0004HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000BJ\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001AR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001B\u001A\u0004\b\u001C\u0010\tR\u001D\u0010\u0005\u001A\u00020\u00048\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u001D\u001A\u0004\b\u001E\u0010\u000B\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\u001F"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$MoveSelectBlur;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "blur", "LO/i;", "offset", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/Blur;JLkotlin/jvm/internal/s;)V", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/Blur;", "component2-F1C5BW0", "()J", "component2", "copy-Uv8p0NA", "(Lcom/kakao/kandinsky/core/kdphoto/Blur;J)Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$MoveSelectBlur;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "getBlur", "J", "getOffset-F1C5BW0", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class MoveSelectBlur implements MosaicIntent {
        public static final int $stable;
        private final Blur blur;
        private final long offset;

        private MoveSelectBlur(Blur blur0, long v) {
            A.checkNotNullParameter(blur0, "blur");
            super();
            this.blur = blur0;
            this.offset = v;
        }

        public MoveSelectBlur(Blur blur0, long v, s s0) {
            this(blur0, v);
        }

        public final Blur component1() {
            return this.blur;
        }

        public final long component2-F1C5BW0() {
            return this.offset;
        }

        public final MoveSelectBlur copy-Uv8p0NA(Blur blur0, long v) {
            A.checkNotNullParameter(blur0, "blur");
            return new MoveSelectBlur(blur0, v, null);
        }

        public static MoveSelectBlur copy-Uv8p0NA$default(MoveSelectBlur mosaicIntent$MoveSelectBlur0, Blur blur0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                blur0 = mosaicIntent$MoveSelectBlur0.blur;
            }
            if((v1 & 2) != 0) {
                v = mosaicIntent$MoveSelectBlur0.offset;
            }
            return mosaicIntent$MoveSelectBlur0.copy-Uv8p0NA(blur0, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof MoveSelectBlur)) {
                return false;
            }
            return A.areEqual(this.blur, ((MoveSelectBlur)object0).blur) ? i.equals-impl0(this.offset, ((MoveSelectBlur)object0).offset) : false;
        }

        public final Blur getBlur() {
            return this.blur;
        }

        public final long getOffset-F1C5BW0() {
            return this.offset;
        }

        @Override
        public int hashCode() {
            return i.hashCode-impl(this.offset) + this.blur.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            String s = i.toString-impl(this.offset);
            return "MoveSelectBlur(blur=" + this.blur + ", offset=" + s + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001A\u00020\u0004HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000BJ\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001AR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001B\u001A\u0004\b\u001C\u0010\tR\u001D\u0010\u0005\u001A\u00020\u00048\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u001D\u001A\u0004\b\u001E\u0010\u000B\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\u001F"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$MoveSelectMosaic;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "mosaic", "LO/i;", "offset", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic;JLkotlin/jvm/internal/s;)V", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "component2-F1C5BW0", "()J", "component2", "copy-Uv8p0NA", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic;J)Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$MoveSelectMosaic;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "getMosaic", "J", "getOffset-F1C5BW0", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class MoveSelectMosaic implements MosaicIntent {
        public static final int $stable;
        private final Mosaic mosaic;
        private final long offset;

        private MoveSelectMosaic(Mosaic mosaic0, long v) {
            A.checkNotNullParameter(mosaic0, "mosaic");
            super();
            this.mosaic = mosaic0;
            this.offset = v;
        }

        public MoveSelectMosaic(Mosaic mosaic0, long v, s s0) {
            this(mosaic0, v);
        }

        public final Mosaic component1() {
            return this.mosaic;
        }

        public final long component2-F1C5BW0() {
            return this.offset;
        }

        public final MoveSelectMosaic copy-Uv8p0NA(Mosaic mosaic0, long v) {
            A.checkNotNullParameter(mosaic0, "mosaic");
            return new MoveSelectMosaic(mosaic0, v, null);
        }

        public static MoveSelectMosaic copy-Uv8p0NA$default(MoveSelectMosaic mosaicIntent$MoveSelectMosaic0, Mosaic mosaic0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                mosaic0 = mosaicIntent$MoveSelectMosaic0.mosaic;
            }
            if((v1 & 2) != 0) {
                v = mosaicIntent$MoveSelectMosaic0.offset;
            }
            return mosaicIntent$MoveSelectMosaic0.copy-Uv8p0NA(mosaic0, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof MoveSelectMosaic)) {
                return false;
            }
            return A.areEqual(this.mosaic, ((MoveSelectMosaic)object0).mosaic) ? i.equals-impl0(this.offset, ((MoveSelectMosaic)object0).offset) : false;
        }

        public final Mosaic getMosaic() {
            return this.mosaic;
        }

        public final long getOffset-F1C5BW0() {
            return this.offset;
        }

        @Override
        public int hashCode() {
            return i.hashCode-impl(this.offset) + this.mosaic.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            String s = i.toString-impl(this.offset);
            return "MoveSelectMosaic(mosaic=" + this.mosaic + ", offset=" + s + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ\u0016\u0010\u000E\u001A\u00020\u0004HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000F\u001A\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000F\u0010\u0010J1\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001D\u001A\u00020\u001C2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AHÖ\u0003¢\u0006\u0004\b\u001D\u0010\u001ER\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001F\u001A\u0004\b \u0010\u000BR\u001D\u0010\u0005\u001A\u00020\u00048\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010!\u001A\u0004\b\"\u0010\rR\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001A\u0004\b$\u0010\u0010\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006%"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ScaleNRotateSelectBlur;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "blur", "LO/r;", "size", "Landroid/graphics/Matrix;", "matrix", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/Blur;JLandroid/graphics/Matrix;Lkotlin/jvm/internal/s;)V", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/Blur;", "component2-NH-jbRc", "()J", "component2", "component3", "()Landroid/graphics/Matrix;", "copy-12SF9DM", "(Lcom/kakao/kandinsky/core/kdphoto/Blur;JLandroid/graphics/Matrix;)Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ScaleNRotateSelectBlur;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "getBlur", "J", "getSize-NH-jbRc", "Landroid/graphics/Matrix;", "getMatrix", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ScaleNRotateSelectBlur implements MosaicIntent {
        public static final int $stable = 8;
        private final Blur blur;
        private final Matrix matrix;
        private final long size;

        private ScaleNRotateSelectBlur(Blur blur0, long v, Matrix matrix0) {
            A.checkNotNullParameter(blur0, "blur");
            A.checkNotNullParameter(matrix0, "matrix");
            super();
            this.blur = blur0;
            this.size = v;
            this.matrix = matrix0;
        }

        public ScaleNRotateSelectBlur(Blur blur0, long v, Matrix matrix0, s s0) {
            this(blur0, v, matrix0);
        }

        public final Blur component1() {
            return this.blur;
        }

        public final long component2-NH-jbRc() {
            return this.size;
        }

        public final Matrix component3() {
            return this.matrix;
        }

        public final ScaleNRotateSelectBlur copy-12SF9DM(Blur blur0, long v, Matrix matrix0) {
            A.checkNotNullParameter(blur0, "blur");
            A.checkNotNullParameter(matrix0, "matrix");
            return new ScaleNRotateSelectBlur(blur0, v, matrix0, null);
        }

        public static ScaleNRotateSelectBlur copy-12SF9DM$default(ScaleNRotateSelectBlur mosaicIntent$ScaleNRotateSelectBlur0, Blur blur0, long v, Matrix matrix0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                blur0 = mosaicIntent$ScaleNRotateSelectBlur0.blur;
            }
            if((v1 & 2) != 0) {
                v = mosaicIntent$ScaleNRotateSelectBlur0.size;
            }
            if((v1 & 4) != 0) {
                matrix0 = mosaicIntent$ScaleNRotateSelectBlur0.matrix;
            }
            return mosaicIntent$ScaleNRotateSelectBlur0.copy-12SF9DM(blur0, v, matrix0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof ScaleNRotateSelectBlur)) {
                return false;
            }
            if(!A.areEqual(this.blur, ((ScaleNRotateSelectBlur)object0).blur)) {
                return false;
            }
            return r.equals-impl0(this.size, ((ScaleNRotateSelectBlur)object0).size) ? A.areEqual(this.matrix, ((ScaleNRotateSelectBlur)object0).matrix) : false;
        }

        public final Blur getBlur() {
            return this.blur;
        }

        public final Matrix getMatrix() {
            return this.matrix;
        }

        public final long getSize-NH-jbRc() {
            return this.size;
        }

        @Override
        public int hashCode() {
            return this.matrix.hashCode() + (r.hashCode-impl(this.size) + this.blur.hashCode() * 0x1F) * 0x1F;
        }

        @Override
        public String toString() {
            String s = r.toString-impl(this.size);
            return "ScaleNRotateSelectBlur(blur=" + this.blur + ", size=" + s + ", matrix=" + this.matrix + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ\u0016\u0010\u000E\u001A\u00020\u0004HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000F\u001A\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000F\u0010\u0010J1\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001D\u001A\u00020\u001C2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AHÖ\u0003¢\u0006\u0004\b\u001D\u0010\u001ER\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001F\u001A\u0004\b \u0010\u000BR\u001D\u0010\u0005\u001A\u00020\u00048\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010!\u001A\u0004\b\"\u0010\rR\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001A\u0004\b$\u0010\u0010\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006%"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ScaleNRotateSelectMosaic;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "mosaic", "LO/r;", "size", "Landroid/graphics/Matrix;", "matrix", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic;JLandroid/graphics/Matrix;Lkotlin/jvm/internal/s;)V", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "component2-NH-jbRc", "()J", "component2", "component3", "()Landroid/graphics/Matrix;", "copy-12SF9DM", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic;JLandroid/graphics/Matrix;)Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$ScaleNRotateSelectMosaic;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "getMosaic", "J", "getSize-NH-jbRc", "Landroid/graphics/Matrix;", "getMatrix", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ScaleNRotateSelectMosaic implements MosaicIntent {
        public static final int $stable = 8;
        private final Matrix matrix;
        private final Mosaic mosaic;
        private final long size;

        private ScaleNRotateSelectMosaic(Mosaic mosaic0, long v, Matrix matrix0) {
            A.checkNotNullParameter(mosaic0, "mosaic");
            A.checkNotNullParameter(matrix0, "matrix");
            super();
            this.mosaic = mosaic0;
            this.size = v;
            this.matrix = matrix0;
        }

        public ScaleNRotateSelectMosaic(Mosaic mosaic0, long v, Matrix matrix0, s s0) {
            this(mosaic0, v, matrix0);
        }

        public final Mosaic component1() {
            return this.mosaic;
        }

        public final long component2-NH-jbRc() {
            return this.size;
        }

        public final Matrix component3() {
            return this.matrix;
        }

        public final ScaleNRotateSelectMosaic copy-12SF9DM(Mosaic mosaic0, long v, Matrix matrix0) {
            A.checkNotNullParameter(mosaic0, "mosaic");
            A.checkNotNullParameter(matrix0, "matrix");
            return new ScaleNRotateSelectMosaic(mosaic0, v, matrix0, null);
        }

        public static ScaleNRotateSelectMosaic copy-12SF9DM$default(ScaleNRotateSelectMosaic mosaicIntent$ScaleNRotateSelectMosaic0, Mosaic mosaic0, long v, Matrix matrix0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                mosaic0 = mosaicIntent$ScaleNRotateSelectMosaic0.mosaic;
            }
            if((v1 & 2) != 0) {
                v = mosaicIntent$ScaleNRotateSelectMosaic0.size;
            }
            if((v1 & 4) != 0) {
                matrix0 = mosaicIntent$ScaleNRotateSelectMosaic0.matrix;
            }
            return mosaicIntent$ScaleNRotateSelectMosaic0.copy-12SF9DM(mosaic0, v, matrix0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof ScaleNRotateSelectMosaic)) {
                return false;
            }
            if(!A.areEqual(this.mosaic, ((ScaleNRotateSelectMosaic)object0).mosaic)) {
                return false;
            }
            return r.equals-impl0(this.size, ((ScaleNRotateSelectMosaic)object0).size) ? A.areEqual(this.matrix, ((ScaleNRotateSelectMosaic)object0).matrix) : false;
        }

        public final Matrix getMatrix() {
            return this.matrix;
        }

        public final Mosaic getMosaic() {
            return this.mosaic;
        }

        public final long getSize-NH-jbRc() {
            return this.size;
        }

        @Override
        public int hashCode() {
            return this.matrix.hashCode() + (r.hashCode-impl(this.size) + this.mosaic.hashCode() * 0x1F) * 0x1F;
        }

        @Override
        public String toString() {
            String s = r.toString-impl(this.size);
            return "ScaleNRotateSelectMosaic(mosaic=" + this.mosaic + ", size=" + s + ", matrix=" + this.matrix + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000B\u0010\u0007\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$SelectMosaic;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "mosaic", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic;)V", "getMosaic", "()Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class SelectMosaic implements MosaicIntent {
        public static final int $stable;
        private final Mosaic mosaic;

        public SelectMosaic(Mosaic mosaic0) {
            super();
            this.mosaic = mosaic0;
        }

        public final Mosaic component1() {
            return this.mosaic;
        }

        public final SelectMosaic copy(Mosaic mosaic0) {
            return new SelectMosaic(mosaic0);
        }

        public static SelectMosaic copy$default(SelectMosaic mosaicIntent$SelectMosaic0, Mosaic mosaic0, int v, Object object0) {
            if((v & 1) != 0) {
                mosaic0 = mosaicIntent$SelectMosaic0.mosaic;
            }
            return mosaicIntent$SelectMosaic0.copy(mosaic0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof SelectMosaic ? A.areEqual(this.mosaic, ((SelectMosaic)object0).mosaic) : false;
        }

        public final Mosaic getMosaic() {
            return this.mosaic;
        }

        @Override
        public int hashCode() {
            return this.mosaic == null ? 0 : this.mosaic.hashCode();
        }

        @Override
        public String toString() {
            return "SelectMosaic(mosaic=" + this.mosaic + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0013\u001A\u00020\u00122\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001A\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "LO/l;", "bounds", "<init>", "(LO/l;)V", "component1", "()LO/l;", "copy", "(LO/l;)Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$UpdateContentBounds;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LO/l;", "getBounds", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateContentBounds implements MosaicIntent {
        public static final int $stable;
        private final l bounds;

        public UpdateContentBounds(l l0) {
            A.checkNotNullParameter(l0, "bounds");
            super();
            this.bounds = l0;
        }

        public final l component1() {
            return this.bounds;
        }

        public final UpdateContentBounds copy(l l0) {
            A.checkNotNullParameter(l0, "bounds");
            return new UpdateContentBounds(l0);
        }

        public static UpdateContentBounds copy$default(UpdateContentBounds mosaicIntent$UpdateContentBounds0, l l0, int v, Object object0) {
            if((v & 1) != 0) {
                l0 = mosaicIntent$UpdateContentBounds0.bounds;
            }
            return mosaicIntent$UpdateContentBounds0.copy(l0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof UpdateContentBounds ? A.areEqual(this.bounds, ((UpdateContentBounds)object0).bounds) : false;
        }

        public final l getBounds() {
            return this.bounds;
        }

        @Override
        public int hashCode() {
            return this.bounds.hashCode();
        }

        @Override
        public String toString() {
            return "UpdateContentBounds(bounds=" + this.bounds + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent$UpdatePhoto;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdatePhoto implements MosaicIntent {
        public static final int $stable;
        private final KDPhoto photo;

        public UpdatePhoto(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            super();
            this.photo = kDPhoto0;
        }

        public final KDPhoto component1() {
            return this.photo;
        }

        public final UpdatePhoto copy(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            return new UpdatePhoto(kDPhoto0);
        }

        public static UpdatePhoto copy$default(UpdatePhoto mosaicIntent$UpdatePhoto0, KDPhoto kDPhoto0, int v, Object object0) {
            if((v & 1) != 0) {
                kDPhoto0 = mosaicIntent$UpdatePhoto0.photo;
            }
            return mosaicIntent$UpdatePhoto0.copy(kDPhoto0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof UpdatePhoto ? A.areEqual(this.photo, ((UpdatePhoto)object0).photo) : false;
        }

        public final KDPhoto getPhoto() {
            return this.photo;
        }

        @Override
        public int hashCode() {
            return this.photo.hashCode();
        }

        @Override
        public String toString() {
            return "UpdatePhoto(photo=" + this.photo + ")";
        }
    }

}

