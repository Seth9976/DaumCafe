package n2;

import com.airbnb.lottie.model.content.MergePaths.MergePathsMode;

public abstract class m {
    public static final int[] a;

    static {
        int[] arr_v = new int[MergePaths.MergePathsMode.values().length];
        m.a = arr_v;
        try {
            arr_v[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            m.a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            m.a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            m.a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            m.a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

