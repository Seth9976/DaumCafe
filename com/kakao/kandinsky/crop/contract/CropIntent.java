package com.kakao.kandinsky.crop.contract;

import B.e;
import O.i;
import O.l;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000F\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000B\f\r\u000E\u000F\u0010\u0082\u0001\u000F\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001A\u001B\u001C\u001D\u001E\u001F¨\u0006 "}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent;", "", "Cancel", "ChangeCropRatio", "ChangeViewType", "Confirm", "FinishInteraction", "Flip", "Init", "OnDrag", "OnMove", "RotateAngle", "RotateDirect", "UpdateContentBounds", "UpdatePhoto", "ZoomInOut", "ZoomReset", "Lcom/kakao/kandinsky/crop/contract/CropIntent$Cancel;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$ChangeCropRatio;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$ChangeViewType;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$Confirm;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$FinishInteraction;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$Flip;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$Init;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$OnDrag;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$OnMove;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$RotateAngle;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$RotateDirect;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$UpdatePhoto;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$ZoomInOut;", "Lcom/kakao/kandinsky/crop/contract/CropIntent$ZoomReset;", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface CropIntent {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$Cancel;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Cancel implements CropIntent {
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
            return 2081536424;
        }

        @Override
        public String toString() {
            return "Cancel";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$ChangeCropRatio;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "cropRatioType", "Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "(Lcom/kakao/kandinsky/crop/contract/CropRatioType;)V", "getCropRatioType", "()Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeCropRatio implements CropIntent {
        public static final int $stable;
        private final CropRatioType cropRatioType;

        public ChangeCropRatio(CropRatioType cropRatioType0) {
            A.checkNotNullParameter(cropRatioType0, "cropRatioType");
            super();
            this.cropRatioType = cropRatioType0;
        }

        public final CropRatioType component1() {
            return this.cropRatioType;
        }

        public final ChangeCropRatio copy(CropRatioType cropRatioType0) {
            A.checkNotNullParameter(cropRatioType0, "cropRatioType");
            return new ChangeCropRatio(cropRatioType0);
        }

        public static ChangeCropRatio copy$default(ChangeCropRatio cropIntent$ChangeCropRatio0, CropRatioType cropRatioType0, int v, Object object0) {
            if((v & 1) != 0) {
                cropRatioType0 = cropIntent$ChangeCropRatio0.cropRatioType;
            }
            return cropIntent$ChangeCropRatio0.copy(cropRatioType0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeCropRatio ? this.cropRatioType == ((ChangeCropRatio)object0).cropRatioType : false;
        }

        public final CropRatioType getCropRatioType() {
            return this.cropRatioType;
        }

        @Override
        public int hashCode() {
            return this.cropRatioType.hashCode();
        }

        @Override
        public String toString() {
            return "ChangeCropRatio(cropRatioType=" + this.cropRatioType + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$ChangeViewType;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "viewType", "Lcom/kakao/kandinsky/crop/contract/CropViewType;", "(Lcom/kakao/kandinsky/crop/contract/CropViewType;)V", "getViewType", "()Lcom/kakao/kandinsky/crop/contract/CropViewType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeViewType implements CropIntent {
        public static final int $stable;
        private final CropViewType viewType;

        public ChangeViewType(CropViewType cropViewType0) {
            A.checkNotNullParameter(cropViewType0, "viewType");
            super();
            this.viewType = cropViewType0;
        }

        public final CropViewType component1() {
            return this.viewType;
        }

        public final ChangeViewType copy(CropViewType cropViewType0) {
            A.checkNotNullParameter(cropViewType0, "viewType");
            return new ChangeViewType(cropViewType0);
        }

        public static ChangeViewType copy$default(ChangeViewType cropIntent$ChangeViewType0, CropViewType cropViewType0, int v, Object object0) {
            if((v & 1) != 0) {
                cropViewType0 = cropIntent$ChangeViewType0.viewType;
            }
            return cropIntent$ChangeViewType0.copy(cropViewType0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeViewType ? this.viewType == ((ChangeViewType)object0).viewType : false;
        }

        public final CropViewType getViewType() {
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

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$Confirm;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Confirm implements CropIntent {
        public static final int $stable;
        public static final Confirm INSTANCE;

        static {
            Confirm.INSTANCE = new Confirm();
        }

        private Confirm() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Confirm;
        }

        @Override
        public int hashCode() {
            return 504021330;
        }

        @Override
        public String toString() {
            return "Confirm";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$FinishInteraction;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class FinishInteraction implements CropIntent {
        public static final int $stable;
        public static final FinishInteraction INSTANCE;

        static {
            FinishInteraction.INSTANCE = new FinishInteraction();
        }

        private FinishInteraction() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof FinishInteraction;
        }

        @Override
        public int hashCode() {
            return 0x73DCAB91;
        }

        @Override
        public String toString() {
            return "FinishInteraction";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$Flip;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "flipType", "Lcom/kakao/kandinsky/crop/contract/FlipType;", "(Lcom/kakao/kandinsky/crop/contract/FlipType;)V", "getFlipType", "()Lcom/kakao/kandinsky/crop/contract/FlipType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Flip implements CropIntent {
        public static final int $stable;
        private final FlipType flipType;

        public Flip(FlipType flipType0) {
            A.checkNotNullParameter(flipType0, "flipType");
            super();
            this.flipType = flipType0;
        }

        public final FlipType component1() {
            return this.flipType;
        }

        public final Flip copy(FlipType flipType0) {
            A.checkNotNullParameter(flipType0, "flipType");
            return new Flip(flipType0);
        }

        public static Flip copy$default(Flip cropIntent$Flip0, FlipType flipType0, int v, Object object0) {
            if((v & 1) != 0) {
                flipType0 = cropIntent$Flip0.flipType;
            }
            return cropIntent$Flip0.copy(flipType0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Flip ? this.flipType == ((Flip)object0).flipType : false;
        }

        public final FlipType getFlipType() {
            return this.flipType;
        }

        @Override
        public int hashCode() {
            return this.flipType.hashCode();
        }

        @Override
        public String toString() {
            return "Flip(flipType=" + this.flipType + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$Init;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Init implements CropIntent {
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
            return 0x8AEDE3BE;
        }

        @Override
        public String toString() {
            return "Init";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001A\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001AR\u001D\u0010\u0003\u001A\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0003\u0010\u001B\u001A\u0004\b\u001C\u0010\tR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001D\u001A\u0004\b\u001E\u0010\f\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\u001F"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$OnDrag;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "LO/i;", "offset", "Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;", "touchPoint", "<init>", "(JLcom/kakao/kandinsky/crop/contract/TouchDragPoint;Lkotlin/jvm/internal/s;)V", "component1-F1C5BW0", "()J", "component1", "component2", "()Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;", "copy-3MmeM6k", "(JLcom/kakao/kandinsky/crop/contract/TouchDragPoint;)Lcom/kakao/kandinsky/crop/contract/CropIntent$OnDrag;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getOffset-F1C5BW0", "Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;", "getTouchPoint", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class OnDrag implements CropIntent {
        public static final int $stable = 8;
        private final long offset;
        private final TouchDragPoint touchPoint;

        private OnDrag(long v, TouchDragPoint touchDragPoint0) {
            A.checkNotNullParameter(touchDragPoint0, "touchPoint");
            super();
            this.offset = v;
            this.touchPoint = touchDragPoint0;
        }

        public OnDrag(long v, TouchDragPoint touchDragPoint0, s s0) {
            this(v, touchDragPoint0);
        }

        public final long component1-F1C5BW0() {
            return this.offset;
        }

        public final TouchDragPoint component2() {
            return this.touchPoint;
        }

        public final OnDrag copy-3MmeM6k(long v, TouchDragPoint touchDragPoint0) {
            A.checkNotNullParameter(touchDragPoint0, "touchPoint");
            return new OnDrag(v, touchDragPoint0, null);
        }

        public static OnDrag copy-3MmeM6k$default(OnDrag cropIntent$OnDrag0, long v, TouchDragPoint touchDragPoint0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = cropIntent$OnDrag0.offset;
            }
            if((v1 & 2) != 0) {
                touchDragPoint0 = cropIntent$OnDrag0.touchPoint;
            }
            return cropIntent$OnDrag0.copy-3MmeM6k(v, touchDragPoint0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof OnDrag)) {
                return false;
            }
            return i.equals-impl0(this.offset, ((OnDrag)object0).offset) ? A.areEqual(this.touchPoint, ((OnDrag)object0).touchPoint) : false;
        }

        public final long getOffset-F1C5BW0() {
            return this.offset;
        }

        public final TouchDragPoint getTouchPoint() {
            return this.touchPoint;
        }

        @Override
        public int hashCode() {
            return this.touchPoint.hashCode() + i.hashCode-impl(this.offset) * 0x1F;
        }

        @Override
        public String toString() {
            return "OnDrag(offset=" + i.toString-impl(this.offset) + ", touchPoint=" + this.touchPoint + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001A\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001D\u0010\u000B\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001A\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0010\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001A\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001D\u0010\u0003\u001A\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001A\u0004\b\u0018\u0010\u0007\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\u0019"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$OnMove;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "LO/i;", "offset", "<init>", "(JLkotlin/jvm/internal/s;)V", "component1-F1C5BW0", "()J", "component1", "copy-k-4lQ0M", "(J)Lcom/kakao/kandinsky/crop/contract/CropIntent$OnMove;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getOffset-F1C5BW0", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class OnMove implements CropIntent {
        public static final int $stable;
        private final long offset;

        private OnMove(long v) {
            super();
            this.offset = v;
        }

        public OnMove(long v, s s0) {
            this(v);
        }

        public final long component1-F1C5BW0() {
            return this.offset;
        }

        public final OnMove copy-k-4lQ0M(long v) {
            return new OnMove(v, null);
        }

        public static OnMove copy-k-4lQ0M$default(OnMove cropIntent$OnMove0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = cropIntent$OnMove0.offset;
            }
            return cropIntent$OnMove0.copy-k-4lQ0M(v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof OnMove ? i.equals-impl0(this.offset, ((OnMove)object0).offset) : false;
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
            return e.o("OnMove(offset=", i.toString-impl(this.offset), ")");
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$RotateAngle;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "angle", "", "(F)V", "getAngle", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class RotateAngle implements CropIntent {
        public static final int $stable;
        private final float angle;

        public RotateAngle(float f) {
            super();
            this.angle = f;
        }

        public final float component1() {
            return this.angle;
        }

        public final RotateAngle copy(float f) {
            return new RotateAngle(f);
        }

        public static RotateAngle copy$default(RotateAngle cropIntent$RotateAngle0, float f, int v, Object object0) {
            if((v & 1) != 0) {
                f = cropIntent$RotateAngle0.angle;
            }
            return cropIntent$RotateAngle0.copy(f);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof RotateAngle ? Float.compare(this.angle, ((RotateAngle)object0).angle) == 0 : false;
        }

        public final float getAngle() {
            return this.angle;
        }

        @Override
        public int hashCode() {
            return Float.hashCode(this.angle);
        }

        @Override
        public String toString() {
            return "RotateAngle(angle=" + this.angle + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$RotateDirect;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "rotateType", "Lcom/kakao/kandinsky/crop/contract/RotateType;", "(Lcom/kakao/kandinsky/crop/contract/RotateType;)V", "getRotateType", "()Lcom/kakao/kandinsky/crop/contract/RotateType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class RotateDirect implements CropIntent {
        public static final int $stable;
        private final RotateType rotateType;

        public RotateDirect(RotateType rotateType0) {
            A.checkNotNullParameter(rotateType0, "rotateType");
            super();
            this.rotateType = rotateType0;
        }

        public final RotateType component1() {
            return this.rotateType;
        }

        public final RotateDirect copy(RotateType rotateType0) {
            A.checkNotNullParameter(rotateType0, "rotateType");
            return new RotateDirect(rotateType0);
        }

        public static RotateDirect copy$default(RotateDirect cropIntent$RotateDirect0, RotateType rotateType0, int v, Object object0) {
            if((v & 1) != 0) {
                rotateType0 = cropIntent$RotateDirect0.rotateType;
            }
            return cropIntent$RotateDirect0.copy(rotateType0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof RotateDirect ? this.rotateType == ((RotateDirect)object0).rotateType : false;
        }

        public final RotateType getRotateType() {
            return this.rotateType;
        }

        @Override
        public int hashCode() {
            return this.rotateType.hashCode();
        }

        @Override
        public String toString() {
            return "RotateDirect(rotateType=" + this.rotateType + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0013\u001A\u00020\u00122\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001A\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "LO/l;", "bounds", "<init>", "(LO/l;)V", "component1", "()LO/l;", "copy", "(LO/l;)Lcom/kakao/kandinsky/crop/contract/CropIntent$UpdateContentBounds;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LO/l;", "getBounds", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateContentBounds implements CropIntent {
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

        public static UpdateContentBounds copy$default(UpdateContentBounds cropIntent$UpdateContentBounds0, l l0, int v, Object object0) {
            if((v & 1) != 0) {
                l0 = cropIntent$UpdateContentBounds0.bounds;
            }
            return cropIntent$UpdateContentBounds0.copy(l0);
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$UpdatePhoto;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdatePhoto implements CropIntent {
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

        public static UpdatePhoto copy$default(UpdatePhoto cropIntent$UpdatePhoto0, KDPhoto kDPhoto0, int v, Object object0) {
            if((v & 1) != 0) {
                kDPhoto0 = cropIntent$UpdatePhoto0.photo;
            }
            return cropIntent$UpdatePhoto0.copy(kDPhoto0);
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$ZoomInOut;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "zoom", "", "(F)V", "getZoom", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ZoomInOut implements CropIntent {
        public static final int $stable;
        private final float zoom;

        public ZoomInOut(float f) {
            super();
            this.zoom = f;
        }

        public final float component1() {
            return this.zoom;
        }

        public final ZoomInOut copy(float f) {
            return new ZoomInOut(f);
        }

        public static ZoomInOut copy$default(ZoomInOut cropIntent$ZoomInOut0, float f, int v, Object object0) {
            if((v & 1) != 0) {
                f = cropIntent$ZoomInOut0.zoom;
            }
            return cropIntent$ZoomInOut0.copy(f);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ZoomInOut ? Float.compare(this.zoom, ((ZoomInOut)object0).zoom) == 0 : false;
        }

        public final float getZoom() {
            return this.zoom;
        }

        @Override
        public int hashCode() {
            return Float.hashCode(this.zoom);
        }

        @Override
        public String toString() {
            return "ZoomInOut(zoom=" + this.zoom + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropIntent$ZoomReset;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ZoomReset implements CropIntent {
        public static final int $stable;
        public static final ZoomReset INSTANCE;

        static {
            ZoomReset.INSTANCE = new ZoomReset();
        }

        private ZoomReset() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof ZoomReset;
        }

        @Override
        public int hashCode() {
            return 0x5813F34E;
        }

        @Override
        public String toString() {
            return "ZoomReset";
        }
    }

}

