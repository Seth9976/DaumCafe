package s2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.MergePaths.MergePathsMode;
import n2.d;
import n2.n;

public final class i implements c {
    public final String a;
    public final MergePaths.MergePathsMode b;
    public final boolean c;

    public i(String s, MergePaths.MergePathsMode mergePaths$MergePathsMode0, boolean z) {
        super();
        this.a = s;
        this.b = mergePaths$MergePathsMode0;
        this.c = z;
    }

    public MergePaths.MergePathsMode getMode() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    public boolean isHidden() {
        return this.c;
    }

    @Override  // s2.c
    public d toContent(C c0, j j0, t2.c c1) {
        if(!c0.isFeatureFlagEnabled(LottieFeatureFlag.MergePathsApi19)) {
            w2.d.warning("Animation contains merge paths but they are disabled.");
            return null;
        }
        return new n(this);
    }

    @Override
    public String toString() {
        return "MergePaths{mode=" + this.b + '}';
    }
}

