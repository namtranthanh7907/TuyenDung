package test;

import java.time.format.DateTimeFormatter;

import model.CongTy;
import model.DotTuyenDung;
import model.HoSoUngVien;
import model.QuaTrinhLamViec;
import model.TapDoan;
import model.ThongKeKinhNghiem;
import model.TienIch;
import model.ViTriTuyenDung;

public class Main {
	
	
	
	public static void main(String[] args) {
		demoGD3();
	}
	
	
	public static void demoGD2() {
		System.out.println("\n========== GD2 - QUAN LY DOI TAC TUYEN DUNG ==========");
		
		//tao vi tri tuyen dung
		ViTriTuyenDung vt1 = new ViTriTuyenDung(
                "Java Developer", "Ha Noi", 5, 2500, 1200,
                "VT01", "Phat trien ung dung Java");

        ViTriTuyenDung vt2 = new ViTriTuyenDung(
                "Tester", "TPHCM", 3, 1800, 900,
                "VT02", "Kiem thu phan mem");
        
        ViTriTuyenDung vt3 = new ViTriTuyenDung(
                "Marketing Executive", "Ha Noi", 4, 2000, 1000,
                "VT03", "Trien khai chien dich Marketing");

		
        
        //tao dot tuyen dung
        DotTuyenDung dot1 = new DotTuyenDung(
                "DTD01",
                "01/05/2026",
                "31/12/2026",
                "Dot tuyen dung IT",
                "Tuyen dung nhan su cong nghe thong tin");

        DotTuyenDung dot2 = new DotTuyenDung(
                "DTD02",
                "01/06/2026",
                "31/12/2026",
                "Dot tuyen dung Marketing",
                "Tuyen dung nhan su Marketing");
        
        //them vi tri va tao dot tuyen dung
        
        System.out.println("\n--- THEM VA QUAN LY VI TRI ---");
        
        System.out.println("Them vi tri lan luot VT01 VT02 VT03: "
        		+ dot1.themViTri(vt1) + " " + dot1.themViTri(vt2) + " " + dot1.themViTri(vt3));
        
        System.out.println("Tim ten vi tri VT01: " + dot1.timViTri("VT01").getTenViTri());
        System.out.println("So vi tri dot 1: " + dot1.demSoViTri());
        
        //thong ke dot tuyen dung
        System.out.println("\n--- THONG KE DOT TUYEN DUNG ---");

        System.out.println("Con han: " + dot1.kiemTraConHan());
        System.out.println("Tong chi tieu: " + dot1.tongChiTieuTuyenDung());
        System.out.println("Vi tri luong cao nhat: " + dot1.timViTriLuongCaoNhat().getTenViTri());
        System.out.println("Vi tri co chi tieu cao nhat: "
                + dot1.timViTriCoSoLuongTuyenCaoNhat().getTenViTri());
        System.out.println("Vi tri co nhieu ho so nhat: "
                + dot1.timViTriCoNhieuHoSoNhat().getTenViTri());

        System.out.println("So luot ho so: "
                + dot1.demTongLuotHoSoUngTuyen());

        System.out.println("So vi tri con chi tieu: "
                + dot1.demViTriConChiTieu());

        System.out.println("So ho so dat yeu cau: "
                + dot1.demTongHoSoDatYeuCau());

        System.out.print("Loc vi tri luong toi thieu tu 1000: " );
        for(ViTriTuyenDung vt : dot1.locViTriTheoLuongToiThieu(1000)) {
        	System.out.print(vt.getTenViTri() + " ");
        }

        dot1.sapXepViTriTheoTen();
        dot1.capNhatMoTa("Dot tuyen dung da duoc cap nhat mo ta");
        
     //Tao cac cong ty
        CongTy ct1 = new CongTy(
                "0101234567", "GAY Software",
                "Cong nghe thong tin", 1500,
                "13/09/1999", "TPHCM",
                "abc@gmail.com", "0241111111");

        CongTy ct2 = new CongTy(
                "0109998887", "LGBT Marketing",
                "Marketing", 2500,
                "20/02/2010", "TPHCM",
                "xyz@gmail.com", "0282222222");

        CongTy ct3 = new CongTy(
                "0312345678", "Tech Finance",
                "Cong nghe thong tin", 3000,
                "08/03/2015", "TPHCM",
                "tech@gmail.com", "0283333333");
        
     //them dot vao cong ty
        System.out.println("\n--- QUAN LY CONG TY ---");

        ct1.themDotTuyenDung(dot1);
        ct2.themDotTuyenDung(dot2);

        System.out.println("Them dot tuyen dung vao CT3: "
                + ct3.themDotTuyenDung(new DotTuyenDung(
                        "DTD03", "01/08/2026", "31/12/2026",
                        "Dot tuyen dung moi", "Mo rong nhan su")));

        System.out.println("So dot tuyen dung CT1: "
                + ct1.demSoDotTuyenDung());

        System.out.println("Tong vi tri CT1: "
                + ct1.demTongViTriTuyenDung());

        System.out.println("Tong chi tieu CT1: "
                + ct1.demTongChiTieuDangTuyen());

        System.out.println("Dot moi nhat CT1: "
                + ct1.timDotTuyenDungMoiNhat().getTenDot());

        System.out.println("Dot con han CT1: "
                + ct1.demDotTuyenDungConHan());

        System.out.println("Dot co chi tieu cao nhat CT1: "
                + ct1.timDotTuyenDungChiTieuCaoNhat().getTenDot());

        System.out.println("Dot co chi tieu thap nhat CT1: "
                + ct1.timDotTuyenDungChiTieuThapNhat().getTenDot());

        System.out.println("Dot co nhieu ho so nhat CT1: "
                + ct1.timDotTuyenDungCoNhieuHoSoNhat().getTenDot());

        ct1.sapXepDotTheoId();

        
     //Tao tap doan va them cong ty
        TapDoan tapDoan = new TapDoan(
                "TD01", "Tap doan ABC");

        System.out.println("\n--- QUAN LY TAP DOAN ---");

        System.out.println("Them lan luot CT1 CT2 CT3: "
        			+ tapDoan.themCongTy(ct1) + " " + tapDoan.themCongTy(ct2) + " " + tapDoan.themCongTy(ct3));

        System.out.println("Them trung CT1: "
                + tapDoan.themCongTy(ct1));

        System.out.println("So cong ty: "
                + tapDoan.demSoCongTy());

        System.out.println("Tim CT1: "
                + tapDoan.timCongTy("0101234567").getTenCT());

        System.out.println("Tim cong ty khong ton tai: "
                + tapDoan.timCongTy("999"));

        System.out.println("Tong von tap doan: "
                + tapDoan.tongVonTapDoan());

        System.out.println("Danh sach linh vuc: "
                + tapDoan.getSetLinhVuc());

        System.out.print("Loc cong ty CNTT: ");
        for(CongTy ct : tapDoan.locCongTyTheoLinhVuc("Cong nghe thong tin")) {
        	System.out.print("[" +ct.getTenCT() + "]" + " ");
        }

        System.out.println("Dem cong ty CNTT: "
                + tapDoan.demCongTyTheoLinhVuc("Cong nghe thong tin"));

        System.out.println("Thong ke cong ty theo linh vuc: "
                + tapDoan.thongKeSoCongTyTheoLinhVuc());

        System.out.println("Cong ty moi thanh lap: "
                + tapDoan.timCongTyMoiThanhLap().getTenCT());

        System.out.println("Cong ty von cao nhat: "
                + tapDoan.timCongTyVonCaoNhat().getTenCT());

        System.out.println("Cong ty von thap nhat: "
                + tapDoan.timCongTyVonThapNhat().getTenCT());

        System.out.println("Tong vi tri tuyen dung: "
                + tapDoan.demTongViTriTuyenDung());

        System.out.println("Tong chi tieu dang tuyen: "
                + tapDoan.demTongChiTieuDangTuyen());

        System.out.println("Cong ty co nhu cau tuyen dung cao nhat: "
                + tapDoan.timCongTyCoNhuCauTuyenDungCaoNhat().getTenCT());

        tapDoan.sapXepCongTyTheoVon();
        System.out.print("Danh sach sau khi sap xep theo von: ");
        for(CongTy ct : tapDoan.layDanhSachCongTy()) {
        	System.out.print("[" + ct.getTenCT() + ": " + ct.getVonDL() + "]" + " ");
 
        }

        System.out.println();
        
        tapDoan.sapXepCongTyTheoTen();
        System.out.print("Danh sach sau khi sap xep theo ten: ");
        
        for(CongTy ct : tapDoan.layDanhSachCongTy()) {
        	System.out.print("[" + ct.getTenCT() + "]" + " ");
 
        }
        System.out.println();
        System.out.println("Xoa CT3: "
                + tapDoan.xoaCongTy("0312345678"));

        System.out.println("So cong ty sau khi xoa: "
                + tapDoan.demSoCongTy());

	}
	
