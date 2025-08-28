package androidx.compose.ui.graphics;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"androidx/compose/ui/graphics/PathSegment$Type", "", "Landroidx/compose/ui/graphics/PathSegment$Type;", "<init>", "(Ljava/lang/String;I)V", "Move", "Line", "Quadratic", "Conic", "Cubic", "Close", "Done", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class PathSegment.Type extends Enum {
    private static final PathSegment.Type[] $VALUES;
    public static final enum PathSegment.Type Close;
    public static final enum PathSegment.Type Conic;
    public static final enum PathSegment.Type Cubic;
    public static final enum PathSegment.Type Done;
    public static final enum PathSegment.Type Line;
    public static final enum PathSegment.Type Move;
    public static final enum PathSegment.Type Quadratic;

    private static final PathSegment.Type[] $values() [...] // Inlined contents

    static {
        PathSegment.Type.Move = new PathSegment.Type("Move", 0);
        PathSegment.Type.Line = new PathSegment.Type("Line", 1);
        PathSegment.Type.Quadratic = new PathSegment.Type("Quadratic", 2);
        PathSegment.Type.Conic = new PathSegment.Type("Conic", 3);
        PathSegment.Type.Cubic = new PathSegment.Type("Cubic", 4);
        PathSegment.Type.Close = new PathSegment.Type("Close", 5);
        PathSegment.Type.Done = new PathSegment.Type("Done", 6);
        PathSegment.Type.$VALUES = new PathSegment.Type[]{PathSegment.Type.Move, PathSegment.Type.Line, PathSegment.Type.Quadratic, PathSegment.Type.Conic, PathSegment.Type.Cubic, PathSegment.Type.Close, PathSegment.Type.Done};
    }

    private PathSegment.Type(String s, int v) {
        super(s, v);
    }

    public static PathSegment.Type valueOf(String s) {
        return (PathSegment.Type)Enum.valueOf(PathSegment.Type.class, s);
    }

    public static PathSegment.Type[] values() {
        return (PathSegment.Type[])PathSegment.Type.$VALUES.clone();
    }
}

