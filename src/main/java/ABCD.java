public class ABCD {
    public int phiGuiXe(double soGio){
        if(soGio<=0 || soGio > 24 ){
            throw new IllegalArgumentException("So Gio Khong Hop Le");
        }
        if(soGio<=2){
            return 5000;
        }
        if(soGio<=8){
            return 10000;
        }
        return 20000;
    }
}
