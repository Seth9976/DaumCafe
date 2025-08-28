package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001D\u0010\n\u001A\u00020\t2\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\n\u0010\u000Bj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"androidx/fragment/app/SpecialEffectsController$Operation$State", "", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "container", "Lkotlin/L;", "applyState", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "Companion", "androidx/fragment/app/g1", "REMOVED", "VISIBLE", "GONE", "INVISIBLE", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SpecialEffectsController.Operation.State extends Enum {
    private static final SpecialEffectsController.Operation.State[] $VALUES;
    public static final g1 Companion;
    public static final enum SpecialEffectsController.Operation.State GONE;
    public static final enum SpecialEffectsController.Operation.State INVISIBLE;
    public static final enum SpecialEffectsController.Operation.State REMOVED;
    public static final enum SpecialEffectsController.Operation.State VISIBLE;

    private static final SpecialEffectsController.Operation.State[] $values() [...] // Inlined contents

    static {
        SpecialEffectsController.Operation.State.REMOVED = new SpecialEffectsController.Operation.State("REMOVED", 0);
        SpecialEffectsController.Operation.State.VISIBLE = new SpecialEffectsController.Operation.State("VISIBLE", 1);
        SpecialEffectsController.Operation.State.GONE = new SpecialEffectsController.Operation.State("GONE", 2);
        SpecialEffectsController.Operation.State.INVISIBLE = new SpecialEffectsController.Operation.State("INVISIBLE", 3);
        SpecialEffectsController.Operation.State.$VALUES = new SpecialEffectsController.Operation.State[]{SpecialEffectsController.Operation.State.REMOVED, SpecialEffectsController.Operation.State.VISIBLE, SpecialEffectsController.Operation.State.GONE, SpecialEffectsController.Operation.State.INVISIBLE};
        SpecialEffectsController.Operation.State.Companion = new g1(null);
    }

    private SpecialEffectsController.Operation.State(String s, int v) {
        super(s, v);
    }

    public final void applyState(View view0, ViewGroup viewGroup0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(viewGroup0, "container");
        ViewGroup viewGroup1 = null;
        switch(h1.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                ViewParent viewParent0 = view0.getParent();
                if(viewParent0 instanceof ViewGroup) {
                    viewGroup1 = (ViewGroup)viewParent0;
                }
                if(viewGroup1 != null) {
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view0 + " from container " + viewGroup1);
                    }
                    viewGroup1.removeView(view0);
                }
                return;
            }
            case 2: {
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view0 + " to VISIBLE");
                }
                ViewParent viewParent1 = view0.getParent();
                if(viewParent1 instanceof ViewGroup) {
                    viewGroup1 = (ViewGroup)viewParent1;
                }
                if(viewGroup1 == null) {
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view0 + " to Container " + viewGroup0);
                    }
                    viewGroup0.addView(view0);
                }
                view0.setVisibility(0);
                return;
            }
            case 3: {
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view0 + " to GONE");
                }
                view0.setVisibility(8);
                return;
            }
            case 4: {
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view0 + " to INVISIBLE");
                }
                view0.setVisibility(4);
            }
        }
    }

    public static final SpecialEffectsController.Operation.State from(int v) {
        return SpecialEffectsController.Operation.State.Companion.from(v);
    }

    public static SpecialEffectsController.Operation.State valueOf(String s) {
        return (SpecialEffectsController.Operation.State)Enum.valueOf(SpecialEffectsController.Operation.State.class, s);
    }

    public static SpecialEffectsController.Operation.State[] values() {
        return (SpecialEffectsController.Operation.State[])SpecialEffectsController.Operation.State.$VALUES.clone();
    }
}

