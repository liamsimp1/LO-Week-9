public class MobilListrik extends KendaraanListrik {

    public MobilListrik(String nama, double kapasitasBaterai, double dayaSaatIni, double kecepatanPengisian){
        super(nama, kapasitasBaterai, dayaSaatIni, kecepatanPengisian);
    }
    public double hitungWaktuPengisian(){
        return ((kapasitasBaterai - dayaSaatIni) / kecepatanPengisian) * 1.1;
    }
}
