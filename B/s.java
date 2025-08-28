package b;

import com.kakao.kandinsky.preview.DimState;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class s extends Enum {
    public final DimState a;
    public final boolean b;
    public static final a2.s c;
    public static final enum s d;
    public static final enum s e;
    public static final enum s f;
    public static final enum s g;
    public static final enum s h;
    public static final enum s i;
    public static final enum s j;
    public static final enum s k;
    public static final enum s l;
    public static final s[] m;

    static {
        s.d = new s("Home", 0, null, true, 1);
        s.e = new s("Resize", 1, null, false, 3);
        s.f = new s("Crop", 2, DimState.None, false, 2);
        s.g = new s("Effect", 3, null, true, 1);
        s.h = new s("Signature", 4, null, false, 3);
        s.i = new s("Sticker", 5, DimState.Image, false, 2);
        s.j = new s("Mosaic", 6, null, false, 3);
        s.k = new s("Text", 7, DimState.Image, false, 2);
        s.l = new s("Border", 8, null, false, 3);
        s[] arr_s = {s.d, s.e, s.f, s.g, s.h, s.i, s.j, s.k, s.l};
        s.m = arr_s;
        A.checkNotNullParameter(arr_s, "entries");
        new EnumEntriesList(arr_s);
        s.c = new a2.s();
    }

    public s(String s, int v, DimState dimState0, boolean z) {
        super(s, v);
        this.a = dimState0;
        this.b = z;
    }

    public s(String s, int v, DimState dimState0, boolean z, int v1) {
        if((v1 & 1) != 0) {
            dimState0 = DimState.Decoration;
        }
        if((v1 & 2) != 0) {
            z = false;
        }
        this(s, v, dimState0, z);
    }

    public static s valueOf(String s) {
        return (s)Enum.valueOf(s.class, s);
    }

    public static s[] values() {
        return (s[])s.m.clone();
    }
}

