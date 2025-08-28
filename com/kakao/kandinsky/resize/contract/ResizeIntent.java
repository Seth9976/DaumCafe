package com.kakao.kandinsky.resize.contract;

import O.l;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.resize.ResizeScreenType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0007\n\u000B\f\r\u000E\u000F\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeIntent;", "", "()V", "BackPressed", "ChangeScreenType", "ChangeWidth", "Init", "ResetWidth", "UpdateContentBounds", "UpdatePhoto", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent$BackPressed;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent$ChangeScreenType;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent$ChangeWidth;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent$Init;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent$ResetWidth;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent$UpdatePhoto;", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class ResizeIntent {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeIntent$BackPressed;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class BackPressed extends ResizeIntent {
        public static final int $stable;
        public static final BackPressed INSTANCE;

        static {
            BackPressed.INSTANCE = new BackPressed();
        }

        private BackPressed() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof BackPressed;
        }

        @Override
        public int hashCode() {
            return 1775902357;
        }

        @Override
        public String toString() {
            return "BackPressed";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeIntent$ChangeScreenType;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent;", "screenType", "Lcom/kakao/kandinsky/resize/ResizeScreenType;", "(Lcom/kakao/kandinsky/resize/ResizeScreenType;)V", "getScreenType", "()Lcom/kakao/kandinsky/resize/ResizeScreenType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeScreenType extends ResizeIntent {
        public static final int $stable;
        private final ResizeScreenType screenType;

        public ChangeScreenType(ResizeScreenType resizeScreenType0) {
            A.checkNotNullParameter(resizeScreenType0, "screenType");
            super(null);
            this.screenType = resizeScreenType0;
        }

        public final ResizeScreenType component1() {
            return this.screenType;
        }

        public final ChangeScreenType copy(ResizeScreenType resizeScreenType0) {
            A.checkNotNullParameter(resizeScreenType0, "screenType");
            return new ChangeScreenType(resizeScreenType0);
        }

        public static ChangeScreenType copy$default(ChangeScreenType resizeIntent$ChangeScreenType0, ResizeScreenType resizeScreenType0, int v, Object object0) {
            if((v & 1) != 0) {
                resizeScreenType0 = resizeIntent$ChangeScreenType0.screenType;
            }
            return resizeIntent$ChangeScreenType0.copy(resizeScreenType0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeScreenType ? this.screenType == ((ChangeScreenType)object0).screenType : false;
        }

        public final ResizeScreenType getScreenType() {
            return this.screenType;
        }

        @Override
        public int hashCode() {
            return this.screenType.hashCode();
        }

        @Override
        public String toString() {
            return "ChangeScreenType(screenType=" + this.screenType + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u0003HÖ\u0001J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeIntent$ChangeWidth;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent;", "width", "", "(I)V", "getWidth", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeWidth extends ResizeIntent {
        public static final int $stable;
        private final int width;

        public ChangeWidth(int v) {
            super(null);
            this.width = v;
        }

        public final int component1() {
            return this.width;
        }

        public final ChangeWidth copy(int v) {
            return new ChangeWidth(v);
        }

        public static ChangeWidth copy$default(ChangeWidth resizeIntent$ChangeWidth0, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = resizeIntent$ChangeWidth0.width;
            }
            return resizeIntent$ChangeWidth0.copy(v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeWidth ? this.width == ((ChangeWidth)object0).width : false;
        }

        public final int getWidth() {
            return this.width;
        }

        @Override
        public int hashCode() {
            return this.width;
        }

        @Override
        public String toString() {
            return "ChangeWidth(width=" + this.width + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0007\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001A\u00020\u00032\b\u0010\t\u001A\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000B\u001A\u00020\fHÖ\u0001J\t\u0010\r\u001A\u00020\u000EHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0002\u0010\u0005¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeIntent$Init;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent;", "isSingleImage", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Init extends ResizeIntent {
        public static final int $stable;
        private final boolean isSingleImage;

        public Init(boolean z) {
            super(null);
            this.isSingleImage = z;
        }

        public final boolean component1() {
            return this.isSingleImage;
        }

        public final Init copy(boolean z) {
            return new Init(z);
        }

        public static Init copy$default(Init resizeIntent$Init0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                z = resizeIntent$Init0.isSingleImage;
            }
            return resizeIntent$Init0.copy(z);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Init ? this.isSingleImage == ((Init)object0).isSingleImage : false;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.isSingleImage);
        }

        public final boolean isSingleImage() {
            return this.isSingleImage;
        }

        @Override
        public String toString() {
            return "Init(isSingleImage=" + this.isSingleImage + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeIntent$ResetWidth;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ResetWidth extends ResizeIntent {
        public static final int $stable;
        public static final ResetWidth INSTANCE;

        static {
            ResetWidth.INSTANCE = new ResetWidth();
        }

        private ResetWidth() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof ResetWidth;
        }

        @Override
        public int hashCode() {
            return 0x708AA51D;
        }

        @Override
        public String toString() {
            return "ResetWidth";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0013\u001A\u00020\u00122\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001A\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent;", "LO/l;", "bounds", "<init>", "(LO/l;)V", "component1", "()LO/l;", "copy", "(LO/l;)Lcom/kakao/kandinsky/resize/contract/ResizeIntent$UpdateContentBounds;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LO/l;", "getBounds", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateContentBounds extends ResizeIntent {
        public static final int $stable;
        private final l bounds;

        public UpdateContentBounds(l l0) {
            A.checkNotNullParameter(l0, "bounds");
            super(null);
            this.bounds = l0;
        }

        public final l component1() {
            return this.bounds;
        }

        public final UpdateContentBounds copy(l l0) {
            A.checkNotNullParameter(l0, "bounds");
            return new UpdateContentBounds(l0);
        }

        public static UpdateContentBounds copy$default(UpdateContentBounds resizeIntent$UpdateContentBounds0, l l0, int v, Object object0) {
            if((v & 1) != 0) {
                l0 = resizeIntent$UpdateContentBounds0.bounds;
            }
            return resizeIntent$UpdateContentBounds0.copy(l0);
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeIntent$UpdatePhoto;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdatePhoto extends ResizeIntent {
        public static final int $stable;
        private final KDPhoto photo;

        public UpdatePhoto(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            super(null);
            this.photo = kDPhoto0;
        }

        public final KDPhoto component1() {
            return this.photo;
        }

        public final UpdatePhoto copy(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            return new UpdatePhoto(kDPhoto0);
        }

        public static UpdatePhoto copy$default(UpdatePhoto resizeIntent$UpdatePhoto0, KDPhoto kDPhoto0, int v, Object object0) {
            if((v & 1) != 0) {
                kDPhoto0 = resizeIntent$UpdatePhoto0.photo;
            }
            return resizeIntent$UpdatePhoto0.copy(kDPhoto0);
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

    public static final int $stable;

    private ResizeIntent() {
        super();
    }

    public ResizeIntent(s s0) {
        this();
    }
}

