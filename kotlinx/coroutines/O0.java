package kotlinx.coroutines;

import androidx.compose.animation.j0;

public final class o0 implements F0 {
    public final boolean b;

    public o0(boolean z) {
        super();
        this.b = z;
    }

    @Override  // kotlinx.coroutines.F0
    public d1 getList() {
        return null;
    }

    @Override  // kotlinx.coroutines.F0
    public boolean isActive() {
        return this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Empty{");
        return this.isActive() ? j0.q(stringBuilder0, "Active", '}') : j0.q(stringBuilder0, "New", '}');
    }
}

