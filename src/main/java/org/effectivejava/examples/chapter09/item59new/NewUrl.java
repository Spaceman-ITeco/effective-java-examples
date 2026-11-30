package org.effectivejava.examples.chapter09.item59new;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class NewUrl {
    // Printing the contents of a URL with transferTo, added in Java 9
    public static void main(String[] args) throws IOException {
        try (InputStream in = new URL("http://www.baidu.com/").openStream()) {
            in.transferTo(System.out);
        }
    }
}
