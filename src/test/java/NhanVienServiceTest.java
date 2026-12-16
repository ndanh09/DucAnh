import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {
    public NhanVienService CchoQuang;
    @BeforeEach
    public void setCchoQuang(){
        CchoQuang = new NhanVienService();
        CchoQuang.themNhanVien(new NhanVien("Q1", "Phoc", 20, 12.5f, "Oke"));
    }
    public NhanVien tuoi(int tuoimoi){
        return new NhanVien("Q1", "Phoc", tuoimoi, 12.5f, "Oke");
    }
    @Test
    public void hople1(){
        boolean thucTe = CchoQuang.themNhanVien(tuoi(18));
        assertTrue(thucTe);
    }
    @Test
    public void hople2(){
        boolean thucTe = CchoQuang.themNhanVien(tuoi(60));
        assertTrue(thucTe);
    }
    @Test
    public void khonghople1(){
        assertThrows(IllegalArgumentException.class, ()->CchoQuang.themNhanVien(tuoi(17)));
    }
    @Test
    public void khonghople2(){
        assertThrows(IllegalArgumentException.class, ()->CchoQuang.themNhanVien(tuoi(61)));
    }
    @Test
    public void khonghople3(){
        assertThrows(IllegalArgumentException.class, ()->CchoQuang.themNhanVien(tuoi(-10)));
    }
}
