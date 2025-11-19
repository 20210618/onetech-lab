/*
 * Copyright (c) 2023 心语心愿
 */

package Adapter.Q2;

import java.io.*;

public interface FileIO {
    void readFromFile(String filename) throws IOException;

    void writeToFile(String filename) throws IOException;

    void setValue(String key, String value);

    String getValue(String key);
}
