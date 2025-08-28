package le;

import okio.ByteString;

public interface p {
    void onReadClose(int arg1, String arg2);

    void onReadMessage(String arg1);

    void onReadMessage(ByteString arg1);

    void onReadPing(ByteString arg1);

    void onReadPong(ByteString arg1);
}

