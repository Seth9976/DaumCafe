package H;

import java.util.Map;

public interface l extends e {
    k builder();

    l clear();

    @Override  // H.e
    f getEntries();

    @Override  // H.e
    f getKeys();

    @Override  // H.e
    b getValues();

    l put(Object arg1, Object arg2);

    l putAll(Map arg1);

    l remove(Object arg1);

    l remove(Object arg1, Object arg2);
}

