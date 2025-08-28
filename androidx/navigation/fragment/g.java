package androidx.navigation.fragment;

import androidx.fragment.app.J;
import androidx.navigation.NavController;
import kotlin.jvm.internal.A;

public abstract class g {
    public static final NavController findNavController(J j0) {
        A.checkNotNullParameter(j0, "<this>");
        return NavHostFragment.Companion.findNavController(j0);
    }
}

