package test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import model.AYeuCauTuyenDung;
import model.CongTy;
import model.DotTuyenDung;
import model.HoSoUngVien;
import model.KetQuaUngTuyen;
import model.PhongVan;
import model.QuaTrinhLamViec;
import model.TapDoan;
import model.ThongKeKinhNghiem;
import model.TienIch;
import model.ViTriTuyenDung;
import model.YC_BangCap;
import model.YC_ChuyenNganh;
import model.YC_GTinh;
import model.YC_KNghiem;
import model.YC_NgoaiHinh;
import model.YC_NgoaiNgu;
import model.YC_TrinhDo;
import model.YC_Tuoi;

public class Main {
	
	
	
	public static void main(String[] args) {
		demoGD4();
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


        System.out.println("So vi tri con chi tieu: "
                + dot1.demViTriConChiTieu());


        System.out.print("Loc vi tri luong toi thieu tu 1000: " );
        for(ViTriTuyenDung vt : dot1.locViTriTheoLuongToiThieu(1000)) {
        	System.out.print(vt.getMaViTri() + "-" + vt.getTenViTri() + ". ");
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
        System.out.println("\n\n--- QUAN LY CONG TY ---");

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
        //cap nhat vi tri lam viec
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


        hs1.themKinhNghiem("Java", 4);
        hs1.themNgoaiNgu("Tieng Nhat", "N3");
        hs1.capNhatDiaChi("Da Nang");

        System.out.println("Java sau cap nhat: "
                + hs1.laySoNamKinhNghiem("Java"));

        System.out.println("Tieng Nhat sau khi them: "
                + hs1.layTrinhDoNgoaiNgu("Tieng Nhat"));

        System.out.println("Dia chi sau cap nhat: "
                + hs1.getDiaChiThuongTru());
        
        //thong ke kinh nghiem
        System.out.println("\n--- THONG KE KINH NGHIEM ---");

        System.out.println("So thang Marketing: "
                + hs1.tinhSoThangLamViec("Marketing"));

        System.out.println("So nam kinh nghiem tong hop cua linh vuc Marketing: "
                + hs1.laySoNamKinhNghiemTongHop("Marketing"));

        System.out.println("Tom tat kinh nghiem Marketing: "
                + hs1.tomTatKinhNghiem("Marketing"));

        System.out.println("Tom tat kinh nghiem Java: "
                + hs1.tomTatKinhNghiem("Java"));


        System.out.println("Tong so thang lam viec: "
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
		
		System.out.println("\n========== GD4 - QUY TRINH TUYEN CHON ==========");
		
		System.out.println("\n---: THIET LAP YEU CAU TUYEN DUNG ---");

	    ViTriTuyenDung vt = new ViTriTuyenDung(
	            "Java Developer",
	            "TPHCM",
	            2,
	            2500,
	            1200,
	            "VT04",
	            "Phat trien ung dung Java Backend");
	    //tao cac yeu cau tuyen dung
	    AYeuCauTuyenDung yc1 = new YC_BangCap(
	            "YC01", 5, true, "Ky su", "Bang ky su");
	    int soNam = 2;
	    AYeuCauTuyenDung yc2 = new YC_KNghiem(
	            "YC02", soNam > 2 ? 5 : 3, false, "Java", soNam);

	    AYeuCauTuyenDung yc3 = new YC_TrinhDo(
	            "YC03", 4, true, "Dai hoc");

	    AYeuCauTuyenDung yc4 = new YC_ChuyenNganh(
	            "YC04", 5, true, "Cong nghe thong tin");
	    
	    AYeuCauTuyenDung yc5 = new YC_GTinh(
	            "YC05", 0, false, "");
	    
	    AYeuCauTuyenDung yc6 = new YC_NgoaiHinh(
	            "YC06", 0, false, 1.0, 1.7, 40, 100);
	    
	    AYeuCauTuyenDung yc7 = new YC_Tuoi(
	            "YC07", 1, false, 22, 50);
	    
	    AYeuCauTuyenDung yc8 = new YC_NgoaiNgu(
	            "YC08", 5, true, "Tieng Anh", "B2");
	    
	    System.out.println("Them yeu cau bang cap: " + vt.themYeuCau(yc1));
	    System.out.println("Them yeu cau kinh nghiem: " + vt.themYeuCau(yc2));
	    System.out.println("Them yeu cau trinh do: " + vt.themYeuCau(yc3));
	    System.out.println("Them yeu cau chuyen nganh: " + vt.themYeuCau(yc4));
	    System.out.println("Them yeu cau gioi tinh: " + vt.themYeuCau(yc5));	    
	    System.out.println("Them yeu cau ngoai hinh: " + vt.themYeuCau(yc6));
	    System.out.println("Them yeu cau tuoi: " + vt.themYeuCau(yc7));
	    System.out.println("Them yeu cau ngoai ngu: " + vt.themYeuCau(yc8));
	    
	    
	    
	    
	    
	    
	    System.out.println("\n--- TIEP NHAN HO SO ---");

	    //su dung du lieu da co trong demoGD3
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
	    
	    HoSoUngVien hs3 = new HoSoUngVien(
	            "HS03", "Nguyen Van C", "15/03/2001",
	            "TPHCM", "Nam", "Dai hoc",
	            "c@gmail.com", "0900000003",
	            "Ky su", "Cong nghe thong tin",
	            1.72, 68.0);

	    // Bo sung kinh nghiem Java
	    hs3.themKinhNghiem("Java", 1);
	    hs3.themNgoaiNgu("Tieng Anh", "B2");

	    //bo sung kinh nghiem nhu demoGD3
	    hs1.themKinhNghiem("Marketing", 3);
	    hs1.themKinhNghiem("Java", 10);
	    hs1.themNgoaiNgu("Tieng Anh", "B2");

	    hs2.themKinhNghiem("Marketing", 4);
	    hs2.themNgoaiNgu("Tieng Anh", "C1");

	    System.out.println("Nop ho so HS01: " + vt.nopHoSo(hs1));
	    System.out.println("Nop ho so HS02: " + vt.nopHoSo(hs2));
	    System.out.println("Nop ho so HS03: " + vt.nopHoSo(hs3));

	    System.out.println("Nop trung HS01: " + vt.nopHoSo(hs1));
	    System.out.println("Tong so ung vien: " + vt.demSoLuongUngVien());

	    System.out.println("Tim HS01: " + vt.timHoSo("HS01").getHoTen());
	    
	    
	    
	    
	    System.out.println("\n--- LOC HO SO PHU HOP ---");

	    System.out.println("HS01 dap ung yeu cau: " + vt.kiemTraYeuCau(hs1));
	    System.out.println("HS02 dap ung yeu cau: " + vt.kiemTraYeuCau(hs2));
	    System.out.println("HS03 dap ung yeu cau: " + vt.kiemTraYeuCau(hs3));

	    System.out.println("Diem ho so HS01: " + String.format("%.2f", vt.tinhDiemHoSo(hs1)));
	    System.out.println("Diem ho so HS02: " + String.format("%.2f", vt.tinhDiemHoSo(hs2)));
	    System.out.println("Diem ho so HS03: " + String.format("%.2f", vt.tinhDiemHoSo(hs3)));

	    ArrayList<HoSoUngVien> dsHoSoDat = vt.locHoSoPhuHop();

	    System.out.println("\nDanh sach ho so phu hop:");

	    for (HoSoUngVien hs : dsHoSoDat) {
	        System.out.println(hs.getMaHS() + " - " + hs.getHoTen());
	    }
	    
	    
	    
	    
	    
	    
	    
	    System.out.println("\n--- XET DUYET HO SO ---");

	    ArrayList<KetQuaUngTuyen> dsKetQua = vt.xetDuyetHoSo();

	    for (KetQuaUngTuyen kq : dsKetQua) {
	        System.out.println(kq);
	    }

	    System.out.println("Ket qua HS01: "
	            + vt.timKetQua("HS01").getTrangThaiUngTuyen());

	    System.out.println("Ket qua HS02: "
	            + vt.timKetQua("HS02").getTrangThaiUngTuyen());
	    
	    System.out.println("Ket qua HS03: "
	            + vt.timKetQua("HS03").getTrangThaiUngTuyen());
	    
	    
	    System.out.println("\n--- TAO CUOC PHONG VAN VONG 1 ---");

	    LocalDate ngayMoPhong = LocalDate.now().plusDays(1);
	    LocalDate ngayDaPhongVan = LocalDate.now().minusDays(1);

	    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	    //tao lich phong van cho cac ho so dat yeu cau
	    int soLichV1 = vt.taoLichPhongVan(
	            1,
	            ngayMoPhong.format(fmt),
	            "09:00",
	            "Truc tiep",
	            "Van phong ABC",
	            "Nguyen Van A",
	            dsHoSoDat);

	    System.out.println("So lich phong van vong 1: " + soLichV1);

	    System.out.println("\nDanh sach phong van vong 1:");
	    
	    
	    for (PhongVan pv : vt.layPhongVanTheoVong(1)) {

	        // Mo phong mot cuoc phong van da dien ra.
	        // Ngay duoc chuyen ve qua khu de cho phep cham diem.
	        pv.setNgayPhongVan(ngayDaPhongVan.format(fmt));
	        pv.setGioPhongVan("09:00");

	        System.out.println(pv.layThongTinPhongVan());
	    }
	    
	    System.out.println("Tong so cuoc phong van: "
	            + vt.layDanhSachPhongVan().size());

	    System.out.println("So ung vien vong 1: "
	            + vt.layDanhSachUngVienPhongVan(1).size());
	    
	    
	    
	    
	    
	    
	    
	    System.out.println("\n--- DANH GIA PHONG VAN VONG 1 ---");

	    for (PhongVan pv : vt.layPhongVanTheoVong(1)) {

	        System.out.println("Cham diem " + pv.getIdPV() + ": "
	                + vt.chamDiemPhongVan(
	                        pv.getIdPV(),
	                        8.5,
	                        "Kien thuc Java tot, tu duy logic tot"));
	    }

	    ArrayList<HoSoUngVien> dsDatV1 = vt.chotKetQuaVong(1, 7.0);

	    System.out.println("\nDanh sach dat vong 1:");

	    for (HoSoUngVien hs : dsDatV1) {
	        System.out.println(hs.getMaHS() + " - " + hs.getHoTen());
	    }
	    
	    
	    
	    
	    
	    
	    
	    System.out.println("\n--- PHONG VAN VONG 2 ---");

	    int soLichV2 = vt.taoLichPhongVan(
	            2,
	            ngayMoPhong.format(fmt),
	            "14:00",
	            "Truc tiep",
	            "Van phong ABC",
	            "Tran Van B",
	            dsDatV1);

	    System.out.println("So lich phong van vong 2: " + soLichV2);

	    for (PhongVan pv : vt.layPhongVanTheoVong(2)) {

	        // Mo phong cuoc phong van da dien ra
	        pv.setNgayPhongVan(ngayDaPhongVan.format(fmt));
	        pv.setGioPhongVan("10:00");

	        System.out.println(pv.layThongTinPhongVan());

	        System.out.println("Cham diem vong 2: "
	                + vt.chamDiemPhongVan(
	                        pv.getIdPV(),
	                        9.0,
	                        "Ky nang giai quyet van de tot"));
	    }

	    ArrayList<HoSoUngVien> dsDatV2 = vt.chotKetQuaVong(2, 8.0);

	    System.out.println("\nDanh sach dat vong 2:");

	    for (HoSoUngVien hs : dsDatV2) {
	        System.out.println(hs.getMaHS() + " - " + hs.getHoTen());
	    }
	    
	    
	    
	    
	    
	    
	    System.out.println("\n--- TINH DIEM VA XEP HANG ---");

	    System.out.println("Diem phong van trung binh HS01: "
	            + vt.tinhDiemPhongVanTB(hs1));
	    
	    System.out.println("Diem phong van trung binh HS03: "
	            + vt.tinhDiemPhongVanTB(hs3));

	    System.out.println("Diem tong ket HS01: "
	            + String.format("%.2f", vt.tinhDiemTongKet(hs1)));
	    
	    System.out.println("Diem tong ket HS03: "
	            + String.format("%.2f", vt.tinhDiemTongKet(hs3)));

	    System.out.println("\nBang xep hang ung vien:");

	    ArrayList<KetQuaUngTuyen> dsXepHang =
	            vt.xepHangUngVien(ViTriTuyenDung.TC_TONG_DIEM);

	    int hang = 1;

	    for (KetQuaUngTuyen kq : dsXepHang) {
	        System.out.println("Hang " + hang++ + ": " + kq);
	    }

	    // Chot ket qua tuyen dung sau khi hoan tat vong cuoi
	    ArrayList<KetQuaUngTuyen> dsTrungTuyen =
	            vt.chotKetQuaTuyenDung(2);

	    System.out.println("\n--- KET QUA TUYEN DUNG CUOI CUNG ---");

	    System.out.println("So ung vien trung tuyen: " + dsTrungTuyen.size());

	    for (KetQuaUngTuyen kq : dsTrungTuyen) {
	        System.out.println(kq);
	    }
	    
	}
	
	
}
