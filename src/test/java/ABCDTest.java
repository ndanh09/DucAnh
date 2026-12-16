import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ABCDTest {
    public ABCD Milo;
    @BeforeEach
    void setUp() {
        Milo = new ABCD();
    }
    @Test
    public void hople1() {
        double thucTe = Milo.phiGuiXe(1);
        assertEquals(5000, thucTe);
    }
    @Test
    public void hople2(){
        double thucTe = Milo.phiGuiXe(24);
        assertEquals(20000, thucTe);
    }
    @Test
    public void khonghople1(){
        assertThrows(IllegalArgumentException.class,()-> Milo.phiGuiXe(0));
    }
    @Test
    public void khonghople2(){
        assertThrows(IllegalArgumentException.class,()-> Milo.phiGuiXe(25));
    }
    @Test
    public void khonghople3(){
        assertThrows(IllegalArgumentException.class,()-> Milo.phiGuiXe(-6));
    }
}