	public static void demoGD3() {
		
		System.out.println("\n========== GD3 - QUAN LY KINH NGHIEM UNG VIEN ==========");
		
		//tao ho so ung vien
		HoSoUngVien hs1 = new HoSoUngVien(
                "HS01", "Tran Thanh Nam", "07/09/2007",
                "TPHCM", "Nam", "Dai hoc",
                "a@gmail.com", "0900000001",
                "Ky su", "Cong nghe thong tin",
                1.70, 65.0);

        HoSoUngVien hs2 = new HoSoUngVien(
                "HS02", "Truong Tung Duong", "20/05/2007",
                "TPHCM", "Nu", "Dai hoc",
                "b@gmail.com", "0900000002",
                "Cu nhan", "Marketing",
                1.60, 50.0);
		
        
        //them kinh nghiem
        hs1.themKinhNghiem("Marketing", 2);
        hs1.themKinhNghiem("Java", 3);
        hs1.themNgoaiNgu("Tieng Anh", "B2");

        hs2.themKinhNghiem("Marketing", 4);
        hs2.themNgoaiNgu("Tieng Anh", "C1");
        
        
        //Them qua trinh lam viec
        QuaTrinhLamViec qt1 = new QuaTrinhLamViec(
                "01/01/2020", "31/12/2021",
                "Nhan vien Marketing", "Cong ty ABC",
                "0900000000", "Lap ke hoach marketing",
                "Hoan thanh KPI", "Marketing");

        QuaTrinhLamViec qt2 = new QuaTrinhLamViec(
                "01/01/2022", "31/12/2023",
                "Truong nhom Marketing", "Cong ty XYZ",
                "0900000000", "Quan ly nhom",
                "Tang doanh thu", "Marketing");

        QuaTrinhLamViec qt3 = new QuaTrinhLamViec(
                "01/01/2022", "31/12/2024",
                "Java Developer", "Cong ty Tech",
                "0900000000", "Phat trien backend",
                "Hoan thanh du an", "Java");

        hs1.themQuaTrinhLamViec(qt1);
        hs1.themQuaTrinhLamViec(qt2);
        hs1.themQuaTrinhLamViec(qt3);
        
        //kiem tra qua trinh lam viec
        System.out.println("\n--- QUA TRINH LAM VIEC ---");

        System.out.println("Qua trinh 1 hop le: " + qt1.hopLe());
        System.out.println("Qua trinh 1 dang lam viec: "
                + qt1.tinhTrangLamViec());

        System.out.println("Ngay bat dau: " + qt1.layNgayBatDau().format(DateTimeFormatter.ofPattern("dd/MM?uuuu")));
        System.out.println("Ngay ket thuc: " + qt1.layNgayKetThuc().format(DateTimeFormatter.ofPattern("dd/MM?uuuu")));

        System.out.println("So thang lam viec QT1: "
                + qt1.tinhSoThangLamViec());

        qt1.capNhatQuaTrinhLamViec("Chuyen vien Marketing");

        System.out.println("Thong tin QT1 sau cap nhat: " + qt1);


     //kiem tra thong tin ho so
        System.out.println("\n--- THONG TIN HO SO ---");

        System.out.println(hs1);
        System.out.println("Tuoi: " + hs1.tinhTuoi());

        System.out.println("So nam kinh nghiem Marketing: "
                + hs1.laySoNamKinhNghiem("Marketing"));

        System.out.println("So nam kinh nghiem Java: "
                + hs1.laySoNamKinhNghiem("Java"));

        System.out.println("Trinh do tieng Anh: "
                + hs1.layTrinhDoNgoaiNgu("Tieng Anh"));

        System.out.println("Tim khoa Marketing: "
                + hs1.timKhoa(hs1.getLinhVuc_KNghiem(), "marketing"));

        hs1.themKinhNghiem("Java", 4);
        hs1.themNgoaiNgu("Tieng Nhat", "N3");
        hs1.capNhatDiaChi("Da Nang");

        System.out.println("Java sau cap nhat: "
                + hs1.laySoNamKinhNghiem("Java"));

        System.out.println("Tieng Nhat sau khi them: "
                + hs1.layTrinhDoNgoaiNgu("Tieng Nhat"));

        System.out.println("Dia chi sau cap nhat: "
                + hs1.getDiaChiThuongTru());
        
        // 6. Thong ke kinh nghiem
        System.out.println("\n--- THONG KE KINH NGHIEM ---");

        System.out.println("So thang Marketing: "
                + hs1.tinhSoThangLamViec("Marketing"));

        System.out.println("So thang Java: "
                + hs1.tinhSoThangLamViec("Java"));

        System.out.println("So nam kinh nghiem tong hop Marketing: "
                + hs1.laySoNamKinhNghiemTongHop("Marketing"));

        System.out.println("Tom tat kinh nghiem Marketing: "
                + hs1.tomTatKinhNghiem("Marketing"));

        System.out.println("Tom tat kinh nghiem Java: "
                + hs1.tomTatKinhNghiem("Java"));

        System.out.println("Tom tat linh vuc: "
                + hs1.tomTatLinhVuc());

        System.out.println("Tong so thang kinh nghiem: "
                + ThongKeKinhNghiem.tinhTongSoThang(hs1));

        System.out.println("So thang Marketing tinh bang ThongKe: "
                + ThongKeKinhNghiem.tinhSoThang(hs1, "Marketing"));

        System.out.println("So qua trinh Marketing: "
                + ThongKeKinhNghiem.layQuaTrinhTheoLinhVuc(
                        hs1, "Marketing").size());

        System.out.println("Kiem tra qua trinh thuoc Marketing: "
                + ThongKeKinhNghiem.cungLinhVuc(qt1, "Marketing"));
	}
	
	public static void demoGD4() {
		
	}
}
