package com.dn.mockito;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.ArrayList;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ListProcessorTest {

    @Spy
    private List<String> spyList = new ArrayList<>();

    @Test
    void testSpyList() {
        spyList.add("one");
        spyList.add("two");

        // Real method is called, so size should be 2
        assertEquals(2, spyList.size());

        // Stubbing one of the methods of the spy
        doReturn(100).when(spyList).size();
        assertEquals(100, spyList.size());

        // Verifying interaction
        verify(spyList).add("one");
        verify(spyList).add("two");
    }
}
