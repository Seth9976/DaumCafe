package G5;

import Z5.a;
import Z5.c;
import com.google.firebase.components.DependencyException;
import java.util.Set;

public final class y implements c {
    public final Set a;
    public final c b;

    public y(Set set0, c c0) {
        super();
        this.a = set0;
        this.b = c0;
    }

    @Override  // Z5.c
    public void publish(a a0) {
        if(!this.a.contains(a0.getType())) {
            throw new DependencyException("Attempting to publish an undeclared event " + a0 + ".");
        }
        this.b.publish(a0);
    }
}

