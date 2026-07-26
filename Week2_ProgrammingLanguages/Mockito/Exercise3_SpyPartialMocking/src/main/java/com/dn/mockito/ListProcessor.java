package com.dn.mockito;
import java.util.List;
public class ListProcessor {
    public void process(List<String> list) {
        list.add("processed");
        System.out.println("Processing completed.");
    }
}
