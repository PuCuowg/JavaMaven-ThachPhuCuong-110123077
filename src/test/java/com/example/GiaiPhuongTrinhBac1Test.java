package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GiaiPhuongTrinhBac1Test {

    @Test
    public void testCoNghiem() {

        assertEquals(
                "x = 2.0",
                GiaiPhuongTrinhBac1.giai(2, -4)
        );
    }
}
