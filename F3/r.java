package f3;

import java.util.Set;

public interface r extends q {
    @Override  // f3.q
    byte[] getExtras();

    @Override  // f3.q
    String getName();

    Set getSupportedEncodings();
}

