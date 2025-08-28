package com.kakao.kandinsky.launcher;

import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SafePublicationLazyImpl;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsafeLazyImpl;
import kotlin.collections.s0;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.m;
import kotlinx.serialization.b;
import kotlinx.serialization.g;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000B\b\u0087\u0081\u0002\u0018\u0000 \u000B2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000BB\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyMenu;", "", "(Ljava/lang/String;I)V", "Resize", "Crop", "Effect", "Signature", "Sticker", "Mosaic", "Text", "Border", "Companion", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class KandinskyMenu extends Enum {
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyMenu$Companion;", "", "<init>", "()V", "", "Lcom/kakao/kandinsky/launcher/KandinskyMenu;", "menuList", "()Ljava/util/List;", "Lkotlinx/serialization/b;", "serializer", "()Lkotlinx/serialization/b;", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)KandinskyMenu.$cachedSerializer$delegate.getValue();
        }

        public final List menuList() {
            return s0.toList(KandinskyMenu.getEntries());
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    private static final a $ENTRIES;
    private static final KandinskyMenu[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final enum KandinskyMenu Border;
    public static final Companion Companion;
    public static final enum KandinskyMenu Crop;
    public static final enum KandinskyMenu Effect;
    public static final enum KandinskyMenu Mosaic;
    public static final enum KandinskyMenu Resize;
    public static final enum KandinskyMenu Signature;
    public static final enum KandinskyMenu Sticker;
    public static final enum KandinskyMenu Text;

    private static final KandinskyMenu[] $values() [...] // Inlined contents

    static {
        l l0;
        KandinskyMenu.Resize = new KandinskyMenu("Resize", 0);
        KandinskyMenu.Crop = new KandinskyMenu("Crop", 1);
        KandinskyMenu.Effect = new KandinskyMenu("Effect", 2);
        KandinskyMenu.Signature = new KandinskyMenu("Signature", 3);
        KandinskyMenu.Sticker = new KandinskyMenu("Sticker", 4);
        KandinskyMenu.Mosaic = new KandinskyMenu("Mosaic", 5);
        KandinskyMenu.Text = new KandinskyMenu("Text", 6);
        KandinskyMenu.Border = new KandinskyMenu("Border", 7);
        KandinskyMenu[] arr_kandinskyMenu = {KandinskyMenu.Resize, KandinskyMenu.Crop, KandinskyMenu.Effect, KandinskyMenu.Signature, KandinskyMenu.Sticker, KandinskyMenu.Mosaic, KandinskyMenu.Text, KandinskyMenu.Border};
        KandinskyMenu.$VALUES = arr_kandinskyMenu;
        KandinskyMenu.$ENTRIES = new EnumEntriesList(arr_kandinskyMenu);
        KandinskyMenu.Companion = new Companion(null);
        U7.a a0 = KandinskyMenu.Companion.1.INSTANCE;
        if(LazyThreadSafetyMode.PUBLICATION == null) {
            NullPointerException nullPointerException0 = new NullPointerException(A.a("mode"));
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        if(a0 == null) {
            NullPointerException nullPointerException1 = new NullPointerException(A.a("initializer"));
            A.b(A.class.getName(), nullPointerException1);
            throw nullPointerException1;
        }
        int v = m.$EnumSwitchMapping$0[LazyThreadSafetyMode.PUBLICATION.ordinal()];
        switch(v) {
            case 1: {
                l0 = new SynchronizedLazyImpl(a0, null, 2, null);
                break;
            }
            case 2: {
                l0 = new SafePublicationLazyImpl(a0);
                break;
            }
            default: {
                if(v != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 = new UnsafeLazyImpl(a0);
                break;
            }
        }
        KandinskyMenu.$cachedSerializer$delegate = l0;
    }

    private KandinskyMenu(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return KandinskyMenu.$ENTRIES;
    }

    public static KandinskyMenu valueOf(String s) {
        return (KandinskyMenu)Enum.valueOf(KandinskyMenu.class, s);
    }

    public static KandinskyMenu[] values() {
        return (KandinskyMenu[])KandinskyMenu.$VALUES.clone();
    }
}

