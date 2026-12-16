import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
    private final List<NhanVien> Kun = new ArrayList<>();
    public boolean trong(String s){
        return s.trim().isEmpty() || s==null;
    }
    public void validate(NhanVien nv){
        if(nv == null){
            throw new IllegalArgumentException("Sua Kun Nguyen Chat");
        }
        if(trong(nv.getHoTen())){
            throw new IllegalArgumentException("SKNT");
        }
        if(trong(nv.getMaNV())){
            throw new IllegalArgumentException("SKNT");
        }
        if(trong(nv.getPhongBan())){
            throw new IllegalArgumentException("SKNT");
        }
        if(nv.getTuoi() < 18 || nv.getTuoi() > 60){
            throw new IllegalArgumentException("Loi Tuoi");
        }
        if(nv.getLuong()<0){
            throw new IllegalArgumentException("May la Cho");
        }

    }
    public boolean themNhanVien(NhanVien nv){
        validate(nv);
        Kun.add(nv);
        return true;
    }
}
