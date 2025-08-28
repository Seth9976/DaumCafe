package com.kakao.kandinsky.sticker.contract;

import O.i;
import O.l;
import O.r;
import android.graphics.Matrix;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Sticker;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000B\u0082\u0001\n\f\r\u000E\u000F\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "", "AddSticker", "Confirm", "MoveSelectSticker", "RemoveAllSticker", "RemoveSelectSticker", "ScaleNRotateSelectSticker", "SelectDecoSticker", "SelectStickerGroup", "UpdateContentBounds", "UpdatePhoto", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent$AddSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent$Confirm;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent$MoveSelectSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent$RemoveAllSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent$RemoveSelectSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent$ScaleNRotateSelectSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent$SelectDecoSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent$SelectStickerGroup;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent$UpdatePhoto;", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface StickerIntent {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent$AddSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "stickerItem", "Lcom/kakao/kandinsky/sticker/contract/StickerItem;", "(Lcom/kakao/kandinsky/sticker/contract/StickerItem;)V", "getStickerItem", "()Lcom/kakao/kandinsky/sticker/contract/StickerItem;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class AddSticker implements StickerIntent {
        public static final int $stable;
        private final StickerItem stickerItem;

        public AddSticker(StickerItem stickerItem0) {
            A.checkNotNullParameter(stickerItem0, "stickerItem");
            super();
            this.stickerItem = stickerItem0;
        }

        public final StickerItem component1() {
            return this.stickerItem;
        }

        public final AddSticker copy(StickerItem stickerItem0) {
            A.checkNotNullParameter(stickerItem0, "stickerItem");
            return new AddSticker(stickerItem0);
        }

        public static AddSticker copy$default(AddSticker stickerIntent$AddSticker0, StickerItem stickerItem0, int v, Object object0) {
            if((v & 1) != 0) {
                stickerItem0 = stickerIntent$AddSticker0.stickerItem;
            }
            return stickerIntent$AddSticker0.copy(stickerItem0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof AddSticker ? A.areEqual(this.stickerItem, ((AddSticker)object0).stickerItem) : false;
        }

        public final StickerItem getStickerItem() {
            return this.stickerItem;
        }

        @Override
        public int hashCode() {
            return this.stickerItem.hashCode();
        }

        @Override
        public String toString() {
            return "AddSticker(stickerItem=" + this.stickerItem + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent$Confirm;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Confirm implements StickerIntent {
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
            return 1591006070;
        }

        @Override
        public String toString() {
            return "Confirm";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001A\u00020\u0004HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000BJ\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001AR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001B\u001A\u0004\b\u001C\u0010\tR\u001D\u0010\u0005\u001A\u00020\u00048\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u001D\u001A\u0004\b\u001E\u0010\u000B\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006\u001F"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent$MoveSelectSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "sticker", "LO/i;", "offset", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/Sticker;JLkotlin/jvm/internal/s;)V", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "component2-F1C5BW0", "()J", "component2", "copy-Uv8p0NA", "(Lcom/kakao/kandinsky/core/kdphoto/Sticker;J)Lcom/kakao/kandinsky/sticker/contract/StickerIntent$MoveSelectSticker;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "getSticker", "J", "getOffset-F1C5BW0", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class MoveSelectSticker implements StickerIntent {
        public static final int $stable;
        private final long offset;
        private final Sticker sticker;

        private MoveSelectSticker(Sticker sticker0, long v) {
            A.checkNotNullParameter(sticker0, "sticker");
            super();
            this.sticker = sticker0;
            this.offset = v;
        }

        public MoveSelectSticker(Sticker sticker0, long v, s s0) {
            this(sticker0, v);
        }

        public final Sticker component1() {
            return this.sticker;
        }

        public final long component2-F1C5BW0() {
            return this.offset;
        }

        public final MoveSelectSticker copy-Uv8p0NA(Sticker sticker0, long v) {
            A.checkNotNullParameter(sticker0, "sticker");
            return new MoveSelectSticker(sticker0, v, null);
        }

        public static MoveSelectSticker copy-Uv8p0NA$default(MoveSelectSticker stickerIntent$MoveSelectSticker0, Sticker sticker0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                sticker0 = stickerIntent$MoveSelectSticker0.sticker;
            }
            if((v1 & 2) != 0) {
                v = stickerIntent$MoveSelectSticker0.offset;
            }
            return stickerIntent$MoveSelectSticker0.copy-Uv8p0NA(sticker0, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof MoveSelectSticker)) {
                return false;
            }
            return A.areEqual(this.sticker, ((MoveSelectSticker)object0).sticker) ? i.equals-impl0(this.offset, ((MoveSelectSticker)object0).offset) : false;
        }

        public final long getOffset-F1C5BW0() {
            return this.offset;
        }

        public final Sticker getSticker() {
            return this.sticker;
        }

        @Override
        public int hashCode() {
            return i.hashCode-impl(this.offset) + this.sticker.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            String s = i.toString-impl(this.offset);
            return "MoveSelectSticker(sticker=" + this.sticker + ", offset=" + s + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent$RemoveAllSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class RemoveAllSticker implements StickerIntent {
        public static final int $stable;
        public static final RemoveAllSticker INSTANCE;

        static {
            RemoveAllSticker.INSTANCE = new RemoveAllSticker();
        }

        private RemoveAllSticker() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof RemoveAllSticker;
        }

        @Override
        public int hashCode() {
            return 0x91AE400A;
        }

        @Override
        public String toString() {
            return "RemoveAllSticker";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent$RemoveSelectSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "sticker", "Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "(Lcom/kakao/kandinsky/core/kdphoto/Sticker;)V", "getSticker", "()Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class RemoveSelectSticker implements StickerIntent {
        public static final int $stable;
        private final Sticker sticker;

        public RemoveSelectSticker(Sticker sticker0) {
            A.checkNotNullParameter(sticker0, "sticker");
            super();
            this.sticker = sticker0;
        }

        public final Sticker component1() {
            return this.sticker;
        }

        public final RemoveSelectSticker copy(Sticker sticker0) {
            A.checkNotNullParameter(sticker0, "sticker");
            return new RemoveSelectSticker(sticker0);
        }

        public static RemoveSelectSticker copy$default(RemoveSelectSticker stickerIntent$RemoveSelectSticker0, Sticker sticker0, int v, Object object0) {
            if((v & 1) != 0) {
                sticker0 = stickerIntent$RemoveSelectSticker0.sticker;
            }
            return stickerIntent$RemoveSelectSticker0.copy(sticker0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof RemoveSelectSticker ? A.areEqual(this.sticker, ((RemoveSelectSticker)object0).sticker) : false;
        }

        public final Sticker getSticker() {
            return this.sticker;
        }

        @Override
        public int hashCode() {
            return this.sticker.hashCode();
        }

        @Override
        public String toString() {
            return "RemoveSelectSticker(sticker=" + this.sticker + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ\u0016\u0010\u000E\u001A\u00020\u0004HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000F\u001A\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000F\u0010\u0010J1\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001D\u001A\u00020\u001C2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AHÖ\u0003¢\u0006\u0004\b\u001D\u0010\u001ER\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001F\u001A\u0004\b \u0010\u000BR\u001D\u0010\u0005\u001A\u00020\u00048\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010!\u001A\u0004\b\"\u0010\rR\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001A\u0004\b$\u0010\u0010\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006%"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent$ScaleNRotateSelectSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "sticker", "LO/r;", "size", "Landroid/graphics/Matrix;", "matrix", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/Sticker;JLandroid/graphics/Matrix;Lkotlin/jvm/internal/s;)V", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "component2-NH-jbRc", "()J", "component2", "component3", "()Landroid/graphics/Matrix;", "copy-12SF9DM", "(Lcom/kakao/kandinsky/core/kdphoto/Sticker;JLandroid/graphics/Matrix;)Lcom/kakao/kandinsky/sticker/contract/StickerIntent$ScaleNRotateSelectSticker;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "getSticker", "J", "getSize-NH-jbRc", "Landroid/graphics/Matrix;", "getMatrix", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ScaleNRotateSelectSticker implements StickerIntent {
        public static final int $stable = 8;
        private final Matrix matrix;
        private final long size;
        private final Sticker sticker;

        private ScaleNRotateSelectSticker(Sticker sticker0, long v, Matrix matrix0) {
            A.checkNotNullParameter(sticker0, "sticker");
            A.checkNotNullParameter(matrix0, "matrix");
            super();
            this.sticker = sticker0;
            this.size = v;
            this.matrix = matrix0;
        }

        public ScaleNRotateSelectSticker(Sticker sticker0, long v, Matrix matrix0, s s0) {
            this(sticker0, v, matrix0);
        }

        public final Sticker component1() {
            return this.sticker;
        }

        public final long component2-NH-jbRc() {
            return this.size;
        }

        public final Matrix component3() {
            return this.matrix;
        }

        public final ScaleNRotateSelectSticker copy-12SF9DM(Sticker sticker0, long v, Matrix matrix0) {
            A.checkNotNullParameter(sticker0, "sticker");
            A.checkNotNullParameter(matrix0, "matrix");
            return new ScaleNRotateSelectSticker(sticker0, v, matrix0, null);
        }

        public static ScaleNRotateSelectSticker copy-12SF9DM$default(ScaleNRotateSelectSticker stickerIntent$ScaleNRotateSelectSticker0, Sticker sticker0, long v, Matrix matrix0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                sticker0 = stickerIntent$ScaleNRotateSelectSticker0.sticker;
            }
            if((v1 & 2) != 0) {
                v = stickerIntent$ScaleNRotateSelectSticker0.size;
            }
            if((v1 & 4) != 0) {
                matrix0 = stickerIntent$ScaleNRotateSelectSticker0.matrix;
            }
            return stickerIntent$ScaleNRotateSelectSticker0.copy-12SF9DM(sticker0, v, matrix0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof ScaleNRotateSelectSticker)) {
                return false;
            }
            if(!A.areEqual(this.sticker, ((ScaleNRotateSelectSticker)object0).sticker)) {
                return false;
            }
            return r.equals-impl0(this.size, ((ScaleNRotateSelectSticker)object0).size) ? A.areEqual(this.matrix, ((ScaleNRotateSelectSticker)object0).matrix) : false;
        }

        public final Matrix getMatrix() {
            return this.matrix;
        }

        public final long getSize-NH-jbRc() {
            return this.size;
        }

        public final Sticker getSticker() {
            return this.sticker;
        }

        @Override
        public int hashCode() {
            return this.matrix.hashCode() + (r.hashCode-impl(this.size) + this.sticker.hashCode() * 0x1F) * 0x1F;
        }

        @Override
        public String toString() {
            String s = r.toString-impl(this.size);
            return "ScaleNRotateSelectSticker(sticker=" + this.sticker + ", size=" + s + ", matrix=" + this.matrix + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000B\u0010\u0007\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent$SelectDecoSticker;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "sticker", "Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "(Lcom/kakao/kandinsky/core/kdphoto/Sticker;)V", "getSticker", "()Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class SelectDecoSticker implements StickerIntent {
        public static final int $stable;
        private final Sticker sticker;

        public SelectDecoSticker(Sticker sticker0) {
            super();
            this.sticker = sticker0;
        }

        public final Sticker component1() {
            return this.sticker;
        }

        public final SelectDecoSticker copy(Sticker sticker0) {
            return new SelectDecoSticker(sticker0);
        }

        public static SelectDecoSticker copy$default(SelectDecoSticker stickerIntent$SelectDecoSticker0, Sticker sticker0, int v, Object object0) {
            if((v & 1) != 0) {
                sticker0 = stickerIntent$SelectDecoSticker0.sticker;
            }
            return stickerIntent$SelectDecoSticker0.copy(sticker0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof SelectDecoSticker ? A.areEqual(this.sticker, ((SelectDecoSticker)object0).sticker) : false;
        }

        public final Sticker getSticker() {
            return this.sticker;
        }

        @Override
        public int hashCode() {
            return this.sticker == null ? 0 : this.sticker.hashCode();
        }

        @Override
        public String toString() {
            return "SelectDecoSticker(sticker=" + this.sticker + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent$SelectStickerGroup;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "stickerGroup", "Lcom/kakao/kandinsky/sticker/contract/StickerGroup;", "(Lcom/kakao/kandinsky/sticker/contract/StickerGroup;)V", "getStickerGroup", "()Lcom/kakao/kandinsky/sticker/contract/StickerGroup;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class SelectStickerGroup implements StickerIntent {
        public static final int $stable;
        private final StickerGroup stickerGroup;

        public SelectStickerGroup(StickerGroup stickerGroup0) {
            A.checkNotNullParameter(stickerGroup0, "stickerGroup");
            super();
            this.stickerGroup = stickerGroup0;
        }

        public final StickerGroup component1() {
            return this.stickerGroup;
        }

        public final SelectStickerGroup copy(StickerGroup stickerGroup0) {
            A.checkNotNullParameter(stickerGroup0, "stickerGroup");
            return new SelectStickerGroup(stickerGroup0);
        }

        public static SelectStickerGroup copy$default(SelectStickerGroup stickerIntent$SelectStickerGroup0, StickerGroup stickerGroup0, int v, Object object0) {
            if((v & 1) != 0) {
                stickerGroup0 = stickerIntent$SelectStickerGroup0.stickerGroup;
            }
            return stickerIntent$SelectStickerGroup0.copy(stickerGroup0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof SelectStickerGroup ? A.areEqual(this.stickerGroup, ((SelectStickerGroup)object0).stickerGroup) : false;
        }

        public final StickerGroup getStickerGroup() {
            return this.stickerGroup;
        }

        @Override
        public int hashCode() {
            return this.stickerGroup.hashCode();
        }

        @Override
        public String toString() {
            return "SelectStickerGroup(stickerGroup=" + this.stickerGroup + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0013\u001A\u00020\u00122\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001A\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "LO/l;", "bounds", "<init>", "(LO/l;)V", "component1", "()LO/l;", "copy", "(LO/l;)Lcom/kakao/kandinsky/sticker/contract/StickerIntent$UpdateContentBounds;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LO/l;", "getBounds", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateContentBounds implements StickerIntent {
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

        public static UpdateContentBounds copy$default(UpdateContentBounds stickerIntent$UpdateContentBounds0, l l0, int v, Object object0) {
            if((v & 1) != 0) {
                l0 = stickerIntent$UpdateContentBounds0.bounds;
            }
            return stickerIntent$UpdateContentBounds0.copy(l0);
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerIntent$UpdatePhoto;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdatePhoto implements StickerIntent {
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

        public static UpdatePhoto copy$default(UpdatePhoto stickerIntent$UpdatePhoto0, KDPhoto kDPhoto0, int v, Object object0) {
            if((v & 1) != 0) {
                kDPhoto0 = stickerIntent$UpdatePhoto0.photo;
            }
            return stickerIntent$UpdatePhoto0.copy(kDPhoto0);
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

