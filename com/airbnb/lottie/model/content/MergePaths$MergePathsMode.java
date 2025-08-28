package com.airbnb.lottie.model.content;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class MergePaths.MergePathsMode extends Enum {
    private static final MergePaths.MergePathsMode[] $VALUES;
    public static final enum MergePaths.MergePathsMode ADD;
    public static final enum MergePaths.MergePathsMode EXCLUDE_INTERSECTIONS;
    public static final enum MergePaths.MergePathsMode INTERSECT;
    public static final enum MergePaths.MergePathsMode MERGE;
    public static final enum MergePaths.MergePathsMode SUBTRACT;

    private static MergePaths.MergePathsMode[] $values() [...] // Inlined contents

    static {
        MergePaths.MergePathsMode.MERGE = new MergePaths.MergePathsMode("MERGE", 0);
        MergePaths.MergePathsMode.ADD = new MergePaths.MergePathsMode("ADD", 1);
        MergePaths.MergePathsMode.SUBTRACT = new MergePaths.MergePathsMode("SUBTRACT", 2);
        MergePaths.MergePathsMode.INTERSECT = new MergePaths.MergePathsMode("INTERSECT", 3);
        MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS = new MergePaths.MergePathsMode("EXCLUDE_INTERSECTIONS", 4);
        MergePaths.MergePathsMode.$VALUES = new MergePaths.MergePathsMode[]{MergePaths.MergePathsMode.MERGE, MergePaths.MergePathsMode.ADD, MergePaths.MergePathsMode.SUBTRACT, MergePaths.MergePathsMode.INTERSECT, MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS};
    }

    private MergePaths.MergePathsMode(String s, int v) {
        super(s, v);
    }

    public static MergePaths.MergePathsMode forId(int v) {
        switch(v) {
            case 1: {
                return MergePaths.MergePathsMode.MERGE;
            }
            case 2: {
                return MergePaths.MergePathsMode.ADD;
            }
            case 3: {
                return MergePaths.MergePathsMode.SUBTRACT;
            }
            case 4: {
                return MergePaths.MergePathsMode.INTERSECT;
            }
            case 5: {
                return MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS;
            }
            default: {
                return MergePaths.MergePathsMode.MERGE;
            }
        }
    }

    public static MergePaths.MergePathsMode valueOf(String s) {
        return (MergePaths.MergePathsMode)Enum.valueOf(MergePaths.MergePathsMode.class, s);
    }

    public static MergePaths.MergePathsMode[] values() {
        return (MergePaths.MergePathsMode[])MergePaths.MergePathsMode.$VALUES.clone();
    }
}